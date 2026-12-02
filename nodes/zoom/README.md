ZOOM

What this node is for

Zoom via the official Zoom Meeting API v2. Base https://api.zoom.us/v2.
https://developers.zoom.us/docs/api/meetings/. OAuth user or Server-to-Server account
token minted outside StudioQuack (JWT apps are retired). Server-to-Server cannot use the
me keyword, pass a real userId or email. Recordings are personal data. OUTPUT is
{status,http_status,data} or {error}.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.zoom.us/v2. The Zoom access token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings. A listen or trigger operation does not call the vendor. The
input port is not used. Set the webhook key. The event starts a message event.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

create-meeting

POST https://api.zoom.us/v2/users/{userId}/meetings. Requires userId. Path fields:
userId. Body fields: topic, type, start_time, duration, timezone, agenda, password, and
settings.

get-meeting

GET https://api.zoom.us/v2/meetings/{meetingId}. Requires meetingId. Path fields:
meetingId.

list-meetings

GET https://api.zoom.us/v2/users/{userId}/meetings. Requires userId. Path fields:
userId. Query fields: type, page_size, and next_page_token.

update-meeting

PATCH https://api.zoom.us/v2/meetings/{meetingId}. Requires meetingId. Path fields:
meetingId. Body fields: topic, start_time, duration, timezone, agenda, and settings.

delete-meeting

DELETE https://api.zoom.us/v2/meetings/{meetingId}. Requires meetingId. Path fields:
meetingId.

list-registrants

GET https://api.zoom.us/v2/meetings/{meetingId}/registrants. Requires meetingId. Path
fields: meetingId. Query fields: page_size and next_page_token.

add-registrant

POST https://api.zoom.us/v2/meetings/{meetingId}/registrants. Requires meetingId, email,
and first_name. Path fields: meetingId. Body fields: email, first_name, last_name,
address, city, country, zip, state, phone, org, and job_title.

list-recordings

GET https://api.zoom.us/v2/meetings/{meetingId}/recordings. Requires meetingId. Path
fields: meetingId.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Zoom
operation. Set operation plus the fields that operation needs. Do not put secrets on
this port. Example: {"operation":"create-meeting"}.

operation

Which official call to run. Accepted values: create-meeting or get-meeting or
list-meetings or update-meeting or delete-meeting or list-registrants or add-registrant
or list-recordings or listen. Example: first verb. Required.
Allowed values: create-meeting, get-meeting, list-meetings, update-meeting, delete-meeting, list-registrants, add-registrant, list-recordings, and listen.

userId

UserId. Create-meeting requires it in the URL path. list-meetings requires it in the URL
path. Optional here. Required for create-meeting and list-meetings.
Allowed values: text.

meetingId

MeetingId. Get-meeting requires it in the URL path. update-meeting requires it in the
URL path. delete-meeting requires it in the URL path. list-registrants requires it in
the URL path. add-registrant requires it in the URL path. list-recordings requires it in
the URL path. Optional here. Required for get-meeting, update-meeting, delete-meeting,
list-registrants, add-registrant, and list-recordings.
Allowed values: text.

topic

Topic. Create-meeting can send it in the JSON body. update-meeting can send it in the
JSON body. Optional.
Allowed values: text.

email

Email. Add-registrant requires it in the JSON body. Optional here. Required for
add-registrant.
Allowed values: text.

first_name

First name. Add-registrant requires it in the JSON body. Optional here. Required for
add-registrant.
Allowed values: text.

type

create-meeting: meeting type 1 instant or 2 scheduled (API default) or 3 recurring no
fixed time or 8 recurring fixed time. list-meetings: scheduled or live or upcoming or
upcoming_meetings or previous_meetings. Example: 2. Optional.
Allowed values: text.

start_time

Meeting start for create-meeting / update-meeting, yyyy-MM-ddTHH:mm:ssZ (UTC) or local
time with timezone. Needed for scheduled meetings (type 2, and type 8 recurrences);
ignored for instant meetings (type 1). Example: 2026-12-01T10:00:00Z. Optional.
Allowed values: text.

duration

Duration. Create-meeting can send it in the JSON body. update-meeting can send it in the
JSON body. Optional.
Allowed values: text.

timezone

Timezone. Create-meeting can send it in the JSON body. update-meeting can send it in the
JSON body. Optional.
Allowed values: text.

agenda

Agenda. Create-meeting can send it in the JSON body. update-meeting can send it in the
JSON body. Optional.
Allowed values: text.

password

Password. Create-meeting can send it in the JSON body. Optional.
Allowed values: text.

settings

Settings. Create-meeting can send it in the JSON body. update-meeting can send it in the
JSON body. Optional.
Allowed values: an object.

page_size

Page size. List-meetings can send it as a query parameter. list-registrants can send it
as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

next_page_token

Next page token. List-meetings can send it as a query parameter. list-registrants can
send it as a query parameter. Optional.
Allowed values: text.

last_name

Last name. Add-registrant can send it in the JSON body. Optional.
Allowed values: text.

address

Registrant street. add-registrant. Optional.
Allowed values: text.

city

Registrant city. add-registrant. Optional.
Allowed values: text.

country

Registrant country (two-letter). add-registrant. Example: US. Optional.
Allowed values: text.

zip

Registrant postal code. add-registrant. Optional.
Allowed values: text.

state

Registrant state. add-registrant. Optional.
Allowed values: text.

phone

Registrant phone. add-registrant. PII, do not log. Optional.
Allowed values: text.

org

Registrant organization. add-registrant. Optional.
Allowed values: text.

job_title

Registrant job title. add-registrant. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Result object. Success: {status:'ok',
http_status, data}. Inbound webhook events (:listen) emit normalized event data on
output. Secrets never appear. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Present on HTTP success. Accepted values: ok. Optional.
Allowed values: text.

http_status

Upstream HTTP status. Example: 200. Optional.
Allowed values: a number.

data

Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when INPUT omits operation. Accepted values: create-meeting,
get-meeting, list-meetings, update-meeting, delete-meeting, list-registrants,
add-registrant, list-recordings, listen. Required.
Allowed values: create-meeting, get-meeting, list-meetings, update-meeting, delete-meeting, list-registrants, add-registrant, list-recordings, and listen.
Default: create-meeting.

Zoom access token

OAuth or Server-to-Server access token minted outside StudioQuack. Header Authorization:
Bearer. StudioQuack secret. Never log. Never put on INPUT. Store this as a credential.
Do not send it on the input. Required.
Allowed values: a secret.

Timeout (seconds)

Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank
→ 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

Zoom Webhook Secret Token

Zoom App Secret Token used for endpoint.url_validation HMAC challenge and x-zm-signature
verification. Never logged. Store this as a credential. Do not send it on the input.
Optional.
Allowed values: a secret.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Result object. Success:
{status:'ok', http_status, data}. Inbound webhook events (:listen) emit normalized event
data on output. Secrets never appear. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
