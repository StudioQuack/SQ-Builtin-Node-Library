TINK

What this node is for

Tink Data API at https://api.tink.com. https://docs.tink.com/api. authorize is POST
/api/v1/oauth/token as application/x-www-form-urlencoded (client_id, client_secret,
grant_type, scope). accounts_list / transactions_list / identity_get use Bearer
access_token. Never log client_secret or access_token.

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://api.tink.com. The Access Token setting is sent as an Authorization
Bearer token. On success the output has status ok, the HTTP status, and data with the
parsed body. Leave optional fields blank when you are not using them. Keep credentials
in the settings. Transactions are GET /data/v2/transactions and accounts are GET
/data/v2/accounts, both with a bearer token. The vendor returns at most 100 transactions
per page. The vendor also documents bookedDateLte and statusIn. This node does not send
those parameters. Authorize is a form post to /api/v1/oauth/token.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

authorize

POST https://api.tink.com/api/v1/oauth/token. Requires grant_type. Body fields:
client_id, client_secret, grant_type, and scope. The body is sent as form.

accounts_list

GET https://api.tink.com/data/v2/accounts. No input field is marked required.

transactions_list

GET https://api.tink.com/data/v2/transactions. No input field is marked required. Query
fields: accountIdIn, bookedDateGte, pageSize, and pageToken.

identity_get

GET https://api.tink.com/api/v1/user. No input field is marked required.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields for Tink. Secrets never on this port.

operation

Overrides config operation. Accepted values: authorize or accounts_list or
transactions_list or identity_get. trigger is ingress (workflow message event), not
HTTP. Optional.
Allowed values: authorize, accounts_list, transactions_list, and identity_get.

grant_type

authorize grant_type. client_credentials (most common) or authorization_code or
refresh_token. Required. Optional here. Required for authorize.
Allowed values: authorize, authorization_code, and refresh_token.

scope

authorize scope, space-separated. Example: accounts:read transactions:read
identity:read. Optional.
Allowed values: text.

accountIdIn

AccountIdIn. Transactions_list can send it as a query parameter. Optional.
Allowed values: text.

bookedDateGte

BookedDateGte. Transactions_list can send it as a query parameter. Optional.
Allowed values: text.

pageSize

PageSize. Transactions_list can send it as a query parameter. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

pageToken

PageToken. Transactions_list can send it as a query parameter. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Errors raise a workflow error for the error
boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code,
REQUEST_FAILED); secrets are redacted.

status

ok on HTTP 2xx. Optional.
Allowed values: text.

http_status

Upstream HTTP status. Optional.
Allowed values: a number.

data

Parsed JSON body. Never secrets or PAN. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

HTTP verb to run. Accepted values: authorize or accounts_list or transactions_list or
identity_get. Default authorize. operation=trigger is kind:ingress, it does not open a
socket. Use a workflow message start / catch / boundary event; StudioQuack webhook
ingress correlates onto those events. There is no Webhook node. Required.
Allowed values: authorize, accounts_list, transactions_list, and identity_get.
Default: authorize.

Access Token

Tink credential (bearer Authorization). StudioQuack secret. Never INPUT, never logged.
Store this as a credential. Do not send it on the input. Required.
Allowed values: a secret.

Client Id

Tink client id. Store this as a credential. Do not send it on the input. Optional.
Allowed values: a secret.

Client Secret

Tink client secret. Store this as a credential. Do not send it on the input. Optional.
Allowed values: a secret.

Timeout Seconds

Connect+read timeout seconds. Default 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Errors raise a workflow
error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP
status code, REQUEST_FAILED); secrets are redacted.
