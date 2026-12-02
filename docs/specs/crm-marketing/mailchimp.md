MAILCHIMP

What this node is for

Official Mailchimp Marketing API 3.0 at https://{dc}.api.mailchimp.com/3.0/.
Authorization: Bearer {api_key}. Mandrill transactional is not this node.
subscriber_hash = MD5(lowercase email); pass the hash.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the API key on the Authorization header, with the prefix Bearer.

The vendor address starts from https://{dc}.api.mailchimp.com/3.0. Fill the braced name
from the matching setting. Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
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

member.create
Add member. The node calls POST
https://{dc}.api.mailchimp.com/3.0/lists/{list_id}/members. Text in braces is filled
from the setting or the input field with that name. Required: dc, list_id,
email_address, and status. The body also includes merge_fields, tags, language, and
ip_signup when those values are set.

member.get
Fetch member (subscriber_hash = MD5 of lowercase email). The node calls GET
https://{dc}.api.mailchimp.com/3.0/lists/{list_id}/members/{subscriber_hash}. Text in
braces is filled from the setting or the input field with that name. Required: dc,
list_id, and subscriber_hash.

member.list
Page members. The node calls GET
https://{dc}.api.mailchimp.com/3.0/lists/{list_id}/members. Text in braces is filled
from the setting or the input field with that name. Required: dc and list_id. The query
string includes count, offset, status, and fields.

member.update
Patch member. The node calls PATCH
https://{dc}.api.mailchimp.com/3.0/lists/{list_id}/members/{subscriber_hash}. Text in
braces is filled from the setting or the input field with that name. Required: dc,
list_id, and subscriber_hash. The body also includes email_address, status,
merge_fields, and language when those values are set.

member.delete
Archive/delete per API. The node calls DELETE
https://{dc}.api.mailchimp.com/3.0/lists/{list_id}/members/{subscriber_hash}. Text in
braces is filled from the setting or the input field with that name. Required: dc,
list_id, and subscriber_hash.

memberTag.add
Tags with status: active. The node calls POST
https://{dc}.api.mailchimp.com/3.0/lists/{list_id}/members/{subscriber_hash}/tags. Text
in braces is filled from the setting or the input field with that name. Required: dc,
list_id, subscriber_hash, and tags.

memberTag.remove
Same path, status: inactive. The node calls POST
https://{dc}.api.mailchimp.com/3.0/lists/{list_id}/members/{subscriber_hash}/tags. Text
in braces is filled from the setting or the input field with that name. Required: dc,
list_id, subscriber_hash, and tags.

list.group.list
Groups and interest categories. The node calls GET
https://{dc}.api.mailchimp.com/3.0/lists/{list_id}/interest-categories. Text in braces
is filled from the setting or the input field with that name. Required: dc and list_id.

campaign.get
Fetch campaign. The node calls GET
https://{dc}.api.mailchimp.com/3.0/campaigns/{campaign_id}. Text in braces is filled
from the setting or the input field with that name. Required: dc and campaign_id.

campaign.list
List campaigns. The node calls GET https://{dc}.api.mailchimp.com/3.0/campaigns. Text in
braces is filled from the setting or the input field with that name. Required: dc. The
query string includes count, offset, type, and status.

campaign.send
Send now (RSS follows schedule). The node calls POST
https://{dc}.api.mailchimp.com/3.0/campaigns/{campaign_id}/actions/send. Text in braces
is filled from the setting or the input field with that name. Required: dc and
campaign_id. The body also includes __omit when those values are set.

campaign.replicate
Duplicate. The node calls POST
https://{dc}.api.mailchimp.com/3.0/campaigns/{campaign_id}/actions/replicate. Text in
braces is filled from the setting or the input field with that name. Required: dc and
campaign_id. The body also includes __omit when those values are set.

campaign.resendNonOpeners
Shortcut to replicate/resend to common segments (non-openers, new subscribers). The node
calls POST
https://{dc}.api.mailchimp.com/3.0/campaigns/{campaign_id}/actions/create-resend. Text
in braces is filled from the setting or the input field with that name. Required: dc and
campaign_id. The body also includes __omit when those values are set.

campaign.delete
Delete. The node calls DELETE
https://{dc}.api.mailchimp.com/3.0/campaigns/{campaign_id}. Text in braces is filled
from the setting or the input field with that name. Required: dc and campaign_id.

campaign.create
Create campaign. The node calls POST https://{dc}.api.mailchimp.com/3.0/campaigns. Text
in braces is filled from the setting or the input field with that name. Required: dc and
type. The body also includes settings, recipients, list_id, subject_line, from_name,
reply_to, title, and template_id when those values are set. Placement: list_id is placed
at recipients.list_id, subject_line is placed at settings.subject_line, from_name is
placed at settings.from_name, reply_to is placed at settings.reply_to, title is placed
at settings.title, and template_id is placed at settings.template_id.

