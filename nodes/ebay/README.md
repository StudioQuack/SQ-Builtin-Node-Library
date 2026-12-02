EBAY

What this node is for
eBay Sell Inventory API and Sell Fulfillment v1. Bearer user OAuth token. eBay Sell Inventory +
Fulfillment REST.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is https://api.ebay.com.
The node sends Access Token as a bearer token. Every call also sends X-EBAY-C-MARKETPLACE-ID set
to {marketplace_id}. A successful call returns status ok, the HTTP status, and the provider body
in data. Listen or trigger operations wait for an incoming event instead of calling out.

Operations

offer_get
The node sends GET /sell/inventory/v1/offer/offerId. Required: offerId.

inventory_create
The node sends PUT /sell/inventory/v1/inventory_item/sku. Required: sku.

order_list
The node sends GET /sell/fulfillment/v1/order. No extra field is required.

fulfillment
The node sends POST /sell/fulfillment/v1/order/orderId/shipping_fulfillment. Required: orderId.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Official API verb. Accepted values: offer_get, inventory_create, order_list, fulfillment,
trigger. Blank uses configurationParameters.operation.
Optional. Text.
Allowed values: offer_get (Offer Get), inventory_create (Inventory Create), order_list (Order
List), fulfillment, trigger (Trigger (Incoming)).

offerId
URL path parameter offerId for operation: offer_get. Required by: offer_get. Required for
offer_get.
Optional. Text.

sku
URL path parameter sku for operation: inventory_create. Required by: inventory_create. Required
for inventory_create.
Optional. Text.

filter
Sent with the call as filter. Used by order_list.
Optional. Text.

limit
Sent with the call as limit. Used by order_list.
Optional. A number.

offset
Sent with the call as offset. Used by order_list.
Optional. A number.

orderIds
Sent with the call as orderIds. Used by order_list.
Optional. Text.

orderId
URL path parameter orderId for operation: fulfillment. Required by: fulfillment. Required for
fulfillment.
Optional. Text.

product
eBay InventoryItem.product for inventory_create: {title, description, aspects, imageUrls, brand,
mpn, isbn, upc, ean}. Docs: sell inventory createOrReplaceInventoryItem. Used by
inventory_create.
Optional. An object.

availability
inventory_create availability, e.g. {"shipToLocationAvailability":{"quantity":50}}. Used by
inventory_create.
Optional. An object.

condition
inventory_create ConditionEnum: NEW, LIKE_NEW, NEW_OTHER, NEW_WITH_DEFECTS, USED_EXCELLENT,
USED_VERY_GOOD, USED_GOOD, USED_ACCEPTABLE, FOR_PARTS_OR_NOT_WORKING. Example: NEW. Used by
inventory_create.
Optional. Text.

conditionDescription
Optional condition text for inventory_create (used/parts). Used by inventory_create.
Optional. Text.

packageWeightAndSize
inventory_create packageWeightAndSize {dimensions, weight, packageType}. Used by
inventory_create.
Optional. An object.

locale
Content-Language for inventory_create (required by eBay). Example: en-US. Also extraHeader
Content-Language. Used by inventory_create. If you set this, it overrides the setting with the
same name.
Optional. Text.

lineItems
fulfillment lineItems: [{lineItemId, quantity}]. Official createShippingFulfillment. Used by
fulfillment.
Optional. A list.

shippedDate
fulfillment shippedDate ISO-8601. Example: 2026-10-31T12:00:00.000Z. Used by fulfillment.
Optional. Text.

shippingCarrierCode
fulfillment carrier code. Example: USPS. Used by fulfillment.
Optional. Text.

trackingNumber
fulfillment tracking number. Used by fulfillment.
Optional. Text.

content_language
Content-Language header for inventory_create (e.g. en-US). If you set this, it overrides the
setting with the same name.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx.
Optional. Text.

http_status
Provider HTTP status. Never includes secrets.
Optional. A number.

data
Parsed JSON body. May contain order PII . do not log values.
Optional. An object.

Settings

Operation
Accepted values: offer_get, inventory_create, order_list, fulfillment, trigger.
Required. A choice.
Allowed values: offer_get (Offer Get), inventory_create (Inventory Create), order_list (Order
List), fulfillment, trigger (Trigger (Incoming)).
Default: offer_get.

Access Token
StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account. Store this
as a secret. Do not send it on the input.
Required. A secret.

Marketplace Id
Sent as X-EBAY-C-MARKETPLACE-ID (e.g. EBAY_US). Required by Inventory and many Sell APIs.
Optional. Text.

locale
Default Content-Language for inventory_create when INPUT locale is empty. The input value
overrides this when both are set.
Optional. Text.

Content Language
Content-Language header for inventory_create (e.g. en-US). The input value overrides this when
both are set.
Optional. Text.
Default: en-US.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). 0 or less uses api_spec defaultTimeout.
Optional. A number.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
