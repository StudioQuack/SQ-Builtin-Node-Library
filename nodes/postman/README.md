Postman

What this node is for

Docs: https://learning.postman.com/docs/developer/postman-api/authentication. Operations: collection_get, collection_run, environment_get, environment_update, monitor_run, mock_get. Auth secret api_key is instance config only (never on INPUT, never logged).

How it works

The node calls https://api.postman.com. The secret is sent in the X-API-Key header and stays on the node. The header value has no extra prefix. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. collection_get sends GET /collections/{collection_uid}. Required fields: collection_uid. collection_run sends GET /collections/{collection_uid}/runs. Required fields: collection_uid. environment_get sends GET /environments/{environment_uid}. Required fields: environment_uid. environment_update sends PUT /environments/{environment_uid}. Required fields: environment_uid. Body fields: environment, name, values. monitor_run sends POST /monitors/{monitor_uid}/run. Required fields: monitor_uid. mock_get sends GET /mocks/{mock_uid}. Required fields: mock_uid.

Input port: input

This port is required. Per-operation fields. Do not put secrets here. Path params such as id match api_spec.json placeholders.

operation

Which official API call to run. EXACT values: collection_get, collection_run, environment_get, environment_update, monitor_run, mock_get. Prefer the instance config operation select. listen/trigger are ingress: they do not call HTTP, use a BPMN message event. Example: 'collection_get'.
Text. Optional. Default: collection_get.

collection_uid

Collection uid.
Text. Optional. Required for collection_get, collection_run.

environment_uid

Environment uid.
Text. Optional. Required for environment_get, environment_update.

monitor_uid

Monitor uid.
Text. Optional. Required for monitor_run.

mock_uid

Mock uid.
Text. Optional. Required for mock_get.

environment

Environment envelope escape hatch for environment_update. Purpose fields name/values merge in via bodyMap. Example: {"values":[{"key":"baseUrl","value":"https://api.example.com"}]}.
Text. Optional. Used by environment_update.

name

Environment name on environment_update. Nested as environment.name. Example: Staging.
Text. Optional. Used by environment_update.

values

Environment values on environment_update. Nested as environment.values. Example: [{"key":"token","value":"x","enabled":true,"type":"secret"}].
List. Optional. Used by environment_update.

Output port: output

This port is required. Success {status:ok, http_status, data}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure.
Text. Optional.

http_status

Provider HTTP status code.
Number. Optional. Default: 0.

data

Parsed JSON body from the official API, or raw text.
Object. Optional.

Settings

Operation

Official API operation. EXACT: collection_get, collection_run, environment_get, environment_update, monitor_run, mock_get. listen is BPMN ingress, not a socket.
Stored as operation. Required. Choice. Default: collection_get. Allowed values: collection_get, collection_run, environment_get, environment_update, monitor_run, mock_get.

Api Key

Postman API key. Header X-Api-Key.
Stored as api_key. Required. Secret.

Timeout (seconds)

Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success {status:ok, http_status, data}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
