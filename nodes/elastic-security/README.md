ELASTIC SECURITY

What this node is for
Docs: https://www.elastic.co/docs/api/doc/kibana/group/endpoint-cases. Cases live on Kibana, not
Elasticsearch :9200. Kibana Cases API (Elastic Security) . not Elasticsearch REST.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the settings
and the operation. The node sends API key in the Authorization header, after ApiKey. A
successful call returns status ok, the HTTP status, and the provider body in data. Listen or
trigger operations wait for an incoming event instead of calling out. Incoming events must
include the shared secret in the authorization header.

Operations

create-case
The node sends POST kibanaHost/api/cases. Required: title, description, connector, settings.

get-case
The node sends GET kibanaHost/api/cases/caseId. Required: caseId.

list-cases
The node sends GET kibanaHost/api/cases/_find. No extra field is required.

update-case
The node sends PATCH kibanaHost/api/cases. Required: cases.

delete-case
The node sends DELETE kibanaHost/api/cases. No extra field is required.

get-case-status
The node sends GET kibanaHost/api/cases/_find. No extra field is required.

add-comment
The node sends POST kibanaHost/api/cases/caseId/comments. Required: caseId, type, comment.

get-comment
The node sends GET kibanaHost/api/cases/caseId/comments/commentId. Required: caseId, commentId.

list-comments
The node sends GET kibanaHost/api/cases/caseId/comments/_find. Required: caseId.

update-comment
The node sends PATCH kibanaHost/api/cases/caseId/comments. Required: caseId.

remove-comment
The node sends DELETE kibanaHost/api/cases/caseId/comments/commentId. Required: caseId,
commentId.

add-tag
The node sends PATCH kibanaHost/api/cases. Required: cases.

remove-tag
The node sends PATCH kibanaHost/api/cases. Required: cases.

create-connector
The node sends POST kibanaHost/api/actions/connector/id. Required: id, name, connector_type_id.

listen
Listen (Incoming). This waits for an incoming event and does not call out.

Input port: input
This port is required. Send one object.

operation
Overrides config operation when non-blank. Accepted values: create-case, get-case, list-cases,
update-case, delete-case, get-case-status, add-comment, get-comment, list-comments,
update-comment, remove-comment, add-tag, remove-tag, create-connector, listen.
Optional. Text.
Allowed values: create-case (Create Case), get-case (Get Case), list-cases (List Cases),
update-case (Update Case), delete-case (Delete Case), get-case-status (Get Case Status),
add-comment (Add Comment), get-comment (Get Comment), list-comments (List Comments),
update-comment (Update Comment), remove-comment (Remove Comment), add-tag (Add Tag), remove-tag
(Remove Tag), create-connector (Create Connector), listen (Listen (Incoming)).

caseId
Case id for get/comment ops. Required for get-case, add-comment, get-comment, list-comments,
update-comment, remove-comment. If you set this, it overrides the setting with the same name.
Optional. Text.

commentId
Comment id for get/remove-comment. Required for get-comment, remove-comment. If you set this, it
overrides the setting with the same name.
Optional. Text.

title
create-case title. Required. Example: Phishing report. Required for create-case. If you set
this, it overrides the setting with the same name.
Optional. Text.

description
create-case description markdown. Required. Required for create-case. If you set this, it
overrides the setting with the same name.
Optional. Text.

connector
create-case connector {id, name, type, fields}. Use
{"id":"none","name":"none","type":".none","fields":null} for no external connector. Required for
create-case. If you set this, it overrides the setting with the same name.
Optional. An object.

settings
create-case settings {syncAlerts, extractObservables}. Required for create-case. If you set
this, it overrides the setting with the same name.
Optional. An object.

cases
update-case / add-tag / remove-tag PATCH body { cases: [...] } with id+version. Required for
update-case, add-tag, remove-tag. If you set this, it overrides the setting with the same name.
Optional. An object.

ids
delete-case query ids (JSON array as documented). Used by delete-case. If you set this, it
overrides the setting with the same name.
Optional. Text.

id
create-connector path id (from 1 to 36). Required for create-connector. If you set this, it
overrides the setting with the same name.
Optional. Text.

owner
Cases owner: securitySolution, observability, cases. Used by create-case, list-cases,
get-case-status, add-comment, update-comment. If you set this, it overrides the setting with the
same name.
Optional. Text.

