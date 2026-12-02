DRIP

What this node is for

Official Drip REST API v2 at https://api.getdrip.com/v2. Personal API token as HTTP
Basic username (engine encodes {api_token}:{api_token} because the password side cannot
be empty). Every path includes {account_id}.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Token as HTTP basic credentials.

Calls go to https://api.getdrip.com/v2.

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

subscriber.upsert
Create or update (subscribers: [{ email,. }]). The node calls POST
https://api.getdrip.com/v2/{account_id}/subscribers. Text in braces is filled from the
setting or the input field with that name. Required: account_id and email. The body also
includes subscribers, first_name, last_name, custom_fields, and user_id when those
values are set. Placement: subscribers is placed at subscribers[0], email is placed at
subscribers[0].email, first_name is placed at subscribers[0].first_name, last_name is
placed at subscribers[0].last_name, custom_fields is placed at
subscribers[0].custom_fields, and user_id is placed at subscribers[0].user_id.

subscriber.get
Fetch one. The node calls GET
https://api.getdrip.com/v2/{account_id}/subscribers/{id_or_email}. Text in braces is
filled from the setting or the input field with that name. Required: account_id and
id_or_email.

subscriber.unsubscribe
Global unsubscribe. The node calls POST
https://api.getdrip.com/v2/{account_id}/subscribers/{id_or_email}/unsubscribe_all. Text
in braces is filled from the setting or the input field with that name. Required:
account_id and id_or_email. The body also includes _empty when those values are set.

subscriber.delete
Delete. The node calls DELETE
https://api.getdrip.com/v2/{account_id}/subscribers/{id_or_email}. Text in braces is
filled from the setting or the input field with that name. Required: account_id and
id_or_email.

tag.apply
Apply one tag (email + tag). The node calls POST
https://api.getdrip.com/v2/{account_id}/tags. Text in braces is filled from the setting
or the input field with that name. Required: account_id, email, and tag. The body also
includes tags when those values are set. Placement: tags is placed at tags[0], email is
placed at tags[0].email, and tag is placed at tags[0].tag.

tag.remove
Remove tag. The node calls DELETE
https://api.getdrip.com/v2/{account_id}/subscribers/{id_or_email}/tags/{tag}. Text in
braces is filled from the setting or the input field with that name. Required:
account_id, id_or_email, and tag.

event.record
Record a custom event. The node calls POST
https://api.getdrip.com/v2/{account_id}/events. Text in braces is filled from the
setting or the input field with that name. Required: account_id, email, and action. The
body also includes events and properties when those values are set. Placement: events is
placed at events[0], email is placed at events[0].email, action is placed at
events[0].action, and properties is placed at events[0].properties.

campaign.subscribe
Subscribe to an Email Series Campaign. The node calls POST
https://api.getdrip.com/v2/{account_id}/campaigns/{campaign_id}/subscribers. Text in
braces is filled from the setting or the input field with that name. Required:
account_id, campaign_id, and email. The body also includes subscribers when those values
are set. Placement: subscribers is placed at subscribers[0] and email is placed at
subscribers[0].email.

campaign.unsubscribe
Remove from one series (omit campaign_id = all series). The node calls POST
https://api.getdrip.com/v2/{account_id}/subscribers/{id_or_email}/remove. Text in braces
is filled from the setting or the input field with that name. Required: account_id and
id_or_email. The body also includes _empty when those values are set. The query string
includes campaign_id.

workflow.activate
Activate a workflow (204). The node calls POST
https://api.getdrip.com/v2/{account_id}/workflows/{workflow_id}/activate. Text in braces
is filled from the setting or the input field with that name. Required: account_id and
workflow_id. The body also includes _empty when those values are set.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: subscriber.upsert (Subscriber Upsert), subscriber.get (Subscriber Get),
subscriber.unsubscribe (Subscriber Unsubscribe), subscriber.delete (Subscriber Delete),
tag.apply (Tag Apply), tag.remove (Tag Remove), event.record (Event Record),
campaign.subscribe (Campaign Subscribe), campaign.unsubscribe (Campaign Unsubscribe),
workflow.activate (Workflow Activate), trigger.listen (Listen (Incoming)). Default is
subscriber.upsert.

