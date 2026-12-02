LINK THROW

What this node is for
BPMN Link Intermediate Throw Event: off-page connector that jumps the token to a paired
Link Catch with the same link name. Use to simplify diagrams without changing business
semantics.

How it works
The link name is the DEPLOY-time pairing key (configuration parameter); a mapped payload
on the Link input is carried across the jump and delivered as the paired catch's
link_payload output. Exact value set: engine-managed throw with bpmnType
link.intermediate.throw.event. Example: throw link name ContinueFulfillment that matches
a Link Catch named ContinueFulfillment.

Input port: link
This port is required. Inbound link throw payload. Purpose: an optional payload mapped
here is carried across the jump and re-published as the paired Link Catch's link_payload
output. The link name itself is NOT set here, it is the deploy-time pairing key taken
from the node's configuration parameters. Exact value set: object with optional payload
(object). Example: {"payload":{"orderId":"O-1"}}.

payload
Purpose: token/context data carried across the link jump; delivered verbatim as the
paired catch's link_payload.payload. Exact value set: JSON object with dynamic keys (no
fixed key set). Example: {"orderId":"O-1"}.
This field is optional.
Allowed values: an object.

Settings

Link Name
Stored name: name. Purpose: BPMN link name for this throw; must exactly match the paired
Link Catch name. Exact value set: non-empty string shared by the throw/catch pair.
Example: "ContinueFulfillment".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
