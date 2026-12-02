ETSY

What this node is for
Etsy Open API v3. Bearer OAuth access token (operator refreshes) plus required x-api-key header
(keystring:shared_secret) on every request since 2026-02-09. Etsy Open API v3 . listings,
receipts, shop.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://openapi.etsy.com. The node sends Access Token as a bearer token. Every call also sends
x-api-key set to {keystring}:{shared_secret}. A successful call returns status ok, the HTTP
status, and the provider body in data. Listen or trigger operations wait for an incoming event
instead of calling out. The vendor requires https://api.etsy.com/v3 or
https://openapi.etsy.com/v3. This node uses https://openapi.etsy.com. Scoped calls need
Authorization Bearer. The vendor also requires an x-api-key header made from the keystring and
the shared secret. This node sends the bearer token from its definition and does not have a
separate keystring setting. The node definition is what runs.

Operations

listing_get
The node sends GET /v3/application/listings/listing_id. Required: listing_id.

listing_list
The node sends GET /v3/application/shops/shop_id/listings. No extra field is required.

listing_create
The node sends POST /v3/application/shops/shop_id/listings. Required: quantity, title,
description, price, who_made, when_made, taxonomy_id. Content type
application/x-www-form-urlencoded.

order_list
The node sends GET /v3/application/shops/shop_id/receipts. No extra field is required.

receipt_get
The node sends GET /v3/application/shops/shop_id/receipts/receipt_id. Required: receipt_id.

shop_get
The node sends GET /v3/application/shops/shop_id. No extra field is required.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Official API verb. Accepted values: listing_get, listing_list, listing_create, order_list,
receipt_get, shop_get, trigger. Blank uses configurationParameters.operation.
Optional. Text.
Allowed values: listing_get (Listing Get), listing_list (Listing List), listing_create (Listing
Create), order_list (Order List), receipt_get (Receipt Get), shop_get (Shop Get), trigger
(Trigger (Incoming)).

listing_id
URL path parameter listing_id for operation: listing_get. Required by: listing_get. Required for
listing_get.
Optional. Text.

includes
Sent with the call as includes. Used by listing_get.
Optional. Text.

state
Sent with the call as state. Used by listing_list.
Optional. Text.

limit
Sent with the call as limit. Used by listing_list, order_list.
Optional. A number.

offset
Sent with the call as offset. Used by listing_list, order_list.
Optional. A number.

min_created
Sent with the call as min created. Used by order_list.
Optional. Text.

max_created
Sent with the call as max created. Used by order_list.
Optional. Text.

receipt_id
URL path parameter receipt_id for operation: receipt_get. Required by: receipt_get. Required for
receipt_get.
Optional. Text.

quantity
listing_create quantity (positive integer). Required. Example: 1. Required for listing_create.
Optional. A number.

title
listing_create title. Required. Letters/numbers/punctuation; %, :, &, + at most once each.
Required for listing_create.
Optional. Text.

description
listing_create description. Required. Required for listing_create.
Optional. Text.

price
listing_create price (positive). Required. Example: 19.99. Required for listing_create.
Optional. A number.

who_made
listing_create who_made. Accepted values: i_did, someone_else, collective. Required. Required
for listing_create.
Optional. Text.

when_made
listing_create when_made enum (made_to_order, 2020_2025, 2010_2019, …). Required. Required for
listing_create.
Optional. Text.

taxonomy_id
listing_create seller taxonomy id. Required. Example: 69150433. Required for listing_create.
Optional. A number.

shipping_profile_id
listing_create shipping profile id. Required when type=physical to publish. Used by
listing_create.
Optional. A number.

return_policy_id
listing_create return policy id. Used by listing_create.
Optional. A number.

readiness_state_id
listing_create processing-profile id (physical). Used by listing_create.
Optional. A number.

type
listing_create type. Accepted values: physical, download, both. Default physical. Used by
listing_create.
Optional. Text.

tags
listing_create tags, comma-separated. Used by listing_create.
Optional. Text.

materials
listing_create materials, comma-separated. Used by listing_create.
Optional. Text.

shop_section_id
listing_create shop section id. Used by listing_create.
Optional. A number.

processing_min
listing_create processing_min days. Used by listing_create.
Optional. A number.

processing_max
listing_create processing_max days. Used by listing_create.
Optional. A number.

is_supply
listing_create is_supply (craft supply). Used by listing_create.
Optional. Yes or no.

is_personalizable
listing_create is_personalizable. Used by listing_create.
Optional. Yes or no.

image_ids
listing_create image_ids, comma-separated listing image ids (required to activate). Used by
listing_create.
Optional. Text.

item_weight
listing_create item_weight. Used by listing_create.
Optional. A number.

item_length
listing_create item_length. Used by listing_create.
Optional. A number.

item_width
listing_create item_width. Used by listing_create.
Optional. A number.

item_height
listing_create item_height. Used by listing_create.
Optional. A number.

item_weight_unit
listing_create item_weight_unit. Accepted values: oz, lb, g, kg. Used by listing_create.
Optional. Text.

item_dimensions_unit
listing_create item_dimensions_unit. Accepted values: in, ft, mm, cm, m. Used by listing_create.
Optional. Text.

keystring
Etsy app keystring for x-api-key header (keystring:shared_secret). Never log. If you set this,
it overrides the setting with the same name.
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
Accepted values: listing_get, listing_list, listing_create, order_list, receipt_get, shop_get,
trigger.
Required. A choice.
Allowed values: listing_get (Listing Get), listing_list (Listing List), listing_create (Listing
Create), order_list (Order List), receipt_get (Receipt Get), shop_get (Shop Get), trigger
(Trigger (Incoming)).
Default: listing_get.

Access Token
StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account. Store this
as a secret. Do not send it on the input.
Required. A secret.

Shop Id
Numeric Etsy shop id.
Required. Text.

Api Key
Etsy app keystring from Your Apps. Combined with shared_secret as x-api-key: keystring:secret
(required since 2026-02-09). Never log. Store this as a secret. Do not send it on the input.
Required. A secret.

Shared Secret
Etsy app shared secret from Your Apps. Paired with api_key in x-api-key. Never log. Store this
as a secret. Do not send it on the input.
Required. A secret.

Keystring
Etsy app keystring for x-api-key header (keystring:shared_secret). Never log. Store this as a
secret. Do not send it on the input. The input value overrides this when both are set.
Optional. A secret.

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
