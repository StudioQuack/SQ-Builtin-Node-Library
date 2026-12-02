Discourse

What this node is for

Discourse REST, topics, posts, users, search. Official Discourse REST at the forum origin (the operation list baseUrl defaults to https://try.discourse.org, replace with the customer forum origin). Auth header Api-Key from secret api_key; extra headers send required Api-Username: {api_username}.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the Api-Key header. The service address starts at https://{forum_host}. Every call also sends Api-Username set to {api_username}. Customer owns the forum and key. Docs: https://docs.discourse.org/.

The calls you can run

topic_create
Topic Create. Method POST. Path /posts.json. The call requires title and raw. Body fields: title, raw, category, tags, and target_recipients.

topic_get
Topic Get. Method GET. Path /t/{topic_id}.json. The call requires topic_id.

post_create
Post Create. Method POST. Path /posts.json. The call requires raw and topic_id. Body fields: raw, topic_id, and reply_to_post_number.

user_get
User Get. Method GET. Path /u/{username}.json. The call requires username.

search
Search. Method GET. Path /search.json. The call requires q. Query fields: q.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. topic_create needs title + raw (category optional numeric id). topic_get needs topic_id. post_create needs raw + topic_id. user_get needs username. search needs q. Do not put api_key here. Example: {"operation":"topic_get","topic_id":"123"}.

operation
When this is not empty, it overrides the setting. Accepted values: topic_create, topic_get, post_create, user_get, search, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: topic_create (Topic Create), topic_get (Topic Get), post_create (Post Create), user_get (User Get), search, or trigger (Trigger (Incoming)). Default is topic_create.

forum_host
Discourse forum hostname only (no scheme). Also config. Example: meta.discourse.org.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

title
Topic_create title. Required for topic_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

raw
Markdown body for topic_create / post_create. Official raw.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

category
Numeric category id for topic_create (not a slug). Optional. Example: 4.
Optional.
Allowed values: a number. Default is 0.

topic_id
Topic id for topic_get (GET /t/{topic_id}.json) and post_create. Example: '123'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

username
Discourse username for user_get (GET /u/{username}.json). Example: 'alice'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

q
Search query for search (GET /search.json). Same operators as on-site search. Example: 'workflow after:2026-01-01'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

tags
Topic_create tag names.
Optional.
Allowed values: a list. Default is an empty list.

target_recipients
Topic_create PM recipients, comma-separated usernames.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

reply_to_post_number
Post_create reply_to_post_number.
Optional.
Allowed values: a number. Default is 0.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (forum JSON). Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (topic, post, user, or search hits).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: topic_create, topic_get, post_create, user_get, search, trigger. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: topic_create (Topic Create), topic_get (Topic Get), post_create (Post Create), user_get (User Get), search, or trigger (Trigger (Incoming)). Default is topic_create.

API key
Discourse API key (StudioQuack secret). Sent as header Api-Key. Never log or place on INPUT. Admin to API to New API Key. Pair with config api_username (extra headers Api-Username).
Required.
Allowed values: the secret value.

API username
Discourse acting username sent as Api-Username (required with Api-Key). Example: 'system'.
Required.
Allowed values: any text.

Forum Host
Discourse forum hostname only (no scheme). Interpolated as https://{forum_host}. Example: meta.discourse.org.
Required.
Allowed values: any text. Default is try.discourse.org.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
