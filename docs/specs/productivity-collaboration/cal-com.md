CAL.COM

What this node is for
This node creates, reads, lists, reschedules, and cancels bookings, and lists or reads event types, on Cal.com API v2. It calls only https://api.cal.com/v2. A self-hosted Cal.com uses a different host and is not this node. API v1 is shut down. Inbound booking events are not an operation on this node.

How it works
The API key is sent as a bearer token. Every call also sends the header cal-api-version. Create, get, reschedule, and cancel use version 2026-02-25. List bookings uses 2026-05-01. Event types use 2024-06-14. Those versions are fixed on the calls. You do not pick them.

Create is POST /bookings. Get is GET /bookings/ and the booking uid. List is GET /bookings. Reschedule is POST /bookings/ and the uid /reschedule. Cancel is POST /bookings/ and the uid /cancel. List event types is GET /event-types. Get one event type is GET /event-types/ and the id.

A create needs a start time and an attendee. It also needs an event type, either eventTypeId, or eventTypeSlug plus username or teamSlug. A dynamic group uses usernames instead, from 2 to 20 hosts, and it cannot be combined with eventTypeId or with the slug and username pair.

There is no listen operation and no webhook key. Booking created, cancelled, and rescheduled events are message events on the workflow, not an HTTP call from this node.

If the input leaves operation blank, the operation setting is used. The input operation is required on the port, and the default is create-booking.

Input port: input
This port is required. Send one object. Do not put the API key on this port.

operation
Which call to make. Required on the port. Default create-booking.
Allowed values: create-booking, get-booking, list-bookings, reschedule-booking, cancel-booking, list-event-types, get-event-type.

uid
The booking id. Optional on the port. Required for get-booking, reschedule-booking, and cancel-booking.
Allowed values: the booking uid Cal.com returned.

id
The event type id for get-event-type. Optional on the port. Required for that call.
Allowed values: the event type id.

eventTypeId
The event type for a new booking. Optional. The stored default is 0, which is not a real id. Required unless you send eventTypeSlug with username or teamSlug.
Allowed values: a number, the event type id.

eventTypeSlug
The event type slug when you are not sending eventTypeId. Optional.
Allowed values: the slug. Pair it with username or teamSlug.

username
The host username for a personal event type slug. Optional.
Allowed values: the Cal.com username.

teamSlug
The team slug for a team event type slug. Optional.
Allowed values: the team slug.

organizationSlug
The organization slug when the host is inside an organization. Optional.
Allowed values: the organization slug, or empty.

usernames
Hosts for a dynamic group booking. Optional.
Allowed values: a list of 2 to 20 usernames. Do not also send eventTypeId or eventTypeSlug.

guests
Extra guest emails on a new booking. Optional.
Allowed values: a list of email addresses.

lengthInMinutes
The length of a dynamic group booking. Optional.
Allowed values: 15, 30, 45, 60, or 90.

start
When the booking starts, in UTC. Optional on the port. Send it for create-booking and reschedule-booking.
Allowed values: an ISO 8601 time.

attendee
Who the booking is for. Optional on the port. Send it for create-booking. The port type is an object. Do not send a JSON string.
Allowed values: an object with name and timeZone. Email, phoneNumber, and language can be included. name and timeZone are required by the API.

bookingFieldsResponses
Answers to custom booking fields. Optional. Sent on create-booking.
Allowed values: an object. Each key is the field slug and each value is the answer.

leadEnrichmentOptOut
Whether the attendee opts out of lead enrichment. Optional. Sent on create-booking when that event type uses the workflow.
Allowed values: true or false.

metadata
Extra data stored on the booking. Optional. Sent on create-booking.
Allowed values: an object.

status
A filter for the booking list. Optional. Sent on list-bookings.
Allowed values: text the list accepts. Leave it empty to skip the filter.

take
How many bookings to return. Optional. Sent on list-bookings.
Allowed values: a number.

skip
How many bookings to skip. Optional. Sent on list-bookings.
Allowed values: a number.

cancellationReason
Why the booking is cancelled. Optional. Sent on cancel-booking.
Allowed values: text.

Output port: output
You receive this object when the call succeeds. The API key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Cal.com returns a success status.

http_status
The status code from Cal.com.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the raw text when it is not JSON.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default create-booking.
Allowed values: create-booking, get-booking, list-bookings, reschedule-booking, cancel-booking, list-event-types, get-event-type.

API key
Required. Sent as a bearer token. Never log it.
Allowed values: a Cal.com API key for api.cal.com.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means a booking read or change is missing uid, an event type read is missing id, or a create is missing start, attendee, or a way to name the event type. Attendee must be an object with name and timeZone.

AUTH_FAILED means the API key was rejected.

RATE_LIMITED means Cal.com asked you to slow down.

A name that starts with HTTP_ and a status number means Cal.com returned an error status. A version mismatch is a common cause if you expected a different cal-api-version. This node sends the versions listed above and does not let you change them.

REQUEST_FAILED means the call did not finish, such as a timeout.
