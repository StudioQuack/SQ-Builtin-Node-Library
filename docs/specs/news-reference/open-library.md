OPEN LIBRARY

What this node is for
This node searches Open Library and reads one work, one edition, one author, or one book by ISBN. Open Library is part of the Internet Archive. There is no API key. Be polite with how often you call it.

How it works
Calls go to https://openlibrary.org. Search is GET /search.json and requires q. A work is GET /works/ and the work id .json. An edition is GET /books/ and the edition id .json. An author is GET /authors/ and the author id .json. An ISBN is GET /isbn/ and the ISBN .json.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The input default text is the word first, which is not a real operation. The setting default is search.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: search, work_get, edition_get, author_get, isbn_get.

author_id
The author id. Optional on the port. Required for author_get. It is the path segment, such as OL23919A.
Allowed values: the Open Library author id.

edition_id
The edition id. Optional on the port. Required for edition_get.
Allowed values: the Open Library edition id.

isbn
The ISBN. Optional on the port. Required for isbn_get.
Allowed values: an ISBN-10 or ISBN-13, digits only or with the hyphens the site accepts.

limit
How many search hits to return. Optional. Sent on search. The port type is text.
Allowed values: a number written as text.

page
Which search page. Optional. Sent on search. The port type is text.
Allowed values: a number written as text.

q
The search words. Optional on the port. Required for search.
Allowed values: text, such as a title or an author name.

work_id
The work id. Optional on the port. Required for work_get.
Allowed values: the Open Library work id, such as OL45804W.

Output port: output
You receive this object when the call succeeds.

status
Whether the call succeeded.
Allowed values: the exact word ok when Open Library returns a status from 200 to 299.

http_status
The status code from Open Library.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Search returns a list of works. A get returns one record.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default search.
Allowed values: search, work_get, isbn_get, author_get, edition_get.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch.

INVALID_INPUT means search is missing q, or a get is missing the id that operation needs.

AUTH_FAILED does not apply in the usual way, because this node sends no key. A block for calling too fast can still arrive as a status error.

RATE_LIMITED means Open Library asked you to slow down. Leave a gap between calls.

A name that starts with HTTP_ and a status number means Open Library returned an error status. A 404 means that work, edition, author, or ISBN is not in the catalog.

REQUEST_FAILED means the call did not finish, such as a timeout.
