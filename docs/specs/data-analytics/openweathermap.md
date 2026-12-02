OPENWEATHERMAP

What this node is for

This node is for OpenWeatherMap. OpenWeatherMap.
Operations: weather_current, weather_forecast5, onecall, geo_direct.
Docs: https://openweathermap.org/current.
OpenWeather terms.
One Call 3.0 is a separate SKU.
Do not use retired /data/2.5/onecall.
OpenWeatherMap also documents One Call 4.0. This node calls /data/3.0/onecall for the onecall operation. Current weather and the 5 day forecast require lat and lon. The key setting is sent as the appid query parameter.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting appid is added on the query string. It is not a header.
The base address is https://api.openweathermap.org.

Operations

weather_current
GET https://api.openweathermap.org/data/2.5/weather
Required fields: lat, lon.
Query fields: lat, lon, units, lang.

weather_forecast5
GET https://api.openweathermap.org/data/2.5/forecast
Required fields: lat, lon.
Query fields: lat, lon, units, lang.

onecall
GET https://api.openweathermap.org/data/3.0/onecall
Required fields: lat, lon.
Query fields: lat, lon, units, lang, exclude.

geo_direct
GET https://api.openweathermap.org/geo/1.0/direct
Required fields: q.
Query fields: q, limit.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One OpenWeatherMap request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'weather_current'.
Allowed values: weather_current, weather_forecast5, onecall, or geo_direct.
Leave this blank to use the Operation setting.

exclude
Optional. Text. Parts to leave out of the onecall response, separated by commas. Sent only on onecall.
Allowed values: A comma separated list of onecall parts.
Also sent on onecall as query.

lang
Optional. Text. A language code for the place name and the weather description. OpenWeather documents codes such as en, fr, de, es, zh_cn, and pt_br.
Allowed values: A language code.
Also sent on weather_current as query, weather_forecast5 as query, onecall as query.

lat
Optional. Text. Latitude in decimal degrees. Required for current weather, the 5 day forecast, and onecall.
Allowed values: A decimal from minus 90 to 90.
Required when the operation is weather_current, weather_forecast5, or onecall.

limit
Optional. Text. How many geocoding matches to return. Sent on geo direct.
Allowed values: A whole number.
Also sent on geo_direct as query.

lon
Optional. Text. Longitude in decimal degrees. Required with lat for the weather operations.
Allowed values: A decimal from minus 180 to 180.
Required when the operation is weather_current, weather_forecast5, or onecall.

q
Optional. Text. The place name for direct geocoding, such as London or London,GB. Required for geo direct.
Allowed values: A place name.
Required when the operation is geo_direct.

units
Optional. Text. The unit system. OpenWeather uses standard (Kelvin), metric (Celsius), or imperial (Fahrenheit). If you omit it, OpenWeather uses standard.
Allowed values: standard, metric, or imperial.
Also sent on weather_current as query, weather_forecast5 as query, onecall as query.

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
Allowed values: weather_current, weather_forecast5, onecall, or geo_direct.
Default: weather_current.

Appid
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Units
Optional. Text. Units: standard or metric or imperial. Default metric.
Allowed values: text, unless the description above names a tighter set.
Default: metric.

Lang
Optional. Text. Optional response language code.
Allowed values: text, unless the description above names a tighter set.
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
