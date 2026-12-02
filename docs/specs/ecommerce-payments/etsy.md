ETSY

What this node is for

This node is for Etsy. Etsy Open API v3, listings, receipts, shop.
Etsy Open API v3.
Bearer OAuth access token (operator refreshes) plus required x-api-key header (keystring:shared_secret) on every request since 2026-02-09.
extraHeaders sends x-api-key from config api_key and shared_secret.
No scraping etsy.com.
Receipts are the official order object.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://openapi.etsy.com.
Every request also sends x-api-key taken from the settings.
Choosing trigger waits for an incoming webhook and does not use the input port.

Operations

listing_get
GET https://openapi.etsy.com/v3/application/listings/{listing_id}
Required fields: listing_id.
Query fields: includes.

listing_list
GET https://openapi.etsy.com/v3/application/shops/{shop_id}/listings
Required fields: none.
Query fields: state, limit, offset.

listing_create
POST https://openapi.etsy.com/v3/application/shops/{shop_id}/listings
Required fields: quantity, title, description, price, who_made, when_made, taxonomy_id.
Body fields: quantity, title, description, price, who_made, when_made, taxonomy_id, shipping_profile_id, return_policy_id, readiness_state_id, type, tags, materials, shop_section_id, processing_min, processing_max, is_supply, is_personalizable, image_ids, item_weight, item_length, item_width, item_height, item_weight_unit, item_dimensions_unit.
Content type: application/x-www-form-urlencoded.
The body is form fields.

order_list
GET https://openapi.etsy.com/v3/application/shops/{shop_id}/receipts
Required fields: none.
Query fields: limit, offset, min_created, max_created.

receipt_get
GET https://openapi.etsy.com/v3/application/shops/{shop_id}/receipts/{receipt_id}
Required fields: receipt_id.

shop_get
GET https://openapi.etsy.com/v3/application/shops/{shop_id}
Required fields: none.

trigger
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb.
Allowed values:
listing_get (Listing Get)
listing_list (Listing List)
listing_create (Listing Create)
order_list (Order List)
receipt_get (Receipt Get)
shop_get (Shop Get)
trigger (Trigger (Incoming))

listing_id
Optional. Text. URL path parameter listing_id for operation: listing_get. Required by: listing_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is listing_get.

includes
Optional. Text. Query-string parameter includes for operation: listing_get.
Allowed values: text. Leave it empty to omit it.
Also sent on listing_get as query.

state
Optional. Text. Query-string parameter state for operation: listing_list.
Allowed values: text. Leave it empty to omit it.
Also sent on listing_list as query.

limit
Optional. A number. Query-string parameter limit for operations: listing_list, order_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on listing_list as query, order_list as query.

offset
Optional. A number. Query-string parameter offset for operations: listing_list, order_list.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on listing_list as query, order_list as query.

min_created
Optional. Text. Query-string parameter min_created for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

max_created
Optional. Text. Query-string parameter max_created for operation: order_list.
Allowed values: text. Leave it empty to omit it.
Also sent on order_list as query.

receipt_id
Optional. Text. URL path parameter receipt_id for operation: receipt_get. Required by: receipt_get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is receipt_get.

quantity
Optional. A number. listing_create quantity (positive integer). Required. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is listing_create.

title
Optional. Text. listing_create title. Required. Letters/numbers/punctuation; %,:, &, + at most once each.
Allowed values: text. Leave it empty to omit it.
Required when the operation is listing_create.

description
Optional. Text. listing_create description. Required.
Allowed values: text. Leave it empty to omit it.
Required when the operation is listing_create.

price
Optional. A number. listing_create price (positive). Required. Example: 19.99.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is listing_create.

who_made
Optional. Text. listing_create who_made. Required.
Allowed values: i_did, someone_else, or collective.
Required when the operation is listing_create.

when_made
Optional. Text. listing_create when_made enum (made_to_order, 2020_2025, 2010_2019, and similar values). Required.
Allowed values: text. Leave it empty to omit it.
Required when the operation is listing_create.

taxonomy_id
Optional. A number. listing_create seller taxonomy id. Required. Example: 69150433.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is listing_create.

shipping_profile_id
Optional. A number. listing_create shipping profile id. Required when type=physical to publish.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

return_policy_id
Optional. A number. listing_create return policy id.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

readiness_state_id
Optional. A number. listing_create processing-profile id (physical).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

type
Optional. Text. listing_create type. Default physical.
Allowed values: physical, download, or both.
Also sent on listing_create as body.

tags
Optional. Text. listing_create tags, comma-separated.
Allowed values: text. Leave it empty to omit it.
Also sent on listing_create as body.

materials
Optional. Text. listing_create materials, comma-separated.
Allowed values: text. Leave it empty to omit it.
Also sent on listing_create as body.

shop_section_id
Optional. A number. listing_create shop section id.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

processing_min
Optional. A number. listing_create processing_min days.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

processing_max
Optional. A number. listing_create processing_max days.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

is_supply
Optional. Yes or no. listing_create is_supply (craft supply).
Allowed values: yes or no.
Stored default: no.
Also sent on listing_create as body.

is_personalizable
Optional. Yes or no. listing_create is_personalizable.
Allowed values: yes or no.
Stored default: no.
Also sent on listing_create as body.

image_ids
Optional. Text. listing_create image_ids, comma-separated listing image ids (required to activate).
Allowed values: text. Leave it empty to omit it.
Also sent on listing_create as body.

item_weight
Optional. A number. listing_create item_weight.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

item_length
Optional. A number. listing_create item_length.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

item_width
Optional. A number. listing_create item_width.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

item_height
Optional. A number. listing_create item_height.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on listing_create as body.

item_weight_unit
Optional. Text. listing_create item_weight_unit.
Allowed values: oz, lb, g, or kg.
Also sent on listing_create as body.

item_dimensions_unit
Optional. Text. listing_create item_dimensions_unit.
Allowed values: in, ft, mm, cm, or m.
Also sent on listing_create as body.

keystring
Optional. Text. Etsy app keystring for x-api-key header (keystring:shared_secret). Never log.
Allowed values: text. Leave it empty to omit it.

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
Allowed values:
listing_get (Listing Get)
listing_list (Listing List)
listing_create (Listing Create)
order_list (Order List)
receipt_get (Receipt Get)
shop_get (Shop Get)
trigger (Trigger (Incoming))
Default: listing_get.
Choosing trigger waits for an incoming webhook and does not use the input port.

Access Token
Required. Secret text. StudioQuack secret. Auth type bearer. Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Shop Id
Required. Text. Numeric Etsy shop id.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Api Key
Required. Secret text. Etsy app keystring from Your Apps. Combined with shared_secret as x-api-key: keystring:secret (required since 2026-02-09). Never log.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Shared Secret
Required. Secret text. Etsy app shared secret from Your Apps. Paired with api_key in x-api-key. Never log.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Keystring
Optional. Secret text. Etsy app keystring for x-api-key header (keystring:shared_secret). Never log.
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
