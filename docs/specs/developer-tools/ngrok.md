NGROK

What this node is for

This node is for ngrok. ngrok API.
Docs: https://ngrok.com/docs/api/.
Operations: tunnel_list, tunnel_get, edge_get, reserved_domain_list, listen.
tunnel_list/tunnel_get call GET /endpoints (Cloud Endpoints).
edge_get (GET /edges/https/{id}) is deprecated, Edges sunset 2025-12-31 (https://ngrok.com/docs/gateway/edges).
Every request sends Ngrok-Version: 2 via extraHeaders.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the Authorization header as Bearer, then the token.
The base address is https://api.ngrok.com.
Every request also sends Ngrok-Version set to 2.
Choosing listen waits for an incoming webhook and does not use the input port.

Operations

tunnel_list
GET https://api.ngrok.com/endpoints
Required fields: none.
Query fields: limit, before_id.

tunnel_get
GET https://api.ngrok.com/endpoints/{id}
Required fields: id.

edge_get
GET https://api.ngrok.com/edges/{edge_type}/{id}
Required fields: edge_type, id.

reserved_domain_list
GET https://api.ngrok.com/reserved_domains
Required fields: none.
Query fields: limit, before_id.

listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Which official API call to run. edge_get is deprecated (Edges sunset 2025-12-31). Prefer the instance config operation select.
Allowed values: tunnel_list, tunnel_get, edge_get, reserved_domain_list, or listen.

id
Optional. Text. Endpoint or HTTPS edge id for tunnel_get / edge_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is tunnel_get or edge_get.

limit
Optional. A number. Page size for tunnel_list / reserved_domain_list.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on tunnel_list as query, reserved_domain_list as query.

before_id
Optional. Text. Pagination cursor (list items before this id).
Allowed values: text. Leave it empty to omit it.
Also sent on tunnel_list as query, reserved_domain_list as query.

edge_type
Optional. Text. Edge protocol for edge_get path /edges/{edge_type}/{id}.
Allowed values: https, tcp, or tls.
Stored default: https.
Required when the operation is edge_get.

Output port: output

This port is required. You receive one object when the call succeeds.
Success {status:ok, http_status, data}.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body from the official API, or raw text.
Allowed values: an object.

Settings

Operation
Required. A choice. Official API operation. edge_get is deprecated (Edges sunset 2025-12-31).
Allowed values: tunnel_list, tunnel_get, edge_get, reserved_domain_list, or listen.
Default: tunnel_list.

Api Key
Required. Secret text. ngrok API key. Authorization: Bearer. Ngrok-Version: 2 is sent via extraHeaders (https://ngrok.com/docs/api/).
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Edge Type
Optional. A choice. Edge protocol for edge_get path /edges/{edge_type}/{id}.
Allowed values: https, tcp, or tls.
Default: https.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Connect + read timeout. Default 25. Keep at or below the daemon stateful budget (~300s).
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