tags
Sent with the call as tags. Used by create-case, list-cases. If you set this, it overrides the
setting with the same name.
Optional. A list.

severity
Sent with the call as severity. Used by create-case, list-cases. If you set this, it overrides
the setting with the same name.
Optional. Text.

assignees
Sent with the call as assignees. Used by create-case. If you set this, it overrides the setting
with the same name.
Optional. A list.

category
Sent with the call as category. Used by create-case. If you set this, it overrides the setting
with the same name.
Optional. Text.

customFields
Sent with the call as customFields. Used by create-case. If you set this, it overrides the
setting with the same name.
Optional. An object.

page
Sent with the call as page. Used by list-cases, list-comments. If you set this, it overrides the
setting with the same name.
Optional. A number.

perPage
Sent with the call as perPage. Used by list-cases, get-case-status, list-comments. If you set
this, it overrides the setting with the same name.
Optional. A number.

search
Sent with the call as search. Used by list-cases. If you set this, it overrides the setting with
the same name.
Optional. Text.

status
Sent with the call as status. Used by list-cases. If you set this, it overrides the setting with
the same name.
Optional. Text.

sortField
Sent with the call as sortField. Used by list-cases. If you set this, it overrides the setting
with the same name.
Optional. Text.

sortOrder
Sent with the call as sortOrder. Used by list-cases, list-comments. If you set this, it
overrides the setting with the same name.
Optional. Text.

type
Sent with the call as type. Required for add-comment. If you set this, it overrides the setting
with the same name.
Optional. Text.

comment
Sent with the call as comment. Required for add-comment. If you set this, it overrides the
setting with the same name.
Optional. Text.

alertId
Sent with the call as alertId. Used by add-comment. If you set this, it overrides the setting
with the same name.
Optional. Text.

index
Sent with the call as index. Used by add-comment. If you set this, it overrides the setting with
the same name.
Optional. Text.

rule
Sent with the call as rule. Used by add-comment. If you set this, it overrides the setting with
the same name.
Optional. An object.

version
Sent with the call as version. Used by update-comment. If you set this, it overrides the setting
with the same name.
Optional. Text.

name
Sent with the call as name. Required for create-connector. If you set this, it overrides the
setting with the same name.
Optional. Text.

connector_type_id
Sent with the call as connector type id. Required for create-connector. If you set this, it
overrides the setting with the same name.
Optional. Text.

config
Sent with the call as config. Used by create-connector. If you set this, it overrides the
setting with the same name.
Optional. An object.

secrets
Sent with the call as secrets. Used by create-connector. If you set this, it overrides the
setting with the same name.
Optional. An object.

Output port: output
This port is required. You receive one object.

status
Exact ok on HTTP 2xx. Absent on failure.
Optional. Text.

http_status
Provider HTTP status code.
Optional. A number.

data
Parsed JSON body from the official API, or raw text.
Optional. An object.

Settings

Operation
Default verb. get-case-status is _find counts, not retired /status.
Required. A choice.
Allowed values: create-case (Create Case), get-case (Get Case), list-cases (List Cases),
update-case (Update Case), delete-case (Delete Case), get-case-status (Get Case Status),
add-comment (Add Comment), get-comment (Get Comment), list-comments (List Comments),
update-comment (Update Comment), remove-comment (Remove Comment), add-tag (Add Tag), remove-tag
(Remove Tag), create-connector (Create Connector), listen (Listen (Incoming)).

Kibana host
Kibana host without scheme (not Elasticsearch). Example: kibana.example.com or
kibana.example.com:5601. For a non-default space, include /s/{spaceId} after the host.
Required. Text.
Shown when the operation is one of: create-case, get-case, list-cases, update-case, delete-case,
get-case-status, add-comment, get-comment, list-comments, update-comment, remove-comment,
add-tag, remove-tag, create-connector.

API key
Kibana/Elastic API key. Authorization: ApiKey {value}. StudioQuack secret. Never on INPUT or in
logs. Store this as a secret. Do not send it on the input.
Required. A secret.

Tags
Query-string/request-body parameter tags for operations: create-case, list-cases. The input
value overrides this when both are set.
Optional. A list.
Shown when the operation is one of: create-case, list-cases.

Assignees
Request-body parameter assignees for operation: create-case. The input value overrides this when
both are set.
Optional. A list.
Shown when the operation is create-case.

