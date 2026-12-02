Ghost

What this node is for

Official Ghost Admin API. Auth Authorization: Ghost {jwt} (https://ghost.org/docs/admin-api/), paste a short-lived Admin JWT, not the raw id:secret key. post_create / post_update take title/html/status/tags nested into posts[0] via mapped fields. extra headers send Accept-Version: v6.0.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting admin_api_key is sent in the Authorization header with the prefix Ghost. The service address starts at https://{site_host}/ghost/api/admin. Every call also sends Accept-Version set to v6.0. Ghost's Admin API expects Authorization Ghost and a short-lived admin JWT. This node does not turn the raw id and secret Admin key into that JWT. Paste the JWT.

The calls you can run

post_create
Post create. Method POST. Path /posts/. The call requires title. Query fields: source. Body fields: posts, title, html, status, and tags.

post_get
Post get. Method GET. Path /posts/{post_id}/. The call requires post_id. Query fields: include and formats.

post_list
Post list. Method GET. Path /posts/. Query fields: limit, page, include, filter, and order.

post_update
Post update. Method PUT. Path /posts/{post_id}/. The call requires post_id and title. Query fields: source. Body fields: posts, title, html, status, and tags.

post_delete
Post delete. Method DELETE. Path /posts/{post_id}/. The call requires post_id.

content_get
Content get. Method GET. Path /posts/{post_id}/. The call requires post_id. Query fields: include, formats, and content_api_key.

content_list
Content list. Method GET. Path /posts/. Query fields: limit, page, include, filter, order, and content_api_key.

Input port: input

This port is required. Send one object. Per-operation fields. Writes send the request body posts (Ghost envelope {posts:[{…}]}). Path {post_id}. Do not put admin_api_key here. Example: {"operation":"post_list","limit":15}.

operation
Overrides config operation. Accepted values: post_create, post_get, post_list, post_update, post_delete, content_get, content_list.
Optional.
Allowed values: post_create, post_get, post_list, post_update, post_delete, content_get, or content_list. Default is post_create.

site_host
Ghost site hostname only (no scheme). Interpolated as https://{site_host}/ghost/api/…. Example: example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

content_api_key
Ghost Content API key sent as query key= on content_get/content_list. Example: abc123contentkey.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

post_id
Path {post_id} for get/update/delete and content_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

posts
One post object escape hatch merged into posts[0]. Named title/html/status/tags win. Example: {"title":"Hi","html":" Hi ","status":"draft"}.
Optional.
Allowed values: an object. Default is an empty object.

source
Admin write query source. Send html when using the html field (Ghost default is lexical). Example: html.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Browse page size. Ghost default 15; cap 100.
Optional.
Allowed values: a number. Default is 0.

page
Browse page (default 1).
Optional.
Allowed values: a number. Default is 0.

include
E.g. tags,authors.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

filter
Ghost filter string, e.g. status:published.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

order
E.g. published_at desc.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

formats
E.g. html,lexical on get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

title
Post_create / post_update title. Wired to posts[0].title. Required. Example: Hello world.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

html
Post_create / post_update HTML. Wired to posts[0].html. Set query source=html (Ghost lexical is default).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

status
Post_create / post_update status. Wired to posts[0].status.  Example: draft.
Optional.
Allowed values: draft, published, or scheduled. Leave it empty when you do not need it.

tags
Post_create / post_update tags. Wired to posts[0].tags. Official [{name}] or [{slug}]. Example: [{"name":"News"}].
Optional.
Allowed values: a list. Default is an empty list.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (Ghost JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Ghost JSON { posts, meta }.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation. Accepted values: post_create, post_get, post_list, post_update, post_delete, content_get, content_list. content_ are Admin GET /posts/ (not Content API).
Required.
Allowed values: post_create, post_get, post_list, post_update, post_delete, content_get, or content_list. Default is post_create.

Admin JWT
Short-lived Ghost Admin JWT (not the raw id:secret key). Sent as Authorization: Ghost {jwt} (official Admin API). the engine cannot mint HS256 Admin tokens. StudioQuack secret only. Never log or place on INPUT.
Required.
Allowed values: the secret value.

Site Host
Ghost site hostname only (no scheme). Admin API at https://{site_host}/ghost/api/admin. Example: example.com.
Required.
Allowed values: any text.

Content API Key
Content API key for content_get/content_list (?key=). StudioQuack secret. Never log.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 30.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
