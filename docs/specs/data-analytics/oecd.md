OECD

What this node is for

This node is for OECD. OECD.
Operations: dataflow_list, data_get.
Docs: https://www.oecd.org/en/data/insights/data-explainers/2024/09/api.html.
SDMX REST 2.0 https://sdmx.oecd.org/public/swagger/index.html?urls.primaryName=v2.
Host https://sdmx.oecd.org/public/rest/v2.
stats.oecd.org went offline 2024-07-01.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
This call does not send an API key.
The base address is https://sdmx.oecd.org/public/rest/v2.

Operations

dataflow_list
GET https://sdmx.oecd.org/public/rest/v2/structure/dataflow///
Required fields: none.

data_get
GET https://sdmx.oecd.org/public/rest/v2/data/dataflow/{agencyID}/{dataflowID}/{version}/{key}
Required fields: agencyID, dataflowID, version, key.
Query fields: time_period, dimensionAtObservation, attributes, measures, updatedAfter, firstNObservations, lastNObservations, detail, includeHistory, asOf.
time_period is sent as the query parameter c[TIME_PERIOD].


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One OECD request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'dataflow_list'.
Allowed values: dataflow_list or data_get.
Leave this blank to use the Operation setting.

agencyID
Optional. Text. SDMX agency id for data_get. Example: OECD.SDD.NAD.
Allowed values: text. Leave it empty to omit it.
Required when the operation is data_get.

dataflowID
Optional. Text. SDMX dataflow id. Example: DSD_NAMAIN1@DF_QNA.
Allowed values: text. Leave it empty to omit it.
Required when the operation is data_get.

dimensionAtObservation
Optional. Text. The node passes this value through.
Allowed values: TIME_PERIOD or AllDimensions.
Also sent on data_get as query.

key
Optional. Text. SDMX series key. Use a star for all. Example: AUS.A.G.
Allowed values: text. Leave it empty to omit it.
Required when the operation is data_get.

version
Optional. Text. Dataflow version or + for latest. Example: 1.0.
Allowed values: text. Leave it empty to omit it.
Required when the operation is data_get.

time_period
Optional. Text. data_get time filter, sent as c[TIME_PERIOD]. Operators ge:/le:/eq: joined with +. Example: ge:2020-Q1+le:2024-Q4.
Allowed values: text. Leave it empty to omit it.
Also sent on data_get as query.

firstNObservations
Optional. A number. data_get: first N observations per series. Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on data_get as query.

lastNObservations
Optional. A number. data_get: last N observations per series (most recent). Example: 1.
Allowed values: a number. Leave it empty when you are not setting it.
Also sent on data_get as query.

detail
Optional. Text. data_get detail level. Default full.
Allowed values: full, dataonly, serieskeysonly, or nodata.
Also sent on data_get as query.

includeHistory
Optional. Yes or no. data_get: include previous versions of the data. Default false.
Allowed values: yes or no.
Also sent on data_get as query.

asOf
Optional. Text. data_get: data as it was at this point in time (ISO 8601). Example: 2024-01-01T00:00:00Z.
Allowed values: text. Leave it empty to omit it.
Also sent on data_get as query.

attributes
Optional. Text. attributes query.
Allowed values: all, none, or dsds.
Also sent on data_get as query.

measures
Optional. Text. measures query.
Allowed values: all or none.
Also sent on data_get as query.

updatedAfter
Optional. Text. ISO timestamp to return only updates after this time.
Allowed values: text. Leave it empty to omit it.
Also sent on data_get as query.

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
Allowed values: dataflow_list or data_get.
Default: dataflow_list.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 45. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 45.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
