Segment

What this node is for

Segment HTTP Tracking API v1 at {data_plane_url}/v1. Identify/track/page/screen/group/alias use official userId, event, properties, traits. Basic auth write_key. Never log write_key.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is {data_plane_url}/v1. The node uses HTTP basic authentication. The user name and the password are both the write_key setting.

Segment documents basic authentication as the write key in the user name and an empty password. This node sends the write key as both the user name and the password. The node is what the product sends.

Operations

identify

Sends POST to /identify. Body fields: userId, anonymousId, traits, timestamp, context, integrations, messageId.

track

Sends POST to /track. Required input: event. Body fields: userId, anonymousId, event, properties, timestamp, context, integrations, messageId.

page

Sends POST to /page. Body fields: userId, anonymousId, name, properties, timestamp, context, integrations, messageId.

screen

Sends POST to /screen. Body fields: userId, anonymousId, name, properties, timestamp, context, integrations, messageId.

group

Sends POST to /group. Required input: groupId. Body fields: userId, anonymousId, groupId, traits, timestamp, context, integrations, messageId.

alias

Sends POST to /alias. Required input: userId, previousId. Body fields: userId, previousId, timestamp, context, integrations, messageId.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets (write_key) here. Example: {"operation":"track"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: identify, track, page, screen, group, or alias.

userId
Your user id. Required on alias; identify/track/page/screen/group need userId or anonymousId. Example: user-42.
Optional.
Allowed values: text.

anonymousId
Anonymous id when userId is unknown. identify/track/page/screen/group.
Optional.
Allowed values: text.

event
Event name for track. Required. Example: Order Completed.
Optional.
Allowed values: text.

properties
Official properties object for track / page / screen. Event-specific keys (revenue, path, url, title). Example: {"revenue":25,"currency":"USD"}.
Optional.
Allowed values: an object.

traits
Official traits object for identify / group (email, name, plan).
Optional.
Allowed values: an object.

name
Page/screen name for page / screen.
Optional.
Allowed values: text.

groupId
group groupId. Required on group.
Optional.
Allowed values: text.

previousId
alias previousId (old userId). Required with userId.
Optional.
Allowed values: text.

timestamp
ISO-8601 timestamp on all calls. Server time when omitted.
Optional.
Allowed values: text.

context
Official context object (ip, userAgent, page, campaign).
Optional.
Allowed values: an object.

integrations
Official integrations object, e.g. {"All":false,"Mixpanel":true}.
Optional.
Allowed values: an object.

messageId
Optional idempotency messageId.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. PII may be present. do not log bodies.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: track.
Allowed values: identify, track, page, screen, group, or alias.

Write key
Segment source write key (StudioQuack secret). Official: JSON writeKey or Basic write_key: (empty password). This node uses HTTP Basic. Never log or place on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Data plane URL
Tracking API origin used as {data_plane_url}/v1. Default (Oregon). EU Business: No trailing slash.
Optional.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 uses api_spec default. Keep below the daemon invoke budget.
Optional.
Default: 15.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
