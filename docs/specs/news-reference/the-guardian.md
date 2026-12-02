THE GUARDIAN

What this node is for
This node searches Guardian content, reads one item, and lists tags, sections, and editions. Attribute The Guardian when you show the results. Do not republish more of the text than the Open Platform terms allow.

How it works
Calls go to https://content.guardianapis.com. The key is sent as the query api-key. Search is GET /search. Tags is GET /tags. Sections is GET /sections. Editions is GET /editions. One item is GET / and the item id, with optional show-fields and show-tags.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The input default text is the word first, which is not a real operation. The setting default is search.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: search, item_get, tags, sections, editions.

from-date
The first day of a search. Optional. Sent on search.
Allowed values: a date the search call accepts. Leave it empty to skip it.

item_id
The content path of one item. Optional on the port. Required for item_get.
Allowed values: the item path, without a leading slash, such as world/2026/jan/01/example.

order-by
The search order. Optional. Sent on search.
Allowed values: text the search call accepts. Leave it empty for the default order.

page
Which page. Optional. Sent on search and tags. The first page is 1. The stored default is 0.
Allowed values: a number starting at 1.

page-size
How many search results on a page. Optional. Sent on search. The stored default is 0.
Allowed values: a number from 1 to 50.

q
The search words. Optional. Sent on search, tags, sections, and editions.
Allowed values: text.

section
A section filter. Optional. Sent on search.
Allowed values: a section id, such as technology.

show-fields
Which extra fields to return on one item. Optional. Sent on item_get.
Allowed values: a comma-separated field list. Leave it empty for the default fields.

show-tags
Which tags to return on one item. Optional. Sent on item_get.
Allowed values: a comma-separated tag list. Leave it empty to skip it.

to-date
The last day of a search. Optional. Sent on search.
Allowed values: a date the search call accepts. Leave it empty to skip it.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when the Guardian returns a status from 200 to 299.

http_status
The status code from the Guardian.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Attribute The Guardian when you display it.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default search.
Allowed values: search, item_get, tags, editions, sections.

Api-Key
Required. Sent as the query api-key. Never log it.
Allowed values: the key from the Guardian Open Platform.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means item_get is missing item_id, or page-size is outside 1 to 50.

AUTH_FAILED means the API key was rejected.

RATE_LIMITED means the Guardian asked you to slow down.

A name that starts with HTTP_ and a status number means the Guardian returned an error status. Read http_status. A 404 on item_get usually means the item path is wrong.

REQUEST_FAILED means the call did not finish, such as a timeout.
