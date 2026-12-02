CALENDLY

What this node is for

Calendly via the official Calendly API v2. Base https://api.calendly.com.

How it works

Use it for Calendly. Calendly API v2. Calls go to https://api.calendly.com. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

list-event-types
GET /event_types. Query fields: user, organization, count, and page_token.

get-event
GET /scheduled_events/{uuid}. Requires uuid.

list-events
GET /scheduled_events. Query fields: user, organization, status, min_start_time, max_start_time, and count.

cancel-event
POST /scheduled_events/{uuid}/cancellation. Requires uuid. Also sends reason.

list-invitees
GET /scheduled_events/{uuid}/invitees. Requires uuid. Query fields: count and page_token.

create-invitee-no-show
POST /invitee_no_shows. Requires invitee.

listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. One Calendly operation. Set operation plus the fields that operation needs.

operation
Which official call to run. EXACT values: list-event-types, get-event, list-events, cancel-event, list-invitees, create-invitee-no-show, listen. Example: first verb.
Required.
Allowed values: text.

uuid
Scheduled event uuid. Purpose: operation input. Omit when unused.
Optional on the form. Required for get-event, cancel-event, and list-invitees.
Allowed values: text.

user
User URI (https://api.calendly.com/users/…). list-event-types and list-events require user= or organization=; omit both and the node fills user from GET /users/me. Example: leave blank for “my” lists.
Optional.
Also sent on list-event-types and list-events.
Allowed values: text.

organization
Organization URI. list-event-types and list-events require user= or organization=; use this for org-wide lists, or omit with user also omitted to default to current user via /users/me.
Optional.
Also sent on list-event-types and list-events.
Allowed values: text.

invitee
Invitee URI for no-show. Purpose: operation input. Omit when unused.
Optional on the form. Required for create-invitee-no-show.
Allowed values: text.

reason
Cancel reason. Purpose: operation input. Omit when unused.
Optional.
Also sent on cancel-event.
Allowed values: text.

count
count goes on the query string for list-event-types, list-events, list-invitees.
Optional.
Also sent on list-event-types, list-events, and list-invitees.
Allowed values: a number.

page_token
page_token goes on the query string for list-event-types, list-invitees.
Optional.
Also sent on list-event-types and list-invitees.
Allowed values: text.

status
status goes on the query string for list-events.
Optional.
Also sent on list-events.
Allowed values: text.

min_start_time
min_start_time goes on the query string for list-events.
Optional.
Also sent on list-events.
Allowed values: text.

max_start_time
max_start_time goes on the query string for list-events.
Optional.
Also sent on list-events.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Result object. Success: {status:'ok', http_status, data}.

status
Present on HTTP success. EXACT: ok.
Optional.
Also sent on list-events.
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
Default operation when INPUT omits operation. EXACT: list-event-types, get-event, list-events, cancel-event, list-invitees, create-invitee-no-show, listen.
Required.
Default: list-event-types.
Allowed values: list-event-types:List Event Types, get-event:Get Event, list-events:List Events, cancel-event:Cancel Event, list-invitees:List Invitees, create-invitee-no-show:Create Invitee No Show, listen:Listen (Incoming):listen.

Personal access token
Calendly PAT or OAuth access token. Header Authorization: Bearer. StudioQuack secret.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
