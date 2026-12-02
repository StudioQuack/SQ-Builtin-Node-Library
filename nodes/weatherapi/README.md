WEATHERAPI

What this node is for

Operations: current, forecast, history, astronomy, timezone, sports.
https://www.weatherapi.com/docs/. WeatherAPI.com terms. Query param key. Commercial
redistribution licensed. Secrets stay in settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.weatherapi.com/v1. The Key setting is sent as the query parameter
key. On success the output has status ok, the HTTP status, and data with the parsed
body. Leave optional fields blank when you are not using them. Keep credentials in the
settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

current

GET https://api.weatherapi.com/v1/current.json. Requires q. Query fields: q, aqi, and
lang.

forecast

GET https://api.weatherapi.com/v1/forecast.json. Requires q. Query fields: q, days, aqi,
alerts, hour, and lang.

history

GET https://api.weatherapi.com/v1/history.json. Requires q and dt. Query fields: q, dt,
hour, and lang.

astronomy

GET https://api.weatherapi.com/v1/astronomy.json. Requires q. Query fields: q and dt.

timezone

GET https://api.weatherapi.com/v1/timezone.json. Requires q. Query fields: q.

sports

GET https://api.weatherapi.com/v1/sports.json. Requires q. Query fields: q.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One WeatherAPI
request. Set operation plus the fields that operation requires. Do not put secrets on
this port. Example: {"operation":"current"}.

operation

Which official HTTP operation to run. Accepted values: current or forecast or history or
astronomy or timezone or sports. Default: first listed or instance operation. Example:
'current'. Optional.
Allowed values: current, forecast, history, astronomy, timezone, and sports.
Default: first listed or instance operation.

alerts

Weather alerts. Accepted values: yes or no. forecast. Optional.
Allowed values: yes and no.

aqi

Air quality. Accepted values: yes or no. current / forecast. Optional.
Allowed values: yes and no.

days

Forecast days from 1 to 14 (plan-dependent). forecast. Example: 3. Optional.
Allowed values: text.

dt

Date yyyy-MM-dd for history / astronomy. Required on history. Example: 2026-01-01.
Optional here. Required for history.
Allowed values: text.

q

Query: city, lat,lon, US zip, UK postcode, or IP. Required. Example: London or
48.8567,2.3508. Optional here. Required for current, forecast, history, astronomy,
timezone, and sports.
Allowed values: text.

hour

Hour from 0 to 23 for forecast/history. Example: 14. https://www.weatherapi.com/docs/
Optional.
Allowed values: a number from 0 to 23.

lang

Condition text language. current/forecast/history. Example: es. Optional.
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

Default operation when input.operation is omitted. Accepted values: current, forecast,
history, astronomy, timezone, sports. Required.
Allowed values: current, forecast, history, astronomy, timezone, and sports.
Default: current.

Key

Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT. Store this as
a credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout Seconds

Connect+read timeout seconds. Default 20. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 20.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
