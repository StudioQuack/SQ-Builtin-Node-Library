FACEBOOK PAGES

What this node is for
This node uses the official Meta Graph API v26.0 for a Facebook Page on
https://graph.facebook.com/v26.0. Page feed publish/list, insights, Lead Ads form list, generic
Page-scoped GET/POST/DELETE. Facebook Pages . Graph API v26.0.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://graph.facebook.com/v26.0. The node sends Page access token in the Authorization header,
after Bearer. A successful call returns status ok, the HTTP status, and the provider body in
data. Listen or trigger operations wait for an incoming event instead of calling out. The
provider signs the body. The node checks the signature in the x-hub-signature-256 header. The
provider first sends a challenge that this node answers. The Pages API uses a Page access token.
Creating a post is POST /page-id/feed with a message. Reading comments and insights needs the
matching page permission. This node runs only the operations in its definition.

Operations

graph_get
The node sends GET /path. Required: path.

page_post_create
The node sends POST /page_id/feed. Required: page_id.

page_feed_get
The node sends GET /page_id/feed. Required: page_id.

insights_get
The node sends GET /page_id/insights. Required: page_id, metric.

lead_list
The node sends GET /page_id/leadgen_forms. Required: page_id.

graph_post
The node sends POST /path. Required: path.

graph_delete
The node sends DELETE /object_id. Required: object_id.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: graph_get, page_post_create,
page_feed_get, insights_get, lead_list, graph_post, graph_delete, trigger.
Optional. Text.
Allowed values: graph_get (Graph Get), page_post_create (Page Post Create), page_feed_get (Page
Feed Get), insights_get (Insights Get), lead_list (Lead List), graph_post (Graph Post),
graph_delete (Graph Delete), trigger (Trigger (Incoming)).

path
graph_get / graph_post path after version. No scheme/host. Slash in the value is URL-encoded .
prefer a single object id, or use page_any ops for /feed edges. Required for graph_get,
graph_post.
Optional. Text.

page_id
Path {page_id} for page_post_create, page_feed_get, insights_get, lead_list. Required for
page_post_create, page_feed_get, insights_get, lead_list. If you set this, it overrides the
setting with the same name.
Optional. Text.

message
Page post text for page_post_create / graph_post. Official message. Used by page_post_create,
graph_post.
Optional. Text.

link
page_post_create / graph_post URL. Graph must be able to fetch it. Used by page_post_create,
graph_post.
Optional. Text.

limit
page_feed_get query limit (Graph paging). Used by page_feed_get.
Optional. A number.

metric
insights_get comma-separated metrics valid on v26.0. Do not send metrics Meta removed after
2026-06-15. Required for insights_get.
Optional. Text.

period
insights_get period: day, week, days_28, lifetime as documented. Used by insights_get.
Optional. Text.

object_id
graph_delete path {object_id}. Page-owned object the token may delete. Required for
graph_delete.
Optional. Text.

published
page_post_create published. false = draft / unpublished. Used by page_post_create.
Optional. Yes or no.

scheduled_publish_time
page_post_create unix timestamp when scheduling. Used by page_post_create.
Optional. A number.

since
insights_get since unix or YYYY-MM-DD. Used by insights_get.
Optional. Text.

until
insights_get until unix or YYYY-MM-DD. Used by insights_get.
Optional. Text.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON (feed, insights, forms, or Graph object). May contain lead PII . do not log.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values listed in options.
Required. A choice.
Allowed values: graph_get (Graph Get), page_post_create (Page Post Create), page_feed_get (Page
Feed Get), insights_get (Insights Get), lead_list (Lead List), graph_post (Graph Post),
graph_delete (Graph Delete), trigger (Trigger (Incoming)).

Page access token
Facebook Page access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or
place on INPUT. Empty becomes no HTTP. Store this as a secret. Do not send it on the input.
Required. A secret.

page_id
Default Page id when INPUT page_id is empty. The input value overrides this when both are set.
Optional. Text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25. Example: 25.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.

Meta App Secret
Meta App Secret for constant-time X-Hub-Signature-256 HMAC-SHA256 verification. Never logged.
Store this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is trigger.

Webhook Verify Token
Shared verify token checked during Meta GET hub.mode=subscribe handshake. Never logged. Store
this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is trigger.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
