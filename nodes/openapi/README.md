OpenAPI

What this node is for

Docs: https://spec.openapis.org/oas/latest.html. Operations: import_spec and list_operations GET /{spec_path}; invoke GET /{path} only, methods beyond GET are not selectable. Default baseUrl https://example.com.

How it works

The node calls https://example.com. The credential is sent as a bearer token and stays on the node. Do not put it on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. import_spec sends GET /{spec_path}. list_operations sends GET /{spec_path}. invoke sends GET /{path}. Body fields: body.

Input port: input

This port is required. Per-operation fields. Do not put secrets here. Path params such as id match api_spec.json placeholders.

operation

Which official API call to run. EXACT values: import_spec, list_operations, invoke. Prefer the instance config operation select. listen/trigger are ingress: they do not call HTTP, use a BPMN message event. Example: 'import_spec'.
Text. Optional. Default: import_spec.

spec_path

Path or URL segment of an OpenAPI document for import_spec / list_operations. Example: openapi.json.
Text. Optional. Required for import_spec, list_operations.

path

Relative path to invoke. Example: /pets/1.
Text. Optional. Required for invoke.

method

HTTP method for invoke. EXACT: GET, POST, PUT, PATCH, DELETE. Default GET.
Choice. Optional. Default: GET.

body

JSON request body for invoke when method is not GET/HEAD. Example: {"name":"Rex"}.
Object. Optional. Used by invoke.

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

Official API operation. EXACT: import_spec, list_operations, invoke. listen is BPMN ingress, not a socket.
Stored as operation. Required. Choice. Default: import_spec. Allowed values: import_spec, list_operations, invoke.

Auth Token

Optional passthrough bearer for invoke. Leave unused for public specs.
Stored as auth_token. Required. Secret.

Timeout (seconds)

Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Stored as timeout_seconds. Optional. Number. Default: 25.

Method

HTTP method for invoke. EXACT: GET, POST, PUT, PATCH, DELETE. Default GET.
Stored as method. Optional. Choice. Default: GET. Allowed values: GET, POST, PUT, PATCH, DELETE.

Body

JSON request body for invoke when method is not GET/HEAD. Example: {"name":"Rex"}.
Stored as body. Optional. Object. Default: {}.

When the call fails

Success {status:ok, http_status, data}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
