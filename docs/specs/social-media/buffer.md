Buffer

What this node is for

Buffer GraphQL, organizations, channels, posts. Official Buffer GraphQL API at https://api.buffer.com. Docs: https://developers.buffer.com/guides/posts-and-scheduling.html.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.buffer.com. POST / with {query, variables}. post_create takes text, channelId, schedulingType, mode, dueAt (nested into variables.input). Bearer access_token. Buffer's posts and scheduling guide is a GraphQL API. Every call is a POST to the Buffer GraphQL endpoint. A successful HTTP status can still carry errors in the body.

The calls you can run

organization_list
Organization list. Method POST. Path /. Body fields: query, organizationId, channelId, text, schedulingType, mode, dueAt, first, and after. The body is sent as application/json.

channel_list
Channel list. Method POST. Path /. The call requires organizationId. Body fields: query, organizationId, channelId, text, schedulingType, mode, dueAt, first, and after. The body is sent as application/json.

post_create
Post create. Method POST. Path /. The call requires text and channelId. Body fields: query, organizationId, channelId, text, schedulingType, mode, dueAt, first, and after. The body is sent as application/json.

post_list
Post list. Method POST. Path /. Body fields: query, organizationId, channelId, text, schedulingType, mode, dueAt, first, and after. The body is sent as application/json.

Input port: input

This port is required. Send one object. GraphQL query plus purpose-oriented variables. post_create: text, channelId, schedulingType, mode. Do not put access_token here.

operation
Which GraphQL call this invoke represents. Accepted values: organization_list, channel_list, post_create, post_list. The HTTP path is always POST /. Example: post_create.
Optional.
Allowed values: organization_list, channel_list, post_create, or post_list. Leave it empty when you do not need it.

query
Official GraphQL document (body query). When empty, send a document that matches the operation (see README). Example: mutation($input: CreatePostInput!) { createPost(input: $input) {... on PostActionSuccess { post { id } }... on MutationError { message } } }.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

organizationId
Buffer organization id. channel_list / post_list: variables.input.organizationId. Example: org_123.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

channelId
Buffer channel id (connected social profile). post_create required variables.input.channelId. Example: channel_456.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

text
Post_create required post text (variables.input.text). Example: Hello from Buffer.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

schedulingType
Post_create variables.input.schedulingType. Official: automatic. Example: automatic.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

mode
Post_create variables.input.mode. Official examples: addToQueue, shareNow, customScheduled. Example: addToQueue.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

dueAt
Post_create variables.input.dueAt (ISO-8601 UTC) when mode is customScheduled. Example: 2026-11-01T15:00:00.000Z.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

first
Post_list variables.first (page size). Example: 20.
Optional.
Allowed values: a number. Default is 0.

after
Post_list variables.after (cursor).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (GraphQL JSON). HTTP 200 may still contain errors[]. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx. Inspect data.errors and MutationError unions.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider GraphQL JSON (data and/or errors).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: organization_list, channel_list, post_create, post_list. All four POST https://api.buffer.com with the INPUT JSON as the body.
Required.
Allowed values: organization_list, channel_list, post_create, or post_list. Default is channel_list.

Access token
Buffer personal API key or OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error. Also read data, because an HTTP success can still carry an error inside the body.
