BUFFER

What this node is for

Official Buffer GraphQL API at https://api.buffer.com. Docs: https://developers.buffer.com/guides/posts-and-scheduling.html.

How it works

Use it for Buffer GraphQL. organizations, channels, posts. Calls go to https://api.buffer.com. The node sends an Authorization Bearer header using the access_token setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

organization_list
POST /. Also sends query, organizationId, channelId, text, schedulingType, mode, and 3 more. OrganizationId is sent as variables.input.organizationId. ChannelId is sent as variables.input.channelId. Text is sent as variables.input.text. SchedulingType is sent as variables.input.schedulingType. Mode is sent as variables.input.mode. DueAt is sent as variables.input.dueAt. First is sent as variables.first. After is sent as variables.after.

channel_list
POST /. Requires organizationId. Also sends query, channelId, text, schedulingType, mode, dueAt, first, and after. OrganizationId is sent as variables.input.organizationId. ChannelId is sent as variables.input.channelId. Text is sent as variables.input.text. SchedulingType is sent as variables.input.schedulingType. Mode is sent as variables.input.mode. DueAt is sent as variables.input.dueAt. First is sent as variables.first. After is sent as variables.after.

post_create
POST /. Requires text and channelId. Also sends query, organizationId, schedulingType, mode, dueAt, first, and after. OrganizationId is sent as variables.input.organizationId. ChannelId is sent as variables.input.channelId. Text is sent as variables.input.text. SchedulingType is sent as variables.input.schedulingType. Mode is sent as variables.input.mode. DueAt is sent as variables.input.dueAt. First is sent as variables.first. After is sent as variables.after.

post_list
POST /. Also sends query, organizationId, channelId, text, schedulingType, mode, and 3 more. OrganizationId is sent as variables.input.organizationId. ChannelId is sent as variables.input.channelId. Text is sent as variables.input.text. SchedulingType is sent as variables.input.schedulingType. Mode is sent as variables.input.mode. DueAt is sent as variables.input.dueAt. First is sent as variables.first. After is sent as variables.after.

Input port: input

This port is required. Send one object. GraphQL query plus purpose-oriented variables. post_create: text, channelId, schedulingType, mode.

operation
Which GraphQL call this invoke represents. EXACT: organization_list, channel_list, post_create, post_list. The HTTP path is always POST /.
Optional.
Allowed values: text.

query
Official GraphQL document (body query). When empty, send a document that matches the operation (see README). Example: mutation($input: CreatePostInput!) { createPost(input: $input) {...
Optional.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: text.

organizationId
Buffer organization id. channel_list / post_list: variables.input.organizationId. Example: org_123.
Optional on the form. Required for channel_list.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: text.

channelId
Buffer channel id (connected social profile). post_create required variables.input.channelId. Example: channel_456.
Optional on the form. Required for post_create.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: text.

text
post_create required post text (variables.input.text). Example: Hello from Buffer.
Optional on the form. Required for post_create.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: text.

schedulingType
post_create variables.input.schedulingType. Official: automatic. Example: automatic.
Optional.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: text.

mode
post_create variables.input.mode. Official examples: addToQueue, shareNow, customScheduled. Example: addToQueue.
Optional.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: text.

dueAt
post_create variables.input.dueAt (ISO-8601 UTC) when mode is customScheduled. Example: 2026-11-01T15:00:00.000Z.
Optional.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: text.

first
post_list variables.first (page size). Example: 20.
Optional.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: a number.

after
post_list variables.after (cursor).
Optional.
Also sent on organization_list, channel_list, post_create, and post_list.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data (GraphQL JSON). HTTP 200 may still contain errors[].

status
Exact 'ok' on HTTP 2xx. Inspect data.errors and MutationError unions.
Optional.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider GraphQL JSON (data and/or errors).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: organization_list, channel_list, post_create, post_list. All four POST https://api.buffer.com with the INPUT JSON as the body.
Required.
Default: channel_list.
Allowed values: organization_list, channel_list, post_create, post_list.

Access token
Buffer personal API key or OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
