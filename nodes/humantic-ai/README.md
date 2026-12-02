HUMANTIC AI

What this node is for

This node creates or fetches a Humantic personality profile from a LinkedIn URL, an email, or text. The API key is sent as the apikey query parameter. Personality profiling: customer must have a lawful basis and notice; no covert HR screening.

How it works

The node calls https://api.humantic.ai. The credential in settings is sent as the query parameter apikey. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

create_profile
Sends GET https://api.humantic.ai/v1/user-profile/create. You must send id.

get_profile
Sends GET https://api.humantic.ai/v1/user-profile/. You must send id.

Input port: input

This port is required. Send one object. Official query fields. id is required (LinkedIn URL, email, or the unique id used at create). Do not put apikey here. Example: {"id":"https://www.linkedin.com/in/example/","persona":"sales"}.

operation
Overrides config operation. EXACT: create_profile or get_profile.
Optional. Text.
Allowed values: create_profile or get_profile.

id
Official id query param. Create GET: LinkedIn profile URL or email. Fetch: the same id. Do not use values starting with 'test' (reserved). Document/text POST (multipart document/text) is official but not sent by the connector JSON, use GET create for URL/email.
Optional. Text. Required when you run create_profile or get_profile.
Allowed values: Text this field accepts. Leave it empty to omit it.

firstname
Optional. Helps email-id resolution on create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

lastname
Optional. Helps email-id resolution on create.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

persona
Fetch persona. EXACT: sales or hiring. Comma-separated if both.
Optional. Text.
Allowed values: sales or hiring.

stateless
Create: true to ask Humantic not to save text/document input. Query string true/false.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

analysistype
Create: talent for English resume/hiring text. Omit otherwise.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

web_insights
true to request public-web insights when the key is authorized. Do not send the deprecated external_signals alias (sunset 2026-06-30).
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

override
Fetch: true to return results below 50% confidence (inaccurate). Use only with care.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

source
The node sends it in the query string for create_profile or get_profile. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

enrichprofile
The node sends it in the query string for create_profile. Leave it blank to omit it.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (personality_analysis, persona, metadata). Fetch may be IN_PROGRESS, retry after 15s. Do not log DISC/Big Five scores as they are personal data. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON (results, metadata.analysis_status).
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. EXACT: create_profile or get_profile.
Required. Choice. Default is create_profile.
Allowed values: create_profile or get_profile.

API key
Humantic apikey query parameter (official name). StudioQuack secret. Never on input. Never logged. Dashboard: https://api.humantic.ai/
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 45. Floor 1. Fetch after LinkedIn/email create is often 30 to 45s until COMPLETE.
Optional. Number. Default is 45.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
