GOOGLE CALENDAR

What this node is for

This node reads and updates Google Calendar events, checks when calendars are free or busy, and lists calendars. You give it a current OAuth access token. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) + provider signing/verification secret (channel_token) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://www.googleapis.com/calendar/v3. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

availability
Sends POST https://www.googleapis.com/calendar/v3/freeBusy. No input field is required beyond the settings. Google's freeBusy method requires timeMin, timeMax, and at least one calendar in items. This node's operation list does not mark those fields required. The product sends the fields you set, and Google rejects the call when they are missing.

create_event
Sends POST https://www.googleapis.com/calendar/v3/calendars/{calendarId}/events. You must send calendarId. Google also requires the event start and end. This node only marks calendarId as required. Send start and end or Google rejects the event.

delete_event
Sends DELETE https://www.googleapis.com/calendar/v3/calendars/{calendarId}/events/{eventId}. You must send calendarId and eventId.

get_event
Sends GET https://www.googleapis.com/calendar/v3/calendars/{calendarId}/events/{eventId}. You must send calendarId and eventId.

list_events
Sends GET https://www.googleapis.com/calendar/v3/calendars/{calendarId}/events. You must send calendarId.

update_event
Sends PATCH https://www.googleapis.com/calendar/v3/calendars/{calendarId}/events/{eventId}. You must send calendarId and eventId.

list_calendars
Sends GET https://www.googleapis.com/calendar/v3/users/me/calendarList. No input field is required beyond the settings.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. One Google Calendar official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"availability"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'availability', 'create_event', 'delete_event', 'get_event', 'list_events', 'update_event', 'list_calendars', 'listen'. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port). Example: 'availability'.
Optional. Text.
Allowed values: availability, create_event (Create Event), delete_event (Delete Event), get_event (Get Event), list_events (List Events), update_event (Update Event), list_calendars (List Calendars), or listen (Listen (Incoming)).

timeMin
The start of the time window, as an RFC3339 time with a zone offset. On a list of events this is the lower bound on an event end. On free and busy this is the start of the interval. The node sends it in the JSON body for availability, and in the query string for list_events. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

timeMax
The end of the time window, as an RFC3339 time with a zone offset. On a list of events this is the upper bound on an event start. On free and busy this is the end of the interval. The node sends it in the JSON body for availability, and in the query string for list_events. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

items
Calendars to check for free and busy time. Each item has an id, such as primary or a calendar id. This field is text, so send the JSON list as text. The node sends it in the JSON body for availability. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

calendarId
The node sends it in the URL path for create_event, delete_event, get_event, list_events, or update_event. Leave it blank to omit it.
Optional. Text. Required when you run create_event, delete_event, get_event, list_events, or update_event.
Allowed values: Text this field accepts. Leave it empty to omit it.

summary
The event title. The node sends it in the JSON body for create_event or update_event. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

start
When the event starts. Use a date and time with a time zone, or a date for an all-day event. The node sends it in the JSON body for create_event or update_event. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

end
When the event ends. Use a date and time with a time zone, or a date for an all-day event. The node sends it in the JSON body for create_event or update_event. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

description
The event description. The node sends it in the JSON body for create_event or update_event. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

attendees
Event.attendees [{email, optional?, responseStatus?}]. create_event / update_event. Example: [{"email":"ada@example.com"}].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

eventId
The event id. The node sends it in the URL path for delete_event, get_event, or update_event. Leave it blank to omit it.
Optional. Text. Required when you run delete_event, get_event, or update_event.
Allowed values: Text this field accepts. Leave it empty to omit it.

q
Free text matched against events. The node sends it in the query string for list_events. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

maxResults
How many events to return on one page. The Calendar API defaults to 250 and does not allow a page larger than 2500. This node sends the number you set. The node sends it in the query string for list_events or list_calendars. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

pageToken
The next-page token from a previous list response. The node sends it in the query string for list_events or list_calendars. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

singleEvents
When true, recurring events expand into single instances. Sorting by startTime requires this. The node sends it in the query string for list_events. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

location
Event.location for create_event / update_event. Example: 10 Main St, Austin.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

reminders
Event.reminders {useDefault, overrides:[{method, minutes}]}. create_event / update_event. Example: {"useDefault":true}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

status
Event.status. EXACT: confirmed or tentative or cancelled. create_event / update_event.
Optional. Text.
Allowed values: confirmed or tentative or cancelled.

visibility
Event.visibility. EXACT: default or public or private or confidential. create_event / update_event.
Optional. Text.
Allowed values: default or public or private or confidential.

colorId
Event.colorId (1 to 11). create_event / update_event. Example: 7.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

recurrence
Event.recurrence RRULE/RDATE/EXDATE strings. create_event / update_event. Example: ["RRULE:FREQ=WEEKLY;COUNT=4"].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

conferenceData
Event.conferenceData (Meet). Set conferenceDataVersion=1 on the query. create_event / update_event.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

guestsCanModify
Event.guestsCanModify. create_event / update_event.
Optional. Yes or no.
Allowed values: Yes or no.

transparency
Event.transparency. EXACT: opaque or transparent. create_event / update_event.
Optional. Text.
Allowed values: opaque or transparent.

sendUpdates
Query sendUpdates for create/update/delete. EXACT: all or externalOnly or none.
Optional. Text.
Allowed values: all or externalOnly or none.

conferenceDataVersion
Query conferenceDataVersion. Set 1 when sending conferenceData. create_event / update_event.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

