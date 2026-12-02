INCLUSIVE GATEWAY

What this node is for
BPMN Inclusive Gateway (OR): evaluates outgoing edge conditions when the upstream node
completes and takes all true branches in parallel. When nothing is true the default is
taken, the first unconditioned exit marked Default flow, otherwise the first
unconditioned exit in edge order; a conditioned exit marked Default that evaluated false
is never selected.

How it works
With every exit conditioned and all false the run reaches the condition-miss end instead
of continuing. Gateways publish nothing; payloads bypass via the sealed execution
context.

Input port: in
This port is required. Inbound sequence flow into the inclusive gateway. Purpose:
receive the token from an upstream node so edge conditions can be evaluated; DuckTape
may map an upstream field onto msg (passthrough). Exact value set: sealed execution
context plus optional advisory msg object. Usage example: connect any upstream OUTPUT to
this INPUT and map onto msg.

msg
Purpose: inbound payload bypass into the sealed store, map an upstream field when this
gateway should carry that binding. Exact value set: arbitrary JSON object (not emitted
as an engine variable). Usage example: {"orderId":"O-1"}.
This field is optional.
Allowed values: an object.

Output port: out
This port is required. Outbound sequence flow from the inclusive gateway. Purpose: every
true edge (or the Default) carries the sealed execution context forward, this gateway
publishes nothing. The routing expression is authored per-edge (Edit condition…), not as
an output field. Exact value set: none. Usage example: connect this OUTPUT to the next
node's INPUT; set the branch expression on the edge.

This port has no fields.

Settings

Condition
Branch condition expression. Evaluated on the daemon when the upstream node completes;
EVERY outgoing edge whose condition is true is taken (inclusive OR, the token forks onto
all matching edges and joins downstream). If none is true: first unconditioned outgoing
edge with isDefaultFlow, else first unconditioned edge in edge-list order, else a
condition-miss dead-end (run fails). A conditioned edge marked Default that evaluated
false is never selected. Leave blank on at most one edge to make it the default (or use
Set as default flow). When every conditioned exit evaluates false and no default is set,
the run fails, a conditioned edge is never taken as an implicit default. REFERENCES:
write @nodeShortCode.port.attr (bare form; also accepted as
$(@nodeShortCode.port.attr)). nodeShortCode is the node's short code (case-sensitive),
not its id or label. Workflow globals: Workflow_Globals.key as a bare operand, or
$(wf.key) / $(Workflow_Globals.key). Project variables: Project_Globals.key as a bare
operand, or $(project.key) / $(Project_Globals.key). Bare wf. / project. are NOT
accepted, only the Workflow_Globals. / Project_Globals. aliases work outside $(). Paths:
.prop (map property); [n] and (n) are both accepted 0-based indexes (the designer stores
(n)); (a star wildcard) is an existential wildcard (true if ANY list item matches;
nested (a star wildcard) flattens; capped at 512, truncate never errors). The first
property after the shortCode is a port selector (portId then portValue); unmatched
selector falls back to the first output with the full path. A referenced node that did
not run resolves to null, which makes the comparison false, there is no
all-paths-ancestor rule. OPERATORS: == != > >= < <= ; logical and, logical or, and not ; parentheses. No
arithmetic (plus, minus, star, or slash are parse failures). =! is a parse failure.
FUNCTIONS: contains(a,b), startsWith(a,b), endsWith(a,b), exists(x). LITERALS: 'quoted'
or "quoted", numbers, true, false, null. If both sides parse as numbers, comparison is
numeric ('5' == 5 is true); otherwise == / != use stringified equality (null == null is
true). Ordering on non-numbers is false. EXAMPLES: @cart_node.total > 100 ;
$(@cart_node.total) > 100 ; Workflow_Globals.env == 'prod' and @cart_node.total > 1000 ;
contains($(@http_node.serviceOutput.body.status), 'OK') ;
exists(@cart_node.customer_order.items(0)) ; Project_Globals.region == 'eu' or
Workflow_Globals.forceEu == true ; !exists(@node_x.error) ;
@node_5.main_output.orders_list(a star wildcard).price > 50. LIMITS: max 2048 chars; 64
substitutions per value; 512 wildcard expansions; overlong is left literal. Values
resolve against the sealed execution context, payloads never become engine variables.
Secrets are NOT allowed here (use SecretRef in node parameters). Parse or evaluation
error makes this branch false (never throws).
This setting is optional.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
