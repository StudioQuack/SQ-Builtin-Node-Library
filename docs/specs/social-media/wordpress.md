WordPress

What this node is for

WordPress REST API wp/v2 (WP.com sites/{site}). Official WordPress REST API namespace wp/v2. Packaged WP.com baseUrl https://public-api.wordpress.com/wp/v2/sites/{site} (https://developer.wordpress.com/docs/api/getting-started/).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://public-api.wordpress.com/wp/v2/sites/{site}. HTTP Basic wp_username + application_password is the documented self-host auth (https://developer.wordpress.org/rest-api/), This node keeps the WordPress.com host. WordPress.com typically uses OAuth2 Bearer on public-api.wordpress.com. This node calls the WordPress.com REST API at public-api.wordpress.com and sends the access token as Authorization Bearer. The self-hosted WordPress REST handbook uses HTTP Basic and the site's own host. This node has no setting to replace the WordPress.com host. It still requires a username and an application password on the form.

The calls you can run

post_create
Post create. Method POST. Path /posts. The call requires title. Body fields: title, content, excerpt, status, slug, author, featured_media, categories, tags, and comment_status.

post_get
Post get. Method GET. Path /posts/{post_id}. The call requires post_id. Query fields: context and password.

post_list
Post list. Method GET. Path /posts. Query fields: per_page, page, search, status, after, modified_after, author, order, orderby, and slug.

post_update
Post update. Method POST. Path /posts/{post_id}. The call requires post_id. Body fields: title, content, excerpt, status, slug, author, featured_media, categories, tags, and comment_status.

page_create
Page create. Method POST. Path /pages. The call requires title. Body fields: title, content, excerpt, status, slug, author, featured_media, parent, and comment_status.

page_get
Page get. Method GET. Path /pages/{page_id}. The call requires page_id. Query fields: context and password.

page_list
Page list. Method GET. Path /pages. Query fields: per_page, page, search, status, after, modified_after, author, order, orderby, and slug.

page_update
Page update. Method POST. Path /pages/{page_id}. The call requires page_id. Body fields: title, content, excerpt, status, slug, author, featured_media, parent, and comment_status.

user_create
User create. Method POST. Path /users. The call requires username, email, and password. Body fields: username, email, password, name, and roles.

user_get
User get. Method GET. Path /users/{user_id}. The call requires user_id. Query fields: context.

user_list
User list. Method GET. Path /users. Query fields: per_page, page, search, and roles.

user_update
User update. Method POST. Path /users/{user_id}. The call requires user_id. Body fields: email, name, password, and roles.

trigger
Trigger. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Path vars post_id, page_id, user_id. Do not put application_password here. Example: {"operation":"post_list","per_page":10,"page":1}.

operation
Overrides config operation. Accepted values: post_create, post_get, post_list, post_update, page_create, page_get, page_list, page_update, user_create, user_get, user_list, user_update, trigger.
Optional.
Allowed values: post_create, post_get, post_list, post_update, page_create, page_get, page_list, page_update, user_create, user_get, user_list, user_update, or trigger. Default is post_create.

access_token
WordPress.com OAuth2 Bearer access token for public-api.wordpress.com. Example: ya29.….
Optional.
Allowed values: any text. Leave it empty when you do not need it.

post_id
Path {post_id} for post_get / post_update.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

page_id
Path {page_id} for page_get / page_update.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

user_id
Path {user_id} for user_get / user_update.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

title
Post/page title (string or {raw}). Required on post_create / page_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

content
Official WP REST content (HTML or {raw,rendered}). post_create/update and page_create/update. Example: Hello. https://developer.wordpress.org/rest-api/reference/posts/
Optional.
Allowed values: any text. Leave it empty when you do not need it.

excerpt
Excerpt.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

status
WP status.  create/update/list.
Optional.
Allowed values: publish, future, draft, pending, or private. Leave it empty when you do not need it.

slug
Slug (write or list filter).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

author
Author user id.
Optional.
Allowed values: a number. Default is 0.

featured_media
Media attachment id.
Optional.
Allowed values: a number. Default is 0.

categories
Category ids (posts).
Optional.
Allowed values: a list. Default is an empty list.

tags
Tag ids (posts).
Optional.
Allowed values: a list. Default is an empty list.

parent
Parent page id (pages).
Optional.
Allowed values: a number. Default is 0.

comment_status
Open, closed.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

per_page
List page size. Core max 100.
Optional.
Allowed values: a number. Default is 0.

page
List page number (default 1).
Optional.
Allowed values: a number. Default is 0.

search
List search string (posts).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

context
View, edit, embed. edit needed for drafts/email.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

password
Password-protected content or new user password. Never log.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

username
WP REST username for user_create (login).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

email
Email for user_create / user_update. PII.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

name
Display name.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

roles
Role slugs. user_create default subscriber. Also user_list filter.
Optional.
Allowed values: a list. Default is an empty list.

after
Query-string parameter after for operations: post_list, page_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

modified_after
Query-string parameter modified_after for operations: post_list, page_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

order
Query-string parameter order for operations: post_list, page_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

orderby
Query-string parameter orderby for operations: post_list, page_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (WP JSON). trigger returns the workflow ingress message, not HTTP. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
WP REST JSON (post, page, user, or list).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation. Accepted values: post_create, post_get, post_list, post_update, page_create, page_get, page_list, page_update, user_create, user_get, user_list, user_update, trigger.
Required.
Allowed values: post_create, post_get, post_list, post_update, page_create, page_get, page_list, page_update, user_create, user_get, user_list, user_update, or trigger. Default is post_create.

WordPress username
HTTP Basic user (WP login). Paired with application_password.
Required.
Allowed values: any text.

Application password
WP Application Password (strip spaces). HTTP Basic secret. Users to Profile to Application Passwords. Never log or place on INPUT. HTTPS required on self-host.
Required.
Allowed values: the secret value.

site
WordPress.com site id or domain interpolated into /wp/v2/sites/{site}. Numeric ID recommended. Example: '241031857' or 'example.wordpress.com'. Self-host uses /wp-json/wp/v2 instead of this host.
Required.
Allowed values: any text.

Access Token
WordPress.com OAuth2 Bearer token (public-api.wordpress.com). Application passwords only exchange at /oauth2/token. Never log.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 30.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
