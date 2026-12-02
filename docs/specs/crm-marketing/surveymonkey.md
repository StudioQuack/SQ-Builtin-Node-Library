SURVEYMONKEY

What this node is for

This node is for SurveyMonkey. SurveyMonkey REST v3, surveys, responses, collectors.
Official SurveyMonkey REST API v3 at https://api.surveymonkey.com/v3.
Customer supplies OAuth access_token as Bearer.
Responses are respondent PII.
Customer owns the account.
access_token is never logged or returned.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header as Bearer, then the token.
The base address is https://api.surveymonkey.com/v3.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Operations

survey.list
GET https://api.surveymonkey.com/v3/surveys
Required fields: none.
Query fields: page, per_page, include.

survey.get
GET https://api.surveymonkey.com/v3/surveys/{survey_id}
Required fields: survey_id.
Query fields: include.

response.get
GET https://api.surveymonkey.com/v3/surveys/{survey_id}/responses/{response_id}
Required fields: survey_id, response_id.

response.list
GET https://api.surveymonkey.com/v3/surveys/{survey_id}/responses/bulk
Required fields: survey_id.
Query fields: page, per_page, start_created_at, end_created_at, status.

collector.list
GET https://api.surveymonkey.com/v3/surveys/{survey_id}/collectors
Required fields: survey_id.
Query fields: page, per_page.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values: survey.list (Survey List), survey.get (Survey Get), response.get (Response Get), response.list (Response List), collector.list (Collector List), or trigger.listen (Listen (Incoming)).

survey_id
Optional. Text. Survey id (positive integer, a positive integer with no leading zero, no leading zeros). Required for survey.get, response operations, collector.list.
Allowed values: text. Leave it empty to omit it.
Required when the operation is survey.get, response.get, response.list, or collector.list.

response_id
Optional. Text. Response id. Required for response.get.
Allowed values: text. Leave it empty to omit it.
Required when the operation is response.get.

page
Optional. A number. List page number.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on survey.list as query, response.list as query, collector.list as query.

per_page
Optional. A number. List page size.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on survey.list as query, response.list as query, collector.list as query.

include
Optional. Text. survey.list/get include query (comma-separated resources).
Allowed values: text. Leave it empty to omit it.
Also sent on survey.list as query, survey.get as query.

start_created_at
Optional. Text. response.list created-after filter (ISO-8601).
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

end_created_at
Optional. Text. response.list created-before filter (ISO-8601).
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

status
Optional. Text. response.list status filter.
Allowed values: text. Leave it empty to omit it.
Also sent on response.list as query.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. PII may be present, do not log bodies.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: survey.list (Survey List), survey.get (Survey Get), response.get (Response Get), response.list (Response List), collector.list (Collector List), or trigger.listen (Listen (Incoming)).
Default: survey.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Access token
Required. Secret text. OAuth access token (StudioQuack secret). Sent as Authorization: Bearer. Scopes surveys_read, collectors_read, responses_read / responses_read_detail, webhooks_write as needed. Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
