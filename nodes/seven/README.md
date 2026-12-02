seven

What this node is for

Seven via the official seven.io Gateway API. Base Formerly sms77. Local telecom rules apply. Official gateway.seven.io. This node (the operation list). OUTPUT is {status,http_status,data} or {error}. Attachments use type file (ref-id). Inbound provider events are workflow message events (operation listen), not a Webhook node.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://gateway.seven.io/api. The node sends the api_key setting in the X-Api-Key header.

seven documents the API key in the X-Api-Key header. Sending an SMS needs to and text.

Operations

send-sms

Sends POST to /sms. Required input: to, text. Body fields: to, text, from, delay, label, foreign_id, flash, performance_tracking. Body format: application/json.

voice-call

Sends POST to /voice. Required input: to, text. Body fields: to, text, from. Body format: application/json.

Input port: input

This port is required. Send one object. One seven operation. Set operation plus the fields that operation needs. Do not put secrets on this port. File payloads are type file. Example: {"operation":"send-sms"}.

operation
Which official call to run. listen / send-and-wait are an inbound event. the does not open a socket; use a workflow message start/catch/boundary event. Example: first verb.
Required.
Allowed values: send-sms or voice-call.

to
Recipient MSISDN for send-sms / voice-call. Required. Comma-separated for SMS. Example: +4915123456789.
Optional.
Allowed values: text.

text
SMS body (max 1520 chars) or TTS text for voice-call. Required.
Optional.
Allowed values: text.

from
Sender id (phone or alphanumeric ≤11). Falls back to config from.
Optional.
Allowed values: text.

delay
send-sms delay as unix timestamp or YYYY-MM-DD HH:MM:SS.
Optional.
Allowed values: text.

label
send-sms label for analytics.
Optional.
Allowed values: text.

foreign_id
send-sms foreign_id for your correlation.
Optional.
Allowed values: text.

flash
send-sms flash SMS.
Optional.
Allowed values: true or false.

performance_tracking
send-sms performance_tracking (link tracking).
Optional.
Allowed values: true or false.

Output port: output

You receive one object on this port when the node finishes. Result object. Success: {status:'ok', http_status, data}. an inbound event operations return a message telling the operator to use a workflow message event. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success.
Optional.
Allowed values: ok.

http_status
Upstream HTTP status. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. listen/send-and-wait instruct the operator to use workflow message events.
Required.
Default: send-sms.
Allowed values: send-sms or voice-call.

API key
seven.io API key. Header X-Api-Key. StudioQuack secret. Never log. Never put on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

from
Default sender id.
Optional.
Allowed values: text.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank becomes 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
