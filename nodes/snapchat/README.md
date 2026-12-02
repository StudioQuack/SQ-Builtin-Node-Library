Snapchat

What this node is for

Official Snap Marketing Ads API v1 at this node: POST /adaccounts/{ad_account_id}/creatives, GET /ads/{ad_id}, GET /{entity_type}/{entity_id}/stats. Auth is StudioQuack secret access_token (Bearer, snapchat-marketing-api). Public Profile API is a different host and is not callable from this node. Customer owns the Business Manager org. Never log access_token.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://adsapi.snapchat.com/v1. The node sends the access_token setting as a bearer token in the Authorization header.

Snapchat documents the Marketing API at adsapi.snapchat.com/v1 with a bearer access token. This node uses that API.

Operations

creative_create

Sends POST to /adaccounts/{ad_account_id}/creatives. Required input: ad_account_id, name. Body fields: name, type, headline, brand_name, call_to_action, top_snap_media_id, shareable. Body format: application/json.

ad_get

Sends GET to /ads/{ad_id}. Required input: ad_id.

stats_get

Sends GET to /{entity_type}/{entity_id}/stats. Required input: entity_type, entity_id, granularity. Query fields: granularity, start_time, end_time, fields.

Input port: input

This port is required. Send one object. Per-operation fields. No secrets. Example: {"ad_id":"…"}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: creative_create, ad_get, or stats_get.

ad_account_id
creative_create path {ad_account_id}. Ad account UUID.
Optional.
Allowed values: text.

name
Creative name for creative_create. Required.
Optional.
Allowed values: text.

type
Creative type for creative_create. SNAP_AD or APP_INSTALL or WEB_VIEW or DEEP_LINK or ….
Optional.
Allowed values: text.

headline
Creative headline for creative_create (≤34 chars).
Optional.
Allowed values: text.

ad_id
ad_get path {ad_id}. Ad UUID.
Optional.
Allowed values: text.

entity_type
stats_get path.
Optional.
Allowed values: ads, adsquads, campaigns, or adaccounts.

entity_id
stats_get path {entity_id}. Entity UUID.
Optional.
Allowed values: text.

granularity
stats_get query. TOTAL or DAY or HOUR or LIFETIME as documented.
Optional.
Allowed values: text.

start_time
stats_get query. ISO-8601. Required for DAY/HOUR per Measurement docs.
Optional.
Allowed values: text.

end_time
stats_get query. ISO-8601.
Optional.
Allowed values: text.

fields
stats_get query. Comma-separated metrics.
Optional.
Allowed values: text.

brand_name
Creative brand_name for creative_create.
Optional.
Allowed values: text.

call_to_action
Creative CTA for creative_create. INSTALL_NOW or SHOP_NOW or LEARN_MORE or ….
Optional.
Allowed values: text.

top_snap_media_id
Media id for the top snap on creative_create.
Optional.
Allowed values: text.

shareable
creative_create shareable flag.
Optional.
Allowed values: true or false.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the Status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (creative, ad, or stats).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: ad_get.
Allowed values: creative_create, ad_get, or stats_get.

Access token
Snap OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Never log or place on INPUT. Empty becomes no HTTP.
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 becomes 30. Keep below the daemon invoke budget.
Optional.
Default: 30.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
