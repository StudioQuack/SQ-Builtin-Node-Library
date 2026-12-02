CALENDLY

What this node is for
This node lists event types, lists and reads scheduled events, cancels an event, lists invitees, and marks an invitee as a no-show in Calendly API v2. Invitee records are personal data. Webhooks fire only for bookings Calendly manages.

How it works
Calls go to https://api.calendly.com. The token is sent as a bearer token. It can be a personal access token or an OAuth access token.

List event types is GET /event_types. Get one event is GET /scheduled_events/ and the uuid. List events is GET /scheduled_events. Cancel is POST /scheduled_events/ and the uuid /cancellation. List invitees is GET /scheduled_events/ and the uuid /invitees. A no-show is POST /invitee_no_shows with the invitee URI.

List event types and list events need a user URI or an organization URI. If you omit both, the node fills the user from GET /users/me, so the list is the current token's user.

If you choose listen, the node does not call Calendly. It waits for an inbound webhook. Set Webhook Key. The input port is not used in that mode.

The input operation is required. Default list-event-types. A blank value uses the setting.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Required on the port. Default list-event-types.
Allowed values: list-event-types, get-event, list-events, cancel-event, list-invitees, create-invitee-no-show, listen.

uuid
The scheduled event id. Optional on the port. Required for get-event, cancel-event, and list-invitees.
Allowed values: the event uuid.

user
The user to list. Optional. Sent on list-event-types and list-events.
Allowed values: a user URI such as https://api.calendly.com/users/ and the id. Leave user and organization empty to use the current user.

organization
The organization to list. Optional. Sent on list-event-types and list-events.
Allowed values: an organization URI. Use this for an organization-wide list.

invitee
The invitee to mark as a no-show. Optional on the port. Required for create-invitee-no-show.
Allowed values: the invitee URI.

reason
Why the event is cancelled. Optional. Sent on cancel-event.
Allowed values: text.

count
How many rows to return. Optional. Sent on list-event-types, list-events, and list-invitees.
Allowed values: a number.

page_token
The next page. Optional. Sent on list-event-types and list-invitees.
Allowed values: the page token from the previous response. Leave it empty for the first page.

status
Which events to list. Optional. Sent on list-events.
Allowed values: text the list accepts. Leave it empty to skip the filter.

min_start_time
The earliest event start to include. Optional. Sent on list-events.
Allowed values: a time the list accepts.

max_start_time
The latest event start to include. Optional. Sent on list-events.
Allowed values: a time the list accepts.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. The token is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Calendly returns a success status.

http_status
The status code from Calendly.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event. Invitee names and emails are personal data. Do not write them to a log.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default list-event-types.
Allowed values: list-event-types, get-event, list-events, cancel-event, list-invitees, create-invitee-no-show, listen.

Personal access token
Required. A personal access token or an OAuth access token. Sent as a bearer token. Never log it.
Allowed values: the Calendly token.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

Webhook Key
Optional. Required when operation is listen. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message.

INVALID_INPUT means get, cancel, or list invitees is missing uuid, or a no-show is missing the invitee URI.

AUTH_FAILED means the token was rejected or it cannot see that user or organization.

RATE_LIMITED means Calendly asked you to slow down.

A name that starts with HTTP_ and a status number means Calendly returned an error status. Read http_status. A list with neither user nor organization still calls /users/me. If that call fails, the list fails.

REQUEST_FAILED means the call did not finish, such as a timeout.
