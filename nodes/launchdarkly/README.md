LAUNCHDARKLY

What this node is for

Use LaunchDarkly for REST API. LaunchDarkly REST API.

How it works

Operations: flag_get, flag_list, flag_toggle, flag_patch, segment_get, environment_list, listen.
Every request sends LD-API-Version: 20240415 via extraHeaders
(https://launchdarkly.com/docs/guides/api/api-migration-guide). The node sends api_token on the
Authorization header. Calls go to https://app.launchdarkly.com/api/v2. Every call also sends
LD-API-Version set to 20240415. Choose the operation in settings, or send operation on the input
to override it for one run. Fill the fields that operation needs. Secrets stay in settings. Do
not put them on the input. The listen operation is different. The node waits for the vendor to
call in, and that callback starts the workflow. Set the webhook key for that mode.

Operations

flag_get
The call is GET /flags/{projectKey}/{featureKey}. Required on this operation: projectKey,
featureKey.

flag_list
The call is GET /flags/{projectKey}. Required on this operation: projectKey. Query fields:
limit, offset.

flag_toggle
The call is PATCH /flags/{projectKey}/{featureKey}. Required on this operation: projectKey,
featureKey, patch. Body fields: patch.

flag_patch
The call is PATCH /flags/{projectKey}/{featureKey}. Required on this operation: projectKey,
featureKey, patch. Body fields: patch.

segment_get
The call is GET /segments/{projectKey}/{environmentKey}/{segmentKey}. Required on this
operation: projectKey, environmentKey, segmentKey.

environment_list
The call is GET /projects/{projectKey}/environments. Required on this operation: projectKey.

listen
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Which official API call to run. Accepted values: flag_get or flag_list or flag_toggle or
flag_patch or segment_get or environment_list or listen. Prefer the instance settings operation
select. listen (:listen role) is configured on the node via webhook_key (the webhook key) for
inbound webhooks (blocks the canvas input port). Example: 'flag_get'.
Optional. Text. The stored default is flag_get.
Allowed values: flag_get or flag_list or flag_toggle or flag_patch or segment_get or
environment_list or listen.

featureKey
Flag key for flag_get / flag_toggle / flag_patch. Example: checkout-v2.
Optional. Text.
Allowed values: text, as described above.

environmentKey
Environment key for segment_get (path) and to build JSON-patch paths for flag_toggle. Example:
production.
Optional. Text.
Allowed values: text, as described above.

patch
JSON Patch array sent as the whole PATCH /flags/{projectKey}/{featureKey} body for flag_toggle
and flag_patch. Each item is {op, path, value}. Example:
[{"op":"replace","path":"/environments/production/on","value":true}].
https://launchdarkly.com/docs/api/feature-flags/patch-feature-flag
Optional. A list.
Allowed values: a list, as described above.

limit
Page size for flag_list. Example: 20.
Optional. A number.
Allowed values: a number, as described above.

offset
Offset for flag_list.
Optional. A number.
Allowed values: a number, as described above.

segmentKey
Segment key for segment_get.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success {status:ok, http_status, data}. Inbound webhook
events (:listen) emit normalized event data on output. A failed call raises an error the
workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status code.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body from the official API, or raw text.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Official API operation. Accepted values: flag_get, flag_list,
flag_toggle, flag_patch, segment_get, environment_list, listen. Selecting listen (:listen role)
reveals webhook_key (the webhook key), blocks the canvas input port, and starts the workflow
when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is flag_get.
Allowed values: flag_get, flag_list, flag_toggle, flag_patch, segment_get, environment_list,
listen (Listen (Incoming)).

Api Token
The stored name is api_token. LaunchDarkly access token. Authorization: token (no Bearer).
LD-API-Version: 20240415 is sent via extraHeaders
(https://launchdarkly.com/docs/guides/api/rest-api). Flag changes are production traffic.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Projectkey
The stored name is projectKey. Project key.
Required. Text.
Allowed values: text, as described above.

Timeout (seconds)
The stored name is timeout_seconds. Connect + read timeout. Default 25. Keep at or below the
daemon stateful budget (~300s).
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is listen. Use this when the operation is a listen
operation. It routes the inbound call to this node.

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
