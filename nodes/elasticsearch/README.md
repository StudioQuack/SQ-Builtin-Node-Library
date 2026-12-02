ELASTICSEARCH

What this node is for
Elasticsearch . official REST. Elasticsearch . official REST.

How it works
Choose an operation in the settings, or send operation on the input when that field exists. A
value on the input overrides the matching setting. The service address comes from the Base URL
setting. The node sends API Key in the Authorization header, after ApiKey. A successful call
returns status ok, the HTTP status, and the provider body in data.

Operations

document.create
The node sends PUT /index/_doc/id. Required: index, id, document.

document.get
The node sends GET /index/_doc/id. Required: index, id.

document.update
The node sends POST /index/_update/id. Required: index, id.

document.delete
The node sends DELETE /index/_doc/id. Required: index, id.

document.search
The node sends POST /index/_search. Required: index.

Input port: input
This port is required. Send one object.

operation
Overrides config. Accepted values: document.create, document.get, document.update,
document.delete, document.search.
Optional. Text.
Allowed values: document.create, document.get, document.update, document.delete,
document.search.

index
Index name. Path. Example: logs. Required for document.create, document.get, document.update,
document.delete, document.search. If you set this, it overrides the setting with the same name.
Optional. Text.

id
Document id. Path. Required for document.create, document.get, document.update, document.delete.
If you set this, it overrides the setting with the same name.
Optional. Text.

document
Index API document merged at the JSON root for document.create (PUT /{index}/_doc/{id}).
Arbitrary source fields; do not put operation/index/id here. Example:
{"message":"hi","status":200}.
https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-create Required for
document.create. If you set this, it overrides the setting with the same name.
Optional. An object.

query
document.search Query DSL. Example: {"match_all":{}}. Used by document.search. If you set this,
it overrides the setting with the same name.
Optional. An object.

doc
Partial document for document.update, sent as {doc}. Example: {"status":"done"}. Used by
document.update. If you set this, it overrides the setting with the same name.
Optional. An object.

size
Search size. Used by document.search. If you set this, it overrides the setting with the same
name.
Optional. A number.

from
Search from (offset). Official Search API. Used by document.search. If you set this, it
overrides the setting with the same name.
Optional. A number.

doc_as_upsert
If true, uses doc for both update and insert. Official Update API. Used by document.update. If
you set this, it overrides the setting with the same name.
Optional. Yes or no.

refresh
document.create query refresh. Accepted values: true, false, wait_for. Example: wait_for. Used
by document.create. If you set this, it overrides the setting with the same name.
Optional. Text.

routing
Shard routing for document.create / document.get. Used by document.create, document.get. If you
set this, it overrides the setting with the same name.
Optional. Text.

op_type
document.create query op_type. Accepted values: index, create. Used by document.create. If you
set this, it overrides the setting with the same name.
Optional. Text.

pipeline
Ingest pipeline id for document.create. Used by document.create. If you set this, it overrides
the setting with the same name.
Optional. Text.

script
document.update script {source, lang, params} instead of or with doc. Used by document.update.
If you set this, it overrides the setting with the same name.
Optional. An object.

upsert
document.update upsert document when the id does not exist. Used by document.update. If you set
this, it overrides the setting with the same name.
Optional. An object.

sort
document.search sort. Example: [{"@timestamp":"desc"}]. Used by document.search. If you set
this, it overrides the setting with the same name.
Optional. A list.

_source
document.search / get _source filter. true, false, or {includes,excludes}. Used by document.get,
document.search. If you set this, it overrides the setting with the same name.
Optional. An object.

aggs
document.search aggregations map. Used by document.search. If you set this, it overrides the
setting with the same name.
Optional. An object.

Output port: output
This port is required. You receive one object.

status
Exact 'ok' on HTTP 2xx.
Optional. Text.

http_status
Upstream HTTP status code.
Optional. A number.

data
Provider JSON body. Secrets never copied here.
Optional. An object.

Settings

Operation
Default operation when input.operation is blank. Accepted values: document.create, document.get,
document.update, document.delete, document.search.
Required. A choice.
Allowed values: document.create, document.get, document.update, document.delete,
document.search.

API Key
Encoded Elasticsearch API key. Sent as Authorization: ApiKey (the encoded field from POST
/_security/api_key). Never log or place on INPUT. Store this as a secret. Do not send it on the
input.
Required. A secret.

base_url
Elasticsearch origin including scheme and port, no trailing slash. Example:
https://es.example.com:9200.
Required. Text.
Default: http://localhost:9200.

index
Default index when INPUT index is empty. The input value overrides this when both are set.
Optional. Text.

Pipeline
Ingest pipeline id for document.create. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is document.create.

Routing
Shard routing for document.create / document.get. The input value overrides this when both are
set.
Optional. Text.
Shown when the operation is one of: document.create, document.get.

Document
Index API document merged at the JSON root for document.create (PUT /{index}/_doc/{id}).
Arbitrary source fields; do not put operation/index/id here. Example:
{"message":"hi","status":200}.
https://www.elastic.co/docs/api/doc/elasticsearch/operation/operation-create The input value
overrides this when both are set.
Optional. An object.
Shown when the operation is document.create.

Refresh
document.create query refresh. Accepted values: true, false, wait_for. Example: wait_for. The
input value overrides this when both are set.
Optional. Text.
Shown when the operation is document.create.

Op Type
document.create query op_type. Accepted values: index, create. The input value overrides this
when both are set.
Optional. Text.
Shown when the operation is document.create.

ID
Document id. Path. The input value overrides this when both are set.
Optional. Text.
Shown when the operation is one of: document.create, document.get, document.update,
document.delete.

Source
document.search / get _source filter. true, false, or {includes,excludes}. The input value
overrides this when both are set.
Optional. An object.
Shown when the operation is one of: document.get, document.search.

Doc As Upsert
If true, uses doc for both update and insert. Official Update API. The input value overrides
this when both are set.
Optional. Yes or no.
Shown when the operation is document.update.

Script
document.update script {source, lang, params} instead of or with doc. The input value overrides
this when both are set.
Optional. An object.
Shown when the operation is document.update.

Doc
Partial document for document.update, sent as {doc}. Example: {"status":"done"}. The input value
overrides this when both are set.
Optional. An object.
Shown when the operation is document.update.

Upsert
document.update upsert document when the id does not exist. The input value overrides this when
both are set.
Optional. An object.
Shown when the operation is document.update.

Sort
document.search sort. Example: [{"@timestamp":"desc"}]. The input value overrides this when both
are set.
Optional. A list.
Shown when the operation is document.search.

Size
Search size. The input value overrides this when both are set.
Optional. A number.
Shown when the operation is document.search.

Aggs
document.search aggregations map. The input value overrides this when both are set.
Optional. An object.
Shown when the operation is document.search.

From
Search from (offset). Official Search API. The input value overrides this when both are set.
Optional. A number.
Shown when the operation is document.search.

Query
document.search Query DSL. Example: {"match_all":{}}. The input value overrides this when both
are set.
Optional. An object.
Shown when the operation is document.search.

Timeout Seconds
Per-request HTTP timeout. Positive number; 0 or less becomes 25.
Optional. A number.
Default: 25.

When the call fails
If the run fails, status is absent. INVALID_INPUT means a required field is missing or a value
is not accepted. AUTH_FAILED means the key, token, or signature was rejected. Check the
credential in settings and that it may call this operation. RATE_LIMITED means the service asked
you to slow down. A provider status is reported as HTTP_ followed by that status number. Read
the error text for the provider message. REQUEST_FAILED means the call did not finish, including
a timeout. Secrets are left out of the error text.
