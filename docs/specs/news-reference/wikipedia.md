WIKIPEDIA

What this node is for
This node searches English Wikipedia, reads a page's current content, reads a page summary, and reads the intro extract. Content is under CC BY-SA. Attribute Wikipedia and link the article when you reuse the text. Do not scrape the HTML pages. This node talks only to en.wikipedia.org.

How it works
Search, page content, and the extract use the MediaWiki action API at https://en.wikipedia.org/w/api.php. Search is action query with list search. Page content is action query with prop revisions, the main slot, and the content. The extract is action query with prop extracts, the intro only, and plain text. The summary is the REST call GET /api/rest_v1/page/summary/ and the title.

There is no API key. The node description says to set a contact User-Agent on the engine. This node has no field for that header.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: search, get_page, get_summary, get_extract.

srsearch
The search words. Optional on the port. Required for search.
Allowed values: text, such as BPMN.

srlimit
How many search hits to return. Optional. Sent on search. The stored default is 0. The API maximum is 500.
Allowed values: a number from 1 to 500.

sroffset
How many search hits to skip. Optional. Sent on search. The stored default is 0.
Allowed values: a number.

titles
The page title for the full content or the extract. Optional on the port. Required for get_page and get_extract.
Allowed values: a page title. Spaces may be underscores, such as Business_Process_Model_and_Notation.

title
The page title for the summary. Optional on the port. Required for get_summary. This is a different field from titles.
Allowed values: a page title, such as Earth.

Output port: output
You receive this object when the call succeeds.

status
Whether the call succeeded.
Allowed values: the exact word ok when Wikipedia returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Wikipedia.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. A search returns hits. A page read returns the wikitext or the extract. A summary returns the REST summary. Attribute the article under CC BY-SA when you reuse it.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default search.
Allowed values: search, get_page, get_summary, get_extract.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch.

INVALID_INPUT means search is missing srsearch, get_page or get_extract is missing titles, get_summary is missing title, or srlimit is above 500.

AUTH_FAILED is uncommon because there is no key. Wikipedia can still refuse a client that does not identify itself. This node has no User-Agent field.

RATE_LIMITED means Wikipedia asked you to slow down.

A name that starts with HTTP_ and a status number means Wikipedia returned an error status. A missing page can also appear inside data with status ok, as a missing flag rather than an HTTP error.

REQUEST_FAILED means the call did not finish, such as a timeout.
