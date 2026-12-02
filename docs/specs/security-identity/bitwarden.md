BITWARDEN

What this node is for
This node manages collections, groups, members, and events on the Bitwarden Public API, and it reads one secret or lists secrets in Secrets Manager. Member email addresses are personal data. Secret values must not be logged.

How it works
Set the API host with no scheme. The cloud US default is api.bitwarden.com. The EU host is api.bitwarden.eu. A self-hosted host can include a path such as your.domain.com/api. Calls use HTTPS. The token is sent as a bearer token. A public API token is an organization token from the client credentials flow. A Secrets Manager call uses a machine-account token. This node does not mint either token.

Public collections, groups, members, and events live under /public. Secrets Manager get is GET /secrets/ and the id. List secrets is GET /organizations/ and the organization id /secrets. Lists return pages. Use continuationToken for the next page. Public lists are sized in pages of 50 or more.

Listen does not call Bitwarden. It is an inbound event. There is no webhook key on this node.

If the input leaves operation blank, the operation setting is used. A blank organization id uses the Organization ID setting.

Input port: input
This port is required for the HTTP calls. Send one object. Do not put the token on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: list-collections, get-collection, update-collection, delete-collection, list-events, create-group, get-group, list-groups, update-group, delete-group, get-group-members, update-group-members, create-member, get-member, list-members, update-member, delete-member, get-member-groups, update-member-groups, get-secret, list-secrets, listen.

id
The collection, group, member, or secret. Optional on the port. Required for get, update, and delete of those records, and for member and group membership calls, and for get-secret.
Allowed values: the UUID for that record.

organizationId
The organization for list-secrets. Optional on the port. Required for that call. A blank input uses the setting.
Allowed values: the organization UUID.

email
The email address to invite. Optional. Sent on create-member. This is personal data. Do not log it.
Allowed values: an email address.

name
The group name. Optional. Sent on create-group and update-group.
Allowed values: text.

continuationToken
The next page. Optional. Sent on list-collections, list-events, list-groups, and list-members.
Allowed values: the token from the previous page. Leave it empty for the first page.

externalId
Your id for the record. Optional. Sent on update-collection, create and update group, and create and update member.
Allowed values: text, or empty.

groups
Groups to attach. Optional. Sent on update-collection and create-member.
Allowed values: the group list the public API accepts.

start
The start of an event window. Optional. Sent on list-events.
Allowed values: a time the events call accepts.

end
The end of an event window. Optional. Sent on list-events.
Allowed values: a time the events call accepts.

collections
Collections to attach. Optional. Sent on create and update group, and create and update member.
Allowed values: the collection list the public API accepts.

memberIds
The members of a group. Optional. Sent on update-group-members.
Allowed values: a list of member ids.

type
The member type. Optional. Sent on create-member and update-member.
Allowed values: the member type the public API accepts.

accessAll
Whether the member can access every collection. Optional. Sent on create-member and update-member.
Allowed values: true or false.

groupIds
The groups for a member. Optional. Sent on update-member-groups.
Allowed values: a list of group ids.

Output port: output
You receive this object when the call succeeds. The token is never included. A secret read can put the secret in data. Do not log it.

status
Whether the call succeeded.
Allowed values: the exact word ok when Bitwarden returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Bitwarden.
Allowed values: a number.

data
The parsed body. Bind secret values. Do not print them.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default list-collections.
Allowed values: the same list as the input operation, including listen.

Access token
Required. A public API organization token or a Secrets Manager machine-account token. Sent as a bearer token. Never log it. This node does not perform the client credentials exchange.
Allowed values: the bearer token for the API you are calling.

API host
Required. The host only, with no scheme. Default api.bitwarden.com.
Allowed values: api.bitwarden.com, api.bitwarden.eu, or your self-hosted host. A self-hosted value can include the /api path.

Organization ID
Optional. Used for list-secrets when the input organizationId is empty.
Allowed values: the organization UUID, or empty.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the token is removed from the message. Do not log a secret body.

INVALID_INPUT means an id is missing, list-secrets is missing the organization id, or create-member is missing email.

AUTH_FAILED means the token was rejected, it is a public API token used on Secrets Manager, or the host is the wrong region.

RATE_LIMITED means Bitwarden asked you to slow down.

A name that starts with HTTP_ and a status number means Bitwarden returned an error status. Read http_status. Use continuationToken when a list is longer than one page.

REQUEST_FAILED means the call did not finish, such as a timeout.
