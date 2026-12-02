OpenStreetMap / Nominatim

What this node is for

Operations: nominatim_search, nominatim_reverse, nominatim_lookup. Docs: https://nominatim.org/release-docs/latest/api/Overview/. OSMF Nominatim usage policy: max ~1 req/s, identifying UA, ODbL attribution.

How it works

Set the Nominatim host to the server you call, such as https://nominatim.openstreetmap.org. There is no API key.

Nominatim also offers status, deletable, polygons, and details. This node does not call those. It only searches, reverses a coordinate, and looks up OSM ids. The public server asks for at most about one request a second, a User-Agent that identifies you, and Open Database License attribution.

This node does not send an API key. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. nominatim_search sends GET {nominatim_host}/search?format=jsonv2. Required fields: nominatim_host, q. Query fields: q, limit, countrycodes, addressdetails, email. nominatim_reverse sends GET {nominatim_host}/reverse?format=jsonv2. Required fields: nominatim_host, lat, lon. Query fields: lat, lon, zoom, addressdetails, email. nominatim_lookup sends GET {nominatim_host}/lookup?format=jsonv2. Required fields: nominatim_host, osm_ids. Query fields: osm_ids, email.

Input port: input

This port is required. One OpenStreetMap / Nominatim request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"nominatim_search"}.

operation

Which official HTTP operation to run. EXACT values: nominatim_search, nominatim_reverse, nominatim_lookup. Default: first listed or instance operation. Example: 'nominatim_search'.
Text. Optional.

addressdetails

Sent as path, query, or JSON body field addressdetails for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by nominatim_search, nominatim_reverse.

countrycodes

Sent as path, query, or JSON body field countrycodes for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by nominatim_search.

email

Sent as path, query, or JSON body field email for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by nominatim_search, nominatim_reverse, nominatim_lookup.

lat

Sent as path, query, or JSON body field lat for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for nominatim_reverse.

limit

Sent as path, query, or JSON body field limit for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by nominatim_search.

lon

Sent as path, query, or JSON body field lon for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for nominatim_reverse.

nominatim_host

Sent as path, query, or JSON body field nominatim_host for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for nominatim_search, nominatim_reverse, nominatim_lookup.

osm_ids

Sent as path, query, or JSON body field osm_ids for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for nominatim_lookup.

q

Sent as path, query, or JSON body field q for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for nominatim_search.

zoom

Sent as path, query, or JSON body field zoom for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by nominatim_reverse.

Output port: output

This port is required. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx.
Text. Optional.

http_status

Provider HTTP status code.
Number. Optional. Default: 0.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Object. Optional.

Settings

Operation

Default operation when input.operation is omitted. EXACT: nominatim_search, nominatim_reverse, nominatim_lookup.
Stored as operation. Required. Choice. Default: nominatim_search. Allowed values: nominatim_search, nominatim_reverse, nominatim_lookup.

Nominatim Host

Nominatim host you are allowed to query (no scheme). Example: nominatim.example.com. Do not use nominatim.openstreetmap.org as a generic platform geocoder.
Stored as nominatim_host. Required. Text.

Email

Courtesy Nominatim email= query.
Stored as email. Optional. Text.

Timeout Seconds

Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
