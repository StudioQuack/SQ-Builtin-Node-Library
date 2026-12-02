MAPBOX

What this node is for

This node is for Mapbox. Mapbox.
Operations: geocode, reverse, directions, isochrone, tilequery.
Docs: https://docs.mapbox.com/api/search/geocoding/.
Mapbox ToS.
Geocoding v6 (https://docs.mapbox.com/api/search/geocoding/).
Directions v5.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is added on the query string. It is not a header.
The base address is https://api.mapbox.com.

Operations

geocode
GET https://api.mapbox.com/search/geocode/v6/forward
Required fields: q.
Query fields: q, limit, country, proximity, types, language.

reverse
GET https://api.mapbox.com/search/geocode/v6/reverse
Required fields: longitude, latitude.
Query fields: longitude, latitude, types, language.

directions
GET https://api.mapbox.com/directions/v5/mapbox/{profile}/{coordinates}
Required fields: profile, coordinates.
Query fields: geometries, overview.

isochrone
GET https://api.mapbox.com/isochrone/v1/mapbox/{profile}/{coordinates}
Required fields: profile, coordinates, contours_minutes.
Query fields: contours_minutes.

tilequery
GET https://api.mapbox.com/v4/{tileset}/tilequery/{coordinates}.json
Required fields: tileset, coordinates.
Query fields: radius, limit.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Mapbox request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'geocode'.
Allowed values: geocode, reverse, directions, isochrone, or tilequery.
Leave this blank to use the Operation setting.

contours_minutes
Optional. Text. Isochrone minutes, comma-separated. Official contours_minutes. Example: 5,10,15.
Allowed values: text. Leave it empty to omit it.
Required when the operation is isochrone.

coordinates
Optional. Text. lng,lat or polyline for directions / isochrone / tilequery. Example: -122.42,37.78;-122.45,37.91.
Allowed values: text. Leave it empty to omit it.
Required when the operation is directions, isochrone, or tilequery.

country
Optional. Text. ISO country filter for geocode. Example: US.
Allowed values: text. Leave it empty to omit it.
Also sent on geocode as query.

geometries
Optional. Text. directions geometries.
Allowed values: geojson, polyline, or polyline6.
Also sent on directions as query.

language
Optional. Text. IETF language for geocode / reverse. Example: en.
Allowed values: text. Leave it empty to omit it.
Also sent on geocode as query, reverse as query.

latitude
Optional. A number. Latitude for reverse. Official latitude. Example: 38.8977.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is reverse.

limit
Optional. A number. Max results for geocode / tilequery.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on geocode as query, tilequery as query.

longitude
Optional. A number. Longitude for reverse. Official longitude. Example: -77.0365.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Required when the operation is reverse.

overview
Optional. Text. directions overview.
Allowed values: full, simplified, or false.
Also sent on directions as query.

profile
Optional. Text. Routing profile.
Allowed values: mapbox/driving, mapbox/walking, mapbox/cycling, or mapbox/driving-traffic.
Required when the operation is directions or isochrone.

proximity
Optional. Text. Bias lng,lat for geocode.
Allowed values: text. Leave it empty to omit it.
Also sent on geocode as query.

q
Optional. Text. Forward-geocode search text for geocode. Official q. Example: 1600 Pennsylvania Ave.
Allowed values: text. Leave it empty to omit it.
Required when the operation is geocode.

radius
Optional. A number. tilequery radius meters.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on tilequery as query.

tileset
Optional. Text. Tileset id for tilequery. Example: mapbox.mapbox-streets-v8.
Allowed values: text. Leave it empty to omit it.
Required when the operation is tilequery.

types
Optional. Text. Feature types for geocode / reverse. Example: address,poi.
Allowed values: text. Leave it empty to omit it.
Also sent on geocode as query, reverse as query.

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
Allowed values: geocode, reverse, directions, isochrone, or tilequery.
Default: geocode.

Access Token
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 20.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
