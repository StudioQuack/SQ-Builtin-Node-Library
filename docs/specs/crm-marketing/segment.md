SEGMENT

What this node is for

Segment HTTP Tracking API v1 at {data_plane_url}/v1. Basic auth write_key. Never log
write_key.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Write key as HTTP basic credentials.

The vendor address starts from {data_plane_url}/v1. Fill the braced name from the
matching setting. Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 15
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Operations

identify
Tie userId/anonymousId to traits. The node calls POST {data_plane_url}/v1/identify. Text
in braces is filled from the setting or the input field with that name. The body also
includes userId, anonymousId, traits, timestamp, context, integrations, and messageId
when those values are set.

track
Record an event. The node calls POST {data_plane_url}/v1/track. Text in braces is filled
from the setting or the input field with that name. Required: event. The body also
includes userId, anonymousId, properties, timestamp, context, integrations, and
messageId when those values are set.

page
Web page view. The node calls POST {data_plane_url}/v1/page. Text in braces is filled
from the setting or the input field with that name. The body also includes userId,
anonymousId, name, properties, timestamp, context, integrations, and messageId when
those values are set.

screen
Mobile screen view. The node calls POST {data_plane_url}/v1/screen. Text in braces is
filled from the setting or the input field with that name. The body also includes
userId, anonymousId, name, properties, timestamp, context, integrations, and messageId
when those values are set.

group
Associate user with a group. The node calls POST {data_plane_url}/v1/group. Text in
braces is filled from the setting or the input field with that name. Required: groupId.
The body also includes userId, anonymousId, traits, timestamp, context, integrations,
and messageId when those values are set.

alias
Merge identities. The node calls POST {data_plane_url}/v1/alias. Text in braces is
filled from the setting or the input field with that name. Required: userId and
previousId. The body also includes timestamp, context, integrations, and messageId when
those values are set.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets (write_key) here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: identify, track, page, screen, group, and alias. Default is identify.

userId
Your user id. Required on alias; identify/track/page/screen/group need userId or
anonymousId. Example: user-42. Required for alias.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

anonymousId
Anonymous id when userId is unknown. identify/track/page/screen/group. Used when the
operation is identify, track, page, screen, and group.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

event
Event name for track. Required. Example: Order Completed. Required for track.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

properties
Official properties object for track and page and screen. Event-specific keys (revenue,
path, url, title). Example: {"revenue":25, "currency":"USD"}. Used when the operation is
track, page, and screen.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

traits
Official traits object for identify and group (email, name, plan). Used when the
operation is identify and group.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

name
Page/screen name for page and screen. Used when the operation is page and screen.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

groupId
group groupId. Required on group. Company/account id. Required for group.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

previousId
alias previousId (old userId). Required with userId. Required for alias.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

timestamp
ISO-8601 timestamp on all calls. Server time when omitted. Used when the operation is
identify, track, page, screen, group, and alias.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

context
Official context object (ip, userAgent, page, campaign). Used when the operation is
identify, track, page, screen, group, and alias.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

integrations
Official integrations object, e.g. {"All":false, "Mixpanel":true}. Used when the
operation is identify, track, page, screen, group, and alias.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

messageId
Optional idempotency messageId. Used when the operation is identify, track, page,
screen, group, and alias.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. PII may be present, do not log bodies.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: identify, track, page, screen, group, and alias. Default is track.

Write key
Stored as write_key. Segment source write key. Official: JSON writeKey or Basic
write_key: (empty password). This node uses HTTP Basic. Do not put it on the input. This
is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Data plane URL
Stored as data_plane_url. Tracking API origin used as {data_plane_url}/v1. Default
https://api.segment.io (Oregon). EU Business: https://events.eu1.segmentapis.com. No
trailing slash.
Optional. The value is text.
Allowed values: text. Default is https://api.segment.io.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; 0 or less uses the
default timeout.
Optional. The value is a number.
Allowed values: a number. Default is 15.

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
