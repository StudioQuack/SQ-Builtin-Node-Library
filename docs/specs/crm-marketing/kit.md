KIT

What this node is for

Official Kit API V4 at https://api.kit.com/v4 (ConvertKit rebrand). Auth header
X-Kit-Api-Key. V3 api_secret is not used.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the X-Kit-Api-Key header.

Calls go to https://api.kit.com.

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

subscriber.addToForm
Add/upsert subscriber onto a form by email_address. The node calls POST
https://api.kit.com/v4/forms/{form_id}/subscribers. Text in braces is filled from the
setting or the input field with that name. Required: form_id and email_address. The body
also includes first_name, fields, and state when those values are set.

subscriber.addToSequence
Add subscriber to a sequence (by email or id as documented). The node calls POST
https://api.kit.com/v4/sequences/{sequence_id}/subscribers. Text in braces is filled
from the setting or the input field with that name. Required: sequence_id. The body also
includes email_address and subscriber_id when those values are set.

subscriber.tag.add
Tag a subscriber. The node calls POST https://api.kit.com/v4/tags/{tag_id}/subscribers.
Text in braces is filled from the setting or the input field with that name. Required:
tag_id. The body also includes email_address and subscriber_id when those values are
set.

subscriber.tag.remove
Untag. The node calls DELETE
https://api.kit.com/v4/tags/{tag_id}/subscribers/{subscriber_id}. Text in braces is
filled from the setting or the input field with that name. Required: tag_id and
subscriber_id. The query string includes email_address.

subscriber.listByForm
Subscribers on a form. The node calls GET
https://api.kit.com/v4/forms/{form_id}/subscribers. Text in braces is filled from the
setting or the input field with that name. Required: form_id. The query string includes
after, before, and per_page.

subscriber.listBySequence
Subscribers on a sequence. The node calls GET
https://api.kit.com/v4/sequences/{sequence_id}/subscribers. Text in braces is filled
from the setting or the input field with that name. Required: sequence_id. The query
string includes after, before, and per_page.

subscriber.listByTag
Subscribers with a tag. The node calls GET
https://api.kit.com/v4/tags/{tag_id}/subscribers. Text in braces is filled from the
setting or the input field with that name. Required: tag_id. The query string includes
after, before, and per_page.

form.list
List forms. The node calls GET https://api.kit.com/v4/forms. The query string includes
after, before, and per_page.

sequence.list
List sequences. The node calls GET https://api.kit.com/v4/sequences. The query string
includes after, before, and per_page.

tag.create
Create tag. The node calls POST https://api.kit.com/v4/tags. Required: name.

tag.list
List tags. The node calls GET https://api.kit.com/v4/tags. The query string includes
after, before, and per_page.

customField.create
Create custom field. The node calls POST https://api.kit.com/v4/custom_fields. Required:
label.

customField.list
List custom fields. The node calls GET https://api.kit.com/v4/custom_fields. The query
string includes after, before, and per_page.

customField.update
Update custom field. The node calls PUT
https://api.kit.com/v4/custom_fields/{custom_field_id}. Text in braces is filled from
the setting or the input field with that name. Required: custom_field_id. The body also
includes label when those values are set.

customField.delete
Delete custom field. The node calls DELETE
https://api.kit.com/v4/custom_fields/{custom_field_id}. Text in braces is filled from
the setting or the input field with that name. Required: custom_field_id.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put api_key here. subscriber.addToForm requires form_id +
email_address.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: subscriber.addToForm (Subscriber AddToForm), subscriber.addToSequence
(Subscriber AddToSequence), subscriber.tag.add (Subscriber Tag Add),
subscriber.tag.remove (Subscriber Tag Remove), subscriber.listByForm (Subscriber
ListByForm), subscriber.listBySequence (Subscriber ListBySequence), subscriber.listByTag
(Subscriber ListByTag), form.list (Form List), sequence.list (Sequence List), tag.create
(Tag Create), tag.list (Tag List), customField.create (CustomField Create),
customField.list (CustomField List), customField.update (CustomField Update),
customField.delete (CustomField Delete), trigger.listen (Listen (Incoming)). Default is
subscriber.addToForm.

form_id
Form id path for addToForm and listByForm. Form id. Required for that event. Required
for subscriber.addToForm and subscriber.listByForm.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sequence_id
Sequence id path for addToSequence and listBySequence. Required for
subscriber.addToSequence and subscriber.listBySequence.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tag_id
Tag id path for tag subscriber ops. Tag id. Required for those events. Required for
subscriber.tag.add, subscriber.tag.remove, and subscriber.listByTag.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subscriber_id
Subscriber id for addToSequence and tag.add and tag.remove. Required for
subscriber.tag.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_address
Subscriber email. Official email_address for addToForm and addToSequence and tag.add and
tag.remove. Example: ada@example.com. Required for subscriber.addToForm.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

first_name
Official first_name for subscriber.addToForm. Used when the operation is
subscriber.addToForm.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
Custom fields map for subscriber.addToForm. Custom field keys (not labels). Unknown keys
to warnings and 4xx per Kit. Max 140 fields. Used when the operation is
subscriber.addToForm.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

state
Subscriber state for addToForm. Typical: active, cancelled, bounced, complained. Used
when the operation is subscriber.addToForm.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

after
Cursor after for list operations. pagination.end_cursor from previous page. Next-page
cursor. Used by 7 operations, including subscriber.listByForm,
subscriber.listBySequence, subscriber.listByTag, and form.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

before
Cursor before for list operations. pagination.start_cursor. Previous-page cursor. Used
by 7 operations, including subscriber.listByForm, subscriber.listBySequence,
subscriber.listByTag, and form.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

per_page
Page size for list operations. Example: 50. Default 500, max 1000. Used by 7 operations,
including subscriber.listByForm, subscriber.listBySequence, subscriber.listByTag, and
form.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

name
Tag name for tag.create. Required for tag.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

label
Custom field label for customField.create and customField.update. Required for
customField.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

custom_field_id
Custom field id path for update/delete. Path id. Required. Required for
customField.update and customField.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code. Provider status.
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
Allowed values: subscriber.addToForm (Subscriber AddToForm), subscriber.addToSequence
(Subscriber AddToSequence), subscriber.tag.add (Subscriber Tag Add),
subscriber.tag.remove (Subscriber Tag Remove), subscriber.listByForm (Subscriber
ListByForm), subscriber.listBySequence (Subscriber ListBySequence), subscriber.listByTag
(Subscriber ListByTag), form.list (Form List), sequence.list (Sequence List), tag.create
(Tag Create), tag.list (Tag List), customField.create (CustomField Create),
customField.list (CustomField List), customField.update (CustomField Update),
customField.delete (CustomField Delete), trigger.listen (Listen (Incoming)). Default is
form.list.

API key
Stored as api_key. Kit V4 API key. Sent as X-Kit-Api-Key. Do not put it on the input.
Dashboard: https://app.kit.com/. This is a secret.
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
