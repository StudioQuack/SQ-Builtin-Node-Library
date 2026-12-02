MAILERLITE

What this node is for

Official MailerLite current REST at https://connect.mailerlite.com/api. Bearer
api_token. Not Classic api.mailerlite.com.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API token on the Authorization header, with the prefix Bearer.

Calls go to https://connect.mailerlite.com/api.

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

Operations

subscriber.create
Upsert by email (201 created and 200 updated). The node calls POST
https://connect.mailerlite.com/api/subscribers. Required: email. The body also includes
fields, groups, status, resubscribe, opted_in_at, and optin_ip when those values are
set.

subscriber.get
Fetch one. The node calls GET
https://connect.mailerlite.com/api/subscribers/{subscriber_id_or_email}. Text in braces
is filled from the setting or the input field with that name. Required:
subscriber_id_or_email.

subscriber.list
Cursor page; filter[status]. The node calls GET
https://connect.mailerlite.com/api/subscribers. The query string includes
filter[status], limit, cursor, and include.

subscriber.update
Update; cannot reactivate unsubscribed/bounced/junk via API. The node calls PUT
https://connect.mailerlite.com/api/subscribers/{subscriber_id}. Text in braces is filled
from the setting or the input field with that name. Required: subscriber_id. The body
also includes fields, groups, and status when those values are set.

subscriber.delete
Soft-remove (re-subscribe keeps history). GDPR wipe = POST /subscribers/{id}/forget, not
a separate catalog op; call from delete when forget=true. The node calls DELETE
https://connect.mailerlite.com/api/subscribers/{subscriber_id}. Text in braces is filled
from the setting or the input field with that name. Required: subscriber_id.

group.add
Assign to group. The node calls POST
https://connect.mailerlite.com/api/subscribers/{subscriber_id}/groups/{group_id}. Text
in braces is filled from the setting or the input field with that name. Required:
subscriber_id and group_id. The body also includes __omit when those values are set.

group.remove
Unassign. The node calls DELETE
https://connect.mailerlite.com/api/subscribers/{subscriber_id}/groups/{group_id}. Text
in braces is filled from the setting or the input field with that name. Required:
subscriber_id and group_id.

campaign.send
Schedule or send immediately (delivery: instant). The node calls POST
https://connect.mailerlite.com/api/campaigns/{campaign_id}/schedule. Text in braces is
filled from the setting or the input field with that name. Required: campaign_id and
delivery. The body also includes schedule when those values are set.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put api_token here. subscriber.create requires email.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: subscriber.create (Subscriber Create), subscriber.get (Subscriber Get),
subscriber.list (Subscriber List), subscriber.update (Subscriber Update),
subscriber.delete (Subscriber Delete), group.add (Group Add), group.remove (Group
Remove), campaign.send (Campaign Send), trigger.listen (Listen (Incoming)). Default is
subscriber.create.

email
Subscriber email for subscriber.create. Example: ada@example.com. Required for
subscriber.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
Custom fields map for subscriber.create and subscriber.update. Example: {"name":"Ada",
"company":"Contoso"}. Used when the operation is subscriber.create and
subscriber.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

groups
Group ids to assign on subscriber.create and subscriber.update. Used when the operation
is subscriber.create and subscriber.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

status
Subscriber status. create/update. junk. Cannot reactivate bounced/junk/unsubscribed via
API. ok. Used when the operation is subscriber.create and subscriber.update.
Optional. The value is text.
Allowed values: active, unsubscribed, unconfirmed, bounced, junk. Leave it empty to omit
it.

resubscribe
Resubscribe an unsubscribed email on subscriber.create. Used when the operation is
subscriber.create.
Optional. The value is true or false.
Allowed values: true or false. Leave it empty to omit it.

opted_in_at
ISO datetime opted_in_at for subscriber.create. Used when the operation is
subscriber.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

optin_ip
optin_ip for subscriber.create. Used when the operation is subscriber.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subscriber_id_or_email
Id or email path for subscriber.get. Required for subscriber.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subscriber_id
Subscriber id for update/delete/group.add/group.remove. Required for subscriber.update,
subscriber.delete, group.add, and group.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

filter[status]
List filter[status] for subscriber.list. Used when the operation is subscriber.list.
Optional. The value is text.
Allowed values: active, unsubscribed, unconfirmed, bounced, junk. Leave it empty to omit
it.

limit
Page size for subscriber.list. Used when the operation is subscriber.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

cursor
Cursor for subscriber.list. meta.next_cursor. Used when the operation is
subscriber.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

include
include query for subscriber.list. Example: groups. Used when the operation is
subscriber.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

group_id
Group id for group.add and group.remove. Required for group.add and group.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Campaign id for campaign.send. Ready campaign. Required for campaign.send.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

delivery
campaign.send delivery. instant to send now; else scheduled and timezone_based and
smart_sending. Required for campaign.send.
Optional. The value is text.
Allowed values: instant, scheduled. Leave it empty to omit it.

schedule
campaign.send schedule {date, hours, minutes} when delivery=scheduled. Used when the
operation is campaign.send.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

__omit
Placeholder so group.add POSTs an empty JSON object. Leave blank. Used when the
operation is group.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
junk. Cannot reactivate bounced/junk/unsubscribed via API. ok.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Including 422, 429.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Do not log emails, phones, or secrets.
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
Allowed values: subscriber.create (Subscriber Create), subscriber.get (Subscriber Get),
subscriber.list (Subscriber List), subscriber.update (Subscriber Update),
subscriber.delete (Subscriber Delete), group.add (Group Add), group.remove (Group
Remove), campaign.send (Campaign Send), trigger.listen (Listen (Incoming)). Default is
subscriber.get.

API token
Stored as api_token. MailerLite Bearer token. Integrations to MailerLite API. Do not put
it on the input. Classic keys do not work. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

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
