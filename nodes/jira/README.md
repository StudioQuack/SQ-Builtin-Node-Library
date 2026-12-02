JIRA

What this node is for

This node creates and updates Jira Cloud issues and comments, and it reads transitions and the changelog. The email and API token are sent as basic authentication. Inbound webhooks: selecting the :listen operation (listen) via webhook_key (the webhook key) + provider signing/verification secret (webhook_secret) hides the input port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

How it works

The node calls https://api.atlassian.com/ex/jira. The username and secret in settings are sent as basic authentication. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

issue_create
Sends POST https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue. You must send cloud_id.

issue_get
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}. You must send cloud_id and issueIdOrKey.

issue_list
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/search/jql. You must send cloud_id.

issue_update
Sends PUT https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}. You must send cloud_id and issueIdOrKey.

issue_delete
Sends DELETE https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}. You must send cloud_id and issueIdOrKey.

issue_changelog
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/changelog. You must send cloud_id and issueIdOrKey.

issue_notify
Sends POST https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/notify. You must send cloud_id and issueIdOrKey.

issue_transitions
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/transitions. You must send cloud_id and issueIdOrKey.

comment_add
Sends POST https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment. You must send cloud_id and issueIdOrKey.

comment_get
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment/{id}. You must send cloud_id, issueIdOrKey, and id.

comment_list
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment. You must send cloud_id and issueIdOrKey.

comment_update
Sends PUT https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment/{id}. You must send cloud_id, issueIdOrKey, and id.

comment_delete
Sends DELETE https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/comment/{id}. You must send cloud_id, issueIdOrKey, and id.

attachment_add
Sends POST https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}/attachments. You must send cloud_id, issueIdOrKey, and file.

attachment_get
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/attachment/{id}. You must send cloud_id and id.

attachment_list
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/issue/{issueIdOrKey}. You must send cloud_id and issueIdOrKey.

attachment_delete
Sends DELETE https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/attachment/{id}. You must send cloud_id and id.

user_get
Sends GET https://api.atlassian.com/ex/jira/{cloud_id}/rest/api/3/user. You must send cloud_id.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. One Jira official API call. Delivered as the input. Set operation plus the path/query/body fields that operation lists in the operation list. Do not put secrets on this port. Example: {"operation":"issue_create"}.

operation
Which official HTTP verb to run. Overrides instance operation when non-blank. EXACT accepted values: 'issue_create', 'issue_get', 'issue_list', 'issue_update', 'issue_delete', 'issue_changelog', 'issue_notify', 'issue_transitions', 'comment_add', 'comment_get', 'comment_list', 'comment_update', 'comment_delete', 'attachment_add', 'attachment_get', 'attachment_list', 'attachment_delete', 'user_get', 'listen'. listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (hides the input port). Example: 'issue_create'.
Optional. Text.
Allowed values: issue_create (Issue Create), issue_get (Issue Get), issue_list (Issue List), issue_update (Issue Update), issue_delete (Issue Delete), issue_changelog (Issue Changelog), issue_notify (Issue Notify), issue_transitions (Issue Transitions), comment_add (Comment Add), comment_get (Comment Get), comment_list (Comment List), comment_update (Comment Update), comment_delete (Comment Delete), attachment_add (Attachment Add), attachment_get (Attachment Get), attachment_list (Attachment List), attachment_delete (Attachment Delete), user_get (User Get), or listen (Listen (Incoming)).

cloud_id
Jira Cloud site UUID for /{cloud_id}/rest/api/3/…. Set on instance settings for a single site; input overrides per call. Required on input or in config for every HTTP operation (api_token/email stay in config only). Example: 11223344-a1b2-c3d4-e5f6-778899aabbcc.
Optional. Text. Required when you run issue_create, issue_get, issue_list, issue_update, issue_delete, or issue_changelog and 12 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

fields
Jira fields envelope escape hatch for issue_create/update. Purpose fields (summary, project_key, issuetype, …) merge into fields via bodyMap and win on conflict. Custom fields stay here. Example: {"customfield_10001":"x"}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

