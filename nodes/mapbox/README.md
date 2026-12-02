MAPBOX

What this node is for

This node calls Mapbox for geocoding, directions, isochrones, and tile queries. Use it when a
workflow needs a place, a route, or a map lookup.

How it works

Mapbox official API. Operations: geocode, reverse, directions, isochrone, tilequery. The node
sends access_token as a query parameter. Calls go to https://api.mapbox.com. Choose the
operation in settings, or send operation on the input to override it for one run. Fill the
fields that operation needs. Secrets stay in settings. Do not put them on the input.

Operations

geocode
The call is GET /search/geocode/v6/forward. Required on this operation: q. Query fields: q,
limit, country, proximity, types, language.

reverse
The call is GET /search/geocode/v6/reverse. Required on this operation: longitude, latitude.
Query fields: longitude, latitude, types, language.

directions
The call is GET /directions/v5/mapbox/{profile}/{coordinates}. Required on this operation:
profile, coordinates. Query fields: geometries, overview.

isochrone
The call is GET /isochrone/v1/mapbox/{profile}/{coordinates}. Required on this operation:
profile, coordinates, contours_minutes. Query fields: contours_minutes.

tilequery
The call is GET /v4/{tileset}/tilequery/{coordinates}.json. Required on this operation: tileset,
coordinates. Query fields: radius, limit.

Input port: input

This port is required. Send one object. One Mapbox request. Set operation plus the fields that
operation requires. Delivered as inputVariables.input. Do not put secrets on this port. Example:
{"operation":"geocode"}.

operation
Which official HTTP operation to run. Accepted values: geocode or reverse or directions or
isochrone or tilequery. Default: first listed or instance operation. Example: 'geocode'.
Optional. Text. The stored default is first.
Allowed values: geocode or reverse or directions or isochrone or tilequery.

contours_minutes
Isochrone minutes, comma-separated. Official contours_minutes. Example: 5,10,15.
Optional. Text.
Allowed values: text, as described above.

coordinates
lng,lat or polyline for directions / isochrone / tilequery. Example:
Negative 122.42,37.78;-122.45,37.91.
Optional. Text.
Allowed values: text, as described above.

country
ISO country filter for geocode. Example: US.
Optional. Text.
Allowed values: text, as described above.

geometries
directions geometries. Accepted values: geojson or polyline or polyline6.
Optional. Text.
Allowed values: geojson or polyline or polyline6.

language
IETF language for geocode / reverse. Example: en.
Optional. Text.
Allowed values: text, as described above.

latitude
Latitude for reverse. Official latitude. Example: 38.8977.
Optional. A number.
Allowed values: a number, as described above.

limit
Max results for geocode / tilequery.
Optional. A number.
Allowed values: a number, as described above.

longitude
Longitude for reverse. Official longitude. Example: -77.0365.
Optional. A number.
Allowed values: a number, as described above.

overview
directions overview. Accepted values: full or simplified or false.
Optional. Text.
Allowed values: full or simplified or false.

profile
Routing profile. Accepted values: mapbox/driving or mapbox/walking or mapbox/cycling or
mapbox/driving-traffic.
Optional. Text.
Allowed values: mapbox/driving or mapbox/walking or mapbox/cycling or mapbox/driving-traffic.

proximity
Bias lng,lat for geocode.
Optional. Text.
Allowed values: text, as described above.

q
Forward-geocode search text for geocode. Official q. Example: 1600 Pennsylvania Ave.
Optional. Text.
Allowed values: text, as described above.

radius
tilequery radius meters.
Optional. A number.
Allowed values: a number, as described above.

tileset
Tileset id for tilequery. Example: mapbox.mapbox-streets-v8.
Optional. Text.
Allowed values: text, as described above.

types
Feature types for geocode / reverse. Example: address,poi.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. Success: {status:'ok', http_status, data}. Secrets never
echoed. A failed call raises an error the workflow can catch on an error boundary.

status
Exact ok on HTTP 2xx.
Optional. Text.
Allowed values: text, as described above.

http_status
Provider HTTP status code.
Optional. A number.
Allowed values: a number, as described above.

data
Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Default operation when input.operation is omitted. Accepted
values: geocode, reverse, directions, isochrone, tilequery.
Required. A choice. The stored default is geocode.
Allowed values: geocode, reverse, directions, isochrone, tilequery.

Access Token
The stored name is access_token. Provider secret. this node auth type query. Bind a a secret
stored on the node. Never log, never put on input.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Timeout Seconds
The stored name is timeout_seconds. Connect+read timeout seconds. Default 20. Keep under the
daemon sandbox request budget.
Optional. A number. The stored default is 20.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry. If the status is unauthorized or
forbidden, replace the credential in settings. Do not paste it into the input.
