WEBFLOW

What this node is for

Official Webflow Data API v2 at https://api.webflow.com/v2. Bearer site token or OAuth
access token in access_token. Form submissions are respondent PII. Customer owns the
Webflow site/workspace. Minimize; never log tokens or formResponse. v1 (no /v2) is
retired for this node. https://developers.webflow.com/data/reference/rest-introduction

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.webflow.com/v2. The Access token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

site.list

GET https://api.webflow.com/v2/sites. No input field is marked required.

item.list

GET https://api.webflow.com/v2/collections/{collection_id}/items. Requires
collection_id. Path fields: collection_id. Query fields: cmsLocaleId, limit, and offset.

item.get

GET https://api.webflow.com/v2/collections/{collection_id}/items/{item_id}. Requires
collection_id and item_id. Path fields: collection_id and item_id.

item.create

POST https://api.webflow.com/v2/collections/{collection_id}/items. Requires
collection_id and fieldData. Path fields: collection_id. Body fields: fieldData,
cmsLocaleId, isArchived, and isDraft.

item.update

PATCH https://api.webflow.com/v2/collections/{collection_id}/items/{item_id}. Requires
collection_id, item_id, and fieldData. Path fields: collection_id and item_id. Body
fields: fieldData and cmsLocaleId.

item.delete

DELETE https://api.webflow.com/v2/collections/{collection_id}/items/{item_id}. Requires
collection_id and item_id. Path fields: collection_id and item_id.

form.list

GET https://api.webflow.com/v2/sites/{site_id}/forms. Requires site_id. Path fields:
site_id. Query fields: limit and offset.

form.submission.list

GET https://api.webflow.com/v2/sites/{site_id}/forms/{form_id}/submissions. Requires
site_id and form_id. Path fields: site_id and form_id. Query fields: limit and offset.

order.list

GET https://api.webflow.com/v2/sites/{site_id}/orders. Requires site_id. Path fields:
site_id. Query fields: status, limit, and offset.

sku.list

GET https://api.webflow.com/v2/sites/{site_id}/products. Requires site_id. Path fields:
site_id. Query fields: limit and offset.

item_list

GET https://api.webflow.com/v2/collections/{collection_id}/items. Requires
collection_id. Path fields: collection_id. Query fields: cmsLocaleId, limit, and offset.

item_create

POST https://api.webflow.com/v2/collections/{collection_id}/items. Requires
collection_id and fieldData. Path fields: collection_id. Body fields: fieldData,
cmsLocaleId, isArchived, and isDraft.

item_update

PATCH https://api.webflow.com/v2/collections/{collection_id}/items/{item_id}. Requires
collection_id, item_id, and fieldData. Path fields: collection_id and item_id. Body
fields: fieldData and cmsLocaleId.

order_list

GET https://api.webflow.com/v2/sites/{site_id}/orders. Requires site_id. Path fields:
site_id. Query fields: status, limit, and offset.

sku_list

GET https://api.webflow.com/v2/sites/{site_id}/products. Requires site_id. Path fields:
site_id. Query fields: limit and offset.

trigger.form

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

trigger.listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. site_id and collection_id may come from config. Do not put access_token here.
CMS images/files: type file (ref-id). Example: {"operation":"site.list"}.

operation

Overrides config operation when non-blank. Accepted values: site.list or item.list or
item.get or item.create or item.update or item.delete or form.list or
form.submission.list or order.list or sku.list or trigger.form or trigger.listen.
Underscore aliases: item_list or item_create or item_update or order_list or sku_list or
trigger. Optional.
Allowed values: site.list, item.list, item.get, item.create, item.update, item.delete, form.list, form.submission.list, order.list, sku.list, item_list, item_create, item_update, order_list, sku_list, trigger.form, trigger.listen, and trigger.

site_id

Site id. Else config site_id. Optional here. Required for form.list,
form.submission.list, order.list, sku.list, order_list, and sku_list.
Allowed values: text.

collection_id

CMS collection id. Else config collection_id. Optional here. Required for item.list,
item.get, item.create, item.update, item.delete, item_list, item_create, and
item_update.
Allowed values: text.

item_id

CMS item id for get/update/delete. Optional here. Required for item.get, item.update,
item.delete, and item_update.
Allowed values: text.

form_id

Form id for form.submission.list. Optional here. Required for form.submission.list.
Allowed values: text.

fieldData

CMS item fieldData map (slug → value) for item.create / item.update / item_create /
item_update. Required. Example: {"name":"Post","slug":"post"}.
https://developers.webflow.com/data/reference/cms/collection-items/create-item Optional
here. Required for item.create, item.update, item_create, and item_update.
Allowed values: an object.

cmsLocaleId

CMS locale id. Optional.
Allowed values: text.

status

order.list filter: pending or refunded or dispute-lost or fulfilled or disputed or
unfulfilled. Optional.
Allowed values: pending, refunded, dispute-lost, fulfilled, disputed, and unfulfilled.

limit

Pagination page size (1 to 100). Omit or leave unset to use API default; 0 is not sent
as a valid limit. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

offset

Pagination offset. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

isArchived

item.create staged flag. Optional.
Allowed values: true or false.

isDraft

item.create staged flag. Optional.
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

Default operation when input.operation is blank. EXACT dotted CRM verbs plus order.list
or sku.list. Underscore aliases match the ecommerce catalog row. Required.
Allowed values: site.list, item.list, item.get, item.create, item.update, item.delete, form.list, form.submission.list, order.list, sku.list, item_list, item_create, item_update, order_list, sku_list, trigger.form, trigger.listen, and trigger.
Default: site.list.

Access token

Site token or OAuth access token (StudioQuack secret). Sent as Authorization: Bearer.
Never log or place on INPUT. Store this as a credential. Do not send it on the input.
Required.
Allowed values: a secret.

Site id

Default site id. Overridable on INPUT. Optional here. Required for form.list,
form.submission.list, order.list, sku.list, order_list, and sku_list.
Allowed values: text.

Collection id

Default CMS collection id. Overridable on INPUT. Optional here. Required for item.list,
item.get, item.create, item.update, item.delete, item_list, item_create, and
item_update.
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
