LINEAR

What this node is for
This node creates, reads, lists, updates, and deletes issues, adds a link, and adds a comment in Linear. You write the GraphQL document. The node places the issue fields into the variables for you.

How it works
Every HTTP call is POST https://api.linear.app/graphql. The body is a GraphQL query plus variables. The API key is sent as the Authorization header with no extra prefix added. Linear's GraphQL docs expect a bearer token. If your key is only the raw secret, the header will not say Bearer unless the secret itself starts with that word. This node does not add it.

Create and update nest title, description, teamId, assigneeId, stateId, priority, labelIds, projectId, parentId, url, and body under variables.input. issueId is nested as variables.id. Get, list, and delete send query and the variables object you provide.

Create needs a query and a teamId. The title is the issue title. Priority is a number from 0 to 4. 0 means none. 1 means urgent. The stored default is 0.

If you choose listen, the node does not call Linear. It waits for an inbound webhook. Set Webhook Key and Webhook Signing Secret. Linear signs the body with Linear-Signature, an HMAC-SHA256. The input port is not used in that mode.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: issue_create, issue_get, issue_list, issue_update, issue_delete, issue_add_link, comment_add, listen.

query
The GraphQL document. Optional on the port. Required for every HTTP operation.
Allowed values: a query or mutation string. A create can be a mutation that takes an input and calls issueCreate. Match the operation you selected.

variables
The variables object, used as a whole on get, list, and delete. Optional.
Allowed values: an object. On create, update, link, and comment, the named fields below are nested for you, so you can send those fields instead of building the whole object.

title
The issue title. Optional. Nested as variables.input.title on create and update.
Allowed values: text, such as Checkout 500.

description
The issue description, in Markdown. Optional. Nested as variables.input.description on create and update.
Allowed values: text.

teamId
The team. Optional on the port. Required by Linear when you create an issue. Nested as variables.input.teamId.
Allowed values: the team UUID.

assigneeId
The assignee. Optional. Nested as variables.input.assigneeId.
Allowed values: a user UUID, or empty.

stateId
The workflow state. Optional. Nested as variables.input.stateId.
Allowed values: a state UUID, or empty.

priority
How urgent the issue is. Optional. Nested as variables.input.priority. The stored default is 0.
Allowed values: a number from 0 to 4. 0 means none. 1 means urgent.

labelIds
Labels on the issue. Optional. Nested as variables.input.labelIds.
Allowed values: a list of label UUIDs.

projectId
The project. Optional. Nested as variables.input.projectId.
Allowed values: a project UUID, or empty.

issueId
The issue to get, update, delete, comment on, or link. Optional. Nested as variables.id.
Allowed values: the issue UUID. An identifier such as ENG-123 is not the same as the UUID unless that is the id Linear gave you.

parentId
The parent issue. Optional. Nested as variables.input.parentId on create and update.
Allowed values: an issue UUID, or empty.

url
The address to attach. Optional. Nested as variables.input.url on issue_add_link.
Allowed values: an address.

body
The comment text, in Markdown. Optional. Nested as variables.input.body on comment_add.
Allowed values: text.

Output port: output
You receive this object when the call succeeds. A webhook event uses the same object. The key is never included.

status
Whether the HTTP call succeeded.
Allowed values: the exact word ok when Linear returns a status from 200 to 299. GraphQL can still return errors inside data. Read data before you treat the issue as saved.

http_status
The status code from Linear.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body, or the webhook event.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default issue_create.
Allowed values: issue_create, issue_get, issue_list, issue_update, issue_delete, issue_add_link, comment_add, listen.

Api Key
Required. Sent as the Authorization header value, with no Bearer prefix added. Never log it.
Allowed values: the Linear API key. Include the bearer word in the stored value if Linear rejects a bare key.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

Webhook Key
Optional. Required when operation is listen. Routes the inbound webhook to this node.
Allowed values: a webhook key from the engine.

Webhook Signing Secret
Optional. Required when operation is listen if the webhook is signed. Never log it.
Allowed values: the Linear webhook signing secret.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means query is missing, a create is missing teamId, or priority is outside 0 to 4.

AUTH_FAILED means the key was rejected. Check whether the header needed the word Bearer in front of the key. This node does not add that word.

RATE_LIMITED means Linear asked you to slow down.

A name that starts with HTTP_ and a status number means Linear returned an error status. A 200 response can still contain GraphQL errors in data.

REQUEST_FAILED means the call did not finish, such as a timeout.
