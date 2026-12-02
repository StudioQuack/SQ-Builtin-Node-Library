CURRENTS

What this node is for
This node searches news, reads the latest news, and lists the language, region, or category catalogues from the Currents News API. Keep the publisher addresses that come back. This node does not bypass a paywall.

How it works
Calls go to https://api.currentsapi.services/v1. The key is sent as a bearer token. Search is GET /search. Latest is GET /latest-news. Available is GET /available/ and a catalogue name.

The search documentation page names the search feature and points at an OpenAPI file. The parameters this node sends are the ones on the input.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: search, latest, available.

keywords
The search words. Optional. Sent on search.
Allowed values: text, such as semiconductor supply.

language
A language code. Optional. Sent on search and latest.
Allowed values: a language code, such as en.

country
A region code. Optional. Sent on search and latest.
Allowed values: a region code, such as US.

category
A news category. Optional. Sent on search and latest.
Allowed values: text, such as technology.

start_date
The start of the search window. Optional. Sent on search.
Allowed values: a date and time such as 2026-08-01T00:00:00+00:00.

end_date
The end of the search window. Optional. Sent on search.
Allowed values: the same date and time form as start_date.

catalog
Which catalogue to list. Optional on the port. Required for available. It is the path segment.
Allowed values: languages, regions, or categories.

kind
Another name for catalog on available. Optional.
Allowed values: languages, regions, or categories. The call itself requires catalog. Set catalog, or use kind only if your workflow maps it onto catalog.

query
Another name for keywords on search. Optional.
Allowed values: text. The search call sends keywords, not query. Prefer keywords.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Currents returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Currents.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Articles include publisher addresses. Keep those addresses with the story.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default search.
Allowed values: search, latest, available.

Api Key
Required. Sent as a bearer token. Never log it.
Allowed values: the key from Currents.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means available is missing catalog, or a date is not in the form above.

AUTH_FAILED means the key was rejected.

RATE_LIMITED means Currents asked you to slow down.

A name that starts with HTTP_ and a status number means Currents returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
