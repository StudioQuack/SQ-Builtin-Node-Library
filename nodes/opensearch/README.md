OpenSearch

What this node is for

Amazon OpenSearch Service domain REST APIs signed with AWS SigV4 (service es). Set endpoint to the domain hostname (search-mydomain-abc.{region}.es.amazonaws.com). Docs: https://docs.aws.amazon.com/opensearch-service/latest/developerguide/managedomains-signing-service-requests.html and https://docs.opensearch.org/latest/api-reference/.

How it works

The node calls https://{endpoint}. The credential stays on the node. Do not put secrets on the input. The default wait is 25 seconds (setting timeout_seconds).

Leave operation blank on the input when the node has an Operation setting, and that setting is used. document.create sends PUT /{index}/_doc/{id}. Required fields: index, id. Query fields: refresh. Body fields: doc. document.get sends GET /{index}/_doc/{id}. Required fields: index, id. document.update sends POST /{index}/_update/{id}. Required fields: index, id. Query fields: refresh. Body fields: doc, doc_as_upsert, upsert. document.delete sends DELETE /{index}/_doc/{id}. Required fields: index, id. Query fields: refresh. document.search sends POST /{index}/_search. Required fields: index. Query fields: size, from. Body fields: query.

Input port: input

This port is required. Per-operation fields. Do not put access_key_id, secret_access_key, or session_token here. Example: {"operation":"document.create"}.

operation

Overrides config. EXACT: document.create, document.get, document.update, document.delete, document.search.
Text. Optional. Default: document.create.

index

Index name. Path.
Text. Optional. Required for document.create, document.get, document.update, document.delete, document.search.

id

Document id. Path.
Text. Optional. Required for document.create, document.get, document.update, document.delete.

query

Query DSL for document.search.
Object. Optional. Used by document.search.

doc

Partial document for document.update. Pair with doc_as_upsert when inserting on miss (https://docs.opensearch.org/latest/api-reference/document-apis/update-document/).
Object. Optional. Used by document.create, document.update.

upsert

document.update optional upsert document when the id is missing. Example: {"status":"new"}.
Object. Optional. Used by document.update.

refresh

document.create/update/delete query. EXACT: true, false, wait_for. Example: wait_for.
Text. Optional. Used by document.create, document.update, document.delete.

doc_as_upsert

If true, uses doc for both update and insert. Official Update Document API.
Boolean. Optional. Used by document.update. Default: false.

size

Search size.
Number. Optional. Used by document.search. Default: 0.

from

Search from (offset). Official Search API.
Number. Optional. Used by document.search. Default: 0.

Output port: output

This port is required. Success: status=ok, http_status, data. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx.
Text. Optional.

http_status

Upstream HTTP status code.
Number. Optional. Default: 0.

data

Provider JSON body. Secrets never copied here.
Object. Optional.

Settings

Operation

Default operation when input.operation is blank. EXACT: document.create, document.get, document.update, document.delete, document.search.
Stored as operation. Required. Choice. Default: document.create. Allowed values: document.create, document.get, document.update, document.delete, document.search.

AWS secret access key

IAM secret access key used to sign SigV4 for the OpenSearch domain. StudioQuack secret. Never logged.
Stored as secret_access_key. Required. Secret.

AWS access key ID

IAM access key ID used as the SigV4 credential. StudioQuack secret. Never logged.
Stored as access_key_id. Required. Secret.

AWS session token

Optional STS session token. When set, this node adds x-amz-security-token. Empty for long-lived keys. StudioQuack secret. Never logged.
Stored as session_token. Optional. Secret.

AWS region

SigV4 signing region of the OpenSearch domain (e.g. us-east-1). Must match the domain.
Stored as region. Required. Text. Default: us-east-1.

Domain endpoint host

OpenSearch domain hostname without scheme, e.g. search-mydomain-abc.us-east-1.es.amazonaws.com. this node calls https://{endpoint}.
Stored as endpoint. Required. Text.

Timeout Seconds

Per-request HTTP timeout. Positive number; <=0 to 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success: status=ok, http_status, data. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
