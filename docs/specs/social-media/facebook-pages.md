Facebook Pages

What this node is for

Facebook Pages, Graph API v26.0. Official Meta Graph API v26.0 for a Facebook Page on https://graph.facebook.com/v26.0. Instagram stays on the Instagram node.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting page_access_token is sent as Authorization Bearer. The service address starts at https://graph.facebook.com/v26.0. Do not scrape facebook.com. Customer owns the Meta app. Meta's current Page feed samples call Graph v27.0 and document a maximum of 100 posts on a feed read. This node calls Graph v26.0 and sends the limit you set. The stored published value is false, so the post stays unpublished until you set published to yes. Meta publishes immediately when published is omitted.

The calls you can run

graph_get
Graph Get. Method GET. Path /{path}. The call requires path.

page_post_create
Page Post Create. Method POST. Path /{page_id}/feed. The call requires page_id. Body fields: message, link, published, and scheduled_publish_time.

page_feed_get
Page Feed Get. Method GET. Path /{page_id}/feed. The call requires page_id. Query fields: limit.

insights_get
Insights Get. Method GET. Path /{page_id}/insights. The call requires page_id and metric. Query fields: metric, period, since, and until.

lead_list
Lead List. Method GET. Path /{page_id}/leadgen_forms. The call requires page_id.

graph_post
Graph Post. Method POST. Path /{path}. The call requires path. Body fields: message and link.

graph_delete
Graph Delete. Method DELETE. Path /{object_id}. The call requires object_id.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put page_access_token here. Example: {"operation":"page_post_create","page_id":"123","message":"Hello"}.

operation
When this is not empty, it overrides the setting. Accepted values: graph_get, page_post_create, page_feed_get, insights_get, lead_list, graph_post, graph_delete, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: graph_get (Graph Get), page_post_create (Page Post Create), page_feed_get (Page Feed Get), insights_get (Insights Get), lead_list (Lead List), graph_post (Graph Post), graph_delete (Graph Delete), or trigger (Trigger (Incoming)). Default is graph_get.

path
Graph_get / graph_post path after version. No scheme/host. Slash in the value is URL-encoded, prefer a single object id, or use page_ ops for /feed edges.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

page_id
Path {page_id} for page_post_create, page_feed_get, insights_get, lead_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

message
Page post text for page_post_create / graph_post. Official message.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

link
Page_post_create / graph_post URL. Graph must be able to fetch it.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Page_feed_get query limit (Graph paging).
Optional.
Allowed values: a number. Default is 0.

metric
Insights_get comma-separated metrics valid on v26.0. Do not send metrics Meta removed after 2026-06-15.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

period
Insights_get period: day, week, days_28, lifetime as documented.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

object_id
Graph_delete path {object_id}. Page-owned object the token may delete.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

published
Page_post_create published. false = draft / unpublished.
Optional.
Allowed values: yes or no. Default is no.

scheduled_publish_time
Page_post_create unix timestamp when scheduling.
Optional.
Allowed values: a number. Default is 0.

since
Insights_get since unix or YYYY-MM-DD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

until
Insights_get until unix or YYYY-MM-DD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. Lead payloads are PII, do not log data. Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (feed, insights, forms, or Graph object). May contain lead PII, do not log.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values listed in options. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key) and provider verification fields (app_secret, verify_token), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: graph_get (Graph Get), page_post_create (Page Post Create), page_feed_get (Page Feed Get), insights_get (Insights Get), lead_list (Lead List), graph_post (Graph Post), graph_delete (Graph Delete), or trigger (Trigger (Incoming)). Default is page_post_create.

Page access token
Facebook Page access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

page_id
Default Page id when INPUT page_id is empty.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25. Example: 25.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

Meta App Secret
Meta App Secret for constant-time X-Hub-Signature-256 HMAC-SHA256 verification. Never logged.
Optional. The form shows this when the operation is trigger.
Allowed values: the secret value. Leave it empty when you do not need it.

Webhook Verify Token
Shared verify token checked during Meta GET hub.mode=subscribe handshake. Never logged.
Optional. The form shows this when the operation is trigger.
Allowed values: the secret value. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
