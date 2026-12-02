ELASTIC SECURITY

What this node is for
This node creates and manages Kibana cases for Elastic Security. It does not call Elasticsearch on port 9200. Case text can be personal data or threat intelligence. Do not log it.

How it works
Set the Kibana host with no scheme, such as kibana.example.com or kibana.example.com:5601. For a space other than the default, include /s/ and the space id after the host. Calls use HTTPS. The API key is sent as Authorization ApiKey and then the key.

Create case is POST /api/cases. Get case is GET /api/cases/ and the case id. List cases is GET /api/cases/_find. Update, add tag, and remove tag are PATCH /api/cases with a cases array. Each item needs the case id and the version. Delete is DELETE /api/cases with an ids query. Case status counts also use GET /api/cases/_find. The old /api/cases/status path is not used.

Comments are under /api/cases/ and the case id /comments. Create connector is POST /api/actions/connector/ and an id.

If you choose listen, the node does not call Kibana. It waits for an inbound webhook. Set Webhook Key, the connector auth secret, and the header name. The default header is Authorization. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used. The setting default is list-cases. The input default is create-case, so set the operation you mean.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the API key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: create-case, get-case, list-cases, update-case, delete-case, get-case-status, add-comment, get-comment, list-comments, update-comment, remove-comment, add-tag, remove-tag, create-connector, listen.

caseId
The case. Optional on the port. Required for get-case and for comment calls that use the path.
Allowed values: the case id.

commentId
The comment. Optional on the port. Required for get-comment and remove-comment.
Allowed values: the comment id.

title
The case title. Optional on the port. Required for create-case.
Allowed values: text, such as Phishing report.

description
The case description, in Markdown. Optional on the port. Required for create-case.
Allowed values: text.

connector
Where the case is sent. Optional on the port. Required for create-case.
Allowed values: an object with id, name, type, and fields. For no external system, use id none, name none, type .none, and fields null.

settings
Case settings. Optional on the port. Required for create-case.
Allowed values: an object with syncAlerts and extractObservables.

cases
The patch body for update, add tag, and remove tag. Optional on the port. Required for those calls.
Allowed values: an object with a cases list. Each item has id and version.

ids
Which cases to delete. Optional. Sent on delete-case.
Allowed values: the ids query Kibana documents, as a JSON array.

id
The connector id, or the comment id on an update. Optional. Required for create-connector. Also sent on update-comment.
Allowed values: text from 1 to 36 characters for a new connector.

owner
Who owns the case. Optional. Sent on create, list, status, and comments.
Allowed values: securitySolution, observability, or cases.

tags
Tags on a case, or a list filter. Optional. Sent on create-case and list-cases.
Allowed values: a list of text.

severity
The case severity, or a list filter. Optional. Sent on create-case and list-cases.
Allowed values: text the cases API accepts.

assignees
People assigned to a new case. Optional. Sent on create-case.
Allowed values: a list.

category
The case category. Optional. Sent on create-case.
Allowed values: text.

customFields
Custom field values. Optional. Sent on create-case.
Allowed values: an object.

page
Which page. Optional. Sent on list-cases and list-comments.
Allowed values: a number.

perPage
How many rows. Optional. Sent on list-cases, get-case-status, and list-comments.
Allowed values: a number.

search
A text search. Optional. Sent on list-cases.
Allowed values: text.

status
A case status filter. Optional. Sent on list-cases. This is not the node success field.
Allowed values: text the list accepts.

sortField
How to sort the case list. Optional. Sent on list-cases.
Allowed values: a field name the list accepts.

sortOrder
The sort direction. Optional. Sent on list-cases and list-comments.
Allowed values: text the list accepts.

type
The comment type. Optional on the port. Required for add-comment. Also sent on update-comment.
Allowed values: the comment type Kibana accepts.

comment
The comment text. Optional on the port. Required for add-comment. Also sent on update-comment.
Allowed values: text.

alertId
An alert to attach to a comment. Optional. Sent on add-comment.
Allowed values: the alert id.

index
The alert index. Optional. Sent on add-comment.
Allowed values: an index name.

rule
The detection rule for a comment. Optional. Sent on add-comment.
Allowed values: the rule object the comment accepts.

version
The comment version. Optional. Sent on update-comment.
Allowed values: the version string. Kibana rejects a stale version.

name
The connector name. Optional on the port. Required for create-connector.
Allowed values: text.

connector_type_id
The kind of connector. Optional on the port. Required for create-connector.
Allowed values: the connector type id.

config
Connector configuration. Optional. Sent on create-connector.
Allowed values: an object.

secrets
Connector secrets. Optional. Sent on create-connector. Never log them.
Allowed values: an object of secrets.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. The API key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Kibana returns a status from 200 to 299.

http_status
The status code from Kibana.
Allowed values: a number.

data
The parsed body, or the webhook event. Do not log case text.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default list-cases.
Allowed values: the same list as the input operation, including listen.

Kibana host
Required. The host only, with no scheme. Not an Elasticsearch host.
Allowed values: a host, an optional port, and an optional /s/space id.

API key
Required. Sent as Authorization ApiKey and the key. Never log it.
Allowed values: a Kibana or Elastic API key.

Tags
Optional. A stored tag list for create or list.
Allowed values: a list, or empty.

Assignees
Optional. Stored assignees for create-case.
Allowed values: a list, or empty.

Category
Optional. A stored category.
Allowed values: text, or empty.

Settings
Optional. Stored case settings. Required on the call when the input settings object is empty.
Allowed values: an object with syncAlerts and extractObservables, or empty.

Description
Optional. A stored description. Required on create when the input is empty.
Allowed values: Markdown text, or empty.

Title
Optional. A stored title. Required on create when the input is empty.
Allowed values: text, or empty.

Customfields
Optional. Stored custom fields.
Allowed values: an object, or empty.

Connector
Optional. A stored connector object. Required on create when the input is empty.
Allowed values: an object, or the none connector described above.

Owner
Optional. A stored owner.
Allowed values: securitySolution, observability, or cases, or empty.

Severity
Optional. A stored severity.
Allowed values: text, or empty.

Caseid
Optional. A stored case id.
Allowed values: a case id, or empty.

Page
Optional. A stored page number.
Allowed values: a number, or empty.

Sortfield
Optional. A stored sort field.
Allowed values: text, or empty.

Status
Optional. A stored case status filter. This is not the output status.
Allowed values: text, or empty.

Perpage
Optional. A stored page size.
Allowed values: a number, or empty.

Search
Optional. A stored search string.
Allowed values: text, or empty.

Sortorder
Optional. A stored sort direction.
Allowed values: text, or empty.

Timeout (seconds)
Optional. How long to wait. Default 25.
Allowed values: a positive number of seconds.

Webhook Key
Optional. Required when operation is listen.
Allowed values: a webhook key from the engine.

Webhook Connector Auth Secret
Optional. Required when operation is listen if the sender signs the call. Checked against the named header. Never log it.
Allowed values: the shared secret.

Webhook Auth Header Name
Optional. Which header carries that secret. Default Authorization.
Allowed values: a header name.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means create is missing title, description, connector, or settings, a case path is missing caseId, a comment update is missing version, or a connector is missing id, name, or connector_type_id.

AUTH_FAILED means the API key was rejected or the space in the host is wrong.

RATE_LIMITED means Kibana asked you to slow down.

A name that starts with HTTP_ and a status number means Kibana returned an error status. An update with an old version fails. get-case-status is a find, not the retired status path.

REQUEST_FAILED means the call did not finish, such as a timeout.
