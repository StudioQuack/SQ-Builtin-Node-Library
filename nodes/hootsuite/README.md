HOOTSUITE

What this node is for

This node schedules a Hootsuite message, lists messages, and reads analytics. The trigger operation receives an incoming webhook. Auth is StudioQuack secret access_token (Bearer). Supports com.hootsuite.messages.event.v1 webhooks.

How it works

The node calls https://platform.hootsuite.com/v1. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

message_schedule
Sends POST https://platform.hootsuite.com/v1/messages. You must send text and scheduledSendTime.

message_list
Sends GET https://platform.hootsuite.com/v1/messages. You must send startTime and endTime.

analytics_get
Sends POST https://platform.hootsuite.com/v1/analytics/posts. You must send filters.

trigger
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. No secrets. Example: {"text":"Hello","scheduledSendTime":"2026-08-21T15:00:00Z","socialProfileIds":["123"]}.

operation
Overrides config operation when non-blank. EXACT: message_schedule or message_list or analytics_get or trigger. trigger (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: message_schedule (Message Schedule), message_list (Message List), analytics_get (Analytics Get), or trigger (Trigger (Incoming)).

text
message_schedule body. Message text.
Optional. Text. Required when you run message_schedule.
Allowed values: Text this field accepts. Leave it empty to omit it.

scheduledSendTime
message_schedule body. UTC ISO-8601 ending in Z, at least 5 minutes ahead (videos: at least 15 minutes).
Optional. Text. Required when you run message_schedule.
Allowed values: Text this field accepts. Leave it empty to omit it.

socialProfileIds
message_schedule body. Array of Hootsuite profile ids (not socialNetworkId). Resolve via GET /v1/socialProfiles.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

startTime
message_list query. ISO-8601. Required with endTime. Window max 4 weeks.
Optional. Text. Required when you run message_list.
Allowed values: Text this field accepts. Leave it empty to omit it.

endTime
message_list query. ISO-8601. Not later than startTime + 4 weeks.
Optional. Text. Required when you run message_list.
Allowed values: Text this field accepts. Leave it empty to omit it.

filters
analytics_get body. Profile ids (max 10), reporting period (≤ 2 years), network type per Analytics docs.
Optional. Object. Required when you run analytics_get.
Allowed values: One object. Leave it empty to omit it.

limit
analytics_get body. Max 100.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

cursor
The cursor from the previous page. The node sends it in the JSON body for analytics_get. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

emailNotification
message_schedule emailNotification.
Optional. Yes or no.
Allowed values: Yes or no.

state
message_list state. EXACT: SCHEDULED or PENDING_APPROVAL or SENT or DELETED.
Optional. Text.
Allowed values: SCHEDULED or PENDING_APPROVAL or SENT or DELETED.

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
Provider JSON (messages envelope or analytics).
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. EXACT: message_schedule or message_list or analytics_get or trigger. Selecting trigger (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is message_list.
Allowed values: message_schedule (Message Schedule), message_list (Message List), analytics_get (Analytics Get), or trigger (Trigger (Incoming)).

Access token
Stored as access_token. Hootsuite OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on input. Empty then no HTTP. Refresh tokens are single-use, rotate out of band.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 30. Keep below the daemon invoke budget.
Optional. Number. Default is 30.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
