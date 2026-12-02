MAILCHIMP

What this node is for

Use Mailchimp for Marketing API 3.0, audiences, tags, campaigns (not Mandrill). Authorization:
Bearer {api_key}.

How it works

Mandrill transactional is not this node. Consent required before status=subscribed. The node
sends api_key on the Authorization header, using the prefix Bearer. You set the service address
on the node. The catalog leaves the host blank or fills it from settings. Choose the operation
in settings, or send operation on the input to override it for one run. Fill the fields that
operation needs. Secrets stay in settings. Do not put them on the input. The listen operation is
different. The node waits for the vendor to call in, and that callback starts the workflow. Set
the webhook key for that mode.

Operations

member.create
The call is POST /lists/{list_id}/members. Required on this operation: dc, list_id,
email_address, status. Body fields: email_address, status, merge_fields, tags, language,
ip_signup.

member.get
The call is GET /lists/{list_id}/members/{subscriber_hash}. Required on this operation: dc,
list_id, subscriber_hash.

member.list
The call is GET /lists/{list_id}/members. Required on this operation: dc, list_id. Query fields:
count, offset, status, fields.

member.update
The call is PATCH /lists/{list_id}/members/{subscriber_hash}. Required on this operation: dc,
list_id, subscriber_hash. Body fields: email_address, status, merge_fields, language.

member.delete
The call is DELETE /lists/{list_id}/members/{subscriber_hash}. Required on this operation: dc,
list_id, subscriber_hash.

memberTag.add
The call is POST /lists/{list_id}/members/{subscriber_hash}/tags. Required on this operation:
dc, list_id, subscriber_hash, tags. Body fields: tags.

memberTag.remove
The call is POST /lists/{list_id}/members/{subscriber_hash}/tags. Required on this operation:
dc, list_id, subscriber_hash, tags. Body fields: tags.

list.group.list
The call is GET /lists/{list_id}/interest-categories. Required on this operation: dc, list_id.

campaign.get
The call is GET /campaigns/{campaign_id}. Required on this operation: dc, campaign_id.

campaign.list
The call is GET /campaigns. Required on this operation: dc. Query fields: count, offset, type,
status.

campaign.send
The call is POST /campaigns/{campaign_id}/actions/send. Required on this operation: dc,
campaign_id. Body fields: __omit.

campaign.replicate
The call is POST /campaigns/{campaign_id}/actions/replicate. Required on this operation: dc,
campaign_id. Body fields: __omit.

campaign.resendNonOpeners
The call is POST /campaigns/{campaign_id}/actions/create-resend. Required on this operation: dc,
campaign_id. Body fields: __omit.

campaign.delete
The call is DELETE /campaigns/{campaign_id}. Required on this operation: dc, campaign_id.

campaign.create
The call is POST /campaigns. Required on this operation: dc, type. Body fields: settings,
recipients, type, list_id, subject_line, from_name, reply_to, title, template_id.

template.list
The call is GET /templates. Required on this operation: dc. Query fields: count, offset, type.

trigger.listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put api_key here. dc and
list_id required for member ops. subscriber_hash is MD5 of lowercase email. Example:
{"operation":"member.list","list_id":"abc"}.

operation
Overrides settings. EXACT Marketing API verbs including trigger.listen. trigger.listen (:listen
role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks
the canvas input port).
Optional. Text. The stored default is member.create.
Allowed values: text, as described above.

dc
Mailchimp data center from the API key suffix. Path {dc}.api.mailchimp.com. Also settings.
Example: us21. All HTTP operations.
Optional. Text.
Allowed values: text, as described above.

list_id
Audience list id. Path for member.; campaign.create wires it to recipients.list_id. Example:
a1b2c3d4e5.
Optional. Text.
Allowed values: text, as described above.

subscriber_hash
MD5 of the lowercase email. Path for member.get/update/delete/tags.
Optional. Text.
Allowed values: text, as described above.

