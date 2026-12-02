LINKEDIN

What this node is for

Use LinkedIn for Community Management Posts API. Organic posts for a person or organization URN
(/rest/posts), Images initializeUpload, organization lookup, OpenID member userinfo
(/v2/userinfo).

How it works

Do not scrape linkedin.com. Customer owns the LinkedIn developer app. The node sends
access_token on the Authorization header, using the prefix Bearer. Calls go to
https://api.linkedin.com. Every call also sends Linkedin-Version set to 202608,
X-Restli-Protocol-Version set to 2.0.0. Choose the operation in settings, or send operation on
the input to override it for one run. Fill the fields that operation needs. Secrets stay in
settings. Do not put them on the input. The listen operation is different. The node waits for
the vendor to call in, and that callback starts the workflow. Set the webhook key for that mode.
The vendor versioning page lists November 2026, header value 202611, as the latest version. This
node sends Linkedin-Version 202608 on every call. The product sends 202608 even when the vendor
page shows a newer version.

Operations

post_create
The call is POST /rest/posts. Required on this operation: commentary, author. Body fields:
author, commentary, visibility, lifecycleState, distribution.

post_get
The call is GET /rest/posts/{post_urn}. Required on this operation: post_urn.

image_upload
The call is POST /rest/images?action=initializeUpload. Required on this operation: media. Body
fields: author, media.

organization_get
The call is GET /rest/organizations/{organization_id}. Required on this operation:
organization_id.

member_get
The call is GET /v2/userinfo. This operation does not mark an extra required field beyond the
credential and the operation name.

trigger
This operation waits for an inbound webhook. It does not send an outbound request. Put the
webhook key in settings so the callback is routed to this node. The input port is not what
starts the run.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here.
Example:
{"operation":"post_create","commentary":"Hello","visibility":"PUBLIC","lifecycle_state":"PUBLISHED","author":"urn:li:organization:123"}.

operation
Overrides settings operation when non-blank. Accepted values: post_create or post_get or
image_upload or organization_get or member_get or trigger. trigger (:listen role) is configured
on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas input
port).
Optional. Text. The stored default is post_create.
Allowed values: post_create or post_get or image_upload or organization_get or member_get or
trigger.

commentary
Post text. Official commentary for post_create. Example: Shipping v1.2 today.
Optional. Text.
Allowed values: text, as described above.

visibility
Full visibility object escape hatch for post_create. Typical: {"COMING_SOON"} is wrong, use
{"feedDistribution":"MAIN_FEED"} inside distribution, or visibility_code.
Optional. An object.
Allowed values: an object, as described above.

author
Author URN. Official author. Example: urn:li:person:AbCdEf or urn:li:organization:123.
post_create / image_upload. Also settings-worthy.
Optional. Text.
Allowed values: text, as described above.

post_urn
Post URN path for post_get. Example: urn:li:share:123.
Optional. Text.
Allowed values: text, as described above.

media
initializeUpload request body extras for image_upload.
Optional. An object.
Allowed values: an object, as described above.

organization_id
Organization id for organization_get.
Optional. Text.
Allowed values: text, as described above.

lifecycleState
Official lifecycleState (same as lifecycle_state). post_create.
Optional. Text.
Allowed values: text, as described above.

distribution
Official distribution {feedDistribution, targetEntities, thirdPartyDistributionChannels} for
post_create.
Optional. An object.
Allowed values: an object, as described above.

Output port: output

You receive one object on this port. Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output. A failed call raises an
error the workflow can catch on an error boundary.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Upstream status code.
Optional. A number.
Allowed values: a number, as described above.

data
Provider JSON (post, image init, organization, or userinfo). Capped. Never contains the token.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is blank. Accepted values:
post_create or post_get or image_upload or organization_get or member_get or trigger. Selecting
trigger (:listen role) reveals webhook_key (the webhook key), blocks the canvas input port, and
starts the workflow when a webhook arrives or Activity MESSAGE Boundary Event.
Required. A choice. The stored default is post_create.
Allowed values: post_create, post_get, image_upload, organization_get, member_get, trigger
(Trigger (Incoming)).

Access token
The stored name is access_token. LinkedIn OAuth 2 member token (a secret stored on the node).
Sent as Authorization: Bearer. Never log or place on input. Empty to no HTTP.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout (seconds)
The stored name is timeout_seconds. Per-request HTTP timeout. Positive number; <=0 becomes 30.
Keep below the daemon invoke budget. Example: 30.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Webhook Key
The stored name is webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound
HTTP webhooks to this node.
Optional. A webhook key.
Allowed values: a webhook key, as described above.
The form shows this when the operation is trigger. Use this when the operation is a listen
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
