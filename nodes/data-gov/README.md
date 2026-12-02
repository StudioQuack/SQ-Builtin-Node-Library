DATA.GOV

What this node is for

Operations: search, keywords, organizations, locations_search, location_get, harvest_record, harvest_record_raw, harvest_record_transformed. Docs: https://resources.data.gov/catalog-api/.

How it works

Calls go to https://api.gsa.gov/technology/datagov/v4. The node sends the header X-Api-Key set to the api_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

search
GET /search. Query fields: q, sort, per_page, org_slug, org_type, keyword, and 4 more.

keywords
GET /keywords. Query fields: size and min_count.

organizations
GET /organizations.

locations_search
GET /locations/search. Query fields: q and size.

location_get
GET /location/{location_id}. Requires location_id.

harvest_record
GET /harvest_record/{record_id}. Requires record_id.

harvest_record_raw
GET /harvest_record/{record_id}/raw. Requires record_id.

harvest_record_transformed
GET /harvest_record/{record_id}/transformed. Requires record_id.

Input port: input

This port is required. Send one object. One data.gov request. Set operation plus the fields that operation requires.

operation
Which official HTTP operation to run. EXACT values: search, keywords, organizations, locations_search, location_get, harvest_record, harvest_record_raw, harvest_record_transformed. Default: search.
Optional.
Default: first.
Allowed values: text.

q
Full-text query for search, or place name for locations_search. Optional. Example: climate.
Optional.
Also sent on search and locations_search.
Allowed values: text.

sort
search only. EXACT: relevance, popularity, distance, last_harvested_date. Omit for relevance.
Optional.
Also sent on search.
Allowed values: text.

per_page
search only. Page size, integer, minimum 1. Omit for the provider default 10.
Optional.
Also sent on search.
Allowed values: text.

org_slug
search only. Organization slug from organizations, for example nasa.
Optional.
Also sent on search.
Allowed values: text.

org_type
search only. EXACT: Federal Government, City Government, State Government, County Government, University, Tribal, Non-Profit.
Optional.
Also sent on search.
Allowed values: text.

keyword
search only. One exact keyword. Omit when unused.
Optional.
Also sent on search.
Allowed values: text.

spatial_filter
search only. EXACT: geospatial, non-geospatial. Omit when unused.
Optional.
Also sent on search.
Allowed values: text.

spatial_geometry
search only. GeoJSON geometry string. Omit when unused.
Optional.
Also sent on search.
Allowed values: text.

spatial_within
search only. true or false. Omit for false (intersect).
Optional.
Also sent on search.
Allowed values: text.

after
search only. Cursor from the previous response after field. Omit on the first page.
Optional.
Also sent on search.
Allowed values: text.

size
keywords or locations_search. Integer count. Omit for the provider default.
Optional.
Also sent on keywords and locations_search.
Allowed values: text.

min_count
keywords only. Minimum dataset count. Omit for 1.
Optional.
Also sent on keywords.
Allowed values: text.

location_id
Required for location_get. UUID from locations_search.
Optional on the form. Required for location_get.
Allowed values: text.

record_id
Required for harvest_record, harvest_record_raw, and harvest_record_transformed. UUID.
Optional on the form. Required for harvest_record, harvest_record_raw, and harvest_record_transformed.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: {status:'ok', http_status, data}. Secrets never echoed.

status
Exact ok on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Provider HTTP status code.
Optional.
Allowed values: a number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is omitted. EXACT: search, keywords, organizations, locations_search, location_get, harvest_record, harvest_record_raw, harvest_record_transformed.
Required.
Default: search.
Allowed values: search, keywords, organizations, locations_search, location_get, harvest_record, harvest_record_raw, harvest_record_transformed.

Api Key
Provider secret sent as header X-Api-Key. Bind a StudioQuack secret. Never log, never put on INPUT.
Required.
Allowed values: a secret value. It is never logged.

Timeout Seconds
Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Optional.
Default: 30.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