Category
Request-body parameter category for operation: create-case. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is create-case.

Settings
create-case settings {syncAlerts, extractObservables}. The input value overrides this when both
are set.
Optional. An object.
Shown when the operation is create-case.

Description
create-case description markdown. Required. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is create-case.

Title
create-case title. Required. Example: Phishing report. The input value overrides this when both
are set.
Optional. Text.
Shown when the operation is create-case.

Customfields
Request-body parameter customFields for operation: create-case. The input value overrides this
when both are set.
Optional. An object.
Shown when the operation is create-case.

Connector
create-case connector {id, name, type, fields}. Use
{"id":"none","name":"none","type":".none","fields":null} for no external connector. The input
value overrides this when both are set.
Optional. An object.
Shown when the operation is create-case.

Owner
Cases owner: securitySolution, observability, cases. The input value overrides this when both
are set.
Optional. Text.
Shown when the operation is one of: create-case, list-cases, get-case-status, add-comment,
update-comment.

Severity
Query-string/request-body parameter severity for operations: create-case, list-cases. The input
value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: create-case, list-cases.

Caseid
Case id for get/comment ops. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: get-case, add-comment, get-comment, list-comments,
update-comment, remove-comment.

Page
Query-string parameter page for operations: list-cases, list-comments. The input value overrides
this when both are set.
Optional. A number.
Shown when the operation is one of: list-cases, list-comments.

Sortfield
Query-string parameter sortField for operation: list-cases. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is list-cases.

Status
Query-string parameter status for operation: list-cases. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is list-cases.

Perpage
Query-string parameter perPage for operations: list-cases, get-case-status, list-comments. The
input value overrides this when both are set.
Optional. A number.
Shown when the operation is one of: list-cases, get-case-status, list-comments.

Sortorder
Query-string parameter sortOrder for operations: list-cases, list-comments. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is one of: list-cases, list-comments.

Search
Query-string parameter search for operation: list-cases. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is list-cases.

Cases
update-case / add-tag / remove-tag PATCH body { cases: [...] } with id+version. The input value
overrides this when both are set.
Optional. An object.
Shown when the operation is one of: update-case, add-tag, remove-tag.

Ids
delete-case query ids (JSON array as documented). The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is delete-case.

Alertid
Request-body parameter alertId for operation: add-comment. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is add-comment.

Comment
Request-body parameter comment for operations: add-comment, update-comment. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is one of: add-comment, update-comment.

Index
Request-body parameter index for operation: add-comment. The input value overrides this when
both are set.
Optional. Text.
Shown when the operation is add-comment.

Rule
Request-body parameter rule for operation: add-comment. The input value overrides this when both
are set.
Optional. An object.
Shown when the operation is add-comment.

Type
Request-body parameter type for operations: add-comment, update-comment. The input value
overrides this when both are set.
Optional. Text.
Shown when the operation is one of: add-comment, update-comment.

Commentid
Comment id for get/remove-comment. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: get-comment, remove-comment.

Version
Request-body parameter version for operation: update-comment. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is update-comment.

ID
create-connector path id (from 1 to 36). The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: update-comment, create-connector.

Secrets
Request-body parameter secrets for operation: create-connector. The input value overrides this
when both are set.
Optional. An object.
Shown when the operation is create-connector.

Name
Request-body parameter name for operation: create-connector. Required by: create-connector. The
input value overrides this when both are set.
Optional. Text.
Shown when the operation is create-connector.

Connector Type ID
Request-body parameter connector_type_id for operation: create-connector. Required by:
create-connector. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is create-connector.

Config
Request-body parameter config for operation: create-connector. The input value overrides this
when both are set.
Optional. An object.
Shown when the operation is create-connector.

Timeout (seconds)
Per-request HTTP timeout. Positive; 0 or less becomes 25.
Optional. A number.
Default: 25.

Webhook Key
Identifies the incoming address for this node so an outside service can deliver events here. Use
it with a listen or trigger operation. Do not send this value on the input.
Optional. A webhook binding.
Shown when the operation is listen.

Webhook Connector Auth Secret
Provider webhook secret verified in constant time against inbound header Authorization. Never
logged. Store this as a secret. Do not send it on the input.
Optional. A secret.
Shown when the operation is listen.

Webhook Auth Header Name
HTTP header name carrying the provider webhook secret (default: Authorization).
Optional. Text.
Shown when the operation is listen.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
