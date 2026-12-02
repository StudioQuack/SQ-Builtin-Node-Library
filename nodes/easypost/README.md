EASYPOST

What this node is for
EasyPost REST v2. HTTP Basic with api_key as username and empty password
(auth.basicKeyPosition=username). EasyPost v2 . address, parcel, shipment, buy, tracker.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.easypost.com/v2. The node signs in with HTTP basic authentication using Api Key. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out. The EasyPost shipment page
uses the shipments resource to buy rates and buy a label. This node signs in with HTTP basic
authentication using the API key, and it runs only the operations in its definition.

Operations

address_create
The node sends POST /addresses. No extra field is required.

parcel_create
The node sends POST /parcels. No extra field is required.

shipment_create
The node sends POST /shipments. No extra field is required.

buy
The node sends POST /shipments/id/buy. Required: id.

tracker_create
The node sends POST /trackers. No extra field is required.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Official API verb. Accepted values: address_create, parcel_create, shipment_create, buy,
tracker_create, trigger. Blank uses configurationParameters.operation.
Optional. Text.
Allowed values: address_create (Address Create), parcel_create (Parcel Create), shipment_create
(Shipment Create), buy, tracker_create (Tracker Create), trigger (Trigger (Incoming)).

id
Shipment id for buy. Path {id}. Example: shp_... Required for buy.
Optional. Text.

street1
Address line 1 for address_create. Nested to address.street1. Example: 417 Montgomery Street.
Used by address_create.
Optional. Text.

street2
Address line 2 for address_create. Nested to address.street2. Used by address_create.
Optional. Text.

city
City for address_create. Nested to address.city. Example: San Francisco. Used by address_create.
Optional. Text.

state
State / province for address_create. Nested to address.state. Example: CA. Used by
address_create.
Optional. Text.

zip
Postal code for address_create. Nested to address.zip. Example: 94104. Used by address_create.
Optional. Text.

country
ISO country for address_create. Nested to address.country. Example: US. Used by address_create.
Optional. Text.

name
Person name for address_create. Nested to address.name. Used by address_create.
Optional. Text.

company
Company for address_create. Nested to address.company. Used by address_create.
Optional. Text.

phone
Phone for address_create. Nested to address.phone. Used by address_create.
Optional. Text.

email
Email for address_create. Nested to address.email. Used by address_create.
Optional. Text.

verify
Verification types for address_create, e.g. ["delivery"]. Nested to address.verify. Used by
address_create.
Optional. A list.

length
Parcel length (inches) for parcel_create. Nested to parcel.length. Example: 20.2. Used by
parcel_create.
Optional. A number.

width
Parcel width (inches) for parcel_create. Nested to parcel.width. Used by parcel_create.
Optional. A number.

height
Parcel height (inches) for parcel_create. Nested to parcel.height. Used by parcel_create.
Optional. A number.

weight
Parcel weight in ounces (required for parcel_create). Nested to parcel.weight. Example: 65.9.
Used by parcel_create.
Optional. A number.

predefined_package
EasyPost predefined_package instead of LxWxH. Nested to parcel.predefined_package. Example:
Letter. Used by parcel_create.
Optional. Text.

parcel
Full Parcel object. parcel_create escape hatch, or shipment_create parcel (id or inline). Nested
to shipment.parcel on shipment_create. Used by shipment_create.
Optional. An object.

to_address
Destination Address id or inline object for shipment_create. Nested to shipment.to_address. Used
by shipment_create.
Optional. An object.

from_address
Origin Address id or inline object for shipment_create. Nested to shipment.from_address. Used by
shipment_create.
Optional. An object.

return_address
Optional return Address for shipment_create. Nested to shipment.return_address. Used by
shipment_create.
Optional. An object.

customs_info
CustomsInfo for international shipment_create. Nested to shipment.customs_info. Used by
shipment_create.
Optional. An object.

carrier_accounts
Carrier account ids to rate on shipment_create. Nested to shipment.carrier_accounts. Used by
shipment_create.
Optional. A list.

is_return
When true, shipment_create is a return shipment. Used by shipment_create.
Optional. Yes or no.

rate
Rate to purchase on buy: {"id":"rate_..."}. Official buy body.rate. Used by buy.
Optional. An object.

insurance
Insurance amount in USD for buy. Example: 249.99. Used by buy.
Optional. Text.

tracking_code
Carrier tracking code for tracker_create. Nested to tracker.tracking_code. Example:
EZ1000000001. Used by tracker_create.
Optional. Text.

carrier
Optional carrier override for tracker_create. Nested to tracker.carrier. Example: USPS. Used by
tracker_create.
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
Accepted values: address_create, parcel_create, shipment_create, buy, tracker_create, trigger.
Required. A choice.
Allowed values: address_create (Address Create), parcel_create (Parcel Create), shipment_create
(Shipment Create), buy, tracker_create (Tracker Create), trigger (Trigger (Incoming)).
Default: address_create.

Api Key
EasyPost API key. HTTP Basic username with empty password (auth.basicKeyPosition=username).
Never log. Customer owns the merchant account. Store this as a secret. Do not send it on the
input.
Required. A secret.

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
