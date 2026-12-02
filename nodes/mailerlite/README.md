MAILERLITE

What this node is for

Use MailerLite for current REST, subscribers, groups, campaigns (not Classic). Bearer api_token.

How it works

Not Classic api.mailerlite.com. Caller owns consent. The node sends api_token on the
Authorization header, using the prefix Bearer. Calls go to https://connect.mailerlite.com/api.
Choose the operation in settings, or send operation on the input to override it for one run.
Fill the fields that operation needs. Secrets stay in settings. Do not put them on the input.
The listen operation is different. The node waits for the vendor to call in, and that callback
starts the workflow. Set the webhook key for that mode.

Operations

subscriber.create
The call is POST /subscribers. Required on this operation: email. Body fields: email, fields,
groups, status, resubscribe, opted_in_at, optin_ip.

subscriber.get
The call is GET /subscribers/{subscriber_id_or_email}. Required on this operation:
subscriber_id_or_email.

subscriber.list
The call is GET /subscribers. This operation does not mark an extra required field beyond the
credential and the operation name. Query fields: filter[status], limit, cursor, include.

subscriber.update
The call is PUT /subscribers/{subscriber_id}. Required on this operation: subscriber_id. Body
fields: fields, groups, status.

subscriber.delete
The call is DELETE /subscribers/{subscriber_id}. Required on this operation: subscriber_id.

group.add
The call is POST /subscribers/{subscriber_id}/groups/{group_id}. Required on this operation:
subscriber_id, group_id. Body fields: __omit.

group.remove
The call is DELETE /subscribers/{subscriber_id}/groups/{group_id}. Required on this operation:
subscriber_id, group_id.

campaign.send
The call is POST /campaigns/{campaign_id}/schedule. Required on this operation: campaign_id,
delivery. Body fields: delivery, schedule.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put api_token here.
subscriber.create requires email. Example:
{"operation":"subscriber.get","subscriber_id_or_email":"ada@example.com"}.

operation
Overrides settings. EXACT current-API verbs including trigger.listen. trigger.listen (:listen
role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks
the canvas input port).
Optional. Text. The stored default is subscriber.create.
Allowed values: text, as described above.

email
Subscriber email for subscriber.create. Example: ada@example.com.
Optional. Text.
Allowed values: text, as described above.

fields
Custom fields map for subscriber.create / subscriber.update. Example:
{"name":"Ada","company":"Contoso"}.
Optional. An object.
Allowed values: an object, as described above.

groups
Group ids to assign on subscriber.create / subscriber.update.
Optional. A list.
Allowed values: a list, as described above.

status
Subscriber status. Accepted values: active or unsubscribed or unconfirmed or bounced or junk.
create/update.
Optional. Text.
Allowed values: active or unsubscribed or unconfirmed or bounced or junk.

resubscribe
Resubscribe an unsubscribed email on subscriber.create.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

opted_in_at
ISO datetime opted_in_at for subscriber.create.
Optional. Text.
Allowed values: text, as described above.

optin_ip
optin_ip for subscriber.create.
Optional. Text.
Allowed values: text, as described above.

subscriber_id_or_email
Id or email path for subscriber.get.
Optional. Text.
Allowed values: text, as described above.

subscriber_id
Subscriber id for update/delete/group.add/group.remove.
Optional. Text.
Allowed values: text, as described above.

filter[status]
List filter[status] for subscriber.list. Accepted values: active or unsubscribed or unconfirmed
or bounced or junk.
Optional. Text.
Allowed values: active or unsubscribed or unconfirmed or bounced or junk.

limit
Page size for subscriber.list.
Optional. A number.
Allowed values: a number, as described above.

cursor
Cursor for subscriber.list.
Optional. Text.
Allowed values: text, as described above.

include
include query for subscriber.list. Example: groups.
Optional. Text.
Allowed values: text, as described above.

group_id
Group id for group.add / group.remove.
Optional. Text.
Allowed values: text, as described above.

campaign_id
Campaign id for campaign.send.
Optional. Text.
Allowed values: text, as described above.

delivery
campaign.send delivery. Accepted values: instant or scheduled.
Optional. Text.
Allowed values: instant or scheduled.

schedule
campaign.send schedule {date, hours, minutes} when delivery=scheduled.
Optional. An object.
Allowed values: an object, as described above.

__omit
Placeholder so group.add POSTs an empty JSON object. Leave blank.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output. A failed call raises an
error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON. Do not log emails, phones, or secrets.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. EXACT current-API
verbs. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks the
canvas input port, and starts the workflow when a webhook arrives or Activity MESSAGE Boundary
Event.
Required. A choice. The stored default is subscriber.get.
Allowed values: subscriber.create (Subscriber Create), subscriber.get (Subscriber Get),
subscriber.list (Subscriber List), subscriber.update (Subscriber Update), subscriber.delete
(Subscriber Delete), group.add (Group Add), group.remove (Group Remove), campaign.send (Campaign
Send), trigger.listen (Listen (Incoming)).

API token
The stored name is api_token. MailerLite Bearer token (a secret stored on the node).
Integrations to MailerLite API. Never log or place on input. Classic keys do not work.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 25.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger.listen. Use this when the operation is a
listen operation. It routes the inbound call to this node.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
