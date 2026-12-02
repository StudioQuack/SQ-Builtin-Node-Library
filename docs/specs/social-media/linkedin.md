LinkedIn

What this node is for

LinkedIn, Community Management Posts API. Official LinkedIn REST on https://api.linkedin.com. Do not scrape linkedin.com.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.linkedin.com. Every call also sends Linkedin-Version set to 202608 and X-Restli-Protocol-Version set to 2.0.0. Customer owns the LinkedIn developer app.

The calls you can run

post_create
Post Create. Method POST. Path /rest/posts. The call requires commentary and author. Body fields: author, commentary, visibility, lifecycleState, and distribution.

post_get
Post Get. Method GET. Path /rest/posts/{post_urn}. The call requires post_urn.

image_upload
Image Upload. Method POST. Path /rest/images?action=initializeUpload. The call requires media. Body fields: author and media.

organization_get
Organization Get. Method GET. Path /rest/organizations/{organization_id}. The call requires organization_id.

member_get
Member Get. Method GET. Path /v2/userinfo.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put access_token here. Example: {"operation":"post_create","commentary":"Hello","visibility":"PUBLIC","lifecycle_state":"PUBLISHED","author":"urn:li:organization:123"}.

operation
When this is not empty, it overrides the setting. Accepted values: post_create, post_get, image_upload, organization_get, member_get, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: post_create (Post Create), post_get (Post Get), image_upload (Image Upload), organization_get (Organization Get), member_get (Member Get), or trigger (Trigger (Incoming)). Default is post_create.

commentary
Post text. Official commentary for post_create. Example: Shipping v1.2 today.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

visibility
Full visibility object escape hatch for post_create. Typical: {"COMING_SOON"} is wrong, use {"feedDistribution":"MAIN_FEED"} inside distribution, or visibility_code.
Optional.
Allowed values: an object. Default is an empty object.

author
Author URN. Official author. Example: urn:li:person:AbCdEf or urn:li:organization:123. post_create / image_upload. Also config-worthy.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

post_urn
Post URN path for post_get. Example: urn:li:share:123.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

media
InitializeUpload request body extras for image_upload.
Optional.
Allowed values: an object. Default is an empty object.

organization_id
Organization id for organization_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

lifecycleState
Official lifecycleState (same as lifecycle_state). post_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

distribution
Official distribution {feedDistribution, targetEntities, thirdPartyDistributionChannels} for post_create.
Optional.
Allowed values: an object. Default is an empty object.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (post, image init, organization, or userinfo). Capped. Never contains the token.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: post_create, post_get, image_upload, organization_get, member_get, trigger. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: post_create (Post Create), post_get (Post Get), image_upload (Image Upload), organization_get (Organization Get), member_get (Member Get), or trigger (Trigger (Incoming)). Default is post_create.

Access token
LinkedIn OAuth 2 member token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30. Keep below the daemon invoke budget. Example: 30.
Optional.
Allowed values: a number. Default is 30.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
