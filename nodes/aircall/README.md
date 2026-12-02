Aircall

What this node is for

Aircall, Aircall Public API v1. Aircall via the official Aircall Public API v1. Base https://api.aircall.io/v1.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The settings api_id and api_token are sent as HTTP Basic authentication. The service address starts at https://api.aircall.io/v1. Docs: https://developer.aircall.io/api-references/ and https://developer.aircall.io/docs/send-and-receive-sms-proxy-mode. start-call is POST /users/{id}/calls. send-message is POST /numbers/{id}/messages/send (number must be configured for API messaging). Call recordings are personal data and may require two-party consent. the engine (the operation list). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

start-call
Start Call. Method POST. Path /users/{id}/calls. The call requires id. Body fields: number_id and to. The body is sent as application/json.

transfer-call
Transfer Call. Method POST. Path /calls/{id}/transfers. The call requires id. Body fields: user_id, team_id, number, and dispatching_strategy. The body is sent as application/json.

comment-call
Comment Call. Method POST. Path /calls/{id}/comments. The call requires id. Body fields: content. The body is sent as application/json.

tag-call
Tag Call. Method POST. Path /calls/{id}/tags. The call requires id. Body fields: tags. The body is sent as application/json.

archive-call
Archive Call. Method PUT. Path /calls/{id}/archive. The call requires id. The body is sent as application/json.

get-call
Get Call. Method GET. Path /calls/{id}. The call requires id. The body is sent as application/json.

search-calls
Search Calls. Method GET. Path /calls. Query fields: from, to, phone_number, per_page, and page. The body is sent as application/json.

create-contact
Create Contact. Method POST. Path /contacts. The call requires phone_numbers. Body fields: first_name, last_name, and phone_numbers. The body is sent as application/json.

update-contact
Update Contact. Method POST. Path /contacts/{id}. The call requires id. Body fields: first_name, last_name, and phone_numbers. The body is sent as application/json.

delete-contact
Delete Contact. Method DELETE. Path /contacts/{id}. The call requires id. The body is sent as application/json.

send-message
Send Message. Method POST. Path /numbers/{id}/messages/send. The call requires id and to. Body fields: to, body, and mediaUrl. The body is sent as application/json.

create-user
Create User. Method POST. Path /users. The call requires email, first_name, and last_name. Body fields: email, first_name, and last_name. The body is sent as application/json.

update-user
Update User. Method PUT. Path /users/{id}. The call requires id. Body fields: first_name and last_name. The body is sent as application/json.

listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. One Aircall operation. Set operation plus the fields that operation needs. Do not put secrets on this port. Example: {"operation":"start-call"}.

operation
Which official call to run. Accepted values: start-call, transfer-call, comment-call, tag-call, archive-call, get-call, search-calls, create-contact, update-contact, delete-contact, send-message, create-user, update-user, listen. listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port). Example: first verb.
Required.
Allowed values: start-call (Start Call), transfer-call (Transfer Call), comment-call (Comment Call), tag-call (Tag Call), archive-call (Archive Call), get-call (Get Call), search-calls (Search Calls), create-contact (Create Contact), update-contact (Update Contact), delete-contact (Delete Contact), send-message (Send Message), create-user (Create User), update-user (Update User), or listen (Listen (Incoming)). Default is start-call.

id
Call, contact, user, or Aircall number id. start-call: Aircall user id (POST /v1/users/{id}/calls; number_id + to in body). send-message: Aircall number id (POST /v1/numbers/{id}/messages/send; to + body in the body). Purpose: operation input. Omit when unused.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

to
Destination E.164 for start-call / send-message. Example: +14155552671.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

content
Comment body for comment-call.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

body
SMS body for send-message.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

number_id
Aircall number id for start-call.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

user_id
Aircall user id to transfer the call to (transfer-call body user_id). Set exactly one of user_id, team_id or number. Example: 456.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

team_id
Aircall team id to transfer the call to (transfer-call body team_id). Set exactly one of user_id, team_id or number. Example: 1234.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

number
External E.164 phone number to transfer the call to (transfer-call body number). Set exactly one of user_id, team_id or number. Example: +14155552671.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

dispatching_strategy
Optional team-transfer dispatching (transfer-call with team_id only). Accepted values: random, simultaneous, longest_idle; Aircall defaults to simultaneous. Example: longest_idle.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

phone_number
Query-string parameter phone_number for search-calls (E.164 number the calls involved). Example: +14155552671.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

tags
Array of Aircall tag IDs for tag-call (body tags; tags are created by admins in the Dashboard). Example: [545].
Optional.
Allowed values: an object. Leave it empty when you do not need it.

from
Query-string parameter from for operation: search-calls.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

per_page
Query-string parameter per_page for operation: search-calls.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

page
Query-string parameter page for operation: search-calls.
Optional.
Allowed values: a number. Leave it empty when you do not need it.

first_name
First name: contact (create-contact / update-contact) or user (create-user, mandatory; update-user). Example: Jeffrey.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

last_name
Last name: contact (create-contact / update-contact) or user (create-user, mandatory; update-user). Example: Curtis.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

phone_numbers
Contact phone_numbers array [{label, value}] for create-contact (mandatory there) / update-contact; at most 20 entries. Example: [{"label":"Work","value":"+14155552671"}].
Optional.
Allowed values: an object. Leave it empty when you do not need it.

mediaUrl
Request-body parameter mediaUrl for operation: send-message.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

email
User email for create-user (mandatory, with first_name and last_name). Example: jeffrey.curtis@example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Result object. Success: {status:'ok', http_status, data}. Inbound webhook events () emit normalized event data on output. Secrets never appear. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success.
Optional.
Allowed values: ok. Leave it empty when you do not need it.

http_status
Upstream HTTP status. Example: 200.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when INPUT omits operation. Accepted values: start-call, transfer-call, comment-call, tag-call, archive-call, get-call, search-calls, create-contact, update-contact, delete-contact, send-message, create-user, update-user, listen. Selecting listen (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: start-call (Start Call), transfer-call (Transfer Call), comment-call (Comment Call), tag-call (Tag Call), archive-call (Archive Call), get-call (Get Call), search-calls (Search Calls), create-contact (Create Contact), update-contact (Update Contact), delete-contact (Delete Contact), send-message (Send Message), create-user (Create User), update-user (Update User), or listen (Listen (Incoming)). Default is start-call.

API token
Aircall API token. HTTP Basic api_id:api_token. StudioQuack secret. Never log. Never put on INPUT.
Required.
Allowed values: the secret value.

API ID
Aircall API ID used as HTTP Basic username, paired with api_token.
Required.
Allowed values: any text.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank to 25.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
