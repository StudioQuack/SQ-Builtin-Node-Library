WIKIDATA SPARQL

What this node is for

This node is for Wikidata SPARQL. Wikidata SPARQL.
Operations: sparql_query.
Docs: https://query.wikidata.org/.
WDQS official SPARQL.
Wikidata CC0.
WMF UA policy, identifying UA required (WDQS UA exception ended 2026-02-18).
Wikidata returns XML unless you set format to json. The public service limits a query to 60 seconds and asks for a descriptive User-Agent. This node has no User-Agent setting. A blocked or empty agent is a likely reason for a rejected call.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
This call does not send an API key.
The base address is https://query.wikidata.org.

Operations

sparql_query
GET https://query.wikidata.org/sparql
Required fields: query.
Query fields: query, format.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One Wikidata SPARQL request.
Set operation plus the fields that operation requires.

operation
Optional. Text. Which official HTTP operation to run. Default: first listed or instance operation. Example: 'sparql_query'.
Allowed values: sparql_query.
Leave this blank to use the Operation setting.

format
Optional. Text. The result format. Wikidata returns XML when this is omitted. format json returns JSON. format xml returns XML.
Allowed values: json or xml.
Also sent on sparql_query as query.

query
Optional. Text. The SPARQL query. Required. Wikidata limits a public query to 60 seconds.
Allowed values: A SPARQL query.
Required when the operation is sparql_query.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: {status:'ok', http_status, data}.
Secrets never echoed.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Provider HTTP status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body (or raw text if not JSON). Never includes the API secret.
Allowed values: an object.

Settings

Operation
Required. A choice. Default operation when input.operation is omitted.
Allowed values: sparql_query.
Default: sparql_query.

User Agent
Required. Text. Identifying User-Agent with contact.
Allowed values: text, unless the description above names a tighter set.
Default: StudioQuack-WDQS/1.0 (https://studioquack.com; legal@studioquack.com).

Timeout Seconds
Optional. A number. Connect+read timeout seconds. Default 60. Keep under the daemon sandbox request budget.
Allowed values: a number.
Default: 60.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
