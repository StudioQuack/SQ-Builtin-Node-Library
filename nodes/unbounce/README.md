UNBOUNCE

What this node is for

Official Unbounce REST API v0.4 at https://api.unbounce.com. HTTP Basic (api_key as
username). Page leads are PII. Customer owns the Unbounce account. Minimize; never log
api_key or form_data. v0.3 removed May 2018. Unbounce has no REST webhook register,
paste the StudioQuack webhook URL in the Unbounce UI.
https://developer.unbounce.com/api_reference/

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.unbounce.com. The call uses HTTP basic authentication. The
username is API key. The password is API key. On success the output has status ok, the
HTTP status, and data with the parsed body. Leave optional fields blank when you are not
using them. Keep credentials in the settings. A listen or trigger operation does not
call the vendor. The input port is not used. Set the webhook key. The event starts a
message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

page.list

GET https://api.unbounce.com/pages. No input field is marked required. Query fields:
limit, offset, sort_order, with_stats, from, and to.

page.get

GET https://api.unbounce.com/pages/{page_id}. Requires page_id. Path fields: page_id.

form.list

GET https://api.unbounce.com/pages/{page_id}/form_fields. Requires page_id. Path fields:
page_id. Query fields: include_sub_pages.

lead.list

GET https://api.unbounce.com/pages/{page_id}/leads. Requires page_id. Path fields:
page_id. Query fields: limit, offset, sort_order, from, and to.

lead.get

GET https://api.unbounce.com/pages/{page_id}/leads/{lead_id}. Requires page_id and
lead_id. Path fields: page_id and lead_id.

trigger.listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. page_id may come from config. Do not put api_key here. Example:
{"operation":"page.list"}.

operation

Overrides config operation when non-blank. Accepted values: page.list or page.get or
form.list or lead.list or lead.get or trigger.listen. Optional.
Allowed values: page.list, page.get, form.list, lead.list, lead.get, and trigger.listen.

page_id

Page UUID. Else config page_id. Optional here. Required for page.get, form.list,
lead.list, and lead.get.
Allowed values: text.

lead_id

Lead id for lead.get. Optional here. Required for lead.get.
Allowed values: text.

limit

Page size. Provider default 50; max 1000. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

offset

Offset. Page.list can send it as a query parameter. lead.list can send it as a query
parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

sort_order

asc or desc. Optional.
Allowed values: asc and desc.

from

Created window lower bound (ISO-8601). Optional.
Allowed values: text.

to

Created window upper bound (ISO-8601). Optional.
Allowed values: text.

with_stats

page.list include A/B stats. Optional.
Allowed values: true or false.

include_sub_pages

form.list include variant fields. Optional.
Allowed values: true or false.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON). Inbound webhook events (:listen) emit normalized event data on output.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON. May contain PII, never log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: page.list or page.get
or form.list or lead.list or lead.get or trigger.listen. Required.
Allowed values: page.list, page.get, form.list, lead.list, lead.get, and trigger.listen.
Default: page.list.

API key

Unbounce API key (StudioQuack secret). HTTP Basic username. Never log or place on INPUT.
API Access is request-gated in Manage Account. Store this as a credential. Do not send
it on the input. Required.
Allowed values: a secret.

Page id

Default page UUID. Overridable on INPUT. Optional here. Required for page.get,
form.list, lead.list, and lead.get.
Allowed values: text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized
event data on output. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.
