KEYCLOAK

What this node is for

This node manages users, groups, clients, and roles on a Keycloak realm you run. Calls use the Admin REST API under /admin/realms/{realm}. The realm value is the realm name, not the internal id. Official Keycloak Admin REST (docs-api latest) plus realm OIDC token/introspect. Talks only to the operator’s customer-hosted realm, never the StudioQuack control-plane IdP.

How it works

The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port. Listen operations do not call the provider. An incoming webhook starts the workflow, and the event is on the output port.

create-user
Sends POST https://{baseHost}/admin/realms/{realm}/users. You must send username.

get-user
Sends GET https://{baseHost}/admin/realms/{realm}/users/{userId}. You must send userId.

list-users
Sends GET https://{baseHost}/admin/realms/{realm}/users. No input field is required beyond the settings.

update-user
Sends PUT https://{baseHost}/admin/realms/{realm}/users/{userId}. You must send userId.

delete-user
Sends DELETE https://{baseHost}/admin/realms/{realm}/users/{userId}. You must send userId.

reset-password
Sends PUT https://{baseHost}/admin/realms/{realm}/users/{userId}/reset-password. You must send userId.

create-group
Sends POST https://{baseHost}/admin/realms/{realm}/groups. You must send name.

list-groups
Sends GET https://{baseHost}/admin/realms/{realm}/groups. No input field is required beyond the settings.

create-client
Sends POST https://{baseHost}/admin/realms/{realm}/clients. You must send clientId.

get-client
Sends GET https://{baseHost}/admin/realms/{realm}/clients/{clientUuid}. You must send clientUuid.

list-clients
Sends GET https://{baseHost}/admin/realms/{realm}/clients. No input field is required beyond the settings.

create-role
Sends POST https://{baseHost}/admin/realms/{realm}/roles. You must send name.

assign-role
Sends POST https://{baseHost}/admin/realms/{realm}/users/{userId}/role-mappings/realm. You must send userId and roles.

token-client-credentials
Sends POST https://{baseHost}/realms/{realm}/protocol/openid-connect/token. You must send grant_type and client_id.

token-refresh
Sends POST https://{baseHost}/realms/{realm}/protocol/openid-connect/token. You must send grant_type and refresh_token.

token-introspect
Sends POST https://{baseHost}/realms/{realm}/protocol/openid-connect/token/introspect. You must send token.

listen
Incoming webhook. The node does not call the provider. Set the webhook key and the provider secret in settings. The event arrives on the output port.

Input port: input

This port is required. Send one object. Per-operation fields. Secrets stay in settings. Do not put access_token here.

operation
Overrides config when non-blank. EXACT: create-user or get-user or list-users or update-user or delete-user or reset-password or create-group or list-groups or create-client or get-client or list-clients or create-role or assign-role or token-client-credentials or token-refresh or token-introspect or listen.
Optional. Text.
Allowed values: create-user, get-user, list-users, update-user, delete-user, reset-password, create-group, list-groups, create-client, get-client, list-clients, create-role, assign-role, token-client-credentials, token-refresh, token-introspect, or listen.

userId
User UUID path for get/update/delete/reset-password/assign-role.
Optional. Text. Required when you run get-user, update-user, delete-user, reset-password, or assign-role.
Allowed values: Text this field accepts. Leave it empty to omit it.

clientUuid
Client internal UUID path for get-client (not clientId).
Optional. Text. Required when you run get-client.
Allowed values: Text this field accepts. Leave it empty to omit it.

username
Username. create-user / update-user body; list-users query. Example: ada.
Optional. Text. Required when you run create-user.
Allowed values: Text this field accepts. Leave it empty to omit it.

email
Email. create-user / update-user body; list-users query. Example: ada@example.com.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

name
Group or role name; also client name. create-group / create-role / create-client.
Optional. Text. Required when you run create-group or create-role.
Allowed values: Text this field accepts. Leave it empty to omit it.

clientId
Public clientId for create-client body and list-clients query.
Optional. Text. Required when you run create-client.
Allowed values: Text this field accepts. Leave it empty to omit it.

roles
RoleRepresentation list for assign-role. Example: [{"id":"…","name":"user"}].
Optional. List. Required when you run assign-role.
Allowed values: A list. Leave it empty to omit it.

search
Search query for list-users / list-groups / list-clients.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

first
Pagination offset for list-. Example: 0.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

max
Page size for list-. Example: 50.
Optional. Number.
Allowed values: A number. Leave it empty to omit it.

