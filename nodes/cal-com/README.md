CAL.COM

What this node is for

Cal.com via the official Cal.com API v2. Base https://api.cal.com/v2.

How it works

Use it for Cal.com. Cal.com API v2. Calls go to https://api.cal.com/v2. The node sends the header Authorization. The value starts with Bearer and then the api_key setting. Store it as a secret. It is never logged. Cal.com documents test keys that start with cal_ and live keys that start with cal_live_. An API key is limited to 120 requests a minute. Each operation also sends the header cal-api-version. The version on this node depends on the operation and includes 2024-06-14, 2024-08-13, 2026-02-25, and 2026-05-01. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

create-booking
POST /bookings. Also sends start, attendee, eventTypeId, eventTypeSlug, username, teamSlug, and 7 more.

get-booking
GET /bookings/{uid}. Requires uid.

list-bookings
GET /bookings. Query fields: status, take, and skip.

reschedule-booking
POST /bookings/{uid}/reschedule. Requires uid. Also sends start.

cancel-booking
POST /bookings/{uid}/cancel. Requires uid. Also sends cancellationReason.

list-event-types
GET /event-types.

get-event-type
GET /event-types/{id}. Requires id.

Input port: input

This port is required. Send one object. One Cal.com operation. Set operation plus the fields that operation needs.

operation
Which official call to run. EXACT HTTP values: create-booking, get-booking, list-bookings, reschedule-booking, cancel-booking, list-event-types, get-event-type. Inbound booking webhooks are workflow message events only (not an operation here).
Required.
Allowed values: text.

uid
Booking uid. Purpose: operation input. Omit when unused.
Optional on the form. Required for get-booking, reschedule-booking, and cancel-booking.
Allowed values: text.

id
Event type id. Purpose: operation input. Omit when unused.
Optional on the form. Required for get-event-type.
Allowed values: text.

eventTypeId
Event type id for create-booking. Required unless eventTypeSlug + username (or + teamSlug) is used. Omit when unused.
Optional.
Also sent on create-booking.
Allowed values: a number.

eventTypeSlug
Event type slug for create-booking (with username or teamSlug) when eventTypeId is omitted. Cal.com v2.
Optional.
Also sent on create-booking.
Allowed values: text.

username
Host username for create-booking when using eventTypeSlug (personal event). Optional organizationSlug when applicable.
Optional.
Also sent on create-booking.
Allowed values: text.

teamSlug
Team slug for create-booking when using eventTypeSlug (team event). Optional organizationSlug when applicable.
Optional.
Also sent on create-booking.
Allowed values: text.

organizationSlug
Organization slug for create-booking when hosts are inside an org (optional).
Optional.
Also sent on create-booking.
Allowed values: text.

usernames
Dynamic group booking: 2 to 20 host usernames (Cal.com). Cannot combine with eventTypeId or eventTypeSlug/username.
Optional.
Also sent on create-booking.
Allowed values: a list.

guests
Optional guest emails for create-booking (array of strings).
Optional.
Also sent on create-booking.
Allowed values: a list.

lengthInMinutes
Optional duration for dynamic group bookings (15, 30, 45, 60, or 90).
Optional.
Also sent on create-booking.
Allowed values: a number.

start
ISO 8601 start time (UTC) for create-booking and reschedule-booking.
Optional.
Also sent on create-booking and reschedule-booking.
Allowed values: text.

attendee
Attendee object for create-booking: name, timeZone (required per API), email, phoneNumber, language. Do not pass a JSON string. use a nested object so the wire body stays an object.
Optional.
Also sent on create-booking.
Allowed values: an object.

bookingFieldsResponses
Custom booking field responses (slug to value) for create-booking.
Optional.
Also sent on create-booking.
Allowed values: an object.

leadEnrichmentOptOut
Lead enrichment opt-out for create-booking when the event type uses that workflow.
Optional.
Also sent on create-booking.
Allowed values: true or false.

metadata
Optional metadata object for create-booking.
Optional.
Also sent on create-booking.
Allowed values: an object.

status
status goes on the query string for list-bookings.
Optional.
Also sent on list-bookings.
Allowed values: text.

take
take goes on the query string for list-bookings.
Optional.
Also sent on list-bookings.
Allowed values: a number.

skip
skip goes on the query string for list-bookings.
Optional.
Also sent on list-bookings.
Allowed values: a number.

cancellationReason
cancellationReason goes in the request body for cancel-booking.
Optional.
Also sent on cancel-booking.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Result object. Success: {status:'ok', http_status, data}.

status
Present on HTTP success. EXACT: ok.
Optional.
Also sent on list-bookings.
Allowed values: text.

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
Default operation when INPUT omits operation. EXACT: create-booking, get-booking, list-bookings, reschedule-booking, cancel-booking, list-event-types, get-event-type. Booking webhooks use workflow message events, not a listen operation.
Required.
Default: create-booking.
Allowed values: create-booking, get-booking, list-bookings, reschedule-booking, cancel-booking, list-event-types, get-event-type.

API key
Cal.com API key. Header Authorization: Bearer. StudioQuack secret.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
