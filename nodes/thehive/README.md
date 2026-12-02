THEHIVE

What this node is for

TheHive 5 API v1. https://docs.strangebee.com/thehive/api-docs. create-alert requires
type, source, sourceRef, title, description. create-case requires title, description.
Search ops POST /api/v1/query with INPUT query. Bearer api_key. thehiveHost is the
origin. Never log api_key or case bodies.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://. The API key setting is sent as an Authorization Bearer token. On
success the output has status ok, the HTTP status, and data with the parsed body. Leave
optional fields blank when you are not using them. Keep credentials in the settings. A
listen or trigger operation does not call the vendor. The input port is not used. Set
the webhook key. The event starts a message event. The vendor rejects a second alert
with the same type, source, and source reference in the organization. Search calls post
to /api/v1/query. A query is a list of steps, and each step has a _name.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

create-alert

POST https://{thehiveHost}/api/v1/alert. Requires type, source, sourceRef, title, and
description. Path fields: thehiveHost. Body fields: type, source, sourceRef, title,
description, severity, date, tags, tlp, pap, flag, customFields, assignee, and
observables.

get-alert

GET https://{thehiveHost}/api/v1/alert/{alertId}. Requires alertId. Path fields:
thehiveHost and alertId.

search-alerts

POST https://{thehiveHost}/api/v1/query. No input field is marked required. Path fields:
thehiveHost. Body fields: query.

update-alert

PATCH https://{thehiveHost}/api/v1/alert/{alertId}. Requires alertId. Path fields:
thehiveHost and alertId. Body fields: type, source, sourceRef, title, description,
severity, date, tags, tlp, pap, flag, customFields, assignee, and observables.

delete-alert

DELETE https://{thehiveHost}/api/v1/alert/{alertId}. Requires alertId. Path fields:
thehiveHost and alertId.

promote-alert

POST https://{thehiveHost}/api/v1/alert/{alertId}/case. Requires alertId. Path fields:
thehiveHost and alertId.

merge-alert

POST https://{thehiveHost}/api/v1/alert/{alertId}/merge/{caseId}. Requires alertId and
caseId. Path fields: thehiveHost, alertId, and caseId.

create-case

POST https://{thehiveHost}/api/v1/case. Requires title and description. Path fields:
thehiveHost. Body fields: title, description, severity, date, tags, tlp, pap, flag,
status, assignee, customFields, and template.

get-case

GET https://{thehiveHost}/api/v1/case/{caseId}. Requires caseId. Path fields:
thehiveHost and caseId.

search-cases

POST https://{thehiveHost}/api/v1/query. No input field is marked required. Path fields:
thehiveHost. Body fields: query.

update-case

PATCH https://{thehiveHost}/api/v1/case/{caseId}. Requires caseId. Path fields:
thehiveHost and caseId. Body fields: title, description, severity, date, tags, tlp, pap,
flag, status, assignee, customFields, and template.

delete-case

DELETE https://{thehiveHost}/api/v1/case/{caseId}. Requires caseId. Path fields:
thehiveHost and caseId.

get-timeline

GET https://{thehiveHost}/api/v1/case/{caseId}/timeline. Requires caseId. Path fields:
thehiveHost and caseId.

add-case-attachment

POST https://{thehiveHost}/api/v1/case/{caseId}/attachments. Requires caseId. Path
fields: thehiveHost and caseId. Body fields: attachment.

create-observable

POST https://{thehiveHost}/api/v1/case/{caseId}/observable. Requires caseId and
dataType. Path fields: thehiveHost and caseId. Body fields: dataType, data, message,
tlp, pap, tags, ioc, and sighted.

get-observable

GET https://{thehiveHost}/api/v1/observable/{observableId}. Requires observableId. Path
fields: thehiveHost and observableId.

search-observables

POST https://{thehiveHost}/api/v1/query. No input field is marked required. Path fields:
thehiveHost. Body fields: query.

update-observable

PATCH https://{thehiveHost}/api/v1/observable/{observableId}. Requires observableId.
Path fields: thehiveHost and observableId. Body fields: dataType, data, message, tlp,
pap, tags, ioc, and sighted.

delete-observable

DELETE https://{thehiveHost}/api/v1/observable/{observableId}. Requires observableId.
Path fields: thehiveHost and observableId.

execute-analyzer

POST https://{thehiveHost}/api/v1/connector/cortex/job. Requires analyzerId and
artifactId. Path fields: thehiveHost. Body fields: analyzerId, cortexId, artifactId, and
parameters.

