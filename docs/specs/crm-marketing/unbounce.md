UNBOUNCE

What this node is for

This node is for Unbounce. Unbounce, REST API v0.4 pages and leads.
Official Unbounce REST API v0.4 at https://api.unbounce.com.
HTTP Basic (api_key as username).
Page leads are PII.
Customer owns the Unbounce account.
Minimize; never log api_key or form_data.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting api_key.
The base address is https://api.unbounce.com.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Operations

page.list
GET https://api.unbounce.com/pages
Required fields: none.
Query fields: limit, offset, sort_order, with_stats, from, to.

page.get
GET https://api.unbounce.com/pages/{page_id}
Required fields: page_id.

form.list
GET https://api.unbounce.com/pages/{page_id}/form_fields
Required fields: page_id.
Query fields: include_sub_pages.

lead.list
GET https://api.unbounce.com/pages/{page_id}/leads
Required fields: page_id.
Query fields: limit, offset, sort_order, from, to.

lead.get
GET https://api.unbounce.com/pages/{page_id}/leads/{lead_id}
Required fields: page_id, lead_id.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
page_id may come from config.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: page.list (Page List), page.get (Page Get), form.list (Form List), lead.list (Lead List), lead.get (Lead Get), or trigger.listen (Listen (Incoming)).

page_id
Optional. Text. Page UUID. Else config page_id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is page.get, form.list, lead.list, or lead.get.

lead_id
Optional. Text. Lead id for lead.get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is lead.get.

limit
Optional. A number. Page size. Provider default 50; max 1000.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on page.list as query, lead.list as query.

offset
Optional. A number. The node passes this value through.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on page.list as query, lead.list as query.

sort_order
Optional. Text. asc or desc.
Allowed values: text. Leave it empty to omit it.
Also sent on page.list as query, lead.list as query.

from
Optional. Text. Created window lower bound (ISO-8601).
Allowed values: text. Leave it empty to omit it.
Also sent on page.list as query, lead.list as query.

to
Optional. Text. Created window upper bound (ISO-8601).
Allowed values: text. Leave it empty to omit it.
Also sent on page.list as query, lead.list as query.

with_stats
Optional. Yes or no. page.list include A/B stats.
Allowed values: yes or no.
Stored default: no.
Also sent on page.list as query.

include_sub_pages
Optional. Yes or no. form.list include variant fields.
Allowed values: yes or no.
Stored default: no.
Also sent on form.list as query.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. May contain PII, never log values.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: page.list (Page List), page.get (Page Get), form.list (Form List), lead.list (Lead List), lead.get (Lead Get), or trigger.listen (Listen (Incoming)).
Default: page.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

API key
Required. Secret text. Unbounce API key (StudioQuack secret). HTTP Basic username. Never log or place on INPUT. API Access is request-gated in Manage Account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Page id
Optional. Text. Default page UUID. Overridable on INPUT.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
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
