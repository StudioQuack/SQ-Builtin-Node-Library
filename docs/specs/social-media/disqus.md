Disqus

What this node is for

Official Disqus Web API 3.0 via the engine. Base https://disqus.com/api/3.0.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent on the query string. The service address starts at https://disqus.com/api/3.0. Auth query api_key (the engine sends one secret; api_secret/access_token omitted). Operations: post_list, post_create, thread_get, forum_list. No official webhook, no trigger. Comment PII (email/IP) omitted from OUTPUT by default.

The calls you can run

post_list
Post list. Method GET. Path /posts/list.json. Query fields: forum, thread, and limit.

post_create
Post create. Method POST. Path /posts/create.json. The call requires message and thread. Body fields: message, thread, author_name, author_email, and parent.

thread_get
Thread get. Method GET. Path /threads/details.json. The call requires thread. Query fields: thread and forum.

forum_list
Forum list. Method GET. Path /users/listForums.json. Query fields: user, limit, cursor, and order.

Input port: input

This port is required. Send one object. Per-operation fields. post_create needs message and thread. thread_get needs thread. Do not put api_key here. Example: {"operation":"thread_get","thread":"6"}.

operation
When this is not empty, it overrides the setting. Accepted values: post_list, post_create, thread_get, forum_list.
Optional.
Allowed values: post_list, post_create, thread_get, or forum_list. Default is post_list.

forum
Forum shortname for post_list / thread_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

thread
Thread id for post_create / thread_get / post_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

message
Post_create comment HTML/text. Official message.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

user
User id for forum_list.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Page size.
Optional.
Allowed values: a number. Default is 0.

cursor
Forum_list cursor.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

order
Forum_list order.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

author_name
Post_create guest author_name (when not authenticated as user).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

author_email
Post_create guest author_email.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

parent
Post_create parent post id for a reply.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data. Do not persist commenter email/IP. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON. Secrets never included.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: post_list, post_create, thread_get, forum_list.
Required.
Allowed values: post_list, post_create, thread_get, or forum_list. Default is post_list.

API key
Disqus public api_key. Sent as query api_key. the engine cannot also send api_secret. Never log or place on INPUT.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
