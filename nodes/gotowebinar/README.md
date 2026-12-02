GOTOWEBINAR

What this node is for

This node creates and manages GoTo Webinar webinars, sessions, registrants, and attendees. The access token is an OAuth bearer token and it lives about 60 minutes, so use a current one. Auth: OAuth access token as Bearer (customer supplies a current token; ~60 minute lifetime). Token host authentication.logmeininc.com.

How it works

The node calls https://api.getgo.com/G2W/rest/v2. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

webinar.create
Sends POST https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars. You must send organizerKey, subject, times, and timeZone.

webinar.get
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}. You must send organizerKey and webinarKey.

webinar.list
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars. You must send organizerKey.

webinar.update
Sends PUT https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}. You must send organizerKey and webinarKey.

session.get
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}. You must send organizerKey, webinarKey, and sessionKey.

session.list
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions. You must send organizerKey and webinarKey.

session.details
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}. You must send organizerKey, webinarKey, and sessionKey.

registrant.create
Sends POST https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/registrants. You must send organizerKey, webinarKey, firstName, lastName, and email.

registrant.get
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/registrants/{registrantKey}. You must send organizerKey, webinarKey, and registrantKey.

registrant.list
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/registrants. You must send organizerKey and webinarKey.

registrant.delete
Sends DELETE https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/registrants/{registrantKey}. You must send organizerKey, webinarKey, and registrantKey.

attendee.get
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}/attendees/{registrantKey}. You must send organizerKey, webinarKey, sessionKey, and registrantKey.

attendee.list
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}/attendees. You must send organizerKey, webinarKey, and sessionKey.

attendee.details
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}/attendees/{registrantKey}. You must send organizerKey, webinarKey, sessionKey, and registrantKey.

panelist.create
Sends POST https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/panelists. You must send organizerKey, webinarKey, and panelists.

panelist.list
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/panelists. You must send organizerKey and webinarKey.

panelist.delete
Sends DELETE https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/panelists/{panelistKey}. You must send organizerKey, webinarKey, and panelistKey.

panelist.reinvite
Sends POST https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/panelists/{panelistKey}/resendInvitation. You must send organizerKey, webinarKey, and panelistKey.

coOrganizer.create
Sends POST https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/coorganizers. You must send organizerKey, webinarKey, and coOrganizers.

coOrganizer.list
Sends GET https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/coorganizers. You must send organizerKey and webinarKey.

coOrganizer.delete
Sends DELETE https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/coorganizers/{coorganizerKey}. You must send organizerKey, webinarKey, and coorganizerKey.

coOrganizer.reinvite
Sends POST https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/coorganizers/{coorganizerKey}/resendInvitation. You must send organizerKey, webinarKey, and coorganizerKey.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. organizerKey falls back to config. Do not put access_token here. Example: {"operation":"webinar.list","fromTime":"2026-08-01T00:00:00Z","toTime":"2026-08-31T23:59:59Z"}.

operation
Overrides config operation when non-blank. EXACT catalog verbs: webinar. session. registrant. attendee. panelist. coOrganizer. trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: webinar.create (Webinar Create), webinar.get (Webinar Get), webinar.list (Webinar List), webinar.update (Webinar Update), session.get (Session Get), session.list (Session List), session.details (Session Details), registrant.create (Registrant Create), registrant.get (Registrant Get), registrant.list (Registrant List), registrant.delete (Registrant Delete), attendee.get (Attendee Get), attendee.list (Attendee List), attendee.details (Attendee Details), panelist.create (Panelist Create), panelist.list (Panelist List), panelist.delete (Panelist Delete), panelist.reinvite (Panelist Reinvite), coOrganizer.create (CoOrganizer Create), coOrganizer.list (CoOrganizer List), coOrganizer.delete (CoOrganizer Delete), coOrganizer.reinvite (CoOrganizer Reinvite), or trigger.listen (Listen (Incoming)).

webinarKey
Webinar key for get/update and nested resources.
Optional. Text. Required when you run webinar.get, webinar.update, session.get, session.list, session.details, or registrant.create and 14 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

