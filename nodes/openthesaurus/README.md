OpenThesaurus

What this node is for

Official OpenThesaurus JSON API (German). synonyms only. No key.

How it works

The node calls https://www.openthesaurus.de. There is no API key. The service is for German words. similar set to true also returns up to five similarly spelled words. substring set to true also returns up to ten words that contain the search word. OpenThesaurus also offers startswith, baseform, and super and sub concepts. This node does not send those. More than 60 calls a minute from the same address is rejected. Put a contact in the User-Agent if you can, and link to www.openthesaurus.de when you show the words.

This node does not send an API key. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. synonyms sends GET /synonyme/search?format=application/json. Required fields: q. Query fields: q, similar, substring.

Input port: input

This port is required. Per-invoke fields for OpenThesaurus. Do not put secrets here. Example: {"operation":"synonyms"}.

operation

Overrides config operation. EXACT: synonyms. Example: 'synonyms'.
Text. Optional. Default: synonyms.

q

German search word. URL-encode umlauts. Example: Test.
Text. Optional. Required for synonyms.

similar

true to include similar spellings. Example: true.
Text. Optional. Used by synonyms.

substring

true for substring matches. Example: true.
Text. Optional. Used by synonyms.

Output port: output

This port is required. this node result: {status,http_status,data} on 2xx. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Present on HTTP 2xx. EXACT: 'ok'. Absent on failure. Example: 'ok'.
Text. Optional.

http_status

HTTP status from the provider. Example: 200.
Number. Optional. Default: 0.

data

Parsed JSON body (or raw text if not JSON). this node places the provider payload here. Example: provider object.
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. EXACT: synonyms. Example: 'synonyms'.
Stored as operation. Required. Choice. Default: synonyms. Allowed values: synonyms.

Timeout Seconds

Connect+read timeout seconds. Default 25. <=0 falls back to 25. Example: 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

this node result: {status,http_status,data} on 2xx. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
