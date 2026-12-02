MEDIASTACK

What this node is for
This node reads live news, historical news, and news sources from Mediastack. Show the source with the story. This is not the NewsAPI product.

How it works
Calls go to https://api.mediastack.com/v1. The access key is sent as a query parameter. Live news is GET /news. Historical news is also GET /news, and it requires a date. Sources are GET /sources.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The input default text is the word first, which is not a real operation. Use live, historical, or sources.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: live, historical, sources.

categories
Categories to include. Optional. Sent on live and sources. Not sent on historical.
Allowed values: a comma-separated list. Typical values are general, business, technology, and sports.

countries
Country codes. Optional. Sent on live, historical, and sources.
Allowed values: a comma-separated list of ISO country codes.

date
The historical day or range. Optional on the port. Required for historical.
Allowed values: a date in year-month-day form, or a range in the form the historical call accepts.

keywords
Search words. Optional. Sent on live and historical.
Allowed values: text.

languages
Language codes. Optional. Sent on live and sources. Not sent on historical.
Allowed values: a comma-separated list of language codes.

limit
How many rows to return. Optional. Sent on live, historical, and sources. The stored default is 0.
Allowed values: a number.

offset
How many rows to skip. Optional. Sent on live, historical, and sources. The stored default is 0.
Allowed values: a number.

sources
Which sources to include. Optional. Sent on live and historical. This is a filter, not the sources operation.
Allowed values: a comma-separated list of source codes.

search
A source-name search. Optional. Sent on the sources operation.
Allowed values: text.

sort
The news order. Optional. Sent on live and historical. A blank input can use the Sort setting.
Allowed values: published_desc, published_asc, or popularity.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Mediastack returns a status from 200 to 299.

http_status
The status code from Mediastack.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Keep the source name with each story.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default live.
Allowed values: live, historical, sources.

Access Key
Required. Sent as a query parameter. Never log it.
Allowed values: the Mediastack access key.

Sort
Optional. The sort used when the input sort is empty.
Allowed values: published_desc, published_asc, or popularity, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means historical is missing date, or sort is not one of the three values.

AUTH_FAILED means the access key was rejected.

RATE_LIMITED means Mediastack asked you to slow down.

A name that starts with HTTP_ and a status number means Mediastack returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
