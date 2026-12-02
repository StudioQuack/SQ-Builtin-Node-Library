RingCentral

What this node is for

RingCentral via the official RingEX REST API v1.0 plus Team Messaging. Base and OAuth JWT or 3-legged. Sandbox host is platform.devtest.ringcentral.com. SMS 10DLC. Create-meeting was removed. The Programmable Meetings API is discontinued ( create-post uses POST /team-messaging/v1/chats/{chatId}/posts (not legacy /glip/.). This node (the operation list). OUTPUT is {status,http_status,data} or {error}. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://platform.ringcentral.com/restapi/v1.0. The node sends the access_token setting as a bearer token in the Authorization header.

RingCentral documents bearer access tokens. Team messaging posts go to a chat. SMS goes to the account extension SMS path.

Operations

send-sms

Sends POST to /account/~/extension/~/sms. Required input: from, to, text. Body fields: from, to, text. Body format: application/json.

send-fax

Sends POST to /account/~/extension/~/fax. Body fields: to, coverIndex, coverPageText. Body format: application/json.

ringout

Sends POST to /account/~/extension/~/ring-out. Body fields: from, to, playPrompt. Body format: application/json.

create-post

Sends POST to /team-messaging/v1/chats/{chatId}/posts. Required input: chatId. Body fields: text. Body format: application/json.

create-contact

Sends POST to /account/~/extension/~/address-book/contact. Body fields: firstName, lastName, email, homePhone, mobilePhone, company. Body format: application/json.

update-contact

Sends PUT to /account/~/extension/~/address-book/contact/{contactId}. Required input: contactId. Body fields: firstName, lastName, email, homePhone, mobilePhone, company. Body format: application/json.

find-contact

Sends GET to /account/~/extension/~/address-book/contact. Query fields: startsWith, phoneNumber. Body format: application/json.

listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. One RingCentral operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"send-sms"}.

operation
Which official call to run. create-meeting was removed (Programmable Meetings API discontinued). listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port). Example: first verb.
Required.
Allowed values: send-sms, send-fax, ringout, create-post, create-contact, update-contact, find-contact, or listen.

text
SMS or Team Messaging post body. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

chatId
Team Messaging chat id for create-post (POST /team-messaging/v1/chats/{chatId}/posts). Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

contactId
Address-book contact id. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

phoneNumber
Lookup number for find-contact. Purpose: operation input. Omit when unused.
Optional.
Allowed values: text.

from
Request-body parameter from for operations: send-sms, ringout.
Optional.
Allowed values: text.

to
Request-body parameter to for operations: send-sms, send-fax, ringout.
Optional.
Allowed values: text.

coverIndex
Request-body parameter coverIndex for operation: send-fax.
Optional.
Allowed values: text.

playPrompt
Request-body parameter playPrompt for operation: ringout.
Optional.
Allowed values: text.

firstName
Request-body parameter firstName for operations: create-contact, update-contact.
Optional.
Allowed values: text.

lastName
Request-body parameter lastName for operations: create-contact, update-contact.
Optional.
Allowed values: text.

email
Request-body parameter email for operations: create-contact, update-contact.
Optional.
Allowed values: text.

coverPageText
send-fax cover page text.
Optional.
Allowed values: text.

homePhone
create-contact / update-contact home phone.
Optional.
Allowed values: text.

mobilePhone
create-contact / update-contact mobile phone.
Optional.
Allowed values: text.

company
create-contact / update-contact company.
Optional.
Allowed values: text.

startsWith
Query-string parameter startsWith for operation: find-contact.
Optional.
Allowed values: text.

Output port: output

You receive one object on this port when the node finishes. Result object. Success: {status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event data on output. Secrets never appear. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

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
Default operation when INPUT omits operation. create-meeting was removed (Programmable Meetings API discontinued). Selecting listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: send-sms.
Allowed values: send-sms:Send SMS, send-fax:Send Fax, ringout:Ringout, create-post:Create Post, create-contact:Create Contact, update-contact:Update Contact, find-contact:Find Contact, or listen:Listen (Incoming):listen.

Access token
RingCentral OAuth access token. Header Authorization: Bearer. StudioQuack secret. Never log. Never put on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank becomes 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
