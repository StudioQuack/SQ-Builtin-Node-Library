NASA

What this node is for

This node is for NASA. NASA.
Operations: apod, neo_feed, neo_lookup, neo_browse, donki_cme, donki_flares, donki_notifications, epic (aliases neo, donki, earth_imagery).
Docs: https://api.nasa.gov/.
NASA Open APIs.
Query api_key.
DEMO_KEY is rate-limited.
NASA's API page says the Astronomy Picture of the Day call has moved to a WordPress endpoint, and that the legacy APOD API is scheduled to go offline on 1 December 2026. This node still calls the legacy path /planetary/apod on api.nasa.gov. That is what the product sends. The api key is sent as a query parameter.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting api_key is added on the query string. It is not a header.
The base address is https://api.nasa.gov.

Operations

apod
GET https://api.nasa.gov/planetary/apod
Required fields: none.
Query fields: date, start_date, end_date.

neo_feed
GET https://api.nasa.gov/neo/rest/v1/feed
Required fields: none.
Query fields: start_date, end_date.

neo_lookup
GET https://api.nasa.gov/neo/rest/v1/neo/{asteroid_id}
Required fields: asteroid_id.

neo_browse
GET https://api.nasa.gov/neo/rest/v1/neo/browse
Required fields: none.
Query fields: page, size.

donki_cme
GET https://api.nasa.gov/DONKI/CME
Required fields: none.
Query fields: startDate, endDate.

donki_flares
GET https://api.nasa.gov/DONKI/FLR
Required fields: none.
Query fields: startDate, endDate.

donki_notifications
GET https://api.nasa.gov/DONKI/notifications
Required fields: none.
Query fields: startDate, endDate, type.

epic
GET https://api.nasa.gov/EPIC/api/natural
Required fields: none.
Query fields: date.

neo
GET https://api.nasa.gov/neo/rest/v1/feed
Required fields: none.
Query fields: start_date, end_date.

donki
GET https://api.nasa.gov/DONKI/notifications
Required fields: none.
Query fields: startDate, endDate, type.

earth_imagery
GET https://api.nasa.gov/EPIC/api/natural
Required fields: none.
Query fields: date.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One NASA request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Aliases kept for compatibility: neo (= neo_feed), donki (= donki_notifications), earth_imagery (= epic; not the archived Landsat Earth API). Default: first listed or instance operation.
Allowed values:
apod
neo
donki
earth_imagery
neo_feed
neo_lookup
neo_browse
donki_cme
donki_flares
donki_notifications
epic
Leave this blank to use the Operation setting.

asteroid_id
Optional. Text. The NASA JPL small body id. Required for neo lookup.
Allowed values: A numeric asteroid id.
Required when the operation is neo_lookup.

date
Optional. Text. A date for APOD or EPIC, written as a year, month, and day. Leave empty on APOD for the latest picture.
Allowed values: A date in year month day form.
Also sent on apod as query, epic as query, earth_imagery as query.

endDate
Optional. Text. The last day for a DONKI call.
Allowed values: A date in year month day form.
Also sent on donki_cme as query, donki_flares as query, donki_notifications as query, donki as query.

end_date
Optional. Text. The last day for a near Earth object feed. NASA's own default is 7 days after the start.
Allowed values: A date in year month day form.
Also sent on apod as query, neo_feed as query, neo as query.

page
Optional. Text. The page for neo browse.
Allowed values: A whole number.
Also sent on neo_browse as query.

size
Optional. Text. The page size for neo browse.
Allowed values: A whole number.
Also sent on neo_browse as query.

startDate
Optional. Text. The first day for a DONKI call, written as a year, month, and day.
Allowed values: A date in year month day form.
Also sent on donki_cme as query, donki_flares as query, donki_notifications as query, donki as query.

start_date
Optional. Text. The first day for a near Earth object feed, written as a year, month, and day.
Allowed values: A date in year month day form.
Also sent on apod as query, neo_feed as query, neo as query.

type
Optional. Text. The DONKI notification type. NASA documents all, FLR, SEP, CME, IPS, MPC, GST, RBE, and report. If you omit it, NASA uses all. A notifications range longer than 30 days is cut back by NASA.
Allowed values: all, FLR, SEP, CME, IPS, MPC, GST, RBE, or report.
Also sent on donki_notifications as query, donki as query.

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
Required. A choice. Default operation when input.operation is blank. earth_imagery is a deprecated alias of epic (EPIC), not the archived Landsat Earth API. Example: 'apod'.
Allowed values:
apod
neo
donki
earth_imagery
neo_feed
neo_lookup
neo_browse
donki_cme
donki_flares
donki_notifications
epic
Default: apod.

Api Key
Required. Secret text. Provider secret. Bind a StudioQuack secret. Never log, never put on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 30. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 30.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
If APOD fails after 1 December 2026, NASA may have retired the legacy path this node still calls.