account_id
Drip account id. Required in path; config default allowed. Required for
subscriber.upsert, subscriber.get, subscriber.unsubscribe, subscriber.delete, tag.apply,
tag.remove, event.record, campaign.subscribe, campaign.unsubscribe, and
workflow.activate.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

id_or_email
Subscriber id or email (path-encoded). Minimize. Required for subscriber.get,
subscriber.unsubscribe, subscriber.delete, tag.remove, and campaign.unsubscribe.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subscribers
One subscriber object escape hatch merged into subscribers[0] (subscriber.upsert and
campaign.subscribe). Named email/first_name/last_name win. Used when the operation is
subscriber.upsert and campaign.subscribe. On subscriber.upsert the node places it at
subscribers[0]. On campaign.subscribe the node places it at subscribers[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

tags
tag.apply one {email, tag} object escape hatch merged into tags[0]. Named email/tag win.
Used when the operation is tag.apply. On tag.apply the node places it at tags[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

tag
Tag name. tag.apply to tags[0].tag; tag.remove path {tag}. Required for tag.apply and
tag.remove. On tag.apply the node places it at tags[0].tag.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

events
event.record one {email, action, properties} object escape hatch merged into events[0].
Used when the operation is event.record. On event.record the node places it at
events[0].
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

campaign_id
Email series campaign id (path or query for unsubscribe). Required for
campaign.subscribe.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

workflow_id
Workflow id for workflow.activate. Required for workflow.activate.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

_empty
Request-body parameter _empty for operations: subscriber.unsubscribe,
campaign.unsubscribe, workflow.activate. Used when the operation is
subscriber.unsubscribe, campaign.unsubscribe, and workflow.activate.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Subscriber email. subscriber.upsert and campaign.subscribe to subscribers[0].email;
tag.apply to tags[0].email; event.record to events[0].email. Example: ada@example.com.
Required for subscriber.upsert, tag.apply, event.record, and campaign.subscribe. On
subscriber.upsert the node places it at subscribers[0].email. On tag.apply the node
places it at tags[0].email. On event.record the node places it at events[0].email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

first_name
subscriber.upsert first_name. Wired to subscribers[0].first_name. Used when the
operation is subscriber.upsert. On subscriber.upsert the node places it at
subscribers[0].first_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

last_name
subscriber.upsert last_name. Wired to subscribers[0].last_name. Used when the operation
is subscriber.upsert. On subscriber.upsert the node places it at
subscribers[0].last_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_fields
subscriber.upsert custom_fields object. Wired to subscribers[0].custom_fields. Used when
the operation is subscriber.upsert. On subscriber.upsert the node places it at
subscribers[0].custom_fields.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

user_id
subscriber.upsert user_id. Wired to subscribers[0].user_id. Used when the operation is
subscriber.upsert. On subscriber.upsert the node places it at subscribers[0].user_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

action
event.record action name. Wired to events[0].action. Example: Purchased. Required for
event.record. On event.record the node places it at events[0].action.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

properties
event.record properties object. Wired to events[0].properties. Used when the operation
is event.record. On event.record the node places it at events[0].properties.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data. Inbound webhook events (
listen) emit normalized event data on output.

status
e.g. active. OK. Empty or 204. Empty {}.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. Log ids only, bodies may contain PII.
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
Allowed values: subscriber.upsert (Subscriber Upsert), subscriber.get (Subscriber Get),
subscriber.unsubscribe (Subscriber Unsubscribe), subscriber.delete (Subscriber Delete),
tag.apply (Tag Apply), tag.remove (Tag Remove), event.record (Event Record),
campaign.subscribe (Campaign Subscribe), campaign.unsubscribe (Campaign Unsubscribe),
workflow.activate (Workflow Activate), trigger.listen (Listen (Incoming)). Default is
subscriber.upsert.

Api Token
Stored as api_token. Drip personal API token (Settings to User Info to API Token). HTTP
Basic username. Do not put it on the input. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Account Id
Stored as account_id. Numeric Drip account id (path {account_id} on every call). Also
accepted on INPUT.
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
