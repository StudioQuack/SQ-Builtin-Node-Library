WALMART MARKETPLACE

What this node is for

US Marketplace host marketplace.walmartapis.com/v3. Header WM_SEC.ACCESS_TOKEN (not
Authorization Bearer; refresh out of band). extraHeaders send required
WM_QOS.CORRELATION_ID, WM_SVC.NAME, and optional WM_CONSUMER.CHANNEL.TYPE from
config/input. CA/MX hosts differ. Acknowledge within 4 hours. Never log buyer email.
https://developer.walmart.com/us-marketplace/docs/lag-time-api-overview

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://marketplace.walmartapis.com. The Access Token setting is sent in the
WM_SEC.ACCESS_TOKEN header. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. Every call also sends WM_QOS.CORRELATION_ID set from
{correlation_id}, WM_SVC.NAME set from {svc_name}, and WM_CONSUMER.CHANNEL.TYPE set from
{channel_type}. A listen or trigger operation does not call the vendor. The input port
is not used. Set the webhook key. The event starts a message event. Walmart stopped new
delegated access keys on 30 July 2026. Existing delegated keys stop at the end of 30
April 2027. New access is OAuth. This node still sends the access token in the
WM_SEC.ACCESS_TOKEN header.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

order_list

GET https://marketplace.walmartapis.com/v3/orders. No input field is marked required.
Query fields: createdStartDate, createdEndDate, limit, status, and nextCursor.

order_ack

POST https://marketplace.walmartapis.com/v3/orders/{purchaseOrderId}/acknowledge.
Requires purchaseOrderId. Path fields: purchaseOrderId.

item_get

GET https://marketplace.walmartapis.com/v3/items/{sku}. Requires sku. Path fields: sku.

inventory_update

PUT https://marketplace.walmartapis.com/v3/inventory. No input field is marked required.
Body fields: sku, amount, unit, and inventoryAvailableDate. Query fields: sku and
shipNode. Field placement: amount is sent as quantity.amount and unit is sent as
quantity.unit.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One official
API operation. Secrets stay in settings.

operation

Official API verb. Accepted values: order_list or order_ack or item_get or
inventory_update or trigger. Blank uses settings.operation. Optional.
Allowed values: order_list, order_ack, item_get, inventory_update, and trigger.

correlation_id

WM_QOS.CORRELATION_ID. Prefer a new GUID per request. Overrides config correlation_id.
Omitted when blank (Walmart may 400). Optional.
Allowed values: text.

createdStartDate

CreatedStartDate. Order_list can send it as a query parameter. Optional.
Allowed values: text.

createdEndDate

CreatedEndDate. Order_list can send it as a query parameter. Optional.
Allowed values: text.

limit

Limit. Order_list can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

status

Status. Order_list can send it as a query parameter. Optional.
Allowed values: text.

purchaseOrderId

URL path parameter purchaseOrderId for operation: order_ack. Required by: order_ack.
Optional here. Required for order_ack.
Allowed values: text.

sku

Seller SKU. Path/query for item_get and inventory_update (required query). Also sent in
the inventory_update body. Encode special characters. Example: SKU_0001. Optional here.
Required for item_get.
Allowed values: text.

shipNode

Fulfillment ship node for inventory_update (query). Omit to use the default node.
Optional.
Allowed values: text.

amount

Inventory count for inventory_update. Nested as quantity.amount. Example: 10.
https://developer.walmart.com/us-marketplace/docs/update-single-item-inventory Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

unit

Inventory unit for inventory_update. Official value: EACH. Nested as quantity.unit.
Default EACH. Optional.
Allowed values: text.

inventoryAvailableDate

US inventory available date YYYY-MM-DD for inventory_update. Example: 2026-01-15.
Optional.
Allowed values: text.

nextCursor

order_list pagination cursor from the previous response. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. status=ok + data on 2xx. Inbound webhook
events (:listen) emit normalized event data on output. Secrets never present. Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status. Never includes secrets. Optional.
Allowed values: a number.

data

Parsed JSON body. May contain order PII, do not log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Accepted values: order_list or order_ack or item_get or inventory_update or trigger.
Required.
Allowed values: order_list, order_ack, item_get, inventory_update, and trigger.
Default: order_list.

Access Token

WM_SEC.ACCESS_TOKEN. OAuth access token minted outside StudioQuack (Client ID/Secret →
POST /v3/token). Never INPUT, never logged. Store this as a credential. Do not send it
on the input. Required.
Allowed values: a secret.

Channel Type

WM_CONSUMER.CHANNEL.TYPE as documented for the seller. Sent as extraHeader when set;
omitted when blank. Optional.
Allowed values: text.
Default: 0.

Correlation Id

WM_QOS.CORRELATION_ID. Official requires a unique GUID per request. Set on INPUT for
each call (or here as a fallback). Header omitted if blank. Optional.
Allowed values: text.

Svc Name

WM_SVC.NAME. Official required header. Default Walmart Marketplace. Optional.
Allowed values: text.
Default: Walmart Marketplace.

Createdstartdate

CreatedStartDate. Order_list can send it as a query parameter. Optional.
Allowed values: text.

Createdenddate

CreatedEndDate. Order_list can send it as a query parameter. Optional.
Allowed values: text.

Limit

Limit. Order_list can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Status

Status. Order_list can send it as a query parameter. Optional.
Allowed values: text.

Nextcursor

order_list pagination cursor from the previous response. Optional.
Allowed values: text.

Purchaseorderid

URL path parameter purchaseOrderId for operation: order_ack. Required by: order_ack.
Optional here. Required for order_ack.
Allowed values: text.

Sku

Seller SKU. Path/query for item_get and inventory_update (required query). Also sent in
the inventory_update body. Encode special characters. Example: SKU_0001. Optional here.
Required for item_get.
Allowed values: text.

Shipnode

Fulfillment ship node for inventory_update (query). Omit to use the default node.
Optional.
Allowed values: text.

Amount

Inventory count for inventory_update. Nested as quantity.amount. Example: 10.
https://developer.walmart.com/us-marketplace/docs/update-single-item-inventory Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Inventoryavailabledate

US inventory available date YYYY-MM-DD for inventory_update. Example: 2026-01-15.
Optional.
Allowed values: text.

Unit

Inventory unit for inventory_update. Official value: EACH. Nested as quantity.unit.
Default EACH. Optional.
Allowed values: text.

Timeout Seconds

Per-request HTTP timeout seconds (connect + read). Optional.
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
times out, raise the timeout setting or send a smaller request. status=ok + data on 2xx.
Inbound webhook events (:listen) emit normalized event data on output. Secrets never
present. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
