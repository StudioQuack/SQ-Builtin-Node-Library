NetSuite

What this node is for
This node reads and writes NetSuite records through SuiteTalk REST, and it runs a SuiteQL query. It uses an OAuth 2.0 access token. It does not use SOAP.

How it works
The host is https://{account_id}.suitetalk.api.netsuite.com. The account id on the node is placed into that address. The access token is sent as a bearer token. It stays on the node. Do not put it on the input.

Leave operation blank on the input to use the Operation setting.

record_get reads one record with GET /services/rest/record/v1/{type}/{id}. type and id are required.

record_create creates a record with POST /services/rest/record/v1/{type}. type and record are required. The record object is sent as the JSON body. Its fields are the REST property names for that record type, such as companyName, email, or entityId.

record_update changes a record with PATCH /services/rest/record/v1/{type}/{id}. type, id, and record are required. The record object is the JSON body. Send only the fields you want to change.

record_delete removes a record with DELETE /services/rest/record/v1/{type}/{id}. type and id are required.

suiteql runs a query with POST /services/rest/query/v1/suiteql. Send q as the SuiteQL text and params as the query parameters. Oracle's examples often send a Prefer header of transient. This node does not send that header.

Saved searches are not an operation. Use SuiteQL. A value of trigger is not one of the HTTP operations. The product describes it as an inbound message, not a record call. The operations you can select are the five below.

Input port: input
This port is required. Send one object. Do not put the access token here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: record_get, record_create, record_update, record_delete, suiteql.

id
The internal id of the record. Text. Required for record_get, record_update, and record_delete. Example: 12345.

type
The REST record type, used as the path segment. Text. Required for every record operation. Examples: customer, invoice, salesorder, contact. Other record types use their own REST names.

record
The record body. Object. Required for record_create and record_update. Field names are that record type's REST properties. Example: companyName and email.

q
The SuiteQL text. Text. Used by suiteql. Example: SELECT id, companyName FROM customer.

params
The SuiteQL parameters. Object or list. Optional. Used by suiteql. Leave it empty when the query has no parameters.

Output port: output
You receive this object when NetSuite returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range.

http_status
Number. The HTTP status from NetSuite.

data
Object. The parsed JSON body. Secrets and card numbers are not copied here.

Settings

Operation
Required. The call used when the input does not set operation.
Default: record_get.
Allowed values: record_get, record_create, record_update, record_delete, suiteql.

Access Token
Required. Stored as access_token. A NetSuite REST access token minted outside this product. Sent as a bearer token. Store it as a secret.

Account Id
Required. Stored as account_id. The account id inside the REST host. Example: the id NetSuite shows for the account, with the host built as that id followed by .suitetalk.api.netsuite.com.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds.
Allowed values: a number of seconds.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means type, id, or record was missing for that operation. AUTH_FAILED means the access token was rejected or does not cover that account. RATE_LIMITED means NetSuite throttled the call. An error named HTTP_ and a status code means NetSuite returned that status. REQUEST_FAILED means the call did not finish, including a timeout or a bad account id in the host. A wrong record type name returns an HTTP error. If SuiteQL fails while the same query works in Oracle's examples, check whether the response complains about the missing Prefer transient header. This node does not send that header. Record delete cannot be undone.
