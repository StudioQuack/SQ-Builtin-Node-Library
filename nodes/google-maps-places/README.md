GOOGLE MAPS / PLACES

What this node is for

This node geocodes an address, reverse geocodes a point, and looks up elevation and time zone. Place search is not an operation on this node. The key in settings is sent as the query parameter key.

How it works

The node calls https://maps.googleapis.com. The credential in settings is sent as the query parameter key. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

geocode
Sends GET https://maps.googleapis.com/maps/api/geocode/json. You must send address.

reverse_geocode
Sends GET https://maps.googleapis.com/maps/api/geocode/json. You must send latlng.

elevation
Sends GET https://maps.googleapis.com/maps/api/elevation/json. You must send locations.

timezone
Sends GET https://maps.googleapis.com/maps/api/timezone/json. You must send location and timestamp.

Input port: input

This port is required. Send one object. One Google Maps / Places request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"geocode"}.

operation
Which official HTTP operation to run. EXACT values: geocode or reverse_geocode or elevation or timezone. Default: first listed or instance operation. Example: 'geocode'.
Optional. Text.
Allowed values: geocode, reverse_geocode, elevation, or timezone.

address
Sent as path, query, or JSON body field address for the selected operation. Do not put secrets here.
Optional. Text. Required when you run geocode.
Allowed values: Text this field accepts. Leave it empty to omit it.

language
Sent as path, query, or JSON body field language for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

latlng
Sent as path, query, or JSON body field latlng for the selected operation. Do not put secrets here.
Optional. Text. Required when you run reverse_geocode.
Allowed values: Text this field accepts. Leave it empty to omit it.

location
Sent as path, query, or JSON body field location for the selected operation. Do not put secrets here.
Optional. Text. Required when you run timezone.
Allowed values: Text this field accepts. Leave it empty to omit it.

locations
Sent as path, query, or JSON body field locations for the selected operation. Do not put secrets here.
Optional. Text. Required when you run elevation.
Allowed values: Text this field accepts. Leave it empty to omit it.

region
Sent as path, query, or JSON body field region for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

timestamp
Sent as path, query, or JSON body field timestamp for the selected operation. Do not put secrets here.
Optional. Text. Required when you run timezone.
Allowed values: Text this field accepts. Leave it empty to omit it.

components
Geocode components filter (country:US or postal_code:94043). geocode.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

bounds
Geocode bounds bias as sw or ne lat,lng. geocode. Example: 34.1,-118.5 or 34.3,-118.2.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

result_type
reverse_geocode result_type (street_address or locality or …).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

location_type
reverse_geocode location_type. EXACT: ROOFTOP or RANGE_INTERPOLATED or GEOMETRIC_CENTER or APPROXIMATE.
Optional. Text.
Allowed values: ROOFTOP or RANGE_INTERPOLATED or GEOMETRIC_CENTER or APPROXIMATE.

path
elevation path, sampled path as lat,lng or lat,lng. Use with samples.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

samples
elevation samples along path. Example: 8.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact ok on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Provider HTTP status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is omitted. EXACT: geocode, reverse_geocode, elevation, timezone.
Required. Choice. Default is geocode.
Allowed values: geocode, reverse_geocode, elevation, or timezone.

Key
Stored as key. Provider secret. the connector auth type query. Bind a StudioQuack secret. Never log, never put on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
