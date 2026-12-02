HEAP

What this node is for

This node sends track, identify, and user or account property calls to Heap. These calls do not use an authorization header. You send the app id in the body. The host depends on the region in settings.

How it works

The node calls https://{region}. These calls do not send an authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

track
Sends POST https://{region}/api/track. You must send app_id and event.

identify
Sends POST https://{region}/api/v1/identify. You must send app_id, user_id, and identity.

addUserProperties
Sends POST https://{region}/api/add_user_properties. You must send app_id, identity, and properties.

addAccountProperties
Sends POST https://{region}/api/add_account_properties. You must send app_id.

Input port: input

This port is required. Send one object. Per-operation ingest fields plus app_id (the connector bodyFrom reads input only, copy config app_id onto input). track: event and exactly one of identity or user_id. identify: user_id+identity. addUserProperties: identity+properties. addAccountProperties: account_id+properties or accounts[]. Do not put secrets here. Example: {"operation":"track","app_id":"11","identity":"ada@example.com","event":"Signup"}.

operation
Overrides config operation when non-blank. EXACT: 'track' or 'identify' or 'addUserProperties' or 'addAccountProperties'.
Optional. Text.
Allowed values: track, identify, addUserProperties, or addAccountProperties.

app_id
Heap environment ID (Main Production). JSON body app_id. Also set in config; copy onto input so it is posted.
Optional. Text. Required when you run track, identify, addUserProperties, or addAccountProperties.
Allowed values: Text this field accepts. Leave it empty to omit it.

event
track: event name. Max 255 chars.
Optional. Text. Required when you run track.
Allowed values: Text this field accepts. Leave it empty to omit it.

identity
Case-sensitive identity. Max 255. track: mutually exclusive with user_id.
Optional. Text. Required when you run identify or addUserProperties.
Allowed values: Text this field accepts. Leave it empty to omit it.

user_id
Heap SDK user id (decimal string, 0 … 2^53 to 1). identify required.
Optional. Text. Required when you run identify.
Allowed values: Text this field accepts. Leave it empty to omit it.

timestamp
ISO-8601. Heap defaults to now.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

properties
Heap event or user properties map. track / addUserProperties / addAccountProperties. Example: {"plan":"pro"}.
Optional. Object. Required when you run addUserProperties.
Allowed values: One object. Leave it empty to omit it.

account_id
addAccountProperties single account id unless accounts[] is sent.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

accounts
Bulk { account_id, properties }[]. Max 1000.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (Heap often {}). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. EXACT: track or identify or addUserProperties or addAccountProperties.
Required. Choice. Default is track.
Allowed values: track, identify, addUserProperties, or addAccountProperties.

App ID
Stored as app_id. Heap environment ID of Main Production. the connector posts it only if also present on input (bodyFrom). Never log next to identities.
Required. Text.
Allowed values: Text this field accepts.

Region
Stored as region. Official ingest host. US: heapanalytics.com. EU: c.eu.heap-api.com (https://developers.heap.io/reference/server-side-apis-overview). Interpolated into baseUrl.
Optional. Choice. Default is heapanalytics.com.
Allowed values: heapanalytics.com or c.eu.heap-api.com.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25. Keep below the daemon invoke budget.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
