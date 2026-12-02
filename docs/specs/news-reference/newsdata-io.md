NEWSDATA.IO

What this node is for
This node reads the latest news, crypto news, news sources, and the archive from NewsData.io. Keep the publisher link with each story. Do not republish a full article as your own. The archive call is a paid plan. The getting-started page says news data can be delayed by 12 hours.

How it works
Calls go to https://newsdata.io/api/1. The key is sent in the header X-ACCESS-KEY. The provider also accepts a query named apikey. This node does not send that query.

Latest is GET /latest. Crypto is GET /crypto. Sources is GET /sources. Archive is GET /archive and requires from_date.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: latest, crypto, sources, archive.

q
The search words. Optional. Sent on latest, crypto, and archive.
Allowed values: text, such as federal reserve.

language
A language code. Optional. Sent on latest, crypto, sources, and archive.
Allowed values: a 2-letter code, such as en.

country
A country code. Optional. Sent on latest, sources, and archive. Not sent on crypto.
Allowed values: a 2-letter code, such as us.

category
A news category. Optional. Sent on latest, sources, and archive. Not sent on crypto.
Allowed values: text, such as business.

domain
A publisher domain. Optional. Sent on latest.
Allowed values: a domain, such as bbc.com.

coin
A crypto coin code. Optional. Sent on crypto.
Allowed values: a code, such as btc.

from_date
The first archive day. Optional on the port. Required for archive.
Allowed values: a date in year-month-day form.

to_date
The last archive day. Optional. Sent on archive.
Allowed values: a date in year-month-day form.

page
The next page token. Optional. Sent on latest, crypto, and archive.
Allowed values: the nextPage value from the previous response. Leave it empty for the first page.

size
How many articles to return. Optional. Sent on latest, crypto, and archive. The stored default is 0.
Allowed values: a number, such as 10.

domainurl
A domain filter for crypto news. Optional. Sent on crypto.
Allowed values: a domain.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when NewsData.io returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from NewsData.io.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. A later page token, when there is one, is in this body. Stories can lag. The getting-started page says the delay can be 12 hours.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default latest.
Allowed values: latest, crypto, sources, archive.

Api Key
Required. Sent as X-ACCESS-KEY. Never log it.
Allowed values: the key from NewsData.io. Archive needs a paid plan.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means archive is missing from_date, or a date is not year-month-day.

AUTH_FAILED means the key was rejected, or the plan does not include archive.

RATE_LIMITED means NewsData.io asked you to slow down. Credits and article counts depend on the plan.

A name that starts with HTTP_ and a status number means NewsData.io returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
