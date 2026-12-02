Mastodon

What this node is for

Mastodon REST, statuses, home timeline, search. Official Mastodon REST on a fixed instance origin (api_spec baseUrl https://mastodon.social). the engine: POST /api/v1/statuses, GET /api/v1/statuses/{status_id}, GET /api/v1/timelines/home, GET /api/v2/search, GET /api/v1/accounts/verify_credentials. Customer owns the instance account.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://{instance_host}.

The calls you can run

status_create
Status create. Method POST. Path /api/v1/statuses. Body fields: status, visibility, in_reply_to_id, spoiler_text, sensitive, language, and media_ids.

status_get
Status get. Method GET. Path /api/v1/statuses/{status_id}. The call requires status_id.

timeline_get
Timeline get. Method GET. Path /api/v1/timelines/home. Query fields: max_id and limit.

search
Search. Method GET. Path /api/v2/search. The call requires q. Query fields: q, type, and limit.

account_get
Account get. Method GET. Path /api/v1/accounts/verify_credentials.

trigger
Trigger. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. No secrets. media is type file (platform ref-id). Example: {"status":"Hello","visibility":"public"}.

operation
When this is not empty, it overrides the setting. Accepted values: status_create, status_get, timeline_get, search, account_get, trigger.
Optional.
Allowed values: status_create, status_get, timeline_get, search, account_get, or trigger. Default is status_create.

instance_host
Mastodon instance hostname only (no scheme). Interpolated as https://{instance_host}. Example: mastodon.social.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

status
Status text for status_create. Official status. Max 500 chars on default servers.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

visibility
Status_create visibility.
Optional.
Allowed values: public, unlisted, private, or direct. Leave it empty when you do not need it.

in_reply_to_id
Reply-to status id for status_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

status_id
Status id path for status_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

max_id
Timeline_get pagination max_id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Timeline_get / search page size.
Optional.
Allowed values: a number. Default is 0.

q
Search query for search. Official q.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

type
Search type.
Optional.
Allowed values: accounts, hashtags, or statuses. Leave it empty when you do not need it.

spoiler_text
Content warning for status_create. Official spoiler_text.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

sensitive
Mark media sensitive on status_create.
Optional.
Allowed values: yes or no. Default is no.

language
ISO 639 language for status_create. Example: en.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

media_ids
Attachment ids for status_create. Official media_ids.
Optional.
Allowed values: a list. Default is an empty list.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). trigger returns an ingress instruction, not HTTP. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (status, timeline array, search buckets, or account).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: status_create, status_get, timeline_get, search, account_get, trigger.
Required.
Allowed values: status_create, status_get, timeline_get, search, account_get, or trigger. Default is status_create.

Access token
Mastodon user access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

Instance Host
Mastodon instance hostname only (no scheme). Default mastodon.social. Example: mastodon.social.
Required.
Allowed values: any text. Default is mastodon.social.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
