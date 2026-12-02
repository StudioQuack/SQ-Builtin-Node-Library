US CENSUS BUREAU

What this node is for

Operations: census_get, geography_list.
https://www.census.gov/data/developers/guidance/api-user-guide.html. Census Data API
(https://api.census.gov/data). A free API key is required for all queries as of 2026
(https://www.census.gov/library/video/2026/adrm/requesting-a-census-data-api-key.html).
US Government work is generally public domain plus embargo notes. Secrets stay in
settings.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.census.gov/data. The Key setting is sent as the query parameter
key. On success the output has status ok, the HTTP status, and data with the parsed
body. Leave optional fields blank when you are not using them. Keep credentials in the
settings.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

census_get

GET https://api.census.gov/data/{vintage}/{dataset}. Requires vintage, dataset, get, and
for. Path fields: vintage and dataset. Query fields: get, for, and in.

geography_list

GET https://api.census.gov/data/{vintage}/{dataset}/geography.json. Requires vintage and
dataset. Path fields: vintage and dataset.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One US Census
Bureau request. Set operation plus the fields that operation requires. Do not put
secrets on this port. Example: {"operation":"census_get"}.

operation

Which official HTTP operation to run. Accepted values: census_get or geography_list.
Default: first listed or instance operation. Example: 'census_get'. Optional.
Allowed values: census_get and geography_list.
Default: first listed or instance operation.

dataset

Required for census_get and geography_list. Two path segments program/dataset (e.g.
dec/sf1, acs/acs5). Single segment like dec returns a catalog, not rows. Optional here.
Required for census_get and geography_list.
Allowed values: text.

for

Geography clause. Required on census_get. Example: county: or state:06. Optional here.
Required for census_get.
Allowed values: text.

get

Comma-separated Census variables. Required on census_get. Example: NAME,B01001_001E.
https://www.census.gov/data/developers/guidance/api-user-guide.html Optional here.
Required for census_get.
Allowed values: text.

in

Parent geography. census_get. Example: state:06. Optional.
Allowed values: text.

vintage

Required for census_get and geography_list. Four-digit dataset year in the URL path.
Example: 2010. Optional here. Required for census_get and geography_list.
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

Default operation when input.operation is omitted. Accepted values: census_get,
geography_list. Required.
Allowed values: census_get and geography_list.
Default: census_get.

Key

Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT. Store this as
a credential. Do not send it on the input. Required.
Allowed values: a secret.

Vintage

Default year/vintage, e.g. 2023. Optional here. Required for census_get and
geography_list.
Allowed values: text.

Dataset

Default dataset path, e.g. acs/acs1. Optional here. Required for census_get and
geography_list.
Allowed values: text.

Timeout Seconds

Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 30.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: {status:'ok',
http_status, data}. Secrets never echoed. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.