orderBy
list_events orderBy. EXACT: startTime or updated. startTime requires singleEvents=true.
Optional. Text.
Allowed values: startTime or updated.

timeZone
IANA time zone for list_events / get_event / availability. Example: America/Chicago.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

updatedMin
list_events updatedMin RFC3339. Example: 2026-01-01T00:00:00Z.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

showDeleted
list_events showDeleted.
Optional. Yes or no.
Allowed values: Yes or no.

maxAttendees
list_events / get_event maxAttendees.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

calendarExpansionMax
freeBusy calendarExpansionMax. availability. Max 50.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

http_status
Provider HTTP status code. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: availability, create_event, delete_event, get_event, list_events, update_event, list_calendars, listen. Default: availability. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (channel_token), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event. Example: availability.
Required. Choice. Default is availability.
Allowed values: availability, create_event (Create Event), delete_event (Delete Event), get_event (Get Event), list_events (List Events), update_event (Update Event), list_calendars (List Calendars), or listen (Listen (Incoming)).

Access Token
Provider credential for auth.type=bearer (configKey access_token). REQUIRED secret, StudioQuack secret binding only; never put this on input. Never logged. Example: 'redacted-token'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Default calendar
Default calendarId when input is empty. Accepted: primary or a calendar email / id.
Optional. Text. Default is primary. Required when you run create_event, delete_event, get_event, list_events, or update_event.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timemin
Stored as timeMin. The start of the time window, as an RFC3339 time with a zone offset. On a list of events this is the lower bound on an event end. On free and busy this is the start of the interval. The node sends it in the JSON body for availability, and in the query string for list_events. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Time zone
Stored as timeZone. IANA time zone for list_events / get_event / availability. Example: America/Chicago.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Items
Stored as items. Calendars to check for free and busy time. Each item has an id, such as primary or a calendar id. This field is text, so send the JSON list as text. The node sends it in the JSON body for availability. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Calendar expansion max
freeBusy calendarExpansionMax. availability. Max 50.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Timemax
Stored as timeMax. The end of the time window, as an RFC3339 time with a zone offset. On a list of events this is the upper bound on an event start. On free and busy this is the end of the interval. The node sends it in the JSON body for availability, and in the query string for list_events. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Reminders
Event.reminders {useDefault, overrides:[{method, minutes}]}. create_event / update_event. Example: {"useDefault":true}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

End
When the event ends. Use a date and time with a time zone, or a date for an all-day event. The node sends it in the JSON body for create_event or update_event. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Conference data
Event.conferenceData (Meet). Set conferenceDataVersion=1 on the query. create_event / update_event.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

Conferencedataversion
Query conferenceDataVersion. Set 1 when sending conferenceData. create_event / update_event.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Event status
Event.status. EXACT: confirmed or tentative or cancelled. create_event / update_event.
Optional. Text.
Allowed values: confirmed or tentative or cancelled.

Visibility
Event.visibility. EXACT: default or public or private or confidential. create_event / update_event.
Optional. Text.
Allowed values: default or public or private or confidential.

Color id
Event.colorId (1 to 11). create_event / update_event. Example: 7.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Location
Event.location for create_event / update_event. Example: 10 Main St, Austin.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Description
The event description. The node sends it in the JSON body for create_event or update_event. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Attendees
Event.attendees [{email, optional?, responseStatus?}]. create_event / update_event. Example: [{"email":"ada@example.com"}].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Transparency
Event.transparency. EXACT: opaque or transparent. create_event / update_event.
Optional. Text.
Allowed values: opaque or transparent.

Summary
Stored as summary. The event title. The node sends it in the JSON body for create_event or update_event. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Start
When the event starts. Use a date and time with a time zone, or a date for an all-day event. The node sends it in the JSON body for create_event or update_event. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Guests can modify
Event.guestsCanModify. create_event / update_event.
Optional. Yes or no.
Allowed values: Yes or no.

Send updates
Query sendUpdates for create/update/delete. EXACT: all or externalOnly or none.
Optional. Text.
Allowed values: all or externalOnly or none.

Recurrence
Event.recurrence RRULE/RDATE/EXDATE strings. create_event / update_event. Example: ["RRULE:FREQ=WEEKLY;COUNT=4"].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

Eventid
Stored as eventId. The event id. The node sends it in the URL path for delete_event, get_event, or update_event. Leave it blank to omit it.
Optional. Text. Required when you run delete_event, get_event, or update_event.
Allowed values: Text this field accepts. Leave it empty to omit it.

Max attendees
list_events / get_event maxAttendees.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Q
Free text matched against events. The node sends it in the query string for list_events. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Maxresults
Stored as maxResults. How many events to return on one page. The Calendar API defaults to 250 and does not allow a page larger than 2500. This node sends the number you set. The node sends it in the query string for list_events or list_calendars. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Updated min
list_events updatedMin RFC3339. Example: 2026-01-01T00:00:00Z.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Singleevents
Stored as singleEvents. When true, recurring events expand into single instances. Sorting by startTime requires this. The node sends it in the query string for list_events. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Order by
list_events orderBy. EXACT: startTime or updated. startTime requires singleEvents=true.
Optional. Text.
Allowed values: startTime or updated.

Show deleted
list_events showDeleted.
Optional. Yes or no.
Allowed values: Yes or no.

Pagetoken
Stored as pageToken. The next-page token from a previous list response. The node sends it in the query string for list_events or list_calendars. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative then 25. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../the webhook address for this node webhook key) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Channel Token
Stored as channel_token. Provider webhook secret verified in constant time against inbound header X-Goog-Channel-Token. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
