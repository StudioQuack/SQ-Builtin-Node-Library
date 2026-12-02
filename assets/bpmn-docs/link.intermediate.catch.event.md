LINK CATCH

What this node is for
BPMN Link Intermediate Catch Event: receives an in-process jump from a paired Link
Intermediate Throw Event. The configured name must equal the paired Link Throw's name
(deploy-time pairing; the jump is validated and materialised as a sequence flow at
generation).

How it works
Emits link_payload ({name, payload?}) to its downstream when the link is taken, payload
is whatever the throw carried on its Link input.

Output port: link_payload
This port is required. Outbound link jump payload. Purpose: delivers the link identity
and any payload carried across the throw-to-catch jump; written by the paired throw's
jump listener the moment the token leaves the throw. Exact value set: object with name
(string, always) plus payload (object, present only when the throw's Link input carried
one). Usage example: {"name":"resumeAfterReview","payload":{"step":"approved"}}.

name
Purpose: name of the link that was taken. Exact value set: non-empty string equal to the
paired throw/catch link name. Usage example: "resumeAfterReview".
This field is required.
Allowed values: any text.

payload
Purpose: sealed fields carried from the Link Throw; forwarded without reshaping. Exact
value set: JSON object with sender-defined keys (no fixed key set). Usage example:
{"step":"approved"}.
This field is optional.
Allowed values: an object.

Settings

Link Name
Stored name: name. Purpose: link name this catch listens for; must equal the paired Link
Intermediate Throw Event's name. Exact value set: required non-empty string. Usage
example: "resumeAfterReview".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
