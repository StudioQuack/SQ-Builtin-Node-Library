TOMORROW.IO

What this node is for

Operations: realtime, forecast, historical, timelines.
https://docs.tomorrow.io/reference/realtime-weather. Tomorrow.io REST v4
(https://api.tomorrow.io/v4). Auth apikey query
(https://docs.tomorrow.io/reference/api-authentication). timesteps=best on /timelines is
deprecated and returns 1h. Secrets stay in settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.tomorrow.io/v4. The Apikey setting is sent as the query parameter
apikey. On success the output has status ok, the HTTP status, and data with the parsed
body. Leave optional fields blank when you are not using them. Keep credentials in the
settings. The vendor accepts the access key as the apikey query parameter or as an
apikey header. This node sends it as the apikey query parameter.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

realtime

GET https://api.tomorrow.io/v4/weather/realtime. Requires location. Query fields:
location and units.

forecast

GET https://api.tomorrow.io/v4/weather/forecast. Requires location. Query fields:
location, units, timesteps, startTime, and endTime.

historical

GET https://api.tomorrow.io/v4/weather/history/recent. Requires location. Query fields:
location, units, timesteps, startTime, and endTime.

timelines

GET https://api.tomorrow.io/v4/timelines. Requires location. Query fields: location,
fields, timesteps, units, startTime, endTime, and timezone.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One Tomorrow.io
request. Set operation plus the fields that operation requires. Do not put secrets on
this port. Example: {"operation":"realtime"}.

operation

Which official HTTP operation to run. Accepted values: realtime or forecast or
historical or timelines. Default: first listed or instance operation. Example:
'realtime'. Optional.
Allowed values: realtime, forecast, historical, and timelines.
Default: first listed or instance operation.

fields

Comma-separated Tomorrow fields for timelines. Example: temperature,humidity,windSpeed.
Optional.
Allowed values: text.

location

Lat,lon or place name. Required on all weather ops. Example: 42.3478,-71.0466 or new
york. Optional here. Required for realtime, forecast, historical, and timelines.
Allowed values: text.

timesteps

Timestep list. forecast/historical/timelines. Accepted includes 1m or 5m or 15m or 30m
or 1h or 1d. Example: 1h. Optional.
Allowed values: Timestep, 5m, 15m, 30m, and 1h.

units

Accepted values: metric or imperial or si. All weather ops. Example: metric. Optional.
Allowed values: metric, imperial, and si.

startTime

ISO8601 start for timelines / forecast / historical. Example: 2026-01-15T00:00:00Z.
https://docs.tomorrow.io/reference/weather-forecast Optional.
Allowed values: text.

endTime

ISO8601 end for timelines / forecast / historical. Example: 2026-01-16T00:00:00Z.
Optional.
Allowed values: text.

timezone

IANA timezone for timelines. Example: America/New_York. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: {status:'ok', http_status, data}.
Secrets never echoed. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.

status

Exact ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body (or raw text if not JSON). Never includes the API secret. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is omitted. Accepted values: realtime, forecast,
historical, timelines. Required.
Allowed values: realtime, forecast, historical, and timelines.
Default: realtime.

Apikey

Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT. Store this as
a credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout Seconds

Connect+read timeout seconds. Default 25. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
