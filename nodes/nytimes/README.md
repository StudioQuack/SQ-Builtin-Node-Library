NYTimes

What this node is for
This node searches New York Times articles, top stories, most popular stories, the archive for one month, and best-seller lists. It returns the metadata and snippets the Times API provides. It does not download the full text of an article.

How it works
The node calls https://api.nytimes.com/svc and sends your key as the query parameter api-key. The key stays on the node. Leave operation blank on the input to use the Operation setting.

article_search reads GET /search/v2/articlesearch.json. You can send q, fq, begin_date, end_date, page, and sort. Dates are YYYYMMDD. page starts at 0 and the node allows 0 through 100.

top_stories reads GET /topstories/v2/{section}.json. section is required.

most_popular reads GET /mostpopular/v2/{type}/{period}.json. type and period are required.

archive reads GET /archive/v1/{year}/{month}.json. year and month are required. month is a number from 1 to 12.

books_list reads GET /books/v3/lists.json. list is required. You can also send bestsellers-date, published-date, and offset. offset moves in steps of 20.

Follow the Times developer terms. Do not scrape the full article from the web page. Attribute the Times when you show a snippet.

Input port: input
This port is required. Send one object. Do not put the API key here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: article_search, top_stories, most_popular, archive, books_list.

begin_date
The first day for article_search, as YYYYMMDD. Text. Optional. Example: 20260101.

end_date
The last day for article_search, as YYYYMMDD. Text. Optional.

fq
A filter query for article_search. Text. Optional. Example: news_desk:("Sports"). Use the field names the Times search API documents.

month
The archive month. Number. Required for archive.
Allowed values: a number from 1 to 12.
Example: 10. A stored 0 means you have not set a month.

page
The article_search page. Number. Optional.
Allowed values: a number from 0 to 100.
Example: 0. A stored 0 is the first page.

period
How many days most_popular covers. Text. Required for most_popular.
Allowed values: 1, 7, 30.

type
Which most-popular ranking to read. Text. Required for most_popular. When blank, the Type setting is used.
Allowed values: viewed, emailed, shared.
Example: viewed.

q
The article_search words. Text. Optional. Example: climate.

section
The top_stories section. Text. Required for top_stories.
The node names home, arts, science, us, and world. Other section names the Times uses on that path are accepted when you send the exact section slug.

sort
How article_search orders hits. Text. Optional.
Allowed values: newest, oldest, relevance.

year
The archive year. Number. Required for archive. Example: 2026. A stored 0 means you have not set a year.

list
The best-seller list name, already encoded for a URL. Text. Required for books_list. Example: hardcover-fiction.

bestsellers-date
The best-seller list date, as YYYY-MM-DD. Text. Optional. Used by books_list.

published-date
The date the list was published, as YYYY-MM-DD. Text. Optional. Used by books_list.

offset
How many best-seller rows to skip. Number. Optional. Used by books_list. Use multiples of 20. A stored 0 is the first page.

Output port: output
You receive this object when the Times returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range.

http_status
Number. The HTTP status from the Times.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. The API key is not included. Article bodies here are snippets, not the full story.

Settings

Operation
Required. The call used when the input does not set operation.
Default: article_search.
Allowed values: article_search, top_stories, most_popular, archive, books_list.

Api-Key
Required. Stored as api-key. Your New York Times developer key, sent as the query parameter api-key. Store it as a secret.

Type
Optional. Stored as type. The most_popular ranking used when the input does not set type.
Default: viewed.
Allowed values: viewed, emailed, shared.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means a required field is missing, such as section, type and period, year and month, or list. AUTH_FAILED means the key was rejected. RATE_LIMITED means you passed the Times limit for that product. An error named HTTP_ and a status code means the Times returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A date that is not YYYYMMDD, a page above 100, a period other than 1, 7, or 30, or an offset that is not a multiple of 20 comes back as an HTTP error. Archive calls for a month the Times has not published yet fail. Do not treat a snippet as the full article.