sessionKey
Session key for session.get/details and attendee ops.
Optional. Text. Required when you run session.get, session.details, attendee.get, attendee.list, or attendee.details.
Allowed values: Text this field accepts. Leave it empty to omit it.

registrantKey
Registrant/attendee key.
Optional. Text. Required when you run registrant.get, registrant.delete, attendee.get, or attendee.details.
Allowed values: Text this field accepts. Leave it empty to omit it.

panelistKey
Panelist key for delete/reinvite.
Optional. Text. Required when you run panelist.delete or panelist.reinvite.
Allowed values: Text this field accepts. Leave it empty to omit it.

coorganizerKey
Co-organizer key for delete/reinvite.
Optional. Text. Required when you run coOrganizer.delete or coOrganizer.reinvite.
Allowed values: Text this field accepts. Leave it empty to omit it.

subject
Webinar title for create/update.
Optional. Text. Required when you run webinar.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

times
[{ startTime, endTime }] ISO-8601 for webinar.create.
Optional. List. Required when you run webinar.create.
Allowed values: A list. Leave it empty to omit it.

timeZone
IANA zone for webinar.create.
Optional. Text. Required when you run webinar.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

firstName
Registrant given name. PII.
Optional. Text. Required when you run registrant.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

lastName
Registrant family name. PII.
Optional. Text. Required when you run registrant.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

email
Registrant email. PII.
Optional. Text. Required when you run registrant.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

panelists
[{ name, email }] for panelist.create. Official API wants a top-level array; the connector sends { panelists: [...] } (engine object-body limit).
Optional. List. Required when you run panelist.create.
Allowed values: A list. Leave it empty to omit it.

coOrganizers
Internal: { external: false, organizerKey }. External: { external: true, givenName, surname, email }.
Optional. List. Required when you run coOrganizer.create.
Allowed values: A list. Leave it empty to omit it.

fromTime
ISO range start for webinar.list.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

toTime
ISO range end for webinar.list.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

external
Query flag for coOrganizer.delete / reinvite when the co-organizer has no GoTo account.
Optional. Yes or no.
Allowed values: Yes or no.

description
The description. The node sends it in the JSON body for webinar.create or webinar.update. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

type
The node sends it in the JSON body for webinar.create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

isPasswordProtected
The node sends it in the JSON body for webinar.create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

resendConfirmation
The node sends it in the query string for registrant.create. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

experienceType
webinar.create experienceType. EXACT: CLASSIC or BROADCAST or SIMULIVE.
Optional. Text.
Allowed values: CLASSIC or BROADCAST or SIMULIVE.

isOndemand
webinar.create isOndemand.
Optional. Yes or no.
Allowed values: Yes or no.

organization
registrant.create organization.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

jobTitle
registrant.create jobTitle.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

phone
registrant.create phone. PII.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

industry
registrant.create industry.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

page
webinar.list page (0-based).
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

size
webinar.list size. Example: 20.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. registrant.create is 201; joinUrl is sensitive, do not log. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON (PII, do not log).
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is webinar.list.
Allowed values: webinar.create (Webinar Create), webinar.get (Webinar Get), webinar.list (Webinar List), webinar.update (Webinar Update), session.get (Session Get), session.list (Session List), session.details (Session Details), registrant.create (Registrant Create), registrant.get (Registrant Get), registrant.list (Registrant List), registrant.delete (Registrant Delete), attendee.get (Attendee Get), attendee.list (Attendee List), attendee.details (Attendee Details), panelist.create (Panelist Create), panelist.list (Panelist List), panelist.delete (Panelist Delete), panelist.reinvite (Panelist Reinvite), coOrganizer.create (CoOrganizer Create), coOrganizer.list (CoOrganizer List), coOrganizer.delete (CoOrganizer Delete), coOrganizer.reinvite (CoOrganizer Reinvite), or trigger.listen (Listen (Incoming)).

OAuth access token
Stored as access_token. GoTo OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. ~60 minute lifetime; customer supplies a current token (refresh at authentication.logmeininc.com). Never log or place on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Organizer key
Organizer key (often from token / accounts API). Path-substituted when input omits organizerKey.
Required. Text.
Allowed values: Text this field accepts.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25. Keep below the daemon invoke budget.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
