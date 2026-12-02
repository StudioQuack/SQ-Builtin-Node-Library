LOOP RETURNS

What this node is for

This node is for Loop Returns. Loop Returns API v1.
Shopify-centric returns.
Header X-Authorization.
Never log buyer PII.
Loop's documentation uses a dated version in the path and says the name v1 is an alias for an older dated version. This node calls the base address in the definition, https://api.loopreturns.com/api/v1, and sends the key in the X-Authorization header.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is sent on the X-Authorization header.
The base address is https://api.loopreturns.com/api/v1.
Choosing trigger waits for an incoming webhook and does not use the input port.

Operations

return_list
GET https://api.loopreturns.com/api/v1/warehouse/return/list
Required fields: none.
Query fields: from, to, page.

return_get
GET https://api.loopreturns.com/api/v1/warehouse/return/details
Required fields: none.
Query fields: return_id, order_id, order_name.

return_process
POST https://api.loopreturns.com/api/v1/warehouse/return/{id}/process
Required fields: id.

trigger
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb.
Allowed values: return_list (Return List), return_get (Return Get), return_process (Return Process), or trigger (Trigger (Incoming)).

id
Optional. Text. Return id path for return_process.
Allowed values: text. Leave it empty to omit it.
Required when the operation is return_process.

from
Optional. Text. Start date for return_list. Example: 2026-01-01.
Allowed values: text. Leave it empty to omit it.
Also sent on return_list as query.

to
Optional. Text. End date for return_list.
Allowed values: text. Leave it empty to omit it.
Also sent on return_list as query.

page
Optional. A number. Page for return_list.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on return_list as query.

return_id
Optional. Text. Return id query for return_get.
Allowed values: text. Leave it empty to omit it.
Also sent on return_get as query.

order_id
Optional. Text. Order id query for return_get.
Allowed values: text. Leave it empty to omit it.
Also sent on return_get as query.

order_name
Optional. Text. Order name query for return_get. Example: 1042.
Allowed values: text. Leave it empty to omit it.
Also sent on return_get as query.

Output port: output

This port is required. You receive one object when the call succeeds.
status=ok + data on 2xx.
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status. Never includes secrets.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body. May contain order PII, do not log values.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: return_list (Return List), return_get (Return Get), return_process (Return Process), or trigger (Trigger (Incoming)).
Default: return_list.
Choosing trigger waits for an incoming webhook and does not use the input port.

Api Key
Required. Secret text. StudioQuack secret. Auth type header. Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Per-request HTTP timeout seconds (connect + read).
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