grant_type
OAuth grant for token-. EXACT: client_credentials or refresh_token. Sent as form.
Optional. Text. Required when you run token-client-credentials or token-refresh.
Allowed values: client_credentials or refresh_token.

scope
OAuth scope form field for token-client-credentials / token-refresh.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

type
Credential type for reset-password. Typical: password.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

temporary
reset-password temporary flag. Official temporary.
Optional. Yes or no.
Allowed values: Yes or no.

enabled
Account enabled. Official enabled. create-user / update-user / list-users filter.
Optional. Yes or no.
Allowed values: Yes or no.

firstName
First name. Official UserRepresentation firstName. create-user / update-user / list-users.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

lastName
Last name. Official UserRepresentation lastName.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

emailVerified
Official emailVerified. create-user / update-user / list-users.
Optional. Yes or no.
Allowed values: Yes or no.

attributes
User or group attributes map. create-user / update-user / create-group / create-role.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

credentials
CredentialRepresentation list for create-user. Example: [{"type":"password","value":"…","temporary":false}]. Never log.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

groups
Group path strings for create-user. Example: ["/staff"].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

requiredActions
Required actions. Official requiredActions. Example: ["UPDATE_PASSWORD"].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

exact
Exact match flag for list-users / list-groups.
Optional. Yes or no.
Allowed values: Yes or no.

q
Attribute query q for list-users / list-groups / list-clients. Example: key:value.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

value
New password value for reset-password. Never log.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

path
Group path for create-group. Example: /staff.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

briefRepresentation
list-groups briefRepresentation query.
Optional. Yes or no.
Allowed values: Yes or no.

description
Client or role description. create-client / create-role.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

protocol
Client protocol. Typical: openid-connect. create-client.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

publicClient
create-client publicClient.
Optional. Yes or no.
Allowed values: Yes or no.

secret
Client secret for create-client when not public. Never log.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

redirectUris
create-client redirectUris. Example: ["https://app.example.com/"].
Optional. List.
Allowed values: A list. Leave it empty to omit it.

webOrigins
create-client webOrigins.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

standardFlowEnabled
create-client standardFlowEnabled.
Optional. Yes or no.
Allowed values: Yes or no.

directAccessGrantsEnabled
create-client directAccessGrantsEnabled.
Optional. Yes or no.
Allowed values: Yes or no.

serviceAccountsEnabled
create-client serviceAccountsEnabled.
Optional. Yes or no.
Allowed values: Yes or no.

viewableOnly
list-clients viewableOnly query.
Optional. Yes or no.
Allowed values: Yes or no.

composite
create-role composite.
Optional. Yes or no.
Allowed values: Yes or no.

clientRole
create-role clientRole.
Optional. Yes or no.
Allowed values: Yes or no.

client_id
OAuth client_id form field for token-. Example: studioquack.
Optional. Text. Required when you run token-client-credentials.
Allowed values: Text this field accepts. Leave it empty to omit it.

client_secret
OAuth client_secret form field for token-. Prefer config when unused per call. Never log.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

refresh_token
Refresh token for token-refresh. Never log.
Optional. Text. Required when you run token-refresh.
Allowed values: Text this field accepts. Leave it empty to omit it.

token
Token to introspect for token-introspect. Never log.
Optional. Text. Required when you run token-introspect.
Allowed values: Text this field accepts. Leave it empty to omit it.

token_type_hint
token-introspect hint. EXACT: access_token or refresh_token.
Optional. Text.
Allowed values: access_token or refresh_token.

Output port: output

This port is required. You receive one object. 2xx: status=ok, http_status, data. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Parsed JSON. Do not log credentials, tokens, or client secrets.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Default verb when input.operation is blank. listen is ingress. token- hit the realm OIDC endpoints.
Required. Choice. Default is get-user.
Allowed values: create-user, get-user, list-users, update-user, delete-user, reset-password, create-group, list-groups, create-client, get-client, list-clients, create-role, assign-role, token-client-credentials, token-refresh, token-introspect, or listen.

Admin access token
Stored as access_token. Bearer token with realm-management roles on the customer realm. StudioQuack secret. Never on input or in logs. Required by the connector for every verb including token-.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Keycloak host
Stored as baseHost. Host without scheme (and without /auth unless the deployment still uses the legacy context path). Example: idp.example.com or idp.example.com:8443. Customer realm host only.
Required. Text.
Allowed values: Text this field accepts.

Realm
Customer realm name (not id). Do not point this node at StudioQuack control-plane realms.
Required. Text.
Allowed values: Text this field accepts.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 25.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
