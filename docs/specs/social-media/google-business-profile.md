Google Business Profile

What this node is for

Google Business Profile, locations, reviews, local posts. Official Google Business Profile APIs. Reviews and localPosts stay on https://mybusiness.googleapis.com/v4. location_get uses per-op baseUrl https://mybusinessbusinessinformation.googleapis.com path /v1/locations/{location_id} with readMask (https://developers.google.com/my-business/reference/businessinformation/rest/v1/locations/get).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://mybusiness.googleapis.com/v4. OAuth bearer access_token (scope https://www.googleapis.com/auth/business.manage). GBP APIs are access-gated: unapproved Cloud projects have zero default quota.

The calls you can run

location_get
Location Get. Method GET. Path /v1/locations/{location_id}. The call requires location_id. Query fields: readMask.

review_list
Review List. Method GET. Path /accounts/{account_id}/locations/{location_id}/reviews. The call requires account_id and location_id. Query fields: pageSize, pageToken, and orderBy.

review_reply
Review Reply. Method PUT. Path /accounts/{account_id}/locations/{location_id}/reviews/{review_id}/reply. The call requires account_id, location_id, review_id, and comment. Body fields: comment.

post_create
Post Create. Method POST. Path /accounts/{account_id}/locations/{location_id}/localPosts. The call requires account_id, location_id, summary, and topicType. Body fields: languageCode, summary, topicType, callToAction, and media.

trigger
Trigger (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. location_get / review_list need account_id + location_id. review_reply also needs review_id + comment. post_create needs summary + topicType (languageCode optional). Do not put access_token here. Example: {"operation":"location_get","account_id":"123","location_id":"456"}.

operation
When this is not empty, it overrides the setting. Accepted values: location_get, review_list, review_reply, post_create, trigger. trigger (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: location_get (Location Get), review_list (Review List), review_reply (Review Reply), post_create (Post Create), or trigger (Trigger (Incoming)). Default is location_get.

account_id
GBP account id path segment (accounts/{account_id}/…). Falls back to config account_id. Example: '123456789'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

location_id
Location id path segment. Required for HTTP ops. Example: '987654321'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

readMask
Required FieldMask for location_get (Business Information API v1). Comma-separated fields, e.g. 'name,title,storefrontAddress'. https://developers.google.com/my-business/reference/businessinformation/rest/v1/locations/get
Optional.
Allowed values: any text. Leave it empty when you do not need it.

review_id
Review id for review_reply (PUT …/reviews/{review_id}/reply). Example: 'AbCdEf'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

comment
Owner reply text for review_reply. Required. Example: 'Thank you for visiting.'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

languageCode
BCP-47 language for post_create (LocalPost.languageCode). Example: 'en-US'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

summary
Local-post body for post_create. Required. Example: 'Open late this Friday.'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

topicType
LocalPost topicType for post_create. Accepted Google enums: STANDARD, EVENT, OFFER, ALERT. This node only sends languageCode, summary, topicType, EVENT/OFFER extra objects are not in the request body. Prefer STANDARD.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

pageSize
Review_list pageSize. Max 50. Example: 20.
Optional.
Allowed values: a number. Default is 0.

pageToken
Review_list pageToken from the previous page.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

orderBy
Review_list orderBy.
Optional.
Allowed values: updateTime desc, updateTime, rating desc, or rating. Leave it empty when you do not need it.

callToAction
LocalPost.callToAction {actionType, url}. post_create. actionType: BOOK, ORDER, SHOP, LEARN_MORE, SIGN_UP, CALL.
Optional.
Allowed values: an object. Default is an empty object.

media
LocalPost.media [{mediaFormat, sourceUrl}]. post_create. mediaFormat: PHOTO, VIDEO.
Optional.
Allowed values: a list. Default is an empty list.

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
Provider JSON (Location, reviews list, ReviewReply, or LocalPost).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: location_get, review_list, review_reply, post_create, trigger. Selecting trigger (incoming webhook) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret, webhook_header_name), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: location_get (Location Get), review_list (Review List), review_reply (Review Reply), post_create (Post Create), or trigger (Trigger (Incoming)). Default is location_get.

OAuth access token
Google OAuth 2 access token (StudioQuack secret). Sent as Authorization: Bearer. Scope https://www.googleapis.com/auth/business.manage. Never log or place on INPUT. This engine does not refresh tokens.
Required.
Allowed values: the secret value.

Account ID
Default GBP account id used when input.account_id is blank (path accounts/{account_id}/…). Example: '123456789'.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/ ) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. The form shows this when the operation is trigger.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

Pub/Sub Push Auth Token
Provider webhook secret verified in constant time against inbound header Authorization. Never logged.
Optional. The form shows this when the operation is trigger.
Allowed values: the secret value. Leave it empty when you do not need it.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. The form shows this when the operation is trigger.
Allowed values: any text. Default is Authorization.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
