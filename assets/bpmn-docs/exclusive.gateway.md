# Exclusive Gateway

## Overview

Exclusive Gateway (`exclusive.gateway`) is the BPMN 2.0 exclusive (XOR) gateway. Template version 1.0.0. Category: BPMN Gateways. Node type: `gateway`. Label: Exclusive Gateway (XOR).

When the upstream node completes, the gateway evaluates outgoing edge conditions and takes the first branch that is true. When nothing is true it takes the default: the first unconditioned exit marked Default flow, otherwise the first unconditioned exit in edge order. A conditioned exit marked Default that evaluated false is never selected. When every exit is conditioned and all of them are false, the run reaches the condition-miss end and does not continue.

The gateway publishes nothing. Payloads bypass it through the sealed execution context.

## BPMN 2.0 semantics

Notation is a diamond with an X marker. Exactly one outgoing path receives the token.

The catalog maps `exclusive.gateway` to an Activiti `ExclusiveGateway`. The generated condition on each outgoing sequence flow is a namespaced JUEL token, `${route__<nodeId> == '…'}`. You author the branch expression on the edge (Edit condition…). You do not type that JUEL string.

The expression is evaluated on the daemon against the sealed execution context. Payloads never become engine variables.

## Ports

| Name | Direction | Value | Required | Connections |
| --- | --- | --- | --- | --- |
| In | INPUT | `in` | yes | unlimited |
| Out | OUTPUT | `out` | yes | unlimited |

### In schema

| Field | Label | Type | Required | Meaning |
| --- | --- | --- | --- | --- |
| `msg` | Message (passthrough) | object | no | Optional inbound payload binding into the sealed store. Map an upstream field onto `msg` when this gateway should carry that binding. Arbitrary JSON object. It is not emitted as an engine variable. Example: `{"orderId":"O-1"}`. |

Connect any upstream OUTPUT to In.

### Out schema

Out has no schema fields. The chosen edge carries the sealed execution context forward. The routing expression lives on the edge, not on an output field.

## Configuration Parameters

| Short code | Label | Type | Required | Instance-editable |
| --- | --- | --- | --- | --- |
| `condition` | Condition | string | no | yes |

`condition` is the branch expression for an outgoing edge. The first outgoing edge whose condition is true is taken.

Default selection, in order, when no condition is true:

1. The first unconditioned outgoing edge with Default flow set.
2. Otherwise the first unconditioned outgoing edge in edge-list order.
3. Otherwise the condition-miss end, and the run fails.

A conditioned edge marked Default that evaluated false is never selected. Leave the condition blank on at most one edge to make it the default, or use Set as default flow. A sole conditioned exit that evaluates false fails the run.

### References

Write `@nodeShortCode.port.attr`. The bare form is accepted, and so is `$(@nodeShortCode.port.attr)`. `nodeShortCode` is the node's short code, case-sensitive. It is not the node id and not the label.

- Workflow globals: `Workflow_Globals.key` as a bare operand, or `$(wf.key)` / `$(Workflow_Globals.key)`.
- Project variables: `Project_Globals.key` as a bare operand, or `$(project.key)` / `$(Project_Globals.key)`.
- Bare `wf.` and `project.` outside `$()` are not accepted. Only the `Workflow_Globals.` and `Project_Globals.` aliases work there.

Paths:

- `.prop` selects a map property.
- `[n]` and `(n)` are both 0-based indexes. The designer stores `(n)`.
- `(*)` is an existential wildcard: true if any list item matches. Nested `(*)` flattens. Expansion is capped at 512 items; truncation does not raise an error.

The first property after the short code is a port selector (port id, then port value). An unmatched selector falls back to the first output, and the rest of the path is still applied. A referenced node that did not run resolves to null, which makes the comparison false. There is no all-paths-ancestor rule.

### Operators, functions, and literals

- Operators: `==` `!=` `>` `>=` `<` `<=`, logical `&&` `||` `!`, and parentheses.
- Arithmetic (`+` `-` `*` `/`) is a parse failure. `=!` is a parse failure.
- Functions: `contains(a,b)`, `startsWith(a,b)`, `endsWith(a,b)`, `exists(x)`.
- Literals: `'quoted'` or `"quoted"`, numbers, `true`, `false`, `null`.

When both sides parse as numbers, comparison is numeric (`'5' == 5` is true). Otherwise `==` and `!=` use string equality (`null == null` is true). Ordering comparisons on non-numbers are false.

A parse error or an evaluation error makes that branch false. It does not throw.

### Limits

- At most 2048 characters.
- 64 substitutions per value.
- 512 wildcard expansions.
- An overlong value is left literal.

Secrets are not allowed in a condition. Use a secret reference on a node parameter instead. Values resolve against the sealed execution context.

Examples:

- `@cart_node.total > 100`
- `$(@cart_node.total) > 100`
- `Workflow_Globals.env == 'prod' && @cart_node.total > 1000`
- `contains($(@http_node.serviceOutput.body.status), 'OK')`
- `exists(@cart_node.customer_order.items(0))`
- `Project_Globals.region == 'eu' || Workflow_Globals.forceEu == true`
- `!exists(@node_x.error)`
- `@node_5.main_output.orders_list(*).price > 50`

## Usage notes

- Put the exclusive gateway after the node whose result you branch on, and give each outgoing edge its own condition.
- Keep one unconditioned edge as the default path when a fall-through is valid. If every path is conditioned, an all-false result fails the run at the condition-miss end.
- Downstream nodes read data from the sealed execution context of nodes that already ran, not from a payload published by this gateway.
- The template records a small footprint for this gateway: 1 CPU, 256 MB RAM, 128 MB disk.
