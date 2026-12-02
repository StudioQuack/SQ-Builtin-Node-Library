DHL

What this node is for
MyDHL REST express.api.dhl.com/mydhlapi for shipment_create and rate_get (Basic
api_key:api_secret; the Express account number goes in the accounts body). tracking_get uses DHL
Unified Tracking GET https://api-eu.dhl.com/track/shipments with DHL-API-Key from
tracking_api_key (op-level Authorization extraHeader replaces MyDHL Basic on that call). DHL
MyDHL + Unified Tracking.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://express.api.dhl.com/mydhlapi. The node signs in with HTTP basic authentication using Api
Key and Api Secret. A successful call returns status ok, the HTTP status, and the provider body
in data. The MyDHL API page covers rating, shipment, pickup, and tracking for a DHL Express
account, using basic authentication. This node runs only the operations in its definition.

Operations

tracking_get
The node sends GET /track/shipments. Required: trackingNumber. The service address is
https://api-eu.dhl.com.

shipment_create
The node sends POST /shipments. Required: plannedShippingDateAndTime, productCode, accounts,
customerDetails, content.

rate_get
The node sends POST /rates. Required: plannedShippingDateAndTime, accounts, customerDetails,
productCode.

Input port: input
This port is required. Send one object.

operation
Official API verb. Accepted values: tracking_get, shipment_create, rate_get. Blank uses
configurationParameters.operation. tracking_get is Unified Tracking (not MyDHL). trigger is
ingress (an incoming message), not an HTTP call.
Optional. Text.
Allowed values: tracking_get, shipment_create, rate_get.

trackingNumber
DHL Unified Tracking query trackingNumber (required for tracking_get). Replaces the former MyDHL
path param shipmentTrackingNumber. Required for tracking_get. If you set this, it overrides the
setting with the same name.
Optional. Text.

service
Unified Tracking query service (express, ecommerce, parcel-de, freight, …). Recommended by DHL;
omit only when unknown. Used by tracking_get. If you set this, it overrides the setting with the
same name.
Optional. Text.

originCountryCode
Sent with the call as originCountryCode. Used by tracking_get. If you set this, it overrides the
setting with the same name.
Optional. Text.

requesterCountryCode
Sent with the call as requesterCountryCode. Used by tracking_get. If you set this, it overrides
the setting with the same name.
Optional. Text.

recipientPostalCode
Unified Tracking query recipientPostalCode for tracking_get. Used by tracking_get. If you set
this, it overrides the setting with the same name.
Optional. Text.

language
Unified Tracking language (ISO from 639 to 1) for tracking_get. Example: en. Used by
tracking_get. If you set this, it overrides the setting with the same name.
Optional. Text.

offset
Unified Tracking pagination offset for tracking_get. Used by tracking_get. If you set this, it
overrides the setting with the same name.
Optional. A number.

limit
Unified Tracking page size for tracking_get. Used by tracking_get. If you set this, it overrides
the setting with the same name.
Optional. A number.

plannedShippingDateAndTime
MyDHL planned ship datetime for shipment_create and rate_get. Example: 2026-10-14T12:00:00
GMT+00:00. Required for shipment_create, rate_get. If you set this, it overrides the setting
with the same name.
Optional. Text.

productCode
MyDHL product code (e.g. P, U, N) for shipment_create and rate_get. Required for
shipment_create, rate_get. If you set this, it overrides the setting with the same name.
Optional. Text.

localProductCode
Optional MyDHL local product code. Used by shipment_create, rate_get. If you set this, it
overrides the setting with the same name.
Optional. Text.

accounts
MyDHL accounts: [{typeCode:shipper, number}]. Required on shipment_create and rate_get. Required
for shipment_create, rate_get. If you set this, it overrides the setting with the same name.
Optional. A list.

customerDetails
MyDHL customerDetails with shipperDetails and receiverDetails (postalAddress +
contactInformation). Required on shipment_create and rate_get. Required for shipment_create,
rate_get. If you set this, it overrides the setting with the same name.
Optional. An object.

content
MyDHL shipment content: packages[], isCustomsDeclarable, description, incoterm,
unitOfMeasurement. Required on shipment_create. Required for shipment_create. If you set this,
it overrides the setting with the same name.
Optional. An object.

pickup
MyDHL pickup block, e.g. {"isRequested":false}. shipment_create. Used by shipment_create. If you
set this, it overrides the setting with the same name.
Optional. An object.

valueAddedServices
MyDHL VAS codes for shipment_create / rate_get. Used by shipment_create, rate_get. If you set
this, it overrides the setting with the same name.
Optional. A list.

outputImageProperties
MyDHL label image options for shipment_create (printerDPI, encodingFormat, imageOptions). Used
by shipment_create. If you set this, it overrides the setting with the same name.
Optional. An object.

customerReferences
MyDHL customerReferences for shipment_create. Used by shipment_create. If you set this, it
overrides the setting with the same name.
Optional. A list.

getRateEstimates
When true, shipment_create also returns rate estimates. Used by shipment_create. If you set
this, it overrides the setting with the same name.
Optional. Yes or no.

estimatedDeliveryDate
MyDHL estimatedDeliveryDate request block for shipment_create. Used by shipment_create. If you
set this, it overrides the setting with the same name.
Optional. An object.

unitOfMeasurement
rate_get unit: metric, imperial. Used by rate_get. If you set this, it overrides the setting
with the same name.
Optional. Text.