email_address
Member email for member.create / member.update. Example: ada@example.com.
Optional. Text.
Allowed values: text, as described above.

status
Member status. Accepted values: subscribed or pending or unsubscribed or cleaned. member.create
required; also member.list filter and member.update.
Optional. Text.
Allowed values: subscribed or pending or unsubscribed or cleaned.

merge_fields
Merge-field map (FNAME, LNAME, …) for member.create / member.update.
Optional. An object.
Allowed values: an object, as described above.

tags
Tags for member.create (strings) or memberTag.add/remove ([{name, status}]).
Optional. A list.
Allowed values: a list, as described above.

language
ISO language for member.create / member.update. Example: en.
Optional. Text.
Allowed values: text, as described above.

ip_signup
Signup IP for member.create. Official ip_signup.
Optional. Text.
Allowed values: text, as described above.

count
Page size for member.list, campaign.list, template.list. Example: 50.
Optional. A number.
Allowed values: a number, as described above.

offset
Offset for list operations. Example: 0.
Optional. A number.
Allowed values: a number, as described above.

fields
Comma-separated response fields for member.list.
Optional. Text.
Allowed values: text, as described above.

campaign_id
Campaign id for get/send/replicate/resend/delete.
Optional. Text.
Allowed values: text, as described above.

type
Campaign type for campaign.create / campaign.list. Accepted values: regular or plaintext or
absplit or rss or variate. Example: regular.
Optional. Text.
Allowed values: regular or plaintext or absplit or rss or variate.

recipients
Campaign recipients envelope escape hatch for campaign.create. Purpose field list_id merges as
recipients.list_id via the mapped body. Example: {"segment_opts":{"saved_segment_id":1}}.
Optional. An object.
Allowed values: an object, as described above.

settings
Campaign settings envelope escape hatch for campaign.create. Purpose fields
subject_line/from_name/reply_to/title/template_id merge as settings. Example:
{"auto_footer":true}.
Optional. An object.
Allowed values: an object, as described above.

subject_line
Campaign subject. Wired to settings.subject_line on campaign.create.
Optional. Text.
Allowed values: text, as described above.

from_name
From name. Wired to settings.from_name on campaign.create.
Optional. Text.
Allowed values: text, as described above.

reply_to
Reply-To address. Wired to settings.reply_to on campaign.create.
Optional. Text.
Allowed values: text, as described above.

title
Internal campaign title. Wired to settings.title on campaign.create.
Optional. Text.
Allowed values: text, as described above.

template_id
Template id. Wired to settings.template_id on campaign.create.
Optional. A number.
Allowed values: a number, as described above.

__omit
Placeholder so action POSTs (campaign.send / replicate / resendNonOpeners) send an empty JSON
object. Leave blank.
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
The stored name is operation. Default operation when input.operation is blank. EXACT Marketing
API verbs. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks
the canvas input port, and starts the workflow when a webhook arrives or Activity MESSAGE
Boundary Event.
Required. A choice. The stored default is member.get.
Allowed values: member.create (Member Create), member.get (Member Get), member.list (Member
List), member.update (Member Update), member.delete (Member Delete), memberTag.add (MemberTag
Add), memberTag.remove (MemberTag Remove), list.group.list (List Group List), campaign.get
(Campaign Get), campaign.list (Campaign List), campaign.send (Campaign Send), campaign.replicate
(Campaign Replicate), campaign.resendNonOpeners (Campaign ResendNonOpeners), campaign.delete
(Campaign Delete), campaign.create (Campaign Create), template.list (Template List),
trigger.listen (Listen (Incoming)).

API key
The stored name is api_key. Marketing API key (a secret stored on the node), form key-usX. Sent
as Authorization: Bearer {api_key}. Never log or place on input. Not a Mandrill key.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Data center
The stored name is dc. Host prefix us1…usX matching the API key suffix. Required for every call.
Required. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Provider cap 120 s.
Optional. A number. The stored default is 30.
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
