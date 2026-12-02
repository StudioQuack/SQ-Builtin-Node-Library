WORDPRESS

What this node is for

Official WordPress REST API namespace wp/v2. Packaged WP.com baseUrl
https://public-api.wordpress.com/wp/v2/sites/{site}
(https://developer.wordpress.com/docs/api/getting-started. HTTP Basic wp_username +
application_password is the documented self-host auth
(https://developer.wordpress.org/rest-api/ self-host: set site unused and change base to
https://{origin}/wp-json/wp/v2. WordPress.com typically uses OAuth2 Bearer on
public-api.wordpress.com. Never log application_password.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://public-api.wordpress.com/wp/v2/sites/{site}. The Access Token setting
is sent as an Authorization Bearer token. On success the output has status ok, the HTTP
status, and data with the parsed body. Leave optional fields blank when you are not
using them. Keep credentials in the settings. A listen or trigger operation does not
call the vendor. The input port is not used. Set the webhook key. The event starts a
message event. The WordPress REST handbook describes the API on a site you host, and
application passwords use HTTP basic auth. This node is packaged for
https://public-api.wordpress.com/wp/v2/sites/{site} and sends a Bearer token. For a
self-hosted site, point the base at https://{origin}/wp-json/wp/v2. The packaged node
does not send application-password basic auth.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

post_create

POST https://public-api.wordpress.com/wp/v2/sites/{site}/posts. Requires title. Body
fields: title, content, excerpt, status, slug, author, featured_media, categories, tags,
and comment_status.

post_get

GET https://public-api.wordpress.com/wp/v2/sites/{site}/posts/{post_id}. Requires
post_id. Path fields: post_id. Query fields: context and password.

post_list

GET https://public-api.wordpress.com/wp/v2/sites/{site}/posts. No input field is marked
required. Query fields: per_page, page, search, status, after, modified_after, author,
order, orderby, and slug.

post_update

POST https://public-api.wordpress.com/wp/v2/sites/{site}/posts/{post_id}. Requires
post_id. Path fields: post_id. Body fields: title, content, excerpt, status, slug,
author, featured_media, categories, tags, and comment_status.

page_create

POST https://public-api.wordpress.com/wp/v2/sites/{site}/pages. Requires title. Body
fields: title, content, excerpt, status, slug, author, featured_media, parent, and
comment_status.

page_get

GET https://public-api.wordpress.com/wp/v2/sites/{site}/pages/{page_id}. Requires
page_id. Path fields: page_id. Query fields: context and password.

page_list

GET https://public-api.wordpress.com/wp/v2/sites/{site}/pages. No input field is marked
required. Query fields: per_page, page, search, status, after, modified_after, author,
order, orderby, and slug.

page_update

POST https://public-api.wordpress.com/wp/v2/sites/{site}/pages/{page_id}. Requires
page_id. Path fields: page_id. Body fields: title, content, excerpt, status, slug,
author, featured_media, parent, and comment_status.

user_create

POST https://public-api.wordpress.com/wp/v2/sites/{site}/users. Requires username,
email, and password. Body fields: username, email, password, name, and roles.

user_get

GET https://public-api.wordpress.com/wp/v2/sites/{site}/users/{user_id}. Requires
user_id. Path fields: user_id. Query fields: context.

user_list

GET https://public-api.wordpress.com/wp/v2/sites/{site}/users. No input field is marked
required. Query fields: per_page, page, search, and roles.

user_update

POST https://public-api.wordpress.com/wp/v2/sites/{site}/users/{user_id}. Requires
user_id. Path fields: user_id. Body fields: email, name, password, and roles.

trigger

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Path vars post_id, page_id, user_id. Do not put application_password here.
Example: {"operation":"post_list","per_page":10,"page":1}.

operation

Overrides config operation. Accepted values: post_create or post_get or post_list or
post_update or page_create or page_get or page_list or page_update or user_create or
user_get or user_list or user_update or trigger. Optional.
Allowed values: post_create, post_get, post_list, post_update, page_create, page_get, page_list, page_update, user_create, user_get, user_list, user_update, and trigger.

access_token

WordPress.com OAuth2 Bearer access token for public-api.wordpress.com. Example: ya29.….
Optional.
Allowed values: text.

post_id

Path {post_id} for post_get / post_update. Optional here. Required for post_get and
post_update.
Allowed values: text.

page_id

Path {page_id} for page_get / page_update. Optional here. Required for page_get and
page_update.
Allowed values: text.

user_id

Path {user_id} for user_get / user_update. Optional here. Required for user_get and
user_update.
Allowed values: text.

title

Post/page title (string or {raw}). Required on post_create / page_create. Optional here.
Required for post_create and page_create.
Allowed values: text.

content

Official WP REST content (HTML or {raw,rendered}). post_create/update and
page_create/update. Example: Hello.
https://developer.wordpress.org/rest-api/reference/posts/ Optional.
Allowed values: text.

excerpt

Excerpt. Post_create can send it in the JSON body. post_update can send it in the JSON
body. page_create can send it in the JSON body. page_update can send it in the JSON
body. Optional.
Allowed values: text.

status

WP status. Accepted values: publish or future or draft or pending or private.
create/update/list. Optional.
Allowed values: publish, future, draft, pending, and private.

slug

Slug (write or list filter). Optional.
Allowed values: text.

author

Author user id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

featured_media

Media attachment id. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

categories

Category ids (posts). Optional.
Allowed values: a list.

tags

Tag ids (posts). Optional.
Allowed values: a list.

parent

Parent page id (pages). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

comment_status

open or closed. Optional.
Allowed values: open and closed.

per_page

List page size. Core max 100. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

page

List page number (default 1). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

search

List search string (posts). Optional.
Allowed values: text.

context

view or edit or embed. edit needed for drafts/email. Optional.
Allowed values: view, edit, and embed.

password

Password-protected content or new user password. Never log. Store this as a credential.
Do not send it on the input. Optional here. Required for user_create.
Allowed values: a secret.

username

WP REST username for user_create (login). Optional here. Required for user_create.
Allowed values: text.

email

Email for user_create / user_update. PII. Optional here. Required for user_create.
Allowed values: text.

name

Display name. Optional.
Allowed values: text.

roles

Role slugs. user_create default subscriber. Also user_list filter. Optional.
Allowed values: a list.

after

After. Post_list can send it as a query parameter. page_list can send it as a query
parameter. Optional.
Allowed values: text.

modified_after

Modified after. Post_list can send it as a query parameter. page_list can send it as a
query parameter. Optional.
Allowed values: text.

order

Order. Post_list can send it as a query parameter. page_list can send it as a query
parameter. Optional.
Allowed values: text.

orderby

Orderby. Post_list can send it as a query parameter. page_list can send it as a query
parameter. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data (WP
JSON). trigger returns the workflow ingress message, not HTTP. Errors raise a workflow
error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP
status code, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

WP REST JSON (post, page, user, or list). Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation. Accepted values: post_create or post_get or post_list or post_update
or page_create or page_get or page_list or page_update or user_create or user_get or
user_list or user_update or trigger. Required.
Allowed values: post_create, post_get, post_list, post_update, page_create, page_get, page_list, page_update, user_create, user_get, user_list, user_update, and trigger.
Default: post_create.

WordPress username

HTTP Basic user (WP login). Paired with application_password. Required.
Allowed values: text.

Application password

WP Application Password (strip spaces). HTTP Basic secret. Users → Profile → Application
Passwords. Never log or place on INPUT. HTTPS required on self-host. Store this as a
credential. Do not send it on the input.
Allowed values: a secret.

Site

WordPress.com site id or domain interpolated into /wp/v2/sites/{site}. Numeric ID
recommended. Example: '241031857' or 'example.wordpress.com'. Self-host uses
/wp-json/wp/v2 instead of this host. Required.
Allowed values: text.

Access Token

WordPress.com OAuth2 Bearer token (public-api.wordpress.com). Application passwords only
exchange at /oauth2/token. Never log. Store this as a credential. Do not send it on the
input. Required.
Allowed values: a secret.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 30. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (WP JSON). trigger returns the workflow ingress message, not HTTP.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