packages
rate_get packages [{weight, dimensions}]. Official packages array. Used by rate_get. If you set
this, it overrides the setting with the same name.
Optional. A list.

isCustomsDeclarable
rate_get customs flag. Used by rate_get. If you set this, it overrides the setting with the same
name.
Optional. Yes or no.

nextBusinessDay
rate_get nextBusinessDay. Used by rate_get. If you set this, it overrides the setting with the
same name.
Optional. Yes or no.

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
Accepted values: tracking_get, shipment_create, rate_get.
Required. A choice.
Allowed values: tracking_get, shipment_create, rate_get.
Default: tracking_get.

Api Key
MyDHL API key issued on the DHL Developer Portal app (shipment_create / rate_get). Sent as the
Basic auth username (api_key:api_secret). Example: demo-key-placeholder. Never log. Customer
owns the merchant account. Store this as a secret. Do not send it on the input.
Required. A secret.

Api Secret
MyDHL API secret paired with api_key on the DHL Developer Portal app. Sent as the Basic auth
password (api_key:api_secret) for shipment_create / rate_get. Example: demo-secret-placeholder.
The DHL Express account number is NOT an auth value; pass it in the accounts body list
([{"typeCode":"shipper","number":"123456789"}]). Never log. Store this as a secret. Do not send
it on the input.
Required. A secret.

Tracking Api Key
DHL Developer Portal consumer key for Unified Tracking. Sent as DHL-API-Key (and as op-level
Authorization override so MyDHL Basic is not used on tracking_get). Never log. Store this as a
secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is tracking_get.

Recipientpostalcode
Unified Tracking query recipientPostalCode for tracking_get. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is tracking_get.

Limit
Unified Tracking page size for tracking_get. The input value overrides this when both are set.
Optional. A number.
Shown when the operation is tracking_get.

Offset
Unified Tracking pagination offset for tracking_get. The input value overrides this when both
are set.
Optional. A number.
Shown when the operation is tracking_get.

Requestercountrycode
Query-string parameter requesterCountryCode for operation: tracking_get. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is tracking_get.

Language
Unified Tracking language (ISO from 639 to 1) for tracking_get. Example: en. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is tracking_get.

Origincountrycode
Query-string parameter originCountryCode for operation: tracking_get. The input value overrides
this when both are set.
Optional. Text.
Shown when the operation is tracking_get.

Service
Unified Tracking query service (express, ecommerce, parcel-de, freight, …). Recommended by DHL;
omit only when unknown. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is tracking_get.

Trackingnumber
DHL Unified Tracking query trackingNumber (required for tracking_get). Replaces the former MyDHL
path param shipmentTrackingNumber. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is tracking_get.

Valueaddedservices
MyDHL VAS codes for shipment_create / rate_get. The input value overrides this when both are
set.
Optional. A list.
Shown when the operation is one of: shipment_create, rate_get.

Getrateestimates
When true, shipment_create also returns rate estimates. The input value overrides this when both
are set.
Optional. Yes or no.
Shown when the operation is shipment_create.

Plannedshippingdateandtime
MyDHL planned ship datetime for shipment_create and rate_get. Example: 2026-10-14T12:00:00
GMT+00:00. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: shipment_create, rate_get.

Customerdetails
MyDHL customerDetails with shipperDetails and receiverDetails (postalAddress +
contactInformation). Required on shipment_create and rate_get. The input value overrides this
when both are set.
Optional. An object.
Shown when the operation is one of: shipment_create, rate_get.

Productcode
MyDHL product code (e.g. P, U, N) for shipment_create and rate_get. The input value overrides
this when both are set.
Optional. Text.
Shown when the operation is one of: shipment_create, rate_get.

Outputimageproperties
MyDHL label image options for shipment_create (printerDPI, encodingFormat, imageOptions). The
input value overrides this when both are set.
Optional. An object.
Shown when the operation is shipment_create.

Content
MyDHL shipment content: packages[], isCustomsDeclarable, description, incoterm,
unitOfMeasurement. Required on shipment_create. The input value overrides this when both are
set.
Optional. An object.
Shown when the operation is shipment_create.

Customerreferences
MyDHL customerReferences for shipment_create. The input value overrides this when both are set.
Optional. A list.
Shown when the operation is shipment_create.

Estimateddeliverydate
MyDHL estimatedDeliveryDate request block for shipment_create. The input value overrides this
when both are set.
Optional. An object.
Shown when the operation is shipment_create.

Accounts
MyDHL accounts: [{typeCode:shipper, number}]. Required on shipment_create and rate_get. The
input value overrides this when both are set.
Optional. A list.
Shown when the operation is one of: shipment_create, rate_get.

Pickup
MyDHL pickup block, e.g. {"isRequested":false}. shipment_create. The input value overrides this
when both are set.
Optional. An object.
Shown when the operation is shipment_create.

Localproductcode
Optional MyDHL local product code. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: shipment_create, rate_get.

Iscustomsdeclarable
rate_get customs flag. The input value overrides this when both are set.
Optional. Yes or no.
Shown when the operation is rate_get.

Packages
rate_get packages [{weight, dimensions}]. Official packages array. The input value overrides
this when both are set.
Optional. A list.
Shown when the operation is rate_get.

Unitofmeasurement
rate_get unit: metric, imperial. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is rate_get.

Nextbusinessday
rate_get nextBusinessDay. The input value overrides this when both are set.
Optional. Yes or no.
Shown when the operation is rate_get.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). 0 or less uses api_spec defaultTimeout.
Optional. A number.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
