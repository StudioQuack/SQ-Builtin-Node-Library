SHIPSTATION

What this node is for
This node lists shipments, creates shipments, and buys labels in ShipStation API v2. It does not create the older sales-order records. A list is a list of shipments.

How it works
Calls go to https://api.shipstation.com. The key is sent in the header API-Key, which is the header ShipStation documents for this API.

List is GET /v2/shipments. Create is POST /v2/shipments with a shipments array. A label is POST /v2/labels. You buy a label from a shipment object, from a rate id, or from a shipment id you already created.

If you choose trigger, the node does not call ShipStation. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: order_list, shipment_create, label_create, trigger. order_list still reads shipments, not a separate orders resource.

page
Which page to read. Optional. Sent on order_list. The first page is 1.
Allowed values: a number. The stored default is 0, so set 1 or higher when you want a real page.

page_size
How many shipments on a page. Optional. Sent on order_list.
Allowed values: a number. The stored default is 0.

shipments
The shipments to create. Optional on the port. Required for shipment_create.
Allowed values: a list. Each item needs ship_to, packages, and either ship_from or warehouse_id. You can also set carrier_id, service_code, items, and customs. ShipStation documents this array as required on POST /v2/shipments, and documents validate_address on each shipment as no_validation, validate_only, or validate_and_clean. This node does not put validate_address on the create call. That field is only sent on label_create.

shipment
The shipment to print when you are not using a rate id or a shipment id. Optional. Sent on label_create.
Allowed values: an object. It needs carrier_id, service_code, ship_to, ship_from, and packages. Each package needs a weight.

rate_id
A quoted rate to buy. Optional. Sent on label_create.
Allowed values: the rate id from an earlier quote.

shipment_id
A shipment you already created. Optional. Sent on label_create.
Allowed values: the shipment id.

validate_address
How the label call checks the address. Optional. Sent on label_create.
Allowed values: no_validation, validate_only, or validate_and_clean. ShipStation documents those three values.

label_format
The label file type. Optional. Sent on label_create.
Allowed values: pdf, png, or zpl.

label_layout
The label paper size. Optional. Sent on label_create.
Allowed values: 4x6 or letter.

shipment_status
A list filter. Optional. Sent on order_list.
Allowed values: pending, processing, label_purchased, or cancelled.

batch_id
A list filter for one batch. Optional. Sent on order_list.
Allowed values: the batch id.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. Secrets are never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when ShipStation returns a status from 200 to 299.

http_status
The status code from ShipStation.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Shipments contain addresses. Do not write those values to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default order_list.
Allowed values: order_list, shipment_create, label_create, trigger.

Api Key
Required. The v2 API key. Sent as the header API-Key. Never log it.
Allowed values: the key from the ShipStation account.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses that same default of 25 seconds.
Allowed values: a number of seconds.

Webhook Key
Optional. Required when operation is trigger. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means a required body is missing. Create needs shipments. A label needs shipment, or rate_id, or shipment_id. Check validate_address, label_format, and label_layout against the values listed above.

AUTH_FAILED means the API key was rejected.

RATE_LIMITED means ShipStation asked you to slow down.

A name that starts with HTTP_ and a status number means ShipStation returned an error status. Read http_status. A carrier or address problem often shows up inside data when the HTTP status is still a success, so read the shipment or label status in the body.

REQUEST_FAILED means the call did not finish, such as a timeout.
