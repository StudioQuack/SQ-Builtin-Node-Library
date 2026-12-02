NASA

What this node is for
This node reads NASA public data: the astronomy picture of the day, near-Earth asteroids, space-weather notices, and DSCOVR EPIC images of Earth.

How it works
Pick an operation, then send the fields that operation uses. The node calls https://api.nasa.gov and adds your API key as the query parameter api_key. On a successful HTTP response you get status, http_status, and data. A failed call raises an error on the error boundary event. The key is never placed on the input and never copied into the result.

Leave operation blank on the input to use the Operation setting.

apod reads the Astronomy Picture of the Day from /planetary/apod. It can send date, start_date, and end_date. NASA dates are YYYY-MM-DD. Use date for one day, or start_date together with end_date for a range. NASA does not accept date and start_date on the same call. NASA has moved APOD to a newer WordPress API and plans to take this legacy path offline on 1 December 2026. This node still calls the legacy path, because that is what the product accepts.

neo_feed, and the alias neo, list asteroids by closest approach to Earth from /neo/rest/v1/feed. They send start_date and end_date as YYYY-MM-DD. If you omit end_date, NASA uses seven days after start_date.

neo_lookup reads one asteroid from /neo/rest/v1/neo/{asteroid_id}. asteroid_id is required. It is the NASA JPL small-body id.

neo_browse pages through the asteroid set at /neo/rest/v1/neo/browse. It sends page and size.

donki_cme reads coronal mass ejections from /DONKI/CME. It sends startDate and endDate as yyyy-MM-dd. If you omit them, NASA uses the 30 days before today through today, in UTC.

donki_flares reads solar flares from /DONKI/FLR. It uses the same dates as donki_cme.

donki_notifications, and the alias donki, read space-weather notifications from /DONKI/notifications. They send startDate, endDate, and type. NASA accepts type values all, FLR, SEP, CME, IPS, MPC, GST, RBE, and report. If you omit type, NASA uses all. NASA keeps a notification window to 30 days.

epic, and the alias earth_imagery, read natural-color EPIC images. This node calls /EPIC/api/natural and sends date as a query parameter. NASA's own examples also use paths such as /EPIC/api/natural/date/YYYY-MM-DD and /EPIC/api/natural/images. This node does not call those paths. earth_imagery is only a compatibility name for epic. It is not the retired Landsat Earth imagery API.

DEMO_KEY is accepted for a first try and is heavily rate limited. Use your own key for real work.

Input port: input
This port is required. Send one object. Do not put the API key here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: apod, neo_feed, neo_lookup, neo_browse, donki_cme, donki_flares, donki_notifications, epic. Aliases that still work: neo (same as neo_feed), donki (same as donki_notifications), earth_imagery (same as epic).

asteroid_id
The JPL small-body id. Text. Required for neo_lookup. Omit it for every other operation.

date
One calendar day, as YYYY-MM-DD. Text. Optional. Used by apod and epic. For apod, do not send this together with start_date.

endDate
End of a DONKI window, as yyyy-MM-dd. Text. Optional. Used by donki_cme, donki_flares, and donki_notifications.

end_date
End of a date range, as YYYY-MM-DD. Text. Optional. Used by apod and neo_feed (including the neo alias).

page
Page number for neo_browse. Text. Optional. Omit it for other operations.

size
Page size for neo_browse. Text. Optional. Omit it for other operations.

startDate
Start of a DONKI window, as yyyy-MM-dd. Text. Optional. Used by donki_cme, donki_flares, and donki_notifications. If you leave it empty, NASA applies the default window described above.

start_date
Start of a date range, as YYYY-MM-DD. Text. Optional. Used by apod and neo_feed (including the neo alias). For apod, pair it with end_date and do not also send date.

type
Notification kind for donki_notifications and the donki alias. Text. Optional. NASA accepts all, FLR, SEP, CME, IPS, MPC, GST, RBE, and report. Leave it empty and NASA uses all.

Output port: output
You receive this object when NASA returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range.

http_status
Number. The HTTP status from NASA.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. The API key is not included.

Settings

Operation
Required. The call used when the input does not set operation.
Default: apod.
Allowed values: apod, neo, donki, earth_imagery, neo_feed, neo_lookup, neo_browse, donki_cme, donki_flares, donki_notifications, epic.
earth_imagery is a deprecated alias of epic, not the archived Landsat Earth API.

Api Key
Required. Stored as api_key. Your NASA API key, sent as the query parameter api_key. Store it as a secret. DEMO_KEY works and is rate limited.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 30 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means a required field is missing, such as asteroid_id on neo_lookup. AUTH_FAILED means the key was rejected. RATE_LIMITED means you hit NASA's limit, which happens quickly with DEMO_KEY. An error named HTTP_ and a status code means NASA returned that status. REQUEST_FAILED means the call did not finish, including a timeout. Combining date with start_date on apod comes back as an error from NASA. A notification search longer than 30 days is trimmed by NASA to the 30 days before endDate.
