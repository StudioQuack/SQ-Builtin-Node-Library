DISCOURSE

What this node is for
This node uses the official Discourse REST at the forum origin (api_spec.json baseUrl defaults
to https://try.discourse.org . replace with the customer forum origin). Discourse REST . topics,
posts, users, search.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is filled from your
settings. The pattern is https://forum host. The node sends API key in the Api-Key header. Every
call also sends Api-Username set to {api_username}. A successful call returns status ok, the
HTTP status, and the provider body in data. Listen or trigger operations wait for an incoming
event instead of calling out. The vendor requires the Api-Key header and the Api-Username
header. Credentials in the query string were removed. This node sends Api-Key. Put the username
in the username setting this node shows.

Operations

topic_create
The node sends POST /posts.json. Required: title, raw.

topic_get
The node sends GET /t/topic_id.json. Required: topic_id.

post_create
The node sends POST /posts.json. Required: raw, topic_id.

user_get
The node sends GET /u/username.json. Required: username.

search
The node sends GET /search.json. Required: q.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: topic_create, topic_get,
post_create, user_get, search, trigger.
Optional. Text.
Allowed values: topic_create (Topic Create), topic_get (Topic Get), post_create (Post Create),
user_get (User Get), search, trigger (Trigger (Incoming)).

forum_host
Discourse forum hostname only (no scheme). Also config. Example: meta.discourse.org. If you set
this, it overrides the setting with the same name.
Optional. Text.

title
topic_create title. Required for topic_create. Required for topic_create.
Optional. Text.

raw
Markdown body for topic_create / post_create. Official raw. Required for topic_create,
post_create.
Optional. Text.

category
Numeric category id for topic_create (not a slug). Optional. Example: 4. Used by topic_create.
Optional. A number.

topic_id
Topic id for topic_get (GET /t/{topic_id}.json) and post_create. Example: '123'. Required for
topic_get, post_create.
Optional. Text.

username
Discourse username for user_get (GET /u/{username}.json). Example: 'alice'. Required for
user_get.
Optional. Text.

q
Search query for search (GET /search.json). Same operators as on-site search. Example: 'workflow
after:2026-01-01'. Required for search.
Optional. Text.

tags
topic_create tag names. Used by topic_create.
Optional. A list.

target_recipients
topic_create PM recipients, comma-separated usernames. Used by topic_create.
Optional. Text.

reply_to_post_number
post_create reply_to_post_number. Used by post_create.
Optional. A number.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON (topic, post, user, or search hits).
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: topic_create, topic_get,
post_create, user_get, search, trigger.
Required. A choice.
Allowed values: topic_create (Topic Create), topic_get (Topic Get), post_create (Post Create),
user_get (User Get), search, trigger (Trigger (Incoming)).

API key
Discourse API key (StudioQuack secret). Sent as header Api-Key. Never log or place on INPUT.
Admin becomes API becomes New API Key. Pair with config api_username (extraHeaders
Api-Username). Store this as a secret. Do not send it on the input.
Required. A secret.

API username
Discourse acting username sent as Api-Username (required with Api-Key). Example: 'system'.
Required. Text.

Forum Host
Discourse forum hostname only (no scheme). Interpolated as https://{forum_host}. Example:
meta.discourse.org. The input value overrides this when both are set.
Required. Text.
Default: try.discourse.org.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less becomes 25. Keep below the engine invoke
budget.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is trigger.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
