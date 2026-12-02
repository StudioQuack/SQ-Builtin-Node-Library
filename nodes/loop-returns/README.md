LOOP RETURNS

What this node is for

Use Loop Returns for API v1. Shopify-centric returns.

How it works

Header X-Authorization. Never log buyer PII. The node sends api_key on the X-Authorization
header. Calls go to https://api.loopreturns.com/api/v1. Choose the operation in settings, or
send operation on the input to override it for one run. Fill the fields that operation needs.
Secrets stay in settings. Do not put them on the input. The listen operation is different. The
node waits for the vendor to call in, and that callback starts the workflow. Set the webhook key
for that mode.

Operations

return_list
The call is GET /warehouse/return/list. This operation does not mark an extra required field
beyond the credential and the operation name. Query fields: from, to, page.

return_get
The call is GET /warehouse/return/details. This operation does not mark an extra required field
beyond the credential and the operation name. Query fields: return_id, order_id, order_name.

return_process
The call is POST /warehouse/return/{id}/process. Required on this operation: id.

trigger
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Accepted values: return_list or return_get or return_process or trigger.
Blank uses settings.operation. trigger (:listen role) is configured on the node via webhook_key
(the webhook key) for inbound webhooks (blocks the canvas input port).
Optional. Text. The stored default is return_list.
Allowed values: return_list or return_get or return_process or trigger.

id
Return id path for return_process.
Optional. Text.
Allowed values: text, as described above.

from
Start date for return_list. Example: 2026-01-01.
Optional. Text.
Allowed values: text, as described above.

to
End date for return_list.
Optional. Text.
Allowed values: text, as described above.

page
Page for return_list.
Optional. A number.
Allowed values: a number, as described above.

return_id
Return id query for return_get.
Optional. Text.
Allowed values: text, as described above.

order_id
Order id query for return_get.
Optional. Text.
Allowed values: text, as described above.

order_name
Order name query for return_get. Example: 1042.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. status=ok + data on 2xx. Inbound webhook events (:listen)
emit normalized event data on output. Secrets never present. A failed call raises an error the
workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status. Never includes secrets.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body. May contain order PII, do not log values.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. HTTP verb for this node. Accepted values: return_list or
return_get or return_process or trigger. Selecting trigger (:listen role) reveals webhook_key
(the webhook key), blocks the canvas input port, and starts the workflow when a webhook arrives
or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is return_list.
Allowed values: return_list, return_get, return_process, trigger (Trigger (Incoming)).

Api Key
The stored name is api_key. a secret stored on the node. Auth type header. Never log. Customer
owns the merchant account.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout Seconds
The stored name is timeout_seconds. Per-request HTTP timeout seconds (connect + read). <=0 uses
the catalog timeout.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger. Use this when the operation is a listen
operation. It routes the inbound call to this node.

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
