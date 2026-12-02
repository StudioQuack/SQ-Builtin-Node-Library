HERE MAPS

What this node is for

This node geocodes, reverse geocodes, discovers places, and calculates a route with HERE. The key is sent as the apiKey query parameter.

How it works

The credential in settings is sent as the query parameter apiKey. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

geocode
Sends GET https://geocode.search.hereapi.com/v1/geocode. You must send q.

reverse
Sends GET https://geocode.search.hereapi.com/v1/revgeocode. You must send at.

discover
Sends GET https://discover.search.hereapi.com/v1/discover. You must send q.

route
Sends GET https://router.hereapi.com/v8/routes. You must send origin and destination.

Input port: input

This port is required. Send one object. One HERE Maps request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"geocode"}.

operation
Which official HTTP operation to run. EXACT values: geocode or reverse or discover or route. Default: first listed or instance operation. Example: 'geocode'.
Optional. Text.
Allowed values: geocode, reverse, discover, or route.

at
Sent as path, query, or JSON body field at for the selected operation. Do not put secrets here.
Optional. Text. Required when you run reverse.
Allowed values: Text this field accepts. Leave it empty to omit it.

destination
Sent as path, query, or JSON body field destination for the selected operation. Do not put secrets here.
Optional. Text. Required when you run route.
Allowed values: Text this field accepts. Leave it empty to omit it.

lang
Sent as path, query, or JSON body field lang for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

limit
Sent as path, query, or JSON body field limit for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

origin
Sent as path, query, or JSON body field origin for the selected operation. Do not put secrets here.
Optional. Text. Required when you run route.
Allowed values: Text this field accepts. Leave it empty to omit it.

q
Sent as path, query, or JSON body field q for the selected operation. Do not put secrets here.
Optional. Text. Required when you run geocode or discover.
Allowed values: Text this field accepts. Leave it empty to omit it.

return
Sent as path, query, or JSON body field return for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

transportMode
Sent as path, query, or JSON body field transportMode for the selected operation. Do not put secrets here.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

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
Default operation when input.operation is omitted. EXACT: geocode, reverse, discover, route.
Required. Choice. Default is geocode.
Allowed values: geocode, reverse, discover, or route.

Apikey
Stored as apiKey. Provider secret. the connector auth type query. Bind a StudioQuack secret. Never log, never put on input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout Seconds
Stored as timeout_seconds. Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Secrets never echoed. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
