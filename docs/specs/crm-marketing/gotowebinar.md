GOTOWEBINAR

What this node is for

Official GoTo Webinar REST API v2 at https://api.getgo.com/G2W/rest/v2. Auth: OAuth
access token as Bearer (customer supplies a current token; ~60 minute lifetime). Token
host authentication.logmeininc.com.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the OAuth access token on the Authorization header, with the prefix
Bearer.

Calls go to https://api.getgo.com/G2W/rest/v2.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

GoTo documents the Webinar API at https://api.getgo.com/G2W/rest/v2 and uses an OAuth
bearer token. The organizer key and the user key are the same value. List calls document
a page size up to 200. This node sends the bearer token from settings and only the
operations below.

Operations

webinar.create
Create webinar. The node calls POST
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars. Text in braces is
filled from the setting or the input field with that name. Required: organizerKey,
subject, times, and timeZone. The body also includes description, type,
isPasswordProtected, experienceType, and isOndemand when those values are set.

webinar.get
One webinar. The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}. Text
in braces is filled from the setting or the input field with that name. Required:
organizerKey and webinarKey.

webinar.list
List webinars (fromTime/toTime). The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars. Text in braces is
filled from the setting or the input field with that name. Required: organizerKey. The
query string includes fromTime, toTime, page, and size.

webinar.update
Update webinar. The node calls PUT
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}. Text
in braces is filled from the setting or the input field with that name. Required:
organizerKey and webinarKey. The body also includes subject, description, times, and
timeZone when those values are set.

session.get
One session. The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and sessionKey.

session.list
Sessions for a webinar. The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey and webinarKey.

session.details
Same resource as session.get (full session body). The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and sessionKey.

registrant.create
Register a person. The node calls POST
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/registrants.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, firstName, lastName, and email. The body also includes
organization, jobTitle, phone, and industry when those values are set. The query string
includes resendConfirmation.

registrant.get
One registrant. The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/registrants/{registrantKey}.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and registrantKey.

registrant.list
All registrants. The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/registrants.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey and webinarKey.

registrant.delete
Cancel registration. The node calls DELETE
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/registrants/{registrantKey}.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and registrantKey.

attendee.get
One session attendee. The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}/attendees/{registrantKey}.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, sessionKey, and registrantKey.

attendee.list
Session attendees (also: GET./webinars/{webinarKey}/attendees for all sessions). The
node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}/attendees.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and sessionKey.

attendee.details
Join/leave/attendanceTimeInSeconds. The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/sessions/{sessionKey}/attendees/{registrantKey}.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, sessionKey, and registrantKey.

panelist.create
Body: [{ name, email }]. The node calls POST
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/panelists.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and panelists.

panelist.list
List panelists. The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/panelists.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey and webinarKey.

panelist.delete
Remove panelist. The node calls DELETE
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/panelists/{panelistKey}.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and panelistKey.

panelist.reinvite
Resend panelist invite. The node calls POST
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/panelists/{panelistKey}/resendInvitation.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and panelistKey.

coOrganizer.create
Body: array of co-organizers. The node calls POST
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/coorganizers.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and coOrganizers.

coOrganizer.list
List (original organizer omitted). The node calls GET
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/coorganizers.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey and webinarKey.

coOrganizer.delete
Query external=true for external co-organizers. The node calls DELETE
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/coorganizers/{coorganizerKey}.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and coorganizerKey. The query string includes external.

coOrganizer.reinvite
Query external as for delete. The node calls POST
https://api.getgo.com/G2W/rest/v2/organizers/{organizerKey}/webinars/{webinarKey}/coorganizers/{coorganizerKey}/resendInvitation.
Text in braces is filled from the setting or the input field with that name. Required:
organizerKey, webinarKey, and coorganizerKey. The query string includes external.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. organizerKey falls back to config. Do not put access_token here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: webinar.create (Webinar Create), webinar.get (Webinar Get), webinar.list
(Webinar List), webinar.update (Webinar Update), session.get (Session Get), session.list
(Session List), session.details (Session Details), registrant.create (Registrant
Create), registrant.get (Registrant Get), registrant.list (Registrant List),
registrant.delete (Registrant Delete), attendee.get (Attendee Get), attendee.list
(Attendee List), attendee.details (Attendee Details), panelist.create (Panelist Create),
panelist.list (Panelist List), panelist.delete (Panelist Delete), panelist.reinvite
(Panelist Reinvite), coOrganizer.create (CoOrganizer Create), coOrganizer.list
(CoOrganizer List), coOrganizer.delete (CoOrganizer Delete), coOrganizer.reinvite
(CoOrganizer Reinvite), trigger.listen (Listen (Incoming)). Default is webinar.create.