template.list
List templates. The node calls GET https://{dc}.api.mailchimp.com/3.0/templates. Text in
braces is filled from the setting or the input field with that name. Required: dc. The
query string includes count, offset, and type.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put api_key here. dc and list_id required for member ops.
subscriber_hash is MD5 of lowercase email.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: member.create (Member Create), member.get (Member Get), member.list
(Member List), member.update (Member Update), member.delete (Member Delete),
memberTag.add (MemberTag Add), memberTag.remove (MemberTag Remove), list.group.list
(List Group List), campaign.get (Campaign Get), campaign.list (Campaign List),
campaign.send (Campaign Send), campaign.replicate (Campaign Replicate),
campaign.resendNonOpeners (Campaign ResendNonOpeners), campaign.delete (Campaign
Delete), campaign.create (Campaign Create), template.list (Template List),
trigger.listen (Listen (Incoming)). Default is member.create.

dc
Mailchimp data center from the API key suffix. Path {dc}.api.mailchimp.com. Also config.
Example: us21. All HTTP operations. Required for member.create, member.get, member.list,
member.update, member.delete, memberTag.add, memberTag.remove, list.group.list,
campaign.get, campaign.list, campaign.send, campaign.replicate,
campaign.resendNonOpeners, campaign.delete, campaign.create, and template.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list_id
Audience list id. Path for member operations ; campaign.create wires it to
recipients.list_id. Example: a1b2c3d4e5. Required for member.create, member.get,
member.list, member.update, member.delete, memberTag.add, memberTag.remove, and
list.group.list. On campaign.create the node places it at recipients.list_id.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

subscriber_hash
MD5 of the lowercase email. Path for member.get/update/delete/tags. Required for
member.get, member.update, member.delete, memberTag.add, and memberTag.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email_address
Member email for member.create and member.update. Example: ada@example.com. Required for
member.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
Member status. member.create required; also member.list filter and member.update.
Required for member.create.
Optional. The value is text.
Allowed values: subscribed, pending, unsubscribed, cleaned. Leave it empty to omit it.

merge_fields
Merge-field map (FNAME, LNAME,.) for member.create and member.update. Used when the
operation is member.create and member.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

tags
Tags for member.create (strings) or memberTag.add/remove ([{name, status}]). Required
for memberTag.add and memberTag.remove.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

language
ISO language for member.create and member.update. Example: en. Used when the operation
is member.create and member.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ip_signup
Signup IP for member.create. Official ip_signup. Used when the operation is
member.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

count
Page size for member.list, campaign.list, template.list. Example: 50. Used when the
operation is member.list, campaign.list, and template.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

offset
Offset for list operations. Example: 0. Used when the operation is member.list,
campaign.list, and template.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

fields
Comma-separated response fields for member.list. Used when the operation is member.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

campaign_id
Campaign id for get/send/replicate/resend/delete. Required for campaign.get,
campaign.send, campaign.replicate, campaign.resendNonOpeners, and campaign.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
Campaign type for campaign.create and campaign.list. Example: regular. Required for
campaign.create.
Optional. The value is text.
Allowed values: regular, plaintext, absplit, rss, variate. Leave it empty to omit it.

recipients
Campaign recipients envelope escape hatch for campaign.create. Purpose field list_id
merges as recipients.list_id via bodyMap. Example:
{"segment_opts":{"saved_segment_id":1}}. Used when the operation is campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

settings
Campaign settings envelope escape hatch for campaign.create. Purpose fields
subject_line/from_name/reply_to/title/template_id merge as settings operations via
bodyMap. Example: {"auto_footer":true}. Used when the operation is campaign.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

subject_line
Campaign subject. Wired to settings.subject_line on campaign.create. Used when the
operation is campaign.create. On campaign.create the node places it at
settings.subject_line.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

from_name
From name. Wired to settings.from_name on campaign.create. Used when the operation is
campaign.create. On campaign.create the node places it at settings.from_name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

reply_to
Reply-To address. Wired to settings.reply_to on campaign.create. Used when the operation
is campaign.create. On campaign.create the node places it at settings.reply_to.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

title
Internal campaign title. Wired to settings.title on campaign.create. Used when the
operation is campaign.create. On campaign.create the node places it at settings.title.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

template_id
Template id. Wired to settings.template_id on campaign.create. Used when the operation
is campaign.create. On campaign.create the node places it at settings.template_id.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

__omit
Placeholder so action POSTs (campaign.send and replicate and resendNonOpeners) send an
empty JSON object. Leave blank. Used when the operation is campaign.send,
campaign.replicate, and campaign.resendNonOpeners.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
transactional. Filter. Campaign status. ok.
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
Allowed values: member.create (Member Create), member.get (Member Get), member.list
(Member List), member.update (Member Update), member.delete (Member Delete),
memberTag.add (MemberTag Add), memberTag.remove (MemberTag Remove), list.group.list
(List Group List), campaign.get (Campaign Get), campaign.list (Campaign List),
campaign.send (Campaign Send), campaign.replicate (Campaign Replicate),
campaign.resendNonOpeners (Campaign ResendNonOpeners), campaign.delete (Campaign
Delete), campaign.create (Campaign Create), template.list (Template List),
trigger.listen (Listen (Incoming)). Default is member.get.

API key
Stored as api_key. Marketing API key, form key-usX. Sent as Authorization: Bearer
{api_key}. Do not put it on the input. Not a Mandrill key. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Data center
Stored as dc. Host prefix us1.usX matching the API key suffix. Required for every call.
Required. The value is text.
Allowed values: text. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 30.
Provider cap 120 s.
Optional. The value is a number.
Allowed values: a number. Default is 30.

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
