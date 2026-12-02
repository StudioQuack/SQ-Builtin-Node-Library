SHIPPO

What this node is for
This node checks an address, creates a shipment so you can see rates, reads one rate, buys a label, and reads tracking from Shippo. Shippo talks to the carriers. This node does not talk to a carrier directly.

How it works
Calls go to https://api.goshippo.com. The token is sent as Authorization ShippoToken, with a space before the token. That is the scheme Shippo documents.

Address check is POST /addresses/. Shipment create is POST /shipments/. Rate read is GET /rates/ and the rate id. Label purchase is POST /transactions/. Tracking is GET /tracks/, the carrier, and the tracking number.

A label can use a rate id you already have. If you do not send a rate, you can send an instalabel shipment plus a carrier account and a service level.

If you choose trigger, the node does not call Shippo. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: address_validate, shipment_create, rate_get, label_create, track_get, trigger.

object_id
The rate id. Optional on the port. Required for rate_get.
Allowed values: the Shippo rate object id.

carrier
The carrier code in the tracking path. Optional on the port. Required for track_get.
Allowed values: the carrier token Shippo expects, such as usps or ups.

tracking_number
The carrier tracking number. Optional on the port. Required for track_get.
Allowed values: text, such as a UPS tracking number.

name
The person on the address. Optional on the port. Required for address_validate.
Allowed values: text.

company
Company on the address. Optional. Sent on address_validate.
Allowed values: text.

street1
Street line 1. Optional on the port. Required for address_validate.
Allowed values: text.

street2
Street line 2. Optional. Sent on address_validate.
Allowed values: text.

city
City. Optional on the port. Required for address_validate.
Allowed values: text.

state
State or province. Optional. Sent on address_validate.
Allowed values: text, such as CA.

zip
Postal code. Optional on the port. Required for address_validate.
Allowed values: text.

country
Country code. Optional on the port. Required for address_validate. Also sent when you set it on other calls that include this field.
Allowed values: an ISO 3166-1 alpha-2 code, such as US.

phone
Phone on the address. Optional. Sent on address_validate.
Allowed values: text.

email
Email on the address. Optional. Sent on address_validate.
Allowed values: text.

is_residential
Whether the address is a home. Optional. Sent on address_validate.
Allowed values: true or false. Use true for a home delivery.

validate
Whether Shippo should validate the address on create. Optional. Sent on address_validate.
Allowed values: true or false. True runs validation.

metadata
A note you want stored with the address, shipment, or label. Optional. Sent on address_validate, shipment_create, and label_create.
Allowed values: text.

address_from
The sender. Optional on the port. Required for shipment_create.
Allowed values: an object with the same address fields as address_validate, or a stored Shippo address object id.

address_to
The recipient. Optional on the port. Required for shipment_create.
Allowed values: an object with the same shape as address_from, or a stored address object id.

parcels
The packages. Optional on the port. Required for shipment_create.
Allowed values: a list. Each parcel has length, width, height, distance_unit, weight, and mass_unit. Distance unit is in or cm. Mass unit is lb or kg. Shippo documents distance_unit the same way. If you pass a parcel template, length, width, height, and distance unit are not all required by Shippo.

async
Whether Shippo should answer before rates or the label are ready. Optional. Sent on shipment_create and label_create.
Allowed values: true or false. False waits and returns the rates or the label in this response.

extra
Extra shipment services. Optional. Sent on shipment_create.
Allowed values: an object. Shippo calls this the shipment extra object. It can carry insurance, a signature requirement, or cash on delivery.

rate
The rate to buy. Optional. Sent on label_create. Required for a normal label unless you use the instalabel fields instead.
Allowed values: a rate object id.

label_file_type
The label file format. Optional. Sent on label_create.
Allowed values: PNG, PDF, PDF_4x6, PDF_A4, or ZPLII.

shipment
An instalabel shipment, used when rate is empty. Optional. Sent on label_create.
Allowed values: an object with address_from, address_to, and parcels.

carrier_account
Which carrier account prints the instalabel. Optional. Sent on label_create.
Allowed values: a carrier account object id.

servicelevel_token
Which service to buy for an instalabel. Optional. Sent on label_create.
Allowed values: a service token, such as usps_priority.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Shippo returns a status from 200 to 299.

http_status
The status code from Shippo.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Addresses and labels can identify a person. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default address_validate.
Allowed values: address_validate, shipment_create, rate_get, label_create, track_get, trigger.

Api Token
Required. The Shippo token. Sent with the prefix ShippoToken. Never log it.
Allowed values: the token from the Shippo account.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means a required field is missing. An address needs name, street1, city, zip, and country. A shipment needs address_from, address_to, and parcels. A rate read needs object_id. Tracking needs carrier and tracking_number. A label needs a rate, or a shipment plus carrier_account and servicelevel_token.

AUTH_FAILED means the token was rejected.

RATE_LIMITED means Shippo asked you to slow down.

A name that starts with HTTP_ and a status number means Shippo returned an error status. Read http_status. A label can also come back with a body that says the carrier rejected it. Check data when status is ok but the label status inside the body is not success.

REQUEST_FAILED means the call did not finish, such as a timeout. Buying a label with async false can take longer than a simple read.