create-task

POST https://{thehiveHost}/api/v1/case/{caseId}/task. Requires caseId and title. Path
fields: thehiveHost and caseId. Body fields: title, description, status, flag, group,
assignee, dueDate, and mandatory.

get-task

GET https://{thehiveHost}/api/v1/task/{taskId}. Requires taskId. Path fields:
thehiveHost and taskId.

search-tasks

POST https://{thehiveHost}/api/v1/query. No input field is marked required. Path fields:
thehiveHost. Body fields: query.

update-task

PATCH https://{thehiveHost}/api/v1/task/{taskId}. Requires taskId. Path fields:
thehiveHost and taskId. Body fields: title, description, status, flag, group, assignee,
dueDate, and mandatory.

delete-task

DELETE https://{thehiveHost}/api/v1/task/{taskId}. Requires taskId. Path fields:
thehiveHost and taskId.

create-log

POST https://{thehiveHost}/api/v1/task/{taskId}/log. Requires taskId and message. Path
fields: thehiveHost and taskId. Body fields: message, startDate, and includeInTimeline.

get-log

POST https://{thehiveHost}/api/v1/query. No input field is marked required. Path fields:
thehiveHost. Body fields: query.

create-comment

POST https://{thehiveHost}/api/v1/case/{caseId}/comment. Requires caseId and message.
Path fields: thehiveHost and caseId. Body fields: message and isExternal.

search-comments

POST https://{thehiveHost}/api/v1/query. No input field is marked required. Path fields:
thehiveHost. Body fields: query.

execute-query

POST https://{thehiveHost}/api/v1/query. Requires query. Path fields: thehiveHost. Body
fields: query.

listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Do not put secrets here.

operation

Overrides config operation when non-blank. Accepted values: create-alert or get-alert or
search-alerts or update-alert or delete-alert or promote-alert or merge-alert or
create-case or get-case or search-cases or update-case or delete-case or get-timeline or
add-case-attachment or create-observable or get-observable or search-observables or
update-observable or delete-observable or execute-analyzer or create-task or get-task or
search-tasks or update-task or delete-task or create-log or get-log or create-comment or
search-comments or execute-query or listen. Optional.
Allowed values: create-alert, get-alert, search-alerts, update-alert, delete-alert, promote-alert, merge-alert, create-case, get-case, search-cases, update-case, delete-case, get-timeline, add-case-attachment, create-observable, get-observable, search-observables, update-observable, delete-observable, execute-analyzer, create-task, get-task, search-tasks, update-task, delete-task, create-log, get-log, create-comment, search-comments, execute-query, and listen.

alertId

AlertId. Get-alert requires it in the URL path. update-alert requires it in the URL
path. delete-alert requires it in the URL path. promote-alert requires it in the URL
path. merge-alert requires it in the URL path. Optional here. Required for get-alert,
update-alert, delete-alert, promote-alert, and merge-alert.
Allowed values: text.

caseId

Case id or name for case/task/comment/observable-in-case ops. Optional here. Required
for merge-alert, get-case, update-case, delete-case, get-timeline, add-case-attachment,
create-observable, and create-task.
Allowed values: text.

observableId

Observable id. Optional here. Required for get-observable, update-observable, and
delete-observable.
Allowed values: text.

taskId

TaskId. Get-task requires it in the URL path. update-task requires it in the URL path.
delete-task requires it in the URL path. create-log requires it in the URL path.
Optional here. Required for get-task, update-task, delete-task, and create-log.
Allowed values: text.

analyzerId

execute-analyzer: Cortex analyzer id. Optional here. Required for execute-analyzer.
Allowed values: text.

artifactId

execute-analyzer: observable/artifact id. Optional here. Required for execute-analyzer.
Allowed values: text.

cortexId

execute-analyzer: Cortex instance id. Optional.
Allowed values: text.

attachment

add-case-attachment: platform file ref-id. Optional.
Allowed values: a file reference from the platform.

message

Comment/log/observable message. Required on create-comment and create-log. Also
create-observable. Optional here. Required for create-log and create-comment.
Allowed values: text.

parameters

Parameters. Execute-analyzer can send it in the JSON body. Optional.
Allowed values: an object.

isExternal

create-comment isExternal. true = visible to external users. Optional.
Allowed values: true or false.

type

Alert type (1 to 32 chars). Required on create-alert. Example: SIEM. Optional here.
Required for create-alert.
Allowed values: text.

