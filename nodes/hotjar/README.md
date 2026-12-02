HOTJAR

What this node is for

This node lists Hotjar surveys, reads one survey, lists survey responses, and looks up a user. Hotjar's Responses API first exchanges a client id and client secret at POST /v1/oauth/token on api.hotjar.io. This node does not call that token endpoint. Put the bearer token in settings. The node sends it as Authorization Bearer. Hotjar documents a maximum limit of 100 on list calls. This node sends the limit you set. OAuth client-credentials is fetched by the operator; paste the access token as Bearer (this node does not call /v1/oauth/token). Supports survey_response and recording metadata webhooks.

How it works

The node calls https://api.hotjar.io. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

survey.list
Sends GET https://api.hotjar.io/v1/sites/{site_id}/surveys. You must send site_id.

survey.get
Sends GET https://api.hotjar.io/v1/sites/{site_id}/surveys/{survey_id}. You must send site_id and survey_id.

survey.response.list
Sends GET https://api.hotjar.io/v1/sites/{site_id}/surveys/{survey_id}/responses. You must send site_id and survey_id.

user.lookup
Sends POST https://api.hotjar.io/v1/organizations/{organization_id}/user-lookup. You must send organization_id.

trigger.listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. site_id (or config), survey_id, pagination, user_id. trigger.listen does not call HTTP, paste the StudioQuack ingress URL in Hotjar webhook UI. Do not put access_token here. Example: {"operation":"survey.response.list","survey_id":"survey_…","limit":"100"}.

operation
Overrides config. EXACT: 'survey.list' or 'survey.get' or 'survey.response.list' or 'user.lookup' or 'trigger.listen'. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port).
Optional. Text.
Allowed values: survey.list (Survey List), survey.get (Survey Get), survey.response.list (Survey Response List), user.lookup (User Lookup), or trigger.listen (Listen (Incoming)).

site_id
Hotjar site id (Sites & Organizations). Path param; config is used when input is blank.
Optional. Text. Required when you run survey.list, survey.get, or survey.response.list.
Allowed values: Text this field accepts. Leave it empty to omit it.

survey_id
Survey id for get and response.list. e.g. survey_…
Optional. Text. Required when you run survey.get or survey.response.list.
Allowed values: Text this field accepts. Leave it empty to omit it.

limit
Page size. Max 100.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

cursor
next_cursor from the prior page.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

with_questions
survey.list: include question definitions.
Optional. Yes or no.
Allowed values: Yes or no.

organization_id
Hotjar organization id for user.lookup (path {organization_id}, required); shown next to the organization on the Sites & Organizations page. Example: 123456.
Optional. Text. Required when you run user.lookup.
Allowed values: Text this field accepts. Leave it empty to omit it.

data_subject_email
Email of the data subject for user.lookup (GDPR access/erasure). Send this and/or data_subject_site_id_to_user_id_map. Hotjar emails the report to this address unless delete_all_hits is true. Example: jane@example.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

data_subject_site_id_to_user_id_map
Map of Hotjar site id to your own user id (as sent via the Identify API) for user.lookup; alternative or complement to data_subject_email. Example: {"42":"unique_id_42"}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

delete_all_hits
user.lookup: true silently and irreversibly deletes all data found for the subject (no report email); false (default) only produces a data report. Example: false.
Optional. Yes or no.
Allowed values: Yes or no.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (surveys/responses). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. Choice. Default is survey.response.list.
Allowed values: survey.list (Survey List), survey.get (Survey Get), survey.response.list (Survey Response List), user.lookup (User Lookup), or trigger.listen (Listen (Incoming)).

Access token
Stored as access_token. Pre-fetched OAuth access token from POST https://api.hotjar.io/v1/oauth/token (grant_type=client_credentials, client_id, client_secret). Sent as Authorization: Bearer. Tokens expire (~3600s). Keys expire after 1 year. Never log. Ask Scale / Observe Scale plan-gated.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Site ID
Default Hotjar site id used as path {site_id} when input.site_id is blank.
Required. Text.
Allowed values: Text this field accepts.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
