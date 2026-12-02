CROSSREF

What this node is for
This node searches scholarly works, reads one work by DOI, and searches funders in the Crossref REST API. No sign-up is required for the public metadata. Some abstracts may still be copyrighted by the publisher or the author. This node does not send a Crossref Plus token.

How it works
Calls go to https://api.crossref.org/v1. The public docs also show the unversioned host https://api.crossref.org/. This node uses the versioned host.

Search works is GET /works. One work is GET /works/ and the DOI. The docs list that path, and they also show an example that inserts /doi/ before the DOI. This node does not insert /doi/. Funders is GET /funders.

There is no API key. Put a contact email in mailto so the call is in the polite pool. The docs show mailto on the works query for that reason. The mailto setting is used when you store it on the node. The input mailto is also sent when you set it.

Search can take query, rows, offset, filter, and mailto. The operation list also names a cursor query, but this node has no cursor field, so you cannot send one.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The setting default is works_search. The input default text is the word first, which is not a real operation. Set works_search, work_get, or funders.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting. Do not leave the word first in place.
Allowed values: works_search, work_get, funders.

doi
The DOI to read. Optional on the port. Required for work_get. It is placed in the path.
Allowed values: a DOI, such as 10.1128/mbio.01735-25. A DOI contains a slash. Send the DOI itself, not a web address.

filter
A works filter. Optional. Sent on works_search.
Allowed values: text the works endpoint accepts as filter. Leave it empty to skip it.

mailto
A contact email for the polite pool. Optional. Sent on works_search, work_get, and funders.
Allowed values: an email address. The docs use this so Crossref can recognize a polite caller.

offset
How many rows to skip. Optional. Sent on works_search and funders. The port type is text.
Allowed values: a number written as text. Leave it empty to start at the beginning.

query
The search text. Optional. Sent on works_search and funders.
Allowed values: text.

rows
How many rows to return. Optional. Sent on works_search and funders. The port type is text. The docs show rows 10 as a small page and rows 0 when you only want the polite-pool form.
Allowed values: a number written as text.

Output port: output
You receive this object when the call succeeds.

status
Whether the call succeeded.
Allowed values: the exact word ok when Crossref returns a status from 200 to 299.

http_status
The status code from Crossref.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. A search returns a list of works. A single DOI returns one record.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default works_search.
Allowed values: works_search, work_get, funders.

Mailto
Optional. A contact email sent as mailto. Recommended so the call stays in the polite pool.
Allowed values: an email address, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch.

INVALID_INPUT means work_get is missing a DOI, or rows or offset is not a number.

AUTH_FAILED is uncommon because this node sends no key. A Plus token is not wired here. If you expected Plus access, this node will not send it.

RATE_LIMITED means Crossref asked you to slow down. Add mailto and lower rows.

A name that starts with HTTP_ and a status number means Crossref returned an error status. A 404 usually means the DOI is not a Crossref DOI, or the slash in the DOI was not sent as part of the path.

REQUEST_FAILED means the call did not finish, such as a timeout. A large rows value makes that more likely.
