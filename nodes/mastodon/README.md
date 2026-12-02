MASTODON

What this node is for

Use Mastodon for REST, statuses, home timeline, search. Customer owns the instance account.

How it works

Never log access_token. The node sends access_token on the Authorization header, using the
prefix Bearer. You set the service address on the node. The catalog leaves the host blank or
fills it from settings. Choose the operation in settings, or send operation on the input to
override it for one run. Fill the fields that operation needs. Secrets stay in settings. Do not
put them on the input. The listen operation is different. The node waits for the vendor to call
in, and that callback starts the workflow. Set the webhook key for that mode.

Operations

status_create
The call is POST /api/v1/statuses. This operation does not mark an extra required field beyond
the credential and the operation name. Body fields: status, visibility, in_reply_to_id,
spoiler_text, sensitive, language, media_ids.

status_get
The call is GET /api/v1/statuses/{status_id}. Required on this operation: status_id.

timeline_get
The call is GET /api/v1/timelines/home. This operation does not mark an extra required field
beyond the credential and the operation name. Query fields: max_id, limit.

search
The call is GET /api/v2/search. Required on this operation: q. Query fields: q, type, limit.

account_get
The call is GET /api/v1/accounts/verify_credentials. This operation does not mark an extra
required field beyond the credential and the operation name.

trigger
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. No secrets. media is type file
(platform ref-id). Example: {"status":"Hello","visibility":"public"}.

operation
Overrides settings operation when non-blank. Accepted values: status_create or status_get or
timeline_get or search or account_get or trigger.
Optional. Text. The stored default is status_create.
Allowed values: status_create or status_get or timeline_get or search or account_get or trigger.

instance_host
Mastodon instance hostname only (no scheme). Interpolated as https://{instance_host}. Example:
mastodon.social.
Optional. Text.
Allowed values: text, as described above.

status
Status text for status_create. Official status. Max 500 chars on default servers.
Optional. Text.
Allowed values: text, as described above.

visibility
status_create visibility. Accepted values: public or unlisted or private or direct.
Optional. Text.
Allowed values: public or unlisted or private or direct.

in_reply_to_id
Reply-to status id for status_create.
Optional. Text.
Allowed values: text, as described above.

status_id
Status id path for status_get.
Optional. Text.
Allowed values: text, as described above.

max_id
timeline_get pagination max_id.
Optional. Text.
Allowed values: text, as described above.

limit
timeline_get / search page size.
Optional. A number.
Allowed values: a number, as described above.

q
Search query for search. Official q.
Optional. Text.
Allowed values: text, as described above.

type
search type. Accepted values: accounts or hashtags or statuses.
Optional. Text.
Allowed values: accounts or hashtags or statuses.

spoiler_text
Content warning for status_create. Official spoiler_text.
Optional. Text.
Allowed values: text, as described above.

sensitive
Mark media sensitive on status_create.
Optional. Yes or no. The stored default is false.
Allowed values: yes or no, as described above.

language
ISO 639 language for status_create. Example: en.
Optional. Text.
Allowed values: text, as described above.

media_ids
Attachment ids for status_create. Official media_ids.
Optional. A list.
Allowed values: a list, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON).
trigger returns an ingress instruction, not HTTP. A failed call raises an error the workflow can
catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON (status, timeline array, search buckets, or account).
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
status_create or status_get or timeline_get or search or account_get or trigger.
Required. A choice. The stored default is status_create.
Allowed values: status_create, status_get, timeline_get, search, account_get, trigger.

Access token
The stored name is access_token. Mastodon user access token (a secret stored on the node). Sent
as Authorization: Bearer. Never log or place on input. Empty to no HTTP.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Instance Host
The stored name is instance_host. Mastodon instance hostname only (no scheme). Default
mastodon.social. Example: mastodon.social.
Required. Text. The stored default is mastodon.social.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 25.
Keep below the daemon invoke budget.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
