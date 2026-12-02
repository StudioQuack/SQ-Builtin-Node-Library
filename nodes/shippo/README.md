Shippo

What this node is for

Shippo multi-carrier labels. Authorization: ShippoToken api_token. Address_validate uses name/street1/city/zip/country; shipment_create uses address_from, address_to, parcels; label_create uses rate or instalabel shipment. Never log api_token. Inbound webhooks: selecting the :listen operation (trigger) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.goshippo.com. The node sends the api_token setting in the Authorization header with the prefix ShippoToken.

Shippo documents the Authorization prefix ShippoToken. This node sends that prefix with the api_token setting.

Operations

address_validate

Sends POST to /addresses/. Required input: name, street1, city, zip, country. Body fields: name, company, street1, street2, city, state, zip, country, phone, email, is_residential, validate, metadata. Body format: application/json.

shipment_create

Sends POST to /shipments/. Required input: address_from, address_to, parcels. Body fields: address_from, address_to, parcels, async, extra, metadata. Body format: application/json.

rate_get

Sends GET to /rates/{object_id}. Required input: object_id.

label_create

Sends POST to /transactions/. Body fields: rate, label_file_type, async, metadata, shipment, carrier_account, servicelevel_token. Body format: application/json.

track_get

Sends GET to /tracks/{carrier}/{tracking_number}. Required input: carrier, tracking_number.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Blank uses settings.operation. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: address_validate, shipment_create, rate_get, label_create, track_get, or trigger.

object_id
URL path parameter object_id for operation: rate_get. Required by: rate_get.
Optional.
Allowed values: text.

carrier
URL path parameter carrier for operation: track_get. Required by: track_get.
Optional.
Allowed values: text.

tracking_number
Carrier tracking number for track_get path /tracks/{carrier}/{tracking_number}. Example: 1Z999AA10123456784.
Optional.
Allowed values: text.

name
Person name for address_validate. Required. Example: Shawn Ippotle.
Optional.
Allowed values: text.

company
Company on address_validate. Optional.
Optional.
Allowed values: text.

street1
Street line 1 for address_validate. Required. Example: 215 Clayton St.
Optional.
Allowed values: text.

street2
Street line 2 for address_validate.
Optional.
Allowed values: text.

city
City for address_validate. Required. Example: San Francisco.
Optional.
Allowed values: text.

state
State/province for address_validate. Example: CA.
Optional.
Allowed values: text.

zip
Postal code for address_validate. Required. Example: 94117.
Optional.
Allowed values: text.

country
ISO 3166-1 alpha-2 for address_validate and track_get carrier country context. Required on address_validate. Example: US.
Optional.
Allowed values: text.

phone
Phone on address_validate. Example: +1 555 341 9393.
Optional.
Allowed values: text.

email
Email on address_validate.
Optional.
Allowed values: text.

is_residential
is_residential on address_validate. true for home delivery.
Optional.
Allowed values: true or false.

validate
When true, address_validate runs Shippo validation (validate=true).
Optional.
Allowed values: true or false.

metadata
Optional metadata string on address_validate / shipment_create / label_create. Example: Order ID 12345.
Optional.
Allowed values: text.

address_from
Sender address object for shipment_create (required). Same keys as address_validate (name, street1, city, zip, country, …) or a stored address object_id string.
Optional.
Allowed values: an object.

address_to
Recipient address object for shipment_create (required). Same shape as address_from.
Optional.
Allowed values: an object.

parcels
Parcels for shipment_create (required). Each: length, width, height, distance_unit (in or cm), weight, mass_unit (lb or kg).
Optional.
Allowed values: a list.

async
async flag on shipment_create / label_create. false waits for rates/label in the response.
Optional.
Allowed values: true or false.

extra
shipment_create extra services (insurance, signature, COD). Official ShipmentExtra object.
Optional.
Allowed values: an object.

rate
Rate object_id for label_create (POST /transactions/). Required unless using instalabel shipment+carrier_account+servicelevel_token.
Optional.
Allowed values: text.

label_file_type
label_create format. PNG or PDF or PDF_4x6 or PDF_A4 or ZPLII. Example: PDF_4x6.
Optional.
Allowed values: text.

shipment
Instalabel shipment object on label_create when rate is omitted (address_from/address_to/parcels).
Optional.
Allowed values: an object.

carrier_account
Carrier account object_id for instalabel label_create.
Optional.
Allowed values: text.

servicelevel_token
Service token for instalabel label_create, e.g. usps_priority.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. status=ok + data on 2xx. Inbound webhook events (:listen) emit normalized event data on output. Secrets never present. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok on HTTP 2xx.

http_status
Provider HTTP status. Never includes secrets.
Optional.
Allowed values: a number.

data
Parsed JSON body. May contain order PII. do not log values.
Optional.
Allowed values: an object.

Settings

Operation
HTTP verb for this node. Selecting trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: address_validate.
Allowed values: address_validate:Address Validate, shipment_create:Shipment Create, rate_get:Rate Get, label_create:Label Create, track_get:Track Get, or trigger:Trigger (Incoming):listen.

Api Token
StudioQuack secret. Auth type bearer with prefix ShippoToken (docs.goshippo.com). Never log. Customer owns the merchant account.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). =0 uses api_spec defaultTimeout.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
