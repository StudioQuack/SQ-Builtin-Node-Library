INSTAPAGE

What this node is for

Instapage inbound form-submit webhook ingress. Single listen operation (trigger.listen);
no Instapage REST write surface on this node. Inbound webhooks: selecting the listen
operation (trigger.listen) via webhook_key (the webhook key) + provider
signing/verification config (webhook_secret, webhook_header_name) blocks the input port
and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE
Boundary Event).

How it works

Choose the operation in the settings or send it on the input. The input value is the one
that runs when it is present.

The node does not send an authorization header.

Calls go to https://api.instapage.com.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Inbound calls are checked against the shared secret in settings. The secret is read from
the authorization header.

Instapage publishes a REST API. This node does not call it. It only receives an inbound
form submission.

Operations

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Blocked on the canvas when trigger.listen ( listen role) is active; inbound Instapage
webhooks route via webhook_key (the webhook key) and emit normalized event data on
output.

Output port: output

You receive one object. Inbound Instapage webhook events ( listen) emit normalized event
data on output. Secrets never appear.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Secrets never included. { id, pageId, variationName, variationCustomName,
createdAt, fields }.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Operation to run. Selecting trigger.listen reveals webhook_key (the webhook key) and
provider verification fields (webhook_secret, webhook_header_name), blocks the input
port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary
Event.
Required. The value is one of the listed choices.
Allowed values: trigger.listen (Listen (Incoming)). Default is trigger.listen.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

Webhook Bearer Token
Stored as webhook_secret. Provider webhook secret verified in constant time against
inbound header Authorization. Never logged.
Optional. The value is a secret.
Allowed values: a secret. Leave it empty to omit it.

Webhook Auth Header Name
Stored as webhook_header_name. HTTP header name carrying the provider webhook secret
(default: Authorization).
Optional. The value is text.
Allowed values: text. Default is Authorization.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
