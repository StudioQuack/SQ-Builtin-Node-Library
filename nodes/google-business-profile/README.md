GOOGLE BUSINESS PROFILE

What this node is for
This node uses the official Google Business Profile APIs. Reviews and localPosts stay on
https://mybusiness.googleapis.com/v4. Google Business Profile . locations, reviews, local posts.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address is
https://mybusiness.googleapis.com/v4. The node sends OAuth access token in the Authorization
header, after Bearer. A successful call returns status ok, the HTTP status, and the provider
body in data. Listen or trigger operations wait for an incoming event instead of calling out.
Incoming events must include the shared secret in the authorization header. The vendor lists
many account methods on the v4 My Business API as deprecated. Reviews, locations, and local
posts are still documented. This node runs the operations in its definition.

Operations

location_get
The node sends GET /v1/locations/location_id. Required: location_id. The service address is
https://mybusinessbusinessinformation.googleapis.com.

review_list
The node sends GET /accounts/account_id/locations/location_id/reviews. Required: account_id,
location_id.

review_reply
The node sends PUT /accounts/account_id/locations/location_id/reviews/review_id/reply. Required:
account_id, location_id, review_id, comment.

post_create
The node sends POST /accounts/account_id/locations/location_id/localPosts. Required: account_id,
location_id, summary, topicType.

trigger
Trigger (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: location_get, review_list,
review_reply, post_create, trigger.
Optional. Text.
Allowed values: location_get (Location Get), review_list (Review List), review_reply (Review
Reply), post_create (Post Create), trigger (Trigger (Incoming)).

account_id
GBP account id path segment (accounts/{account_id}/…). Falls back to config account_id. Example:
'123456789'. Required for review_list, review_reply, post_create. If you set this, it overrides
the setting with the same name.
Optional. Text.

location_id
Location id path segment. Required for HTTP ops. Example: '987654321'. Required for
location_get, review_list, review_reply, post_create.
Optional. Text.

readMask
Required FieldMask for location_get (Business Information API v1). Comma-separated fields, e.g.
'name,title,storefrontAddress'.
https://developers.google.com/my-business/reference/businessinformation/rest/v1/locations/get
Used by location_get.
Optional. Text.

review_id
Review id for review_reply (PUT …/reviews/{review_id}/reply). Example: 'AbCdEf'. Required for
review_reply.
Optional. Text.

comment
Owner reply text for review_reply. Required. Example: 'Thank you for visiting.'. Required for
review_reply.
Optional. Text.

languageCode
BCP-47 language for post_create (LocalPost.languageCode). Example: 'en-US'. Used by post_create.
Optional. Text.

summary
Local-post body for post_create. Required. Example: 'Open late this Friday.'. Required for
post_create.
Optional. Text.

topicType
LocalPost topicType for post_create. Accepted Google enums: STANDARD, EVENT, OFFER, ALERT. This
node only sends languageCode, summary, topicType . Prefer STANDARD. Required for post_create.
Optional. Text.

pageSize
review_list pageSize. Max 50. Example: 20. Used by review_list.
Optional. A number.

pageToken
review_list pageToken from the previous page. Used by review_list.
Optional. Text.

orderBy
review_list orderBy. Accepted values: updateTime desc, updateTime, rating desc, rating. Used by
review_list.
Optional. Text.

callToAction
LocalPost.callToAction {actionType, url}. post_create. actionType: BOOK, ORDER, SHOP,
LEARN_MORE, SIGN_UP, CALL. Used by post_create.
Optional. An object.

media
LocalPost.media [{mediaFormat, sourceUrl}]. post_create. mediaFormat: PHOTO, VIDEO. Used by
post_create.
Optional. A list.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream status code.
Optional. A number.

data
Provider JSON (Location, reviews list, ReviewReply, or LocalPost).
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: location_get, review_list,
review_reply, post_create, trigger.
Required. A choice.
Allowed values: location_get (Location Get), review_list (Review List), review_reply (Review
Reply), post_create (Post Create), trigger (Trigger (Incoming)).

OAuth access token
Google OAuth 2 access token (StudioQuack secret). Sent as Authorization: Bearer. Scope
https://www.googleapis.com/auth/business.manage. Never log or place on INPUT. This engine does
not refresh tokens. Store this as a secret. Do not send it on the input.
Required. A secret.

Account ID
Default GBP account id used when input.account_id is blank (path accounts/{account_id}/…).
Example: '123456789'. The input value overrides this when both are set.
Optional. Text.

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

Pub/Sub Push Auth Token
Provider webhook secret verified in constant time against inbound header Authorization. Never
logged. Store this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is trigger.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. Text.
Shown when the operation is trigger.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