source

Alert source (1 to 32 chars). Required on create-alert. Example: Splunk. Optional here.
Required for create-alert.
Allowed values: text.

sourceRef

External reference (1 to 128 chars). Required on create-alert. Example: SIEM-2026-001.
Optional here. Required for create-alert.
Allowed values: text.

title

Alert/case/task title. Required on create-alert, create-case, create-task. Also used on
updates. Optional here. Required for create-alert, create-case, and create-task.
Allowed values: text.

description

Markdown description. Required on create-alert and create-case. Also create-task /
updates. Optional here. Required for create-alert and create-case.
Allowed values: text.

severity

1=low 2=medium 3=high 4=critical. create/update alert and case. Default 2. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

date

Event epoch milliseconds on create/update alert and case. Omit to use now. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

tags

String tags on create/update alert, case, observable. Optional.
Allowed values: a list.

tlp

TLP 0 to 4 on create/update alert, case, observable. Default 2. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

pap

PAP 0 to 3 on create/update alert, case, observable. Default 2. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

flag

Flagged on create/update alert, case, task. Optional.
Allowed values: true or false.

customFields

Official customFields object or array on create/update alert and case. Optional.
Allowed values: an object.

assignee

User login to assign on create/update alert, case, task. Optional.
Allowed values: text.

observables

Optional observables on create-alert. Each: dataType, data, message. Optional.
Allowed values: a list.

status

Case/task status. create/update case (New or InProgress or Closed) and task (Waiting or
InProgress or Completed or Cancel). Optional.
Allowed values: Case, InProgress, Closed, Completed, and Cancel.

template

Case template name or id on create-case. Optional.
Allowed values: text.

dataType

Observable dataType. Required on create-observable. ip or domain or url or mail or hash
or filename or … Optional here. Required for create-observable.
Allowed values: Observable, domain, url, mail, hash, and filename.

data

Observable value on create/update-observable. Example: 192.0.2.1. Not for file type.
Optional.
Allowed values: text.

ioc

Observable ioc flag on create/update-observable. Optional.
Allowed values: true or false.

sighted

Observable sighted flag on create/update-observable. Optional.
Allowed values: true or false.

group

Task group on create/update-task. Example: Identification. Optional.
Allowed values: text.

dueDate

Task dueDate epoch milliseconds on create/update-task. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

mandatory

Task mandatory on create/update-task. Optional.
Allowed values: true or false.

query

TheHive Query DSL body for search- / execute-query / get-log. Official POST
/api/v1/query. Example:
{"query":[{"_name":"listAlert"},{"_name":"page","from":0,"to":10}]}. Optional here.
Required for execute-query.
Allowed values: an object.

startDate

Task log startDate epoch ms on create-log. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

includeInTimeline

create-log includeInTimeline. Optional.
Allowed values: true or false.

Output port: output

The node returns one object on this port. Success {status:ok, http_status, data}.
Inbound webhook events (:listen) emit normalized event data on output. Errors raise a
workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact ok on HTTP 2xx. Absent on failure. Optional.
Allowed values: text.

http_status

Provider HTTP status code. Optional.
Allowed values: a number.

data

Parsed JSON body from the official API, or raw text. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default verb. Search/ and get-log POST /api/v1/query. Required.
Allowed values: create-alert, get-alert, search-alerts, update-alert, delete-alert, promote-alert, merge-alert, create-case, get-case, search-cases, update-case, delete-case, get-timeline, add-case-attachment, create-observable, get-observable, search-observables, update-observable, delete-observable, execute-analyzer, create-task, get-task, search-tasks, update-task, delete-task, create-log, get-log, create-comment, search-comments, execute-query, and listen.
Default: search-cases.

TheHive host

TheHive 5 host without scheme. Example: thehive.example.com:9000. Required.
Allowed values: text.

API key

TheHive API key. Authorization: Bearer. StudioQuack secret. Never on INPUT or in logs.
Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Timeout (seconds)

Per-request HTTP timeout. Positive; =0 → 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

Webhook Auth Header Secret

Provider webhook secret verified in constant time against inbound header Authorization.
Never logged. Store this as a credential. Do not send it on the input. Optional.
Allowed values: a secret.

Webhook Auth Header Name

HTTP header name carrying the provider webhook secret (default: Authorization).
Optional.
Allowed values: text.
Default: Authorization.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success {status:ok,
http_status, data}. Inbound webhook events (:listen) emit normalized event data on
output. Errors raise a workflow error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
