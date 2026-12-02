Snapchat

What this node is for

Snap Marketing API, Ads creatives, ads, stats. Official Snap Marketing Ads API v1 at https://adsapi.snapchat.com/v1. the engine: POST /adaccounts/{ad_account_id}/creatives, GET /ads/{ad_id}, GET /{entity_type}/{entity_id}/stats. Public Profile API is a different host and is not callable from this node.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://adsapi.snapchat.com/v1. Customer owns the Business Manager org.

The calls you can run

creative_create
Creative create. Method POST. Path /adaccounts/{ad_account_id}/creatives. The call requires ad_account_id and name. Body fields: name, type, headline, brand_name, call_to_action, top_snap_media_id, and shareable. The body is sent as application/json.

ad_get
Ad get. Method GET. Path /ads/{ad_id}. The call requires ad_id.

stats_get
Stats get. Method GET. Path /{entity_type}/{entity_id}/stats. The call requires entity_type, entity_id, and granularity. Query fields: granularity, start_time, end_time, and fields.

Input port: input

This port is required. Send one object. Per-operation fields. No secrets. Example: {"ad_id":"…"}.

operation
When this is not empty, it overrides the setting. Accepted values: creative_create, ad_get, stats_get.
Optional.
Allowed values: creative_create, ad_get, or stats_get. Default is creative_create.

ad_account_id
Creative_create path {ad_account_id}. Ad account UUID.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

name
Creative name for creative_create. Required.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

type
Creative type for creative_create. SNAP_AD, APP_INSTALL, WEB_VIEW, DEEP_LINK, …
Optional.
Allowed values: any text. Leave it empty when you do not need it.

headline
Creative headline for creative_create (≤34 chars).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ad_id
Ad_get path {ad_id}. Ad UUID.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

entity_type
Stats_get path.
Optional.
Allowed values: ads, adsquads, campaigns, or adaccounts. Leave it empty when you do not need it.

entity_id
Stats_get path {entity_id}. Entity UUID.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

granularity
Stats_get query. TOTAL, DAY, HOUR, LIFETIME as documented.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

start_time
Stats_get query. ISO-8601. Required for DAY/HOUR per Measurement docs.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

end_time
Stats_get query. ISO-8601.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fields
Stats_get query. Comma-separated metrics.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

brand_name
Creative brand_name for creative_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

call_to_action
Creative CTA for creative_create. INSTALL_NOW, SHOP_NOW, LEARN_MORE, …
Optional.
Allowed values: any text. Leave it empty when you do not need it.

top_snap_media_id
Media id for the top snap on creative_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

shareable
Creative_create shareable flag.
Optional.
Allowed values: yes or no. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (creative, ad, or stats).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: creative_create, ad_get, stats_get.
Required.
Allowed values: creative_create, ad_get, or stats_get. Default is ad_get.

Access token
Snap OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty to no HTTP.
Required.
Allowed values: the secret value.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 30.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
