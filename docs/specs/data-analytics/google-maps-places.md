GOOGLE MAPS / PLACES

What this node is for

This node is for Google Maps / Places. Google Maps / Places.
Operations: geocode, reverse_geocode, elevation, timezone.
Docs: https://developers.google.com/maps/documentation/geocoding/overview.
Maps Platform Terms.
Billing per SKU.
Do not scrape Google Maps.
Google's current Geocoding documentation describes a newer address endpoint on geocode.googleapis.com. This node calls the Geocoding, Elevation, and Time Zone paths in the node definition, on maps.googleapis.com. It does not call Places API (New) or Routes.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting key is added on the query string. It is not a header.
The base address is https://maps.googleapis.com.

Operations

geocode
GET https://maps.googleapis.com/maps/api/geocode/json
Required fields: address.
Query fields: address, region, language, components, bounds.

reverse_geocode
GET https://maps.googleapis.com/maps/api/geocode/json
Required fields: latlng.
Query fields: latlng, language, result_type, location_type.

elevation
GET https://maps.googleapis.com/maps/api/elevation/json
Required fields: locations.
Query fields: locations, path, samples.

timezone
GET https://maps.googleapis.com/maps/api/timezone/json
Required fields: location, timestamp.
Query fields: location, timestamp, language.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Google Maps / Places request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'geocode'.
Allowed values: geocode, reverse_geocode, elevation, or timezone.
Leave this blank to use the Operation setting.

address
Optional. Text. The street address or Plus Code to geocode. Required for geocode. This node sends it to the geocode path in the definition.
Allowed values: Address text.
Required when the operation is geocode.

language
Optional. Text. A language code for the result text.
Allowed values: A language code.
Also sent on geocode as query, reverse_geocode as query, timezone as query.

latlng
Optional. Text. Latitude and longitude separated by a comma. Required for reverse geocode.
Allowed values: A latitude, then a comma, then a longitude.
Required when the operation is reverse_geocode.

location
Optional. Text. Latitude and longitude separated by a comma. Required for timezone.
Allowed values: A latitude, then a comma, then a longitude.
Required when the operation is timezone.

locations
Optional. Text. One or more latitude,longitude pairs for elevation.
Allowed values: Latitude and longitude pairs.
Required when the operation is elevation.

region
Optional. Text. A region bias for geocode, such as us or uk.
Allowed values: A short region code.
Also sent on geocode as query.

timestamp
Optional. Text. Seconds since 1970-01-01 UTC. Required for timezone.
Allowed values: A whole number of seconds.
Required when the operation is timezone.

components
Optional. Text. Geocode components filter (country:US then a vertical bar then postal_code:94043). geocode.
Allowed values: text. Leave it empty to omit it.
Also sent on geocode as query.

bounds
Optional. Text. Geocode bounds bias as sw or ne lat,lng. geocode. Example: 34.1,-118.5 then a vertical bar then 34.3,-118.2.
Allowed values: text. Leave it empty to omit it.
Also sent on geocode as query.

result_type
Optional. Text. reverse_geocode result_type (street_address or locality).
Allowed values: text. Leave it empty to omit it.
Also sent on reverse_geocode as query.

location_type
Optional. Text. reverse_geocode location_type.
Allowed values: ROOFTOP, RANGE_INTERPOLATED, GEOMETRIC_CENTER, or APPROXIMATE.
Also sent on reverse_geocode as query.

path
Optional. Text. elevation path, sampled path as lat,lng or lat,lng. Use with samples.
Allowed values: text. Leave it empty to omit it.
Also sent on elevation as query.

samples
Optional. A number. elevation samples along path. Example: 8.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on elevation as query.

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
Allowed values: geocode, reverse_geocode, elevation, or timezone.
Default: geocode.

Key
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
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
