GRAPHQL

What this node is for

This node sends one GraphQL query or mutation to an HTTP endpoint you supply. Use a typed provider node when the product has one for that service. WebSocket subscriptions are not available here. Subscriptions over WebSocket are out of scope.

How it works

The node calls the address in settings. The address shape is {endpoint}. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

query
Sends POST {endpoint}/. You must send query.

mutate
Sends POST {endpoint}/. You must send query.

Input port: input

This port is required. Send one object. One GraphQL operation. Set operation (or rely on config). Secrets stay in settings. Example operation: 'query'.

operation
query or mutate. Overrides config when set.
Optional. Text.
Allowed values: query or mutate.

query
GraphQL query or mutation document. Required. Example: query { viewer { id } }.
Optional. Text. Required when you run query or mutate.
Allowed values: Text this field accepts. Leave it empty to omit it.

variables
GraphQL variables object. query / mutate. Example: {"id":"1"}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

operationName
GraphQL operationName when the document has several operations. query / mutate.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Result as JSON (status/data). Secrets redacted. File-producing ops also set file (type file). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on success. EXACT value: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

data
Operation payload (parsed JSON or engine result). Absent when unused.
Present when the result includes it. Object.
Allowed values: One object.

http_status
HTTP status when the op is an official HTTP call. Absent for in-process ops.
Present when the result includes it. Number.
Allowed values: A number.

Settings

Operation
Stored as operation. Which capability to run. EXACT accepted values: query or mutate. Required. Example: 'query'.
Required. Choice. Default is query.
Allowed values: query or mutate.

Endpoint
Stored as endpoint. Absolute GraphQL HTTP URL (https). Required. Example: 'https://api.example.com/graphql'.
Required. Text.
Allowed values: Text this field accepts.

Auth Token
Stored as auth_token. Bearer token for the GraphQL host (Authorization: Bearer). Secret. Blank when the host needs no auth.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

Query
GraphQL query or mutation document. Required. Example: query { viewer { id } }.
Optional. Text. Required when you run query or mutate.
Allowed values: Text this field accepts. Leave it empty to omit it.

Variables
GraphQL variables object. query / mutate. Example: {"id":"1"}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Operationname
GraphQL operationName when the document has several operations. query / mutate.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout Seconds
Stored as timeout_seconds. Connect+read / run budget in seconds. Positive integer. Blank/0/negative then 25. Keep at or below the sandbox request budget. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets redacted. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
