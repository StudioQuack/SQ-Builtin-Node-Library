OKENDO

What this node is for

This node is for Okendo. Okendo Merchant Enterprise REST.
Merchant API api.okendo.io/enterprise.
Basic username + api_key.
extraHeaders send required okendo-api-version (default 2025-02-01).
review_create is unverified on this surface.
Docs: https://docs.okendo.io/merchant-rest-api.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
HTTP Basic uses the setting username as the username and api_key as the password.
The base address is https://api.okendo.io/enterprise.
Every request also sends okendo-api-version taken from the settings.

Operations

review_list
GET https://api.okendo.io/enterprise/reviews
Required fields: none.
Query fields: status, limit, lastEvaluated.

review_create
POST https://api.okendo.io/enterprise/reviews
Required fields: none.

survey_get
GET https://api.okendo.io/enterprise/surveys/{surveyId}/responses
Required fields: surveyId.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One official API operation.

operation
Optional. Text. Official API verb.
Allowed values: review_list, review_create, or survey_get.

status
Optional. Text. review_list filter. Review status string as documented by Okendo (e.g. approved).
Allowed values: text. Leave it empty to omit it.
Also sent on review_list as query.

limit
Optional. A number. review_list page size. Example: 50.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on review_list as query.

lastEvaluated
Optional. Text. review_list pagination cursor from a previous lastEvaluated key.
Allowed values: text. Leave it empty to omit it.
Also sent on review_list as query.

surveyId
Optional. Text. Survey id for survey_get GET /surveys/{surveyId}/responses.
Allowed values: text. Leave it empty to omit it.
Required when the operation is survey_get.

Output port: output

This port is required. You receive one object when the call succeeds.
status=ok + data on 2xx.
Secrets never present.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: text.

http_status
Returned when the call succeeds. A number. Provider HTTP status. Never includes secrets.
Allowed values: a number.

data
Returned when the call succeeds. An object. Parsed JSON body. May contain order PII, do not log values.
Allowed values: an object.

Settings

Operation
Required. A choice. trigger does not open a socket.
Allowed values: review_list, review_create, or survey_get.
Default: review_list.

Api Key
Required. Secret text. StudioQuack secret. Auth type basic. Never log. Customer owns the merchant account.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Username
Required. Text. Auth username / companion key (username).
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Api Version
Optional. Text. okendo-api-version dated header (required). Default 2025-02-01 as currently documented.
Allowed values: text, unless the description above names a tighter set.
Default: 2025-02-01.

Timeout Seconds
Optional. A number. Per-request HTTP timeout seconds (connect + read).
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
