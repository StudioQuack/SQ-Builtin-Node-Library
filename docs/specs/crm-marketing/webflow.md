WEBFLOW

What this node is for

This node is for Webflow. Webflow, Data API v2 CMS items and forms.
Official Webflow Data API v2 at https://api.webflow.com/v2.
Bearer site token or OAuth access token in access_token.
Form submissions are respondent PII.
Customer owns the Webflow site/workspace.
Minimize; never log tokens or formResponse.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://api.webflow.com/v2.
Choosing trigger.form, trigger.listen, or trigger waits for an incoming webhook and does not use the input port.

Operations

site.list
GET https://api.webflow.com/v2/sites
Required fields: none.

item.list
GET https://api.webflow.com/v2/collections/{collection_id}/items
Required fields: collection_id.
Query fields: cmsLocaleId, limit, offset.

item.get
GET https://api.webflow.com/v2/collections/{collection_id}/items/{item_id}
Required fields: collection_id, item_id.

item.create
POST https://api.webflow.com/v2/collections/{collection_id}/items
Required fields: collection_id, fieldData.
Body fields: fieldData, cmsLocaleId, isArchived, isDraft.

item.update
PATCH https://api.webflow.com/v2/collections/{collection_id}/items/{item_id}
Required fields: collection_id, item_id, fieldData.
Body fields: fieldData, cmsLocaleId.

item.delete
DELETE https://api.webflow.com/v2/collections/{collection_id}/items/{item_id}
Required fields: collection_id, item_id.

form.list
GET https://api.webflow.com/v2/sites/{site_id}/forms
Required fields: site_id.
Query fields: limit, offset.

form.submission.list
GET https://api.webflow.com/v2/sites/{site_id}/forms/{form_id}/submissions
Required fields: site_id, form_id.
Query fields: limit, offset.

order.list
GET https://api.webflow.com/v2/sites/{site_id}/orders
Required fields: site_id.
Query fields: status, limit, offset.

sku.list
GET https://api.webflow.com/v2/sites/{site_id}/products
Required fields: site_id.
Query fields: limit, offset.

item_list
GET https://api.webflow.com/v2/collections/{collection_id}/items
Required fields: collection_id.
Query fields: cmsLocaleId, limit, offset.

item_create
POST https://api.webflow.com/v2/collections/{collection_id}/items
Required fields: collection_id, fieldData.
Body fields: fieldData, cmsLocaleId, isArchived, isDraft.

item_update
PATCH https://api.webflow.com/v2/collections/{collection_id}/items/{item_id}
Required fields: collection_id, item_id, fieldData.
Body fields: fieldData, cmsLocaleId.

order_list
GET https://api.webflow.com/v2/sites/{site_id}/orders
Required fields: site_id.
Query fields: status, limit, offset.

sku_list
GET https://api.webflow.com/v2/sites/{site_id}/products
Required fields: site_id.
Query fields: limit, offset.

trigger.form
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.

trigger
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
site_id and collection_id may come from config.

operation
Optional. Text. Overrides config operation when non-blank. Underscore aliases: item_list or item_create or item_update or order_list or sku_list or trigger.
Allowed values:
site.list (Site List)
item.list (Item List)
item.get (Item Get)
item.create (Item Create)
item.update (Item Update)
item.delete (Item Delete)
form.list (Form List)
form.submission.list (Form Submission List)
order.list (Order List)
sku.list (Sku List)
item_list (Item List)
item_create (Item Create)
item_update (Item Update)
order_list (Order List)
sku_list (Sku List)
trigger.form (Form Submission (Incoming))
trigger.listen (Listen (Incoming))
trigger (Trigger (Incoming))

site_id
Optional. Text. Site id. Else config site_id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is form.list, form.submission.list, order.list, sku.list, order_list, or sku_list.

collection_id
Optional. Text. CMS collection id. Else config collection_id.
Allowed values: text. Leave it empty to omit it.
Required when the operation is item.list, item.get, item.create, item.update, item.delete, item_list, item_create, or item_update.

item_id
Optional. Text. CMS item id for get/update/delete.
Allowed values: text. Leave it empty to omit it.
Required when the operation is item.get, item.update, item.delete, or item_update.

form_id
Optional. Text. Form id for form.submission.list.
Allowed values: text. Leave it empty to omit it.
Required when the operation is form.submission.list.

fieldData
Optional. An object. CMS item fieldData map (slug → value) for item.create / item.update / item_create / item_update. Required. Example: {"name":"Post","slug":"post"}.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Required when the operation is item.create, item.update, item_create, or item_update.

cmsLocaleId
Optional. Text. CMS locale id.
Allowed values: text. Leave it empty to omit it.
Also sent on item.list as query, item.create as body, item.update as body, item_list as query, item_create as body, item_update as body.

status
Optional. Text. order.list filter: pending or refunded or dispute-lost or fulfilled or disputed or unfulfilled.
Allowed values: text. Leave it empty to omit it.
Also sent on order.list as query, order_list as query.

limit
Optional. A number. Pagination page size (from 1 to 100). Omit or leave unset to use API default; 0 is not sent as a valid limit.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on item.list as query, form.list as query, form.submission.list as query, order.list as query, sku.list as query, item_list as query, order_list as query, sku_list as query.

offset
Optional. A number. Pagination offset.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on item.list as query, form.list as query, form.submission.list as query, order.list as query, sku.list as query, item_list as query, order_list as query, sku_list as query.

isArchived
Optional. Yes or no. item.create staged flag.
Allowed values: yes or no.
Stored default: no.
Also sent on item.create as body, item_create as body.

isDraft
Optional. Yes or no. item.create staged flag.
Allowed values: yes or no.
Stored default: no.
Also sent on item.create as body, item_create as body.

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
Allowed values:
site.list (Site List)
item.list (Item List)
item.get (Item Get)
item.create (Item Create)
item.update (Item Update)
item.delete (Item Delete)
form.list (Form List)
form.submission.list (Form Submission List)
order.list (Order List)
sku.list (Sku List)
item_list (Item List)
item_create (Item Create)
item_update (Item Update)
order_list (Order List)
sku_list (Sku List)
trigger.form (Form Submission (Incoming))
trigger.listen (Listen (Incoming))
trigger (Trigger (Incoming))
Default: site.list.
Choosing trigger.form, trigger.listen, or trigger waits for an incoming webhook and does not use the input port.

Access token
Required. Secret text. Site token or OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Site id
Optional. Text. Default site id. Overridable on INPUT.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Collection id
Optional. Text. Default CMS collection id. Overridable on INPUT.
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
