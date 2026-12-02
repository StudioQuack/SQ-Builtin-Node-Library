HEAP

What this node is for

Official Heap server-side HTTP ingest. POST /api/track, /api/v1/identify,
/api/add_user_properties, /api/add_account_properties. app_id goes in the JSON body
(auth type none). region selects the official host (heapanalytics.com or
c.eu.heap-api.com). Not heatmap/session-replay export and not browser heap.js.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node does not send an authorization header.

The vendor address starts from https://{region}. Fill the braced name from the matching
setting. Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Heap documents server-side calls for track, identify, and property updates. An EU
datacenter uses https://c.eu.heap-api.com. Any other region uses
https://heapanalytics.com. This node selects the host from the region setting. There is
no authorization header. The app id goes in the body.

Operations

track
Custom server event. The node calls POST https://{region}/api/track. Text in braces is
filled from the setting or the input field with that name. Required: app_id and event.
The body also includes identity, user_id, timestamp, and properties when those values
are set.

identify
Merge Heap user_id with identity. The node calls POST https://{region}/api/v1/identify.
Text in braces is filled from the setting or the input field with that name. Required:
app_id, user_id, and identity. The body also includes timestamp when those values are
set.

addUserProperties
Set user properties by identity. The node calls POST
https://{region}/api/add_user_properties. Text in braces is filled from the setting or
the input field with that name. Required: app_id, identity, and properties.

addAccountProperties
Set account properties (account_id or bulk accounts, max 1000). The node calls POST
https://{region}/api/add_account_properties. Text in braces is filled from the setting
or the input field with that name. Required: app_id. The body also includes account_id,
properties, and accounts when those values are set.

Input port: input

This port is required. Send one object.
Per-operation ingest fields plus app_id ( bodyFrom reads INPUT only, copy config app_id
onto input). track: event and exactly one of identity, user_id. identify:
user_id+identity. addUserProperties: identity+properties. addAccountProperties:
account_id+properties or accounts[]. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: track, identify, addUserProperties, and addAccountProperties. Default is
track.

app_id
Heap environment ID (Main Production). JSON body app_id. Also set in config; copy onto
INPUT so it is posted. Required for track, identify, addUserProperties, and
addAccountProperties.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

event
track: event name. Max 255 chars. Event name. Empty to { error }, no HTTP. Required for
track.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

identity
Case-sensitive identity. Max 255. track: mutually exclusive with user_id. Required for
identify and addUserProperties.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

user_id
Heap SDK user id (decimal string, 0. 2^53−1). identify required. Required for identify.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

timestamp
ISO-8601. Heap defaults to now. Used when the operation is track and identify.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

properties
Heap event or user properties map. track and addUserProperties and addAccountProperties.
Example: {"plan":"pro"}. Required for addUserProperties.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

account_id
addAccountProperties single account id unless accounts[] is sent. Used when the
operation is addAccountProperties.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

accounts
Bulk { account_id, properties }[]. Max 1000. Bulk: { account_id, properties }[]. Used
when the operation is addAccountProperties.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (Heap often {}).

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Provider status.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Secrets never included.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: track, identify, addUserProperties, and addAccountProperties. Default is
track.

App ID
Stored as app_id. Heap environment ID of Main Production. posts it only if also present
on INPUT (bodyFrom). Never log next to identities.
Required. The value is text.
Allowed values: text. There is no default.

Region
Official ingest host. US: heapanalytics.com. EU: c.eu.heap-api.com
(https://developers.heap.io/reference/server-side-apis-overview). Interpolated into
baseUrl.
Optional. The value is one of the listed choices.
Allowed values: heapanalytics.com and c.eu.heap-api.com. Default is heapanalytics.com.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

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
