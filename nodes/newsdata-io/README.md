NewsData.io

What this node is for
This node reads latest news, crypto news, the source list, and the paid archive from NewsData.io.

How it works
The node calls https://newsdata.io/api/1 and sends your key only in the header X-ACCESS-KEY. NewsData.io also accepts the key as a query parameter named apikey. This node does not send that form. The key stays on the node.

Leave operation blank on the input to use the Operation setting.

latest reads GET /latest. You can filter with q, language, country, category, domain, page, and size.

crypto reads GET /crypto. You can filter with q, coin, language, domainurl, page, and size.

sources reads GET /sources. You can filter with country, category, and language.

archive reads GET /archive. from_date is required. You can also send q, to_date, language, country, category, page, and size. Archive is a paid plan. Keep the publisher links. Do not republish full articles as your own writing. Sentiment and other text analysis are separate NewsData.io tools. This node does not call them.

page is not a page number. It is the nextPage token from the previous response.

Input port: input
This port is required. Send one object. Do not put the key here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: latest, crypto, sources, archive.

q
Search words. Text. Optional. Used by latest, crypto, and archive. Example: federal reserve.

language
A two-letter language code. Text. Optional. Example: en.

country
A two-letter country code. Text. Optional. Example: us. Used by latest, sources, and archive.

category
A news category. Text. Optional. Example: business. Used by latest, sources, and archive.

domain
A publisher host for latest. Text. Optional. Example: bbc.com.

coin
A crypto coin code for crypto. Text. Optional. Example: btc.

from_date
The first archive day, as YYYY-MM-DD. Text. Required for archive.

to_date
The last archive day, as YYYY-MM-DD. Text. Optional. Used by archive.

page
The nextPage token from an earlier response. Text. Optional. This is a continuation token, not a page count.

size
How many items to return. Number. Optional. Example: 10. A stored 0 means you have not set a size.

domainurl
A domain filter for crypto. Text. Optional.

Output port: output
You receive this object when NewsData.io returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. Absent when the call fails.

http_status
Number. The HTTP status from NewsData.io. Example: 200.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. The next page token, when there is one, is in this object. Copy it into page for the next call. The key is not included.

Settings

Operation
Required. The call used when the input does not set operation.
Default: latest.
Allowed values: latest, crypto, sources, archive.

Api Key
Required. Stored as api_key. Your NewsData.io key, sent only as the header X-ACCESS-KEY. Store it as a secret.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds. Zero or a negative number also uses 25.
Allowed values: a number of seconds.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means archive was called without from_date. AUTH_FAILED means the key was rejected. RATE_LIMITED means the plan limit was hit. An error named HTTP_ and a status code means NewsData.io returned that status. REQUEST_FAILED means the call did not finish, including a timeout. Archive on a free plan is rejected. A page value that is not a nextPage token fails. A date that is not YYYY-MM-DD fails the archive call. Free and trial data can be delayed. Do not treat a short article body as the full story.
