TUMBLR

What this node is for

Official Tumblr API v2 at https://api.tumblr.com/v2. Auth is StudioQuack secret
access_token (Bearer). No trigger, Tumblr documents no webhook API. Customer owns the
Tumblr app. Never log access_token.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.tumblr.com/v2. The Access token setting is sent as an
Authorization Bearer token. On success the output has status ok, the HTTP status, and
data with the parsed body. Leave optional fields blank when you are not using them. Keep
credentials in the settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

post_create

POST https://api.tumblr.com/v2/blog/{blog_identifier}/posts. Requires blog_identifier
and content. Path fields: blog_identifier. Body fields: content, layout, tags, and
state.

post_get

GET https://api.tumblr.com/v2/blog/{blog_identifier}/posts/{post_id}. Requires
blog_identifier and post_id. Path fields: blog_identifier and post_id.

blog_info

GET https://api.tumblr.com/v2/blog/{blog_identifier}/info. Requires blog_identifier.
Path fields: blog_identifier.

user_dashboard

GET https://api.tumblr.com/v2/user/dashboard. No input field is marked required. Query
fields: limit, offset, type, and since_id.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. No secrets. Example: {"blog_identifier":"example.tumblr.com"}.

operation

Overrides config operation when non-blank. Accepted values: post_create or post_get or
blog_info or user_dashboard. Optional.
Allowed values: post_create, post_get, blog_info, and user_dashboard.

blog_identifier

Path {blog_identifier}: hostname or UUID. Required for post_create, post_get, blog_info.
Optional here. Required for post_create, post_get, and blog_info.
Allowed values: text.

content

Official Tumblr Neue Post Format content blocks (list of {type, text, …}). Required on
post_create. Example: [{"type":"text","text":"Hello"}].
https://www.tumblr.com/docs/en/api/v2 Optional here. Required for post_create.
Allowed values: an object.

layout

post_create optional NPF layout array. Optional.
Allowed values: an object.

tags

Comma-separated tags for post_create. Example: news,update. Optional.
Allowed values: text.

state

post_create state. Accepted values: published or draft or queue or private. Example:
published. Optional.
Allowed values: published, draft, queue, and private.

post_id

post_get path {post_id}. Optional here. Required for post_get.
Allowed values: text.

limit

user_dashboard page size. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

offset

user_dashboard offset. Prefer before/after beyond the documented offset max. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

type

Dashboard post type filter. user_dashboard. Accepted values: text or quote or link or
answer or video or audio or photo or chat. Optional.
Allowed values: text, quote, link, answer, video, audio, photo, and chat.

since_id

Dashboard: return posts after this id. user_dashboard. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON including meta). Errors raise a workflow error for the error boundary
event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED);
secrets are redacted.

status

Exact 'ok' on HTTP 2xx. Tumblr may still put a non-200 meta.status in data. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON (meta, blog, post, or posts). Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: post_create or
post_get or blog_info or user_dashboard. Required.
Allowed values: post_create, post_get, blog_info, and user_dashboard.
Default: blog_info.

Access token

Tumblr OAuth 2 access token (StudioQuack secret). Sent as Authorization: Bearer. Never
log or place on INPUT. Empty → no HTTP. Store this as a credential. Do not send it on
the input. Required.
Allowed values: a secret.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON including meta). Errors raise a workflow error for the
error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
