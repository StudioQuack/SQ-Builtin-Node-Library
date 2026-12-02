Hootsuite

What this node is for

Hootsuite REST, schedule, list, analytics. Official Hootsuite REST API 1.0 at https://platform.hootsuite.com/v1. the engine: POST /messages, GET /messages, POST /analytics/posts. Supports com.hootsuite.messages.event.v1 webhooks.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://platform.hootsuite.com/v1. Analytics needs Advanced Analytics and scope analytics:read. Customer owns the Developer Portal app.

The calls you can run

message_schedule
Message Schedule. Method POST. Path /messages. The call requires text and scheduledSendTime. Body fields: text, scheduledSendTime, socialProfileIds, and emailNotification.

message_list
Message List. Method GET. Path /messages. The call requires startTime and endTime. Query fields: startTime, endTime, state, and limit.

analytics_get
Analytics Get. Method POST. Path /analytics/posts. The call requires filters. Body fields: filters, limit, and cursor.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. No secrets. Example: {"text":"Hello","scheduledSendTime":"2026-08-21T15:00:00Z","socialProfileIds":["123"]}.

operation
When this is not empty, it overrides the setting. Accepted values: message_schedule, message_list, analytics_get, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: message_schedule (Message Schedule), message_list (Message List), analytics_get (Analytics Get), or trigger (Trigger (Incoming)). Default is message_schedule.

text
Message_schedule body. Message text.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

scheduledSendTime
Message_schedule body. UTC ISO-8601 ending in Z, at least 5 minutes ahead (videos: at least 15 minutes).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

socialProfileIds
Message_schedule body. Array of Hootsuite profile ids (not socialNetworkId). Resolve via GET /v1/socialProfiles.
Optional.
Allowed values: an object. Default is an empty object.

startTime
Message_list query. ISO-8601. Required with endTime. Window max 4 weeks.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

endTime
Message_list query. ISO-8601. Not later than startTime + 4 weeks.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

filters
Analytics_get body. Profile ids (max 10), reporting period (≤ 2 years), network type per Analytics docs.
Optional.
Allowed values: an object. Default is an empty object.

limit
Analytics_get body. Max 100.
Optional.
Allowed values: a number. Default is 0.

cursor
Analytics_get body pagination cursor.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

emailNotification
Message_schedule emailNotification.
Optional.
Allowed values: yes or no. Default is no.

state
Message_list state.
Optional.
Allowed values: SCHEDULED, PENDING_APPROVAL, SENT, or DELETED. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (messages envelope or analytics).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: message_schedule, message_list, analytics_get, trigger. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: message_schedule (Message Schedule), message_list (Message List), analytics_get (Analytics Get), or trigger (Trigger (Incoming)). Default is message_list.

Access token
Hootsuite OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP. Refresh tokens are single-use, rotate out of band.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 30.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
