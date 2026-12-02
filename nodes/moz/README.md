MOZ

What this node is for

Use Moz for unified JSON-RPC API, URL metrics and links. Auth: header x-moz-token (api_token).

How it works

Catalog HMAC accessId+secretKey is legacy Links v1, this node has no HMAC and this node does not
call lsapi.seomoz.com. Use a Moz API token. The node sends api_token on the x-moz-token header.
Calls go to https://api.moz.com. Choose the operation in settings, or send operation on the
input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input.

Operations

urlMetrics.get
The call is POST /jsonrpc. Required on this operation: params. Body fields: jsonrpc, id, method,
params.

links.list
The call is POST /jsonrpc. Required on this operation: params. Body fields: jsonrpc, id, method,
params.

anchorText.list
The call is POST /jsonrpc. Required on this operation: params. Body fields: jsonrpc, id, method,
params.

topPages.list
The call is POST /jsonrpc. Required on this operation: params. Body fields: jsonrpc, id, method,
params.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides settings operation when non-blank. Accepted values: urlMetrics.get or links.list or
anchorText.list or topPages.list.
Optional. Text. The stored default is urlMetrics.get.
Allowed values: urlMetrics.

id
JSON-RPC request id. Example: 1.
Optional. A number. The stored default is 1.
Allowed values: a number, as described above.

params
JSON-RPC params object for the method (targets, date_range, …).
Optional. An object.
Allowed values: an object, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON). A
failed call raises an error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Size-capped. Never log secrets or raw PII.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
urlMetrics.get or links.list or anchorText.list or topPages.list.
Required. A choice. The stored default is urlMetrics.get.
Allowed values: urlMetrics.get, links.list, anchorText.list, topPages.list.

API token
The stored name is api_token. Moz API token (a secret stored on the node). Header x-moz-token.
Up to 5 per account. Never on input. Never log. HMAC accessId/secretKey is not sent.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