fieldsQuery
Comma-separated field names sent as the official query fields on issue_get, issue_list, and attachment_list (queryMap). Example: summary,status,assignee.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

issueIdOrKey
Issue id or key for get/update/delete/comment/attachment/transition/notify. Example: ENG-42.
Optional. Text. Required when you run issue_get, issue_update, issue_delete, issue_changelog, issue_notify, or issue_transitions and 7 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

expand
Comma-separated expand names for issue_get. Example: renderedFields,names,schema.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

jql
JQL for issue_list (GET /search/jql). Example: project = ENG AND status = Open.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

maxResults
Page size for issue_list. Positive integer, Jira caps around 100. Example: 50.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

nextPageToken
nextPageToken from a previous issue_list response.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

update
Jira update operations map for issue_update (set/add/remove). Example: {"labels":[{"add":"urgent"}]}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

subject
Email subject for issue_notify. Example: Ticket updated.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

textBody
Plain-text body for issue_notify.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

htmlBody
HTML body for issue_notify.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

body
Comment ADF document for comment_add / comment_update. Official body. Example: {"type":"doc","version":1,"content":[{"type":"paragraph","content":[{"type":"text","text":"Looks good"}]}]}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

id
Comment id or attachment id for get/update/delete. Example: 10001.
Optional. Text. Required when you run comment_get, comment_update, comment_delete, attachment_get, or attachment_delete.
Allowed values: Text this field accepts. Leave it empty to omit it.

file
Files for attachment_add. Platform file list [{mime_type, source, data, name}]. Multipart part name file; header X-Atlassian-Token: no-check. Send a stored file reference, not the raw bytes.
Optional. File reference. Required when you run attachment_add.
Allowed values: A file reference the product already stores, not the raw file bytes. Leave it empty to omit it.

accountId
Atlassian accountId query for user_get. Example: 5b10a0e36f05b20025ab4ad0.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

summary
Issue summary (title). Wired to fields.summary on issue_create and issue_update. Example: Cannot reset password. On issue_create, the node writes it to fields.summary. On issue_update, the node writes it to fields.summary.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

project_key
Project key. Wired to fields.project.key on issue_create / issue_update. Example: ENG. Use project_id instead when you have the numeric id. On issue_create, the node writes it to fields.project.key. On issue_update, the node writes it to fields.project.key.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

project_id
Project id. Wired to fields.project.id on issue_create / issue_update. Example: 10001. On issue_create, the node writes it to fields.project.id. On issue_update, the node writes it to fields.project.id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

issuetype
Issue type name. Wired to fields.issuetype.name on issue_create / issue_update. EXACT typical: Task or Bug or Story or Epic or Sub-task. Example: Task. On issue_create, the node writes it to fields.issuetype.name. On issue_update, the node writes it to fields.issuetype.name.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

issuetype_id
Issue type id. Wired to fields.issuetype.id on issue_create / issue_update. Example: 10004. On issue_create, the node writes it to fields.issuetype.id. On issue_update, the node writes it to fields.issuetype.id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

description
Issue description as Atlassian Document Format (API v3). Wired to fields.description on issue_create / issue_update. Example: {"type":"doc","version":1,"content":[{"type":"paragraph","content":[{"type":"text","text":"Steps"}]}]}. On issue_create, the node writes it to fields.description. On issue_update, the node writes it to fields.description.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

assignee_account_id
Assignee Atlassian accountId. Wired to fields.assignee.accountId on issue_create / issue_update. Example: 5b10a0e36f05b20025ab4ad0. On issue_create, the node writes it to fields.assignee.accountId. On issue_update, the node writes it to fields.assignee.accountId.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

reporter_account_id
Reporter Atlassian accountId. Wired to fields.reporter.accountId on issue_create / issue_update. On issue_create, the node writes it to fields.reporter.accountId. On issue_update, the node writes it to fields.reporter.accountId.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

priority
Priority name. Wired to fields.priority.name on issue_create / issue_update. Typical: Highest or High or Medium or Low or Lowest. Example: High. On issue_create, the node writes it to fields.priority.name. On issue_update, the node writes it to fields.priority.name.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