webinarKey
Webinar key for get/update and nested resources. Required for webinar.get,
webinar.update, session.get, session.list, session.details, registrant.create,
registrant.get, registrant.list, registrant.delete, attendee.get, attendee.list,
attendee.details, panelist.create, panelist.list, panelist.delete, panelist.reinvite,
coOrganizer.create, coOrganizer.list, coOrganizer.delete, and coOrganizer.reinvite.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sessionKey
Session key for session.get/details and attendee ops. Required for session.get,
session.details, attendee.get, attendee.list, and attendee.details.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

registrantKey
Registrant/attendee key. Registrant. Attendee. Key. Required for registrant.get,
registrant.delete, attendee.get, and attendee.details.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

panelistKey
Panelist key for delete/reinvite. Required for panelist.delete and panelist.reinvite.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

coorganizerKey
Co-organizer key for delete/reinvite. Required for coOrganizer.delete and
coOrganizer.reinvite.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subject
Webinar title for create/update. Required for webinar.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

times
[{ startTime, endTime }] ISO-8601 for webinar.create. Required for webinar.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

timeZone
IANA zone for webinar.create. Required for webinar.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstName
Registrant given name. PII. Required for registrant.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastName
Registrant family name. PII. Required for registrant.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Registrant email. PII. Required for registrant.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

panelists
[{ name, email }] for panelist.create. Official API wants a top-level array; sends {
panelists: [.] } (engine object-body limit). Required for panelist.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

coOrganizers
Internal: { external: false, organizerKey }. External: { external: true, givenName,
surname, email }. Required for coOrganizer.create.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

fromTime
ISO range start for webinar.list. Used when the operation is webinar.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

toTime
ISO range end for webinar.list. Used when the operation is webinar.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

external
Query flag for coOrganizer.delete and reinvite when the co-organizer has no GoTo
account. Used when the operation is coOrganizer.delete and coOrganizer.reinvite.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

description
Request-body parameter description for operations: webinar.create, webinar.update. Used
when the operation is webinar.create and webinar.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
Request-body parameter type for operation: webinar.create. Single and sequence and
series per V2 enum. Used when the operation is webinar.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

isPasswordProtected
Request-body parameter isPasswordProtected for operation: webinar.create. Used when the
operation is webinar.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

resendConfirmation
Query-string parameter resendConfirmation for operation: registrant.create. Used when
the operation is registrant.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

experienceType
webinar.create experienceType. Used when the operation is webinar.create.
Optional. The value is text.
Allowed values: CLASSIC, BROADCAST, SIMULIVE. Leave it empty to omit it.

isOndemand
webinar.create isOndemand. Used when the operation is webinar.create.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

organization
registrant.create organization. Used when the operation is registrant.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

jobTitle
registrant.create jobTitle. Used when the operation is registrant.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
registrant.create phone. PII. Used when the operation is registrant.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

industry
registrant.create industry. Used when the operation is registrant.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page
webinar.list page (0-based). Used when the operation is webinar.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

size
webinar.list size. Example: 20. Used when the operation is webinar.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. registrant.create is 201;
joinUrl is sensitive, do not log. Inbound webhook events ( listen) emit normalized event
data on output.

status
HTTP status. 201.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON (PII, do not log).
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: webinar.create (Webinar Create), webinar.get (Webinar Get), webinar.list
(Webinar List), webinar.update (Webinar Update), session.get (Session Get), session.list
(Session List), session.details (Session Details), registrant.create (Registrant
Create), registrant.get (Registrant Get), registrant.list (Registrant List),
registrant.delete (Registrant Delete), attendee.get (Attendee Get), attendee.list
(Attendee List), attendee.details (Attendee Details), panelist.create (Panelist Create),
panelist.list (Panelist List), panelist.delete (Panelist Delete), panelist.reinvite
(Panelist Reinvite), coOrganizer.create (CoOrganizer Create), coOrganizer.list
(CoOrganizer List), coOrganizer.delete (CoOrganizer Delete), coOrganizer.reinvite
(CoOrganizer Reinvite), trigger.listen (Listen (Incoming)). Default is webinar.list.

OAuth access token
Stored as access_token. GoTo OAuth access token. Sent as Authorization: Bearer. ~60
minute lifetime; customer supplies a current token (refresh at
authentication.logmeininc.com). Do not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Organizer key
Stored as organizerKey. Organizer key (often from token and accounts API).
Path-substituted when INPUT omits organizerKey.
Required. The value is text.
Allowed values: text. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
