OPENTHESAURUS

What this node is for
This node looks up German synonyms in OpenThesaurus. The only call is synonyms. There is no API key. Link back to openthesaurus.de when you show the results. The service allows about 60 requests a minute from one address.

How it works
The call is GET https://www.openthesaurus.de/synonyme/search with format set to application/json. It requires q, the German word. The node description says the request should send a User-Agent that includes a contact. This node has no User-Agent field, so that header is not something you set here.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The only value is synonyms.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: synonyms.

q
The German word to look up. Optional on the port. Required for the call. URL-encode letters such as umlauts if you pass the word through an address yourself. This node sends it as the query.
Allowed values: text, such as Test.

similar
Whether to include similar spellings. Optional.
Allowed values: text. Send true to include them. Leave it empty to skip the flag.

substring
Whether to match inside a word. Optional.
Allowed values: text. Send true for substring matches. Leave it empty to skip the flag.

Output port: output
You receive this object when the call succeeds.

status
Whether the call succeeded.
Allowed values: the exact word ok when OpenThesaurus returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from OpenThesaurus.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. It contains the synonym sets for the word.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default synonyms.
Allowed values: synonyms.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch.

INVALID_INPUT means q is missing.

AUTH_FAILED is uncommon because there is no key. A missing contact User-Agent can still be refused by the site. This node cannot set that header.

RATE_LIMITED means you passed about 60 requests a minute.

A name that starts with HTTP_ and a status number means OpenThesaurus returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
