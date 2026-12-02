WIKIDATA

What this node is for
This node searches Wikidata entities and reads entities by id. The data is CC0. This node does not run SPARQL. The SPARQL service is a different host, query.wikidata.org, and it is not a call on this node. Do not scrape the HTML site.

How it works
Calls go to https://www.wikidata.org. Search is GET /w/api.php with action wbsearchentities and format json. It requires the search text. Entity read is GET /w/api.php with action wbgetentities and format json. It requires ids.

There is no API key. The node description says the request should carry a contact User-Agent. This node has no field for that header.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: search, entity_get.

search
The words to search. Optional on the port. Required for search.
Allowed values: text, such as Earth.

language
The language of the search. Optional on this node. Sent on search. The search help page says this parameter is required, and that it only chooses which entities match. The language of the returned labels is a different parameter, uselang, which this node does not send.
Allowed values: a language code the search page accepts, such as en.

limit
How many search hits to return. Optional. Sent on search. The stored default is 0. The search help page allows from 0 to 50 and defaults to 7 when the parameter is omitted.
Allowed values: a number from 0 to 50.

type
What kind of entity to search. Optional. Sent on search. The search help page also lists entity-schema, form, lexeme, and sense, and it defaults to item. This node accepts item or property.
Allowed values: item or property.

ids
The entities to read. Optional on the port. Required for entity_get.
Allowed values: Wikidata ids such as Q2 for an item or a P id for a property. Separate more than one id with a vertical bar.

languages
Which languages to return labels in. Optional. Sent on entity_get.
Allowed values: a language code, such as en. Separate more than one with a vertical bar if you need several.

props
Which parts of the entity to return. Optional. Sent on entity_get.
Allowed values: labels, descriptions, claims, and sitelinks. The node example joins the names with a vertical bar, such as labels then descriptions.

Output port: output
You receive this object when the call succeeds.

status
Whether the call succeeded.
Allowed values: the exact word ok when Wikidata returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Wikidata.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. Search returns matches. Entity read returns the entities you asked for. A MediaWiki error can also sit inside a success body. Read data.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default search.
Allowed values: search, entity_get.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch.

INVALID_INPUT means search is missing the search text, entity_get is missing ids, or type is not item or property.

AUTH_FAILED is uncommon because there is no key. A blocked client can still be refused.

RATE_LIMITED means Wikidata asked you to slow down.

A name that starts with HTTP_ and a status number means Wikidata returned an error status. Read http_status. An unknown Q id can also come back inside data with status ok.

REQUEST_FAILED means the call did not finish, such as a timeout. SPARQL is not available by switching the operation. It is a different service.