labels
Label strings. Wired to fields.labels on issue_create / issue_update. Example: ["checkout","p1"]. On issue_create, the node writes it to fields.labels. On issue_update, the node writes it to fields.labels.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

parent_key
Parent issue key for sub-tasks. Wired to fields.parent.key on issue_create / issue_update. Example: ENG-12. On issue_create, the node writes it to fields.parent.key. On issue_update, the node writes it to fields.parent.key.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

duedate
Due date YYYY-MM-DD. Wired to fields.duedate on issue_create / issue_update. Example: 2026-11-15. On issue_create, the node writes it to fields.duedate. On issue_update, the node writes it to fields.duedate.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

components
Component objects [{id}] or [{name}]. Wired to fields.components on issue_create / issue_update. On issue_create, the node writes it to fields.components. On issue_update, the node writes it to fields.components.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

visibility_type
Comment visibility type for comment_add / comment_update. Wired to visibility.type. EXACT: role or group. Example: role. On comment_add, the node writes it to visibility.type. On comment_update, the node writes it to visibility.type.
Optional. Text.
Allowed values: role or group.

visibility_value
Comment visibility value (role or group name) for comment_add / comment_update. Wired to visibility.value. Example: Administrators. On comment_add, the node writes it to visibility.value. On comment_update, the node writes it to visibility.value.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Handler result object. Success: status='ok', http_status, data (parsed JSON). Example: {"status":"ok","http_status":200,"data":{}}. Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP 2xx. EXACT value: 'ok'. Example: 'ok'.
Present when the result includes it. Text.
Allowed values: 'ok'.

http_status
Provider HTTP status code. Example: 200.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON body from the official API, or the raw string when not JSON. Example: {}.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default official API call for this instance when input.operation is blank. EXACT accepted values: issue_create, issue_get, issue_list, issue_update, issue_delete, issue_changelog, issue_notify, issue_transitions, comment_add, comment_get, comment_list, comment_update, comment_delete, attachment_add, attachment_get, attachment_list, attachment_delete, user_get, listen. Default: issue_create. Selecting listen (:listen role) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret), hides the input port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event. Example: issue_create.
Required. Choice. Default is issue_create.
Allowed values: issue_create (Issue Create), issue_get (Issue Get), issue_list (Issue List), issue_update (Issue Update), issue_delete (Issue Delete), issue_changelog (Issue Changelog), issue_notify (Issue Notify), issue_transitions (Issue Transitions), comment_add (Comment Add), comment_get (Comment Get), comment_list (Comment List), comment_update (Comment Update), comment_delete (Comment Delete), attachment_add (Attachment Add), attachment_get (Attachment Get), attachment_list (Attachment List), attachment_delete (Attachment Delete), user_get (User Get), or listen (Listen (Incoming)).

Api Token
Provider credential for auth.type=basic (configKey api_token). REQUIRED secret, StudioQuack secret binding only; never put this on input. Never logged. Example: 'redacted-token'.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Email
Basic-auth username field (email). Atlassian account email for API-token basic auth. Example: 'ops@example.com'.
Required. Text.
Allowed values: Text this field accepts.

Cloud Id
Jira Cloud site UUID for api.atlassian.com/ex/jira/{cloud_id}/…. Required for HTTP calls unless input cloud_id overrides per invoke. Example: 11111111-2222-3333-4444-555555555555.
Optional. Text. Required when you run issue_create, issue_get, issue_list, issue_update, issue_delete, or issue_changelog and 12 more.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Connect+read timeout for the official HTTPS call. Positive integer. Blank/0/negative then 25. Example: 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

Webhook Key
Stored as webhook_key. Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. Webhook key.
Allowed values: The webhook key issued for this node.

Webhook Secret
Stored as webhook_secret. Jira Cloud webhook secret for constant-time X-Hub-Signature (sha256=...) HMAC-SHA256 verification. Never logged.
Optional. Secret text.
Allowed values: Secret text. Keep it in settings.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
