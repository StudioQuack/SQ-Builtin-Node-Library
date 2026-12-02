DRIP

What this node is for
This node uses the official Drip REST API v2 at https://api.getdrip.com/v2. Personal API token
as HTTP Basic username (engine encodes {api_token}:{api_token} because the password side cannot
be empty). Drip REST API v2 . subscribers, tags, campaigns, workflows.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://api.getdrip.com/v2. The node signs in with HTTP basic authentication using Api Token. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out.

Operations

subscriber.upsert
Subscriber Upsert. The node sends POST /account_id/subscribers. Required: account_id, email.

subscriber.get
Subscriber Get. The node sends GET /account_id/subscribers/id_or_email. Required: account_id,
id_or_email.

subscriber.unsubscribe
Subscriber Unsubscribe. The node sends POST /account_id/subscribers/id_or_email/unsubscribe_all.
Required: account_id, id_or_email.

subscriber.delete
Subscriber Delete. The node sends DELETE /account_id/subscribers/id_or_email. Required:
account_id, id_or_email.

tag.apply
Tag Apply. The node sends POST /account_id/tags. Required: account_id, email, tag.

tag.remove
Tag Remove. The node sends DELETE /account_id/subscribers/id_or_email/tags/tag. Required:
account_id, id_or_email, tag.

event.record
Event Record. The node sends POST /account_id/events. Required: account_id, email, action.

campaign.subscribe
Campaign Subscribe. The node sends POST /account_id/campaigns/campaign_id/subscribers. Required:
account_id, campaign_id, email.

campaign.unsubscribe
Campaign Unsubscribe. The node sends POST /account_id/subscribers/id_or_email/remove. Required:
account_id, id_or_email.

workflow.activate
Workflow Activate. The node sends POST /account_id/workflows/workflow_id/activate. Required:
account_id, workflow_id.

trigger.listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: subscriber.upsert, subscriber.get,
subscriber.unsubscribe, subscriber.delete, tag.apply, tag.remove, event.record,
campaign.subscribe, campaign.unsubscribe, workflow.activate, trigger.listen.
Optional. Text.
Allowed values: subscriber.upsert (Subscriber Upsert), subscriber.get (Subscriber Get),
subscriber.unsubscribe (Subscriber Unsubscribe), subscriber.delete (Subscriber Delete),
tag.apply (Tag Apply), tag.remove (Tag Remove), event.record (Event Record), campaign.subscribe
(Campaign Subscribe), campaign.unsubscribe (Campaign Unsubscribe), workflow.activate (Workflow
Activate), trigger.listen (Listen (Incoming)).

account_id
Drip account id. Required in path; config default allowed. Required for subscriber.upsert,
subscriber.get, subscriber.unsubscribe, subscriber.delete, tag.apply, tag.remove, event.record,
campaign.subscribe, campaign.unsubscribe, workflow.activate. If you set this, it overrides the
setting with the same name.
Optional. Text.

id_or_email
Subscriber id or email (path-encoded). Minimize. Required for subscriber.get,
subscriber.unsubscribe, subscriber.delete, tag.remove, campaign.unsubscribe.
Optional. Text.

subscribers
One subscriber object escape hatch merged into subscribers[0] (subscriber.upsert /
campaign.subscribe). Named email/first_name/last_name win. Used by subscriber.upsert,
campaign.subscribe.
Optional. An object.

tags
tag.apply one {email,tag} object escape hatch merged into tags[0]. Named email/tag win. Used by
tag.apply.
Optional. An object.

tag
Tag name. tag.apply becomes tags[0].tag; tag.remove path {tag}. Required for tag.apply,
tag.remove.
Optional. Text.

events
event.record one {email,action,properties} object escape hatch merged into events[0]. Used by
event.record.
Optional. An object.

campaign_id
Email series campaign id (path or query for unsubscribe). Required for campaign.subscribe.
Optional. Text.

workflow_id
Workflow id for workflow.activate. Required for workflow.activate.
Optional. Text.

_empty
Sent with the call as empty. Used by subscriber.unsubscribe, campaign.unsubscribe,
workflow.activate.
Optional. Text.

email
Subscriber email. subscriber.upsert / campaign.subscribe becomes subscribers[0].email; tag.apply
becomes tags[0].email; event.record becomes events[0].email. Example: ada@example.com. Required
for subscriber.upsert, tag.apply, event.record, campaign.subscribe.
Optional. Text.

first_name
subscriber.upsert first_name. Wired to subscribers[0].first_name. Used by subscriber.upsert.
Optional. Text.

last_name
subscriber.upsert last_name. Wired to subscribers[0].last_name. Used by subscriber.upsert.
Optional. Text.

custom_fields
subscriber.upsert custom_fields object. Wired to subscribers[0].custom_fields. Used by
subscriber.upsert.
Optional. An object.

user_id
subscriber.upsert user_id. Wired to subscribers[0].user_id. Used by subscriber.upsert.
Optional. Text.

action
event.record action name. Wired to events[0].action. Example: Purchased. Required for
event.record.
Optional. Text.

properties
event.record properties object. Wired to events[0].properties. Used by event.record.
Optional. An object.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON. Log ids only . bodies may contain PII.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: subscriber.upsert,
subscriber.get, subscriber.unsubscribe, subscriber.delete, tag.apply, tag.remove, event.record,
campaign.subscribe, campaign.unsubscribe, workflow.activate, trigger.listen.
Required. A choice.
Allowed values: subscriber.upsert (Subscriber Upsert), subscriber.get (Subscriber Get),
subscriber.unsubscribe (Subscriber Unsubscribe), subscriber.delete (Subscriber Delete),
tag.apply (Tag Apply), tag.remove (Tag Remove), event.record (Event Record), campaign.subscribe
(Campaign Subscribe), campaign.unsubscribe (Campaign Unsubscribe), workflow.activate (Workflow
Activate), trigger.listen (Listen (Incoming)).

Api Token
Drip personal API token (Settings becomes User Info becomes API Token). HTTP Basic username.
Never log or place on INPUT. Store this as a secret. Do not send it on the input.
Required. A secret.

Account Id
Numeric Drip account id (path {account_id} on every call). Also accepted on INPUT. The input
value overrides this when both are set.
Required. Text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25. Keep below the engine invoke
budget.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
