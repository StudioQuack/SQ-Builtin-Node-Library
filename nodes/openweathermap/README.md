OpenWeatherMap

What this node is for

Operations: weather_current, weather_forecast5, onecall, geo_direct. Docs: https://openweathermap.org/current. OpenWeather terms.

How it works

The node calls https://api.openweathermap.org. The secret stored as appid is sent as a query parameter and stays on the node. Do not put it on the input. The default wait is 20 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. weather_current sends GET /data/2.5/weather. Required fields: lat, lon. Query fields: lat, lon, units, lang. weather_forecast5 sends GET /data/2.5/forecast. Required fields: lat, lon. Query fields: lat, lon, units, lang. onecall sends GET /data/3.0/onecall. Required fields: lat, lon. Query fields: lat, lon, units, lang, exclude. geo_direct sends GET /geo/1.0/direct. Required fields: q. Query fields: q, limit.

Input port: input

This port is required. One OpenWeatherMap request. Set operation plus the fields that operation requires. Delivered as the input. Do not put secrets on this port. Example: {"operation":"weather_current"}.

operation

Which official HTTP operation to run. EXACT values: weather_current, weather_forecast5, onecall, geo_direct. Default: first listed or instance operation. Example: 'weather_current'.
Text. Optional.

exclude

Sent as path, query, or JSON body field exclude for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by onecall.

lang

Sent as path, query, or JSON body field lang for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by weather_current, weather_forecast5, onecall.

lat

Sent as path, query, or JSON body field lat for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for weather_current, weather_forecast5, onecall.

limit

Sent as path, query, or JSON body field limit for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by geo_direct.

lon

Sent as path, query, or JSON body field lon for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for weather_current, weather_forecast5, onecall.

q

Sent as path, query, or JSON body field q for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Required for geo_direct.

units

Sent as path, query, or JSON body field units for the selected operation. Omit when unused. Do not put secrets here.
Text. Optional. Used by weather_current, weather_forecast5, onecall.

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

Default operation when input.operation is omitted. EXACT: weather_current, weather_forecast5, onecall, geo_direct.
Stored as operation. Required. Choice. Default: weather_current. Allowed values: weather_current, weather_forecast5, onecall, geo_direct.

Appid

Provider secret. this node auth type query. Bind a StudioQuack secret. Never log, never put on INPUT.
Stored as appid. Required. Secret.

Units

Units: standard, metric, imperial. Default metric.
Stored as units. Optional. Text. Default: metric.

Lang

Optional response language code.
Stored as lang. Optional. Text.

Timeout Seconds

Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Stored as timeout_seconds. Optional. Number. Default: 20.

When the call fails

Success: {status:'ok', http_status, data}. Secrets never echoed. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
