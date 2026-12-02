DISQUS

What this node is for
Base https://disqus.com/api/3.0. Operations: post_list, post_create, thread_get, forum_list.
Disqus Web API 3.0.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://disqus.com/api/3.0. The node sends API key as a query parameter. A successful call
returns status ok, the HTTP status, and the provider body in data. The vendor documents API
version 3.0. Basic accounts are limited to 1000 requests per hour.

Operations

post_list
The node sends GET /posts/list.json. No extra field is required.

post_create
The node sends POST /posts/create.json. Required: message, thread.

thread_get
The node sends GET /threads/details.json. Required: thread.

forum_list
The node sends GET /users/listForums.json. No extra field is required.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: post_list, post_create, thread_get,
forum_list.
Optional. Text.
Allowed values: post_list, post_create, thread_get, forum_list.

forum
Forum shortname for post_list / thread_get. Used by post_list, thread_get.
Optional. Text.

thread
Thread id for post_create / thread_get / post_list. Required for post_create, thread_get.
Optional. Text.

message
post_create comment HTML/text. Official message. Required for post_create.
Optional. Text.

user
user id for forum_list. Used by forum_list.
Optional. Text.

limit
Page size. Used by post_list, forum_list.
Optional. A number.

cursor
forum_list cursor. Used by forum_list.
Optional. Text.

order
forum_list order. Used by forum_list.
Optional. Text.

author_name
post_create guest author_name (when not authenticated as user). Used by post_create.
Optional. Text.

author_email
post_create guest author_email. Used by post_create.
Optional. Text.

parent
post_create parent post id for a reply. Used by post_create.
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
Provider JSON. Secrets never included.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: post_list, post_create,
thread_get, forum_list.
Required. A choice.
Allowed values: post_list, post_create, thread_get, forum_list.

API key
Disqus public api_key. Sent as query api_key. Never log or place on INPUT. Store this as a
secret. Do not send it on the input.
Required. A secret.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
