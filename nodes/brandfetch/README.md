BRANDFETCH

What this node is for

Official Brandfetch Brand API v2. brand_get / logo_get / color_get all GET /v2/brands/domain/{domain} (logos[] and colors[] are fields).

How it works

Calls go to https://api.brandfetch.io. The node sends an Authorization Bearer header using the api_key setting. Store that value as a secret. It is never logged. Pick an operation, then send the fields that operation needs. Brandfetch's Brand API can look up a domain, a ticker, an ISIN, an email, or a URL. This node only calls GET /v2/brands/domain/ and the domain, for brand_get, logo_get, and color_get. Logos and colors are fields of that one response. The logo CDN is meant to be embedded in a page. This node does not download those image files. When a call fails, Brandfetch names the reason in the x-bf-error header. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

brand_get
GET /v2/brands/domain/{domain}. Requires domain.

logo_get
GET /v2/brands/domain/{domain}. Requires domain.

color_get
GET /v2/brands/domain/{domain}. Requires domain.

Input port: input

This port is required. Send one object. Per-invoke fields for Brandfetch. Do not put secrets here.

operation
Overrides config operation. EXACT: brand_get, logo_get, color_get. Example: 'brand_get'.
Optional.
Allowed values: text.

domain
REQUIRED brand domain. Example: nike.com.
Optional on the form. Required for brand_get, logo_get, and color_get.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. this node result: {status,http_status,data} on 2xx. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT: 'ok'. Absent on failure.
Optional.
Allowed values: text.

http_status
HTTP status from the provider. Example: 200.
Optional.
Allowed values: a number.

data
Parsed JSON body (or raw text if not JSON). this node places the provider payload here. Example: provider object.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: brand_get, logo_get, color_get. Example: 'brand_get'.
Required.
Default: brand_get.
Allowed values: brand_get, logo_get, color_get.

Api Key
Brandfetch Bearer token. https://docs.brandfetch.com/brand-api/overview
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 25. 0 or less falls back to 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
