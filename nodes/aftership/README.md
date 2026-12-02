AfterShip

What this node is for

AfterShip Tracking API 2026-07. AfterShip Tracking 2026-07. Create body is a tracking envelope in official examples; the engine the request body sends top-level fields (tracking_number, slug, …).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the as-api-key header. The service address starts at https://api.aftership.com/tracking/2026-07. Buyer PII on tracking pages, do not log. Docs: https://www.aftership.com/docs/tracking/quickstart/api-quick-start A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted. AfterShip's current create-tracking example uses the 2026-07 tracking API and a top-level tracking_number. That is the version and shape this node sends. The key goes in the as-api-key header.

The calls you can run

tracking_create
Tracking Create. Method POST. Path /trackings. Body fields: tracking_number, slug, slug_group, title, and order_id.

tracking_get
Tracking Get. Method GET. Path /trackings/{id}. The call requires id.

tracking_update
Tracking Update. Method PUT. Path /trackings/{id}. The call requires id.

courier_detect
Courier Detect. Method POST. Path /couriers/detect. Body fields: tracking_number.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. One official API operation. Secrets stay in settings.

operation
Official API verb. Accepted values: tracking_create, tracking_get, tracking_update, courier_detect, trigger. Blank uses settings.operation. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: tracking_create (Tracking Create), tracking_get (Tracking Get), tracking_update (Tracking Update), courier_detect (Courier Detect), or trigger (Trigger (Incoming)). Default is tracking_create.

id
Resource id for get/update/delete path {id} when that operation needs it.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

tracking_number
Carrier tracking number for tracking_create and courier_detect. Alphanumeric. Example: 9400111899562537831249.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

slug
Courier slug for tracking_create (aftership courier list). Example: ups.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

slug_group
Courier slug group for tracking_create when slug is unknown. Example: amazon-group.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

title
Human title for tracking_create. Example: Ada's charger.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

order_id
Merchant order id stored on the tracking (tracking_create). Example: ORD-42.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. status=ok + data on 2xx. Inbound webhook events () emit normalized event data on output. Secrets never present. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Provider HTTP status. Never includes secrets.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body. May contain order PII, do not log values.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
HTTP verb for the engine. Accepted values: tracking_create, tracking_get, tracking_update, courier_detect, trigger. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: tracking_create (Tracking Create), tracking_get (Tracking Get), tracking_update (Tracking Update), courier_detect (Courier Detect), or trigger (Trigger (Incoming)). Default is tracking_create.

Api Key
StudioQuack secret. Auth type header. Never log. Customer owns the merchant account.
Required.
Allowed values: the secret value.

Timeout Seconds
Per-request HTTP timeout seconds (connect + read). <=0 uses api_spec defaultTimeout.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
