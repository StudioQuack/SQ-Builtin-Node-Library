GNEWS

What this node is for
This node searches articles and reads top headlines from GNews. You get titles, snippets, and links. The article copyright stays with the publisher. Do not republish the full article as your own.

How it works
Calls go to https://gnews.io/api/v4. Search is GET /search and requires q. Top headlines is GET /top-headlines. The search page shows the key as the query apikey. This node does not send that query. It sends the key in the header X-Api-Key. That is how the node is defined.

The search page says max defaults to 10, the free plan allows from 1 to 10, and a paid plan allows from 1 to 100. Page starts at 1. sortby on that page is publishedAt or relevance, and any other value is treated as publishedAt. The node default language is en.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The input default text is the word first, which is not a real operation. Use search or top_headlines.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: search, top_headlines.

category
A headline category. Optional. Sent on top_headlines.
Allowed values: text the headlines call accepts. Leave it empty to skip it.

country
A country code. Optional. Sent on search and top_headlines. A blank input can use the Country setting.
Allowed values: an ISO 3166-1 code, or empty.

from
The start of the time window. Optional. Sent on search and top_headlines.
Allowed values: a date or time the API accepts. Leave it empty to skip it.

in
Which parts of the article to search. Optional. Sent on search.
Allowed values: text. Leave it empty to search the default fields.

lang
The language. Optional. Sent on search and top_headlines. A blank input uses the Lang setting, whose default is en.
Allowed values: an ISO 639-1 code, such as en.

max
How many articles to return. Optional. The stored default is 0. The search page defaults this to 10.
Allowed values: a number from 1 to 10 on a free plan, or from 1 to 100 on a paid plan.

q
The search words. Optional on the port. Required for search. Also sent on top_headlines when you set it.
Allowed values: text.

to
The end of the time window. Optional. Sent on search and top_headlines.
Allowed values: a date or time the API accepts. Leave it empty to skip it.

nullable
Which fields may be null. Optional. Sent on search and top_headlines.
Allowed values: text. Leave it empty to skip it.

sortby
The search order. Optional. Sent on search. The search page uses publishedAt or relevance. Any other value is treated as publishedAt on that page.
Allowed values: publishedAt or relevance.

page
Which page to return. Optional. Sent on search and top_headlines. The search page starts at 1, and paging stops at 1000 articles.
Allowed values: a number. Page 1 is the first page.

truncate
How much of the content to cut. Optional. Sent on search and top_headlines.
Allowed values: a number. Leave it empty to skip it.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when GNews returns a status from 200 to 299.

http_status
The status code from GNews.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Keep the publisher link with each article.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default search.
Allowed values: search, top_headlines.

Token
Required. Sent as the header X-Api-Key, not as the apikey query shown on the search page. Never log it.
Allowed values: the GNews key.

Lang
Optional. The language used when the input lang is empty. Default en.
Allowed values: an ISO 639-1 code.

Country
Optional. The country used when the input country is empty.
Allowed values: an ISO 3166-1 code, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means search is missing q, or max is outside the plan limit.

AUTH_FAILED means the key was rejected. This node sends it as a header. A key that only works as a query will fail here.

RATE_LIMITED means GNews asked you to slow down.

A name that starts with HTTP_ and a status number means GNews returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
