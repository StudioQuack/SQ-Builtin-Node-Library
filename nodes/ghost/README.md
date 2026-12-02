GHOST

What this node is for
This node uses the official Ghost Admin API. Auth Authorization: Ghost {jwt}
(https://ghost.org/docs/admin-api/) .

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is filled from your
settings. The pattern is https://site host/ghost/api/admin. The node sends Admin JWT in the
Authorization header, after Ghost. Every call also sends Accept-Version set to v6.0. A
successful call returns status ok, the HTTP status, and the provider body in data. The vendor
page says the admin key is an id and a secret. You sign a token that expires within 5 minutes,
then send Authorization Ghost plus that token. This node does not sign that token. Put the
finished token in Admin JWT. content_get and content_list go to the content API on the same
site, with the content key as the key query parameter. The operation setting text says those
calls stay on the Admin API. The call spec is what runs.

Operations

post_create
The node sends POST /posts/. Required: title.

post_get
The node sends GET /posts/post_id/. Required: post_id.

post_list
The node sends GET /posts/. No extra field is required.

post_update
The node sends PUT /posts/post_id/. Required: post_id, title.

post_delete
The node sends DELETE /posts/post_id/. Required: post_id.

content_get
The node sends GET /posts/post_id/. Required: post_id. The service address is filled from your
settings. The pattern is https://site host/ghost/api/content.

content_list
The node sends GET /posts/. No extra field is required. The service address is filled from your
settings. The pattern is https://site host/ghost/api/content.

Input port: input
This port is required. Send one object.

operation
Overrides config operation. Accepted values: post_create, post_get, post_list, post_update,
post_delete, content_get, content_list.
Optional. Text.
Allowed values: post_create, post_get, post_list, post_update, post_delete, content_get,
content_list.

site_host
Ghost site hostname only (no scheme). Interpolated as https://{site_host}/ghost/api/…. Example:
example.com. If you set this, it overrides the setting with the same name.
Optional. Text.

content_api_key
Ghost Content API key sent as query key= on content_get/content_list. Example: abc123contentkey.
Used by content_get, content_list. If you set this, it overrides the setting with the same name.
Optional. Text.

post_id
Path {post_id} for get/update/delete and content_get. Required for post_get, post_update,
post_delete, content_get.
Optional. Text.

posts
One post object escape hatch merged into posts[0]. Named title/html/status/tags win. Example:
{"title":"Hi","html":"Hi","status":"draft"}. Used by post_create, post_update.
Optional. An object.

source
Admin write query source. Send html when using the html field (Ghost default is lexical).
Example: html. Used by post_create, post_update.
Optional. Text.

limit
Browse page size. Ghost default 15; cap 100. Used by post_list, content_list.
Optional. A number.

page
Browse page (default 1). Used by post_list, content_list.
Optional. A number.

include
e.g. tags,authors. Used by post_get, post_list, content_get, content_list.
Optional. Text.

filter
Ghost filter string, e.g. status:published. Used by post_list, content_list.
Optional. Text.

order
e.g. published_at desc. Used by post_list, content_list.
Optional. Text.

formats
e.g. html,lexical on get. Used by post_get, content_get.
Optional. Text.

title
post_create / post_update title. Wired to posts[0].title. Required. Example: Hello world.
Required for post_create, post_update.
Optional. Text.

html
post_create / post_update HTML. Wired to posts[0].html. Set query source=html (Ghost lexical is
default). Used by post_create, post_update.
Optional. Text.

status
post_create / post_update status. Wired to posts[0].status. Accepted values: draft, published,
scheduled. Example: draft. Used by post_create, post_update.
Optional. Text.

tags
post_create / post_update tags. Wired to posts[0].tags. Official [{name}] or [{slug}]. Example:
[{"name":"News"}]. Used by post_create, post_update.
Optional. A list.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Ghost JSON { posts, meta }.
Optional. An object.

Settings

Operation
Default operation. Accepted values: post_create, post_get, post_list, post_update, post_delete,
content_get, content_list. content_any are Admin GET /posts/ (not Content API).
Required. A choice.
Allowed values: post_create, post_get, post_list, post_update, post_delete, content_get,
content_list.

Admin JWT
Short-lived Ghost Admin JWT (not the raw id:secret key). Sent as Authorization: Ghost {jwt}
(official Admin API). StudioQuack secret only. Never log or place on INPUT. Store this as a
secret. Do not send it on the input.
Required. A secret.

Site Host
Ghost site hostname only (no scheme). Admin API at https://{site_host}/ghost/api/admin. Example:
example.com. The input value overrides this when both are set.
Required. Text.

Content API Key
Content API key for content_get/content_list (?key=). StudioQuack secret. Never log. Store this
as a secret. Do not send it on the input. The input value overrides this when both are set.
Optional. A secret.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 30. Keep below the engine invoke
budget.
Optional. A number.
Default: 30.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
