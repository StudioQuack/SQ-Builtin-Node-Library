Tumblr

What this node is for

Tumblr API v2, NPF posts, blog info, dashboard. Official Tumblr API v2 at https://api.tumblr.com/v2. the engine: POST /blog/{blog_identifier}/posts, GET /blog/{blog_identifier}/posts/{post_id}, GET /blog/{blog_identifier}/info, GET /user/dashboard. No trigger, Tumblr documents no webhook API.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.tumblr.com/v2. Customer owns the Tumblr app.

The calls you can run

post_create
Post create. Method POST. Path /blog/{blog_identifier}/posts. The call requires blog_identifier and content. Body fields: content, layout, tags, and state.

post_get
Post get. Method GET. Path /blog/{blog_identifier}/posts/{post_id}. The call requires blog_identifier and post_id.

blog_info
Blog info. Method GET. Path /blog/{blog_identifier}/info. The call requires blog_identifier.

user_dashboard
User dashboard. Method GET. Path /user/dashboard. Query fields: limit, offset, type, and since_id.

Input port: input

This port is required. Send one object. Per-operation fields. No secrets. Example: {"blog_identifier":"example.tumblr.com"}.

operation
When this is not empty, it overrides the setting. Accepted values: post_create, post_get, blog_info, user_dashboard.
Optional.
Allowed values: post_create, post_get, blog_info, or user_dashboard. Default is post_create.

blog_identifier
Path {blog_identifier}: hostname or UUID. Required for post_create, post_get, blog_info.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

content
Official Tumblr Neue Post Format content blocks (list of {type, text, …}). Required on post_create. Example: [{"type":"text","text":"Hello"}]. https://www.tumblr.com/docs/en/api/v2posts--create-a-new-blog-post-neue-post-format
Optional.
Allowed values: an object. Default is an empty object.

layout
Post_create optional NPF layout array.
Optional.
Allowed values: an object. Default is an empty object.

tags
Comma-separated tags for post_create. Example: news,update.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

state
Post_create state.  Example: published.
Optional.
Allowed values: published, draft, queue, or private. Leave it empty when you do not need it.

post_id
Post_get path {post_id}.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
User_dashboard page size.
Optional.
Allowed values: a number. Default is 0.

offset
User_dashboard offset. Prefer before/after beyond the documented offset max.
Optional.
Allowed values: a number. Default is 0.

type
Dashboard post type filter. user_dashboard.
Optional.
Allowed values: text, quote, link, answer, video, audio, photo, or chat. Leave it empty when you do not need it.

since_id
Dashboard: return posts after this id. user_dashboard.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON including meta). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx. Tumblr may still put a non-200 meta.status in data.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (meta, blog, post, or posts).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: post_create, post_get, blog_info, user_dashboard.
Required.
Allowed values: post_create, post_get, blog_info, or user_dashboard. Default is blog_info.

Access token
Tumblr OAuth 2 access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
