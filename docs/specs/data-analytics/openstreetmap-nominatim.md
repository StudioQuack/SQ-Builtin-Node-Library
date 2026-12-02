OPENSTREETMAP / NOMINATIM

What this node is for

This node is for OpenStreetMap / Nominatim. OpenStreetMap / Nominatim.
Operations: nominatim_search, nominatim_reverse, nominatim_lookup.
Docs: https://nominatim.org/release-docs/latest/api/Overview/.
OSMF Nominatim usage policy: max ~1 req/s, identifying UA, ODbL attribution.
Do not automate public nominatim.openstreetmap.org as a generic platform geocoder.
Set nominatim_host to a host you are allowed to use (self-hosted or commercial).

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
This call does not send an API key.
The host comes from the settings. The spec does not fix a full host.

Operations

nominatim_search
GET https:{nominatim_host}/search?format=jsonv2
Required fields: nominatim_host, q.
Query fields: q, limit, countrycodes, addressdetails, email.

nominatim_reverse
GET https:{nominatim_host}/reverse?format=jsonv2
Required fields: nominatim_host, lat, lon.
Query fields: lat, lon, zoom, addressdetails, email.

nominatim_lookup
GET https:{nominatim_host}/lookup?format=jsonv2
Required fields: nominatim_host, osm_ids.
Query fields: osm_ids, email.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One OpenStreetMap / Nominatim request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'nominatim_search'.
Allowed values: nominatim_search, nominatim_reverse, or nominatim_lookup.
Leave this blank to use the Operation setting.

addressdetails
Optional. Text. Set to 1 to include the address breakdown. Set to 0 to leave it out. Nominatim's own default is 0.
Allowed values: 0 or 1.
Also sent on nominatim_search as query, nominatim_reverse as query.

countrycodes
Optional. Text. Comma separated country codes that limit the search, such as gb,us.
Allowed values: Comma separated country codes.
Also sent on nominatim_search as query.

email
Optional. Text. A contact email sent with the request so a public server can identify the caller.
Allowed values: An email address, or empty.
Also sent on nominatim_search as query, nominatim_reverse as query, nominatim_lookup as query.

lat
Optional. Text. Latitude. Required for reverse.
Allowed values: A decimal latitude.
Required when the operation is nominatim_reverse.

limit
Optional. Text. The most results to return. Nominatim's own default is 10 and the maximum is 40. It may return fewer.
Allowed values: A whole number up to 40.
Also sent on nominatim_search as query.

lon
Optional. Text. Longitude. Required for reverse.
Allowed values: A decimal longitude.
Required when the operation is nominatim_reverse.

nominatim_host
Optional. Text. The Nominatim server address, including the scheme, with no path. The public server is https://nominatim.openstreetmap.org. Required for every operation.
Allowed values: A server origin.
Required when the operation is nominatim_search, nominatim_reverse, or nominatim_lookup.

osm_ids
Optional. Text. The OpenStreetMap ids for lookup. Required for lookup.
Allowed values: Comma separated ids.
Required when the operation is nominatim_lookup.

q
Optional. Text. The free form place or address. Required for search. Do not send this together with a structured address. This node only has the free form field.
Allowed values: Place or address text.
Required when the operation is nominatim_search.

zoom
Optional. Text. How detailed the reverse result should be.
Allowed values: The zoom value that server expects.
Also sent on nominatim_reverse as query.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: {status:'ok', http_status, data}.
Secrets never echoed.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is omitted.
Allowed values: nominatim_search, nominatim_reverse, or nominatim_lookup.
Default: nominatim_search.

Nominatim Host
Required. Text. Nominatim host you are allowed to query (no scheme). Example: nominatim.example.com. Do not use nominatim.openstreetmap.org as a generic platform geocoder.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Email
Optional. Text. Courtesy Nominatim email= query.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
