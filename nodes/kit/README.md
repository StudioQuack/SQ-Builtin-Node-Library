KIT

What this node is for

This node adds Kit subscribers to forms, sequences, and tags, and it lists those records. The key is sent in the X-Kit-Api-Key header, which is the v4 key header. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

The node calls https://api.kit.com. The credential in settings is sent in the X-Kit-Api-Key header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

subscriber.addToForm
Sends POST https://api.kit.com/v4/forms/{form_id}/subscribers. You must send form_id and email_address.

subscriber.addToSequence
Sends POST https://api.kit.com/v4/sequences/{sequence_id}/subscribers. You must send sequence_id.

subscriber.tag.add
Sends POST https://api.kit.com/v4/tags/{tag_id}/subscribers. You must send tag_id.

subscriber.tag.remove
Sends DELETE https://api.kit.com/v4/tags/{tag_id}/subscribers/{subscriber_id}. You must send tag_id and subscriber_id.

subscriber.listByForm
Sends GET https://api.kit.com/v4/forms/{form_id}/subscribers. You must send form_id.

subscriber.listBySequence
Sends GET https://api.kit.com/v4/sequences/{sequence_id}/subscribers. You must send sequence_id.

subscriber.listByTag
Sends GET https://api.kit.com/v4/tags/{tag_id}/subscribers. You must send tag_id.

form.list
Sends GET https://api.kit.com/v4/forms. No input field is required beyond the settings.

sequence.list
Sends GET https://api.kit.com/v4/sequences. No input field is required beyond the settings.

tag.create
Sends POST https://api.kit.com/v4/tags. You must send name.

tag.list
Sends GET https://api.kit.com/v4/tags. No input field is required beyond the settings.

customField.create
Sends POST https://api.kit.com/v4/custom_fields. You must send label.

customField.list
Sends GET https://api.kit.com/v4/custom_fields. No input field is required beyond the settings.

customField.update
Sends PUT https://api.kit.com/v4/custom_fields/{custom_field_id}. You must send custom_field_id.

customField.delete
Sends DELETE https://api.kit.com/v4/custom_fields/{custom_field_id}. You must send custom_field_id.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put api_key here. subscriber.addToForm requires form_id + email_address. Example: {"operation":"form.list"}.

operation
Overrides config operation when non-blank. EXACT V4 verbs including trigger.listen. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: subscriber.addToForm (Subscriber AddToForm), subscriber.addToSequence (Subscriber AddToSequence), subscriber.tag.add (Subscriber Tag Add), subscriber.tag.remove (Subscriber Tag Remove), subscriber.listByForm (Subscriber ListByForm), subscriber.listBySequence (Subscriber ListBySequence), subscriber.listByTag (Subscriber ListByTag), form.list (Form List), sequence.list (Sequence List), tag.create (Tag Create), tag.list (Tag List), customField.create (CustomField Create), customField.list (CustomField List), customField.update (CustomField Update), customField.delete (CustomField Delete), or trigger.listen (Listen (Incoming)).

form_id
Form id path for addToForm / listByForm.
Optional. Text. Required when you run subscriber.addToForm or subscriber.listByForm.
Allowed values: Text this field accepts. Leave it empty to omit it.

sequence_id
Sequence id path for addToSequence / listBySequence.
Optional. Text. Required when you run subscriber.addToSequence or subscriber.listBySequence.
Allowed values: Text this field accepts. Leave it empty to omit it.

tag_id
Tag id path for tag subscriber ops.
Optional. Text. Required when you run subscriber.tag.add, subscriber.tag.remove, or subscriber.listByTag.
Allowed values: Text this field accepts. Leave it empty to omit it.

subscriber_id
Subscriber id for addToSequence / tag.add / tag.remove.
Optional. Text. Required when you run subscriber.tag.remove.
Allowed values: Text this field accepts. Leave it empty to omit it.

email_address
Subscriber email. Official email_address for addToForm / addToSequence / tag.add / tag.remove. Example: ada@example.com.
Optional. Text. Required when you run subscriber.addToForm.
Allowed values: Text this field accepts. Leave it empty to omit it.

first_name
Official first_name for subscriber.addToForm.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

fields
Custom fields map for subscriber.addToForm.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

state
Subscriber state for addToForm. Typical: active or cancelled or bounced or complained.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

after
Cursor after for list operations.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

before
Cursor before for list operations.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

per_page
Page size for list operations. Example: 50.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

name
Tag name for tag.create.
Optional. Text. Required when you run tag.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

label
Custom field label for customField.create / customField.update.
Optional. Text. Required when you run customField.create.
Allowed values: Text this field accepts. Leave it empty to omit it.

custom_field_id
Custom field id path for update/delete.
Optional. Text. Required when you run customField.update or customField.delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Do not log emails, phones, or secrets.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. EXACT: Kit V4 verbs. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is form.list.
Allowed values: subscriber.addToForm (Subscriber AddToForm), subscriber.addToSequence (Subscriber AddToSequence), subscriber.tag.add (Subscriber Tag Add), subscriber.tag.remove (Subscriber Tag Remove), subscriber.listByForm (Subscriber ListByForm), subscriber.listBySequence (Subscriber ListBySequence), subscriber.listByTag (Subscriber ListByTag), form.list (Form List), sequence.list (Sequence List), tag.create (Tag Create), tag.list (Tag List), customField.create (CustomField Create), customField.list (CustomField List), customField.update (CustomField Update), customField.delete (CustomField Delete), or trigger.listen (Listen (Incoming)).

API key
Stored as api_key. Kit V4 API key (StudioQuack secret). Sent as X-Kit-Api-Key. Never log or place on input. Dashboard: https://app.kit.com/
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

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
