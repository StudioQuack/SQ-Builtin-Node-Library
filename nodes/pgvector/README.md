PGVector

What this node is for

Generic pgvector node on a customer-owned PostgreSQL. Operations: QUERY (vector similarity when embedding is a number[]; substring match on the document column when embedding is empty), UPSERT, DELETE. Wire this to an AI Agent data FUNCTION port, the agent emits {operation:'QUERY', query, embedding?, topK, filter}.

How it works

Generic pgvector node on a customer-owned PostgreSQL. Operations: QUERY (vector similarity when embedding is a number[]; substring match on the document column when embedding is empty), UPSERT, DELETE. Wire this to an AI Agent data FUNCTION port, the agent emits {operation:'QUERY', query, embedding?, topK, filter}. Password stays in configurationParameters and is never logged. Auth: trust, cleartext, MD5, SCRAM-SHA-256.

Input port: input

This port is required. One vector-store operation. Do not put password here. Example: {"operation":"QUERY","query":"order 42","topK":5,"filter":{"source":"orders"}}.

operation

Overrides config operation when non-blank. Purpose: choose the SQL path. EXACT accepted values (case-insensitive): QUERY (similarity or text fallback), UPSERT (insert/update one row), DELETE (by id and/or filter). Any other token fails with error and does not connect. Example: 'QUERY'.
Text. Optional. Default: QUERY.

query

Free-text query. Purpose: when embedding is empty, QUERY uses position(query in document_column) > 0 (no ILIKE wildcards). On UPSERT, used as document when document is omitted. Accepted value: any string. Empty QUERY with no embedding and no filter returns the first topK rows. Example: 'invoice 8831 line items'.
Text. Optional.

embedding

Dense vector. Purpose: QUERY uses pgvector cosine distance when this is a non-empty number[]; UPSERT requires it. Accepted values: number[] of finite floats. Nested [[...]] is flattened to one vector. Empty/omit on QUERY to text fallback. Do not log. Example: [0.12, -0.04, 0.88].
List. Optional.

topK

Neighbor / row cap for QUERY (SQL LIMIT). Purpose: bound the result set. Accepted values: integers ≥ 1. Non-positive / blank to 5 (or config topK). Alias on input: limit. Example: 5.
Number. Optional. Default: 5.

filter

Metadata equality filter. Purpose: AND of metadata_column ->> key = value. Key 'id' compares the id column instead. Accepted value: JSON object of string keys to scalars. Empty {} to no extra predicate. Example: {"source":"orders"}.
Object. Optional.

id

Row id for UPSERT (required) or DELETE. Purpose: primary key. Accepted value: non-empty string. Empty on DELETE is allowed only when filter is non-empty. Example: 'doc-42'.
Text. Optional.

document

Text stored on UPSERT. Purpose: the retrieval document. Accepted value: any string. When omitted, input.query is used. Example: 'Order 42 is in bin A-12.'.
Text. Optional.

metadata

JSON object stored on UPSERT (jsonb). Purpose: filterable attributes. Accepted value: object (JSON-encoded) or a JSON string. Null to {}. Example: {"source":"orders","lang":"en"}.
Object. Optional.

Output port: output

This port is required. Success: {status:'ok', matches, data:{matches,value}}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted.

status

Present on success. EXACT value: 'ok'.
Text. Optional.

matches

QUERY/DELETE rows as {id, document?, metadata?, score?}. Purpose: AI Agent on-demand RAG data tools unwrap this list. Empty when no neighbors. Example: [{"id":"42","document":"Order 42 is in bin A-12","score":0.91}].
List. Optional.

data

Same matches under data.matches and data.value so generic unwrap (data.value / matches) works. Never includes secrets.
Object. Optional.

Settings

Operation

Default verb when input.operation is blank. Purpose: instance default. EXACT accepted values: QUERY, UPSERT, DELETE. Required. Example: 'QUERY'.
Stored as operation. Required. Choice. Default: QUERY. Allowed values: QUERY, UPSERT, DELETE.

Host

