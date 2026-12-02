CALL ACTIVITY

What this node is for
BPMN Call Activity: invokes another process definition on the daemon (never routed
through the control plane), addressed by EITHER Process Id (a bare workflow id, minted
to Process_ID, or a full Process_… key) OR Workflow Short Code (the target workflow's
stable short code, which survives project-version cloning unlike a workflow id; resolves
to the same project version's deployed sibling when the enclosing deploy carries one,
and the deploy fails loudly when the code is unknown or ambiguous on the target daemon).
A Designer Run stays inside its own draft namespace.

How it works
Input: a mapped main_input row delivers {variables, document} to the child start event's
downstream (the child shares the parent's sealed context via the inherited
studioquackRef, so delivery requires propagateAllParentVariables=true, the default), and
a mapped businessKey starts the child under that key so the run stays addressable (e.g.
by the TASK completion seam). Output: when the child completes, main_output fans out
{childProcessInstanceId, result}, result is the child's terminal outputs (the sealed
rows its last nodes addressed to the child's end event). A child FAILURE never produces
a main_output row: the child's error propagates to the parent's error boundary (or fails
the parent run), the boundary path is the failure channel, so there is deliberately no
status/error field.

Input port: main_input
This port is required. Inbound parent context for the called process. Purpose: variables
and document mapped into the child run. Exact value set: object with dynamic fields.
Usage example: {"orderId":"O-1","lineItems":[{"sku":"A"}]}.

document
Purpose: parent document mapped into the child when propagateAllParentVariables is true
or via explicit mapping. Exact value set: JSON object with dynamic keys. Usage example:
{"orderId":"O-1"}.
This field is optional.
Allowed values: an object.

variables
Purpose: explicit variable map for the child start. Exact value set: JSON object of
name→value. Usage example: {"mode":"strict","limit":10}.
This field is optional.
Allowed values: an object.

businessKey
Purpose: optional business key for the child run. Exact value set: non-empty string when
set. Usage example: "O-1".
This field is optional.
Allowed values: any text.

Output port: main_output
This port is required. Outbound child completion. Purpose: child process instance id and
the child terminal result/payload, delivered when the called process completes. Exact
value set: object with childProcessInstanceId and result. Usage example:
{"childProcessInstanceId":"pi-abc123","result":{"fulfillmentId":"F-2"}}. Child failure
propagates as an error to the parent's error boundary instead, no status/error row is
ever written.

result
Purpose: the child terminal outputs, merged into one flat object, the sealed rows the
child last nodes addressed to the child end event (a map-valued row spreads its entries;
a scalar row lands under its port/field name). Exact value set: JSON object with
child-defined keys. Usage example: {"fulfillmentId":"F-2","shipped":true}.
This field is optional.
Allowed values: an object.

childProcessInstanceId
Purpose: engine id of the completed child run for audit. Exact value set: non-empty
instance id string. Usage example: "pi-abc123".
This field is optional.
Allowed values: any text.

Settings

Process Id
Stored name: processId. Purpose: process definition key of the called process on this
daemon (never routed through the control plane). Exact value set: a bare workflow id,
minted to Process_ID, or a full Process_… key (e.g. Process_SubProc_<rootId>); a ${…}
expression resolves at runtime and skips deploy validation. A Designer Run calls the
same draft namespace (Process_ID__draft_<token>), never the published process. Deploy
fails loudly when a literal target is not deployed on this daemon. Required UNLESS
Workflow Short Code is set, exactly one of the two addresses the target; Process Id wins
when both are filled. Usage example: "fulfillment-subprocess".
This setting is optional.
Allowed values: any text.

Workflow Short Code
Stored name: workflowShortCode. Purpose: call the target workflow by its stable short
code instead of a Process Id, the short code survives project-version cloning, so a
versioned deploy resolves to the SAME version's deployed sibling automatically. Exact
value set: an existing workflow short code (lowercase letters/digits/underscores),
picked from the autosuggest list of workflows you are authorized to see. Resolution
happens on the target daemon at deploy time: unknown or ambiguous (shared across
projects/versions) codes fail the deploy loudly, disambiguate with Process Id then.
Required UNLESS Process Id is set; Process Id wins when both are filled. Usage example:
"order_fulfillment".
This setting is optional.
Allowed values: any text.

Propagate All Parent Variables
Stored name: propagateAllParentVariables. Purpose: when true, copy all parent variables
into the child start. Exact value set: 'true' or 'false' (boolean-as-string). Usage
example: "true".
This setting is optional. The default is true.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
