NYTIMES

What this node is for
This node searches New York Times articles, reads top stories, reads most-popular lists, reads one month of the archive, and reads a best-seller list. You get metadata and snippets. Do not scrape full articles. Follow the New York Times API terms for how much text you may keep.

How it works
Calls go to https://api.nytimes.com/svc. The key is sent as the query api-key. Article search is GET /search/v2/articlesearch.json. Top stories is GET /topstories/v2/ and the section .json. Most popular is GET /mostpopular/v2/ and the type / and the period .json. Archive is GET /archive/v1/ and the year / and the month .json. Books is GET /books/v3/lists.json.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The input default text is the word first, which is not a real operation. Set one of the five operations.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: article_search, top_stories, most_popular, archive, books_list.

begin_date
The first day of an article search. Optional. Sent on article_search.
Allowed values: a date as YYYYMMDD, such as 20260101.

end_date
The last day of an article search. Optional. Sent on article_search.
Allowed values: a date as YYYYMMDD.

fq
A filter query for article search. Optional. Sent on article_search.
Allowed values: text, such as a news desk filter.

month
The archive month. Optional on the port. Required for archive. The stored default is 0, which is not a month.
Allowed values: a number from 1 to 12.

page
The article search page. Optional. Sent on article_search. The stored default is 0, and 0 is the first page.
Allowed values: a number from 0 to 100.

period
How many days the most-popular list covers. Optional on the port. Required for most_popular.
Allowed values: 1, 7, or 30.

type
Which most-popular list. Optional on the port. Required for most_popular. A blank input uses the Type setting, whose default is viewed.
Allowed values: viewed, emailed, or shared.

q
The article search words. Optional. Sent on article_search.
Allowed values: text, such as climate.

section
The top-stories section. Optional on the port. Required for top_stories.
Allowed values: home, arts, science, us, or world. The node names those and leaves the list open for other section names the top-stories path accepts.

sort
The article search order. Optional. Sent on article_search.
Allowed values: newest, oldest, or relevance.

year
The archive year. Optional on the port. Required for archive. The stored default is 0.
Allowed values: a year, such as 2026.

list
The best-seller list name. Optional on the port. Required for books_list.
Allowed values: the encoded list name, such as hardcover-fiction.

bestsellers-date
The best-seller list date. Optional. Sent on books_list.
Allowed values: a date in year-month-day form.

published-date
The best-seller published date. Optional. Sent on books_list.
Allowed values: a date in year-month-day form.

offset
How far into the best-seller list to start. Optional. Sent on books_list. The stored default is 0.
Allowed values: a number that is a multiple of 20, including 0.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when the Times returns a status from 200 to 299.

http_status
The status code from the Times.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. It is metadata and snippets, not a licence to copy the full story.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default article_search.
Allowed values: article_search, top_stories, most_popular, archive, books_list.

Api-Key
Required. Sent as the query api-key. Never log it.
Allowed values: the key from the New York Times developer network.

Type
Optional. The most-popular list used when the input type is empty. Default viewed.
Allowed values: viewed, emailed, or shared.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means a required path value is missing, month is outside 1 to 12, page is outside 0 to 100, period is not 1, 7, or 30, or offset is not a multiple of 20.

AUTH_FAILED means the API key was rejected.

RATE_LIMITED means the Times asked you to slow down.

A name that starts with HTTP_ and a status number means the Times returned an error status. Read http_status. A bad section name is a common top-stories failure.

REQUEST_FAILED means the call did not finish, such as a timeout.