PostgreSQL hostname or IP. Purpose: TCP connect target. Accepted value: non-empty host. Default 127.0.0.1. Customer owns this endpoint. Example: '127.0.0.1'. Example: 'pg.prod.svc'.
Stored as host. Required. Text. Default: 127.0.0.1.

Port

PostgreSQL port. Purpose: TCP connect. Accepted values: positive integers. Default 5432. ≤0 to 5432. Example: 5432.
Stored as port. Optional. Number. Default: 5432.

Database

Database name in the startup message. Purpose: which catalog to open. Accepted value: non-empty identifier-like name. Default postgres. Example: 'app'.
Stored as database. Required. Text. Default: postgres.

User

PostgreSQL role. Purpose: startup user. Accepted value: non-empty. Default postgres. Example: 'sq_agent'.
Stored as user. Required. Text. Default: postgres.

Password

Role password. Purpose: cleartext, MD5, or SCRAM-SHA-256 after startup. StudioQuack secret. Never on INPUT, never logged, never returned. Blank is valid for trust auth. Example: bind a secret reference, not a literal.
Stored as password. Optional. Secret.

Schema

Schema of the vector table. Purpose: quoted identifier. Accepted values: [A-Za-z_][A-Za-z0-9_]. Default public. Invalid tokens fail before connect. Example: 'public'.
Stored as schema. Optional. Text. Default: public.

Table

Vector table name. Purpose: FROM/INSERT/DELETE target. REQUIRED. Accepted values: [A-Za-z_][A-Za-z0-9_]. Empty fails with 'table is required'. Example: 'documents'.
Stored as table. Required. Text.

Id Column

Primary-key column. Purpose: SELECT/UPSERT/DELETE id. Accepted values: [A-Za-z_][A-Za-z0-9_]. Default id. Example: 'id'.
Stored as id_column. Optional. Text. Default: id.

Document Column

Text column retrieved and used for the no-embedding QUERY fallback. Accepted values: [A-Za-z_][A-Za-z0-9_]. Default document. Example: 'document'.
Stored as document_column. Optional. Text. Default: document.

Embedding Column

pgvector column used with on QUERY/UPSERT. Accepted values: [A-Za-z_][A-Za-z0-9_]. Default embedding. Example: 'embedding'.
Stored as embedding_column. Optional. Text. Default: embedding.

Metadata Column

jsonb column for filter and UPSERT metadata. Accepted values: [A-Za-z_][A-Za-z0-9_]. Default metadata. Example: 'metadata'.
Stored as metadata_column. Optional. Text. Default: metadata.

Top K

Default QUERY LIMIT when input.topK is missing or not a positive integer. Accepted values: integers ≥ 1. Default 5. Example: 5.
Stored as topK. Optional. Number. Default: 5.

Ssl Mode

TLS to Postgres. EXACT: disable (plain TCP) or require (TLS). require checks the server certificate unless verify_tls is false. Default for a newly added node: require. A saved node keeps the sslmode value it stored. The run log warns when the connection does not use TLS or does not check the certificate.
Stored as sslmode. Optional. Choice. Default: require. Allowed values: disable, require.

Verify Tls

Certificate check when sslmode=require. Purpose: default true. EXACT: 'true', 'false' (lab-only trust-all). Blank/other to true. Example: 'true'.
Stored as verify_tls. Optional. Text. Default: true.

Timeout Seconds

Connect + read budget in seconds. Purpose: bound a hung Postgres. Accepted values: positive integers. Blank/0/negative to 25. Capped at 60. Example: 25.
Stored as timeout_seconds. Optional. Number. Default: 25.

When the call fails

Success: {status:'ok', matches, data:{matches,value}}. Errors raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_, REQUEST_FAILED); secrets are redacted. Check the error on the error boundary event. INVALID_INPUT means a required field for that operation is missing. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service throttled the call. An error named HTTP_ and a status code means the service returned that status. REQUEST_FAILED means the call did not finish, including a timeout. On success, status is the word ok when this node reports HTTP success. Read data before you trust a body that can carry its own error.
