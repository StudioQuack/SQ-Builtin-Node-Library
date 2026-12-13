PGVECTOR

What this node is for

This node is for PGVector. PGVector, Postgres similarity search.
Generic pgvector node on a customer-owned PostgreSQL.
Operations: QUERY (vector similarity when embedding is a number[]; substring match on the document column when embedding is empty), UPSERT, DELETE.
Wire this to an AI Agent data FUNCTION port, the agent emits {operation:'QUERY', query, embedding?, topK, filter}.
Auth: trust, cleartext, MD5, SCRAM-SHA-256.
pgvector ranks nearest rows with cosine distance, where a smaller number is closer. This node's QUERY operation uses that distance when you send an embedding.

How it works

Set the server, the database, and the login in the settings. Choose the operation. Send the statement and its placeholder values on the input, or the rows to insert. You can also store the statement and the rows in the settings. Put values in the parameters list instead of pasting them into the statement text. The node opens a connection, runs that work, and returns the rows or the affected row count.
The operations this node accepts are the Operation setting values.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
One vector-store operation.
Do not put password here.

operation
Optional. Text. Overrides config operation when non-blank. Purpose: choose the SQL path. Any other token fails with error and does not connect.
Allowed values: QUERY, UPSERT, or DELETE.

query
Optional. Text. Free-text query. Purpose: when embedding is empty, QUERY uses position(query in document_column) > 0 (no ILIKE wildcards). On UPSERT, used as document when document is omitted.
Allowed values: text. Leave it empty to omit it.

embedding
Optional. A list. Dense vector. Purpose: QUERY uses pgvector cosine distance cosine distance when this is a non-empty number[]; UPSERT requires it. Accepted values: number[] of finite floats.
Allowed values: a list. Leave it empty when you are not setting it.
Stored default: an empty list.

topK
Optional. A number. Neighbor / row cap for QUERY (SQL LIMIT). Purpose: bound the result set. Accepted values: integers ≥ 1.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 5.

filter
Optional. An object. Metadata equality filter. Purpose: AND of metadata_column ->> key = value. Key 'id' compares the id column instead.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.

id
Optional. Text. Row id for UPSERT (required) or DELETE. Purpose: primary key. Accepted value: non-empty string.
Allowed values: text. Leave it empty to omit it.

document
Optional. Text. Text stored on UPSERT. Purpose: the retrieval document. Accepted value: any string.
Allowed values: text. Leave it empty to omit it.

metadata
Optional. An object. JSON object stored on UPSERT (jsonb). Purpose: filterable attributes. Accepted value: object (JSON-encoded) or a JSON string.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: {status:'ok', matches, data:{matches,value}}.

status
Returned when the call succeeds. Text. Present on success.
Allowed values: ok.

matches
Returned when the call succeeds. A list. QUERY/DELETE rows as {id, document?, metadata?, score?}. Purpose: AI Agent on-demand RAG data tools unwrap this list. Empty when no neighbors.
Allowed values: a list.

data
Returned when the call succeeds. An object. Same matches under data.matches and data.value so generic unwrap (data.value / matches) works. Never includes secrets.
Allowed values: an object.

Settings

Operation
Required. A choice. Default verb when input.operation is blank. Purpose: instance default. Required. Example: 'QUERY'.
Allowed values: QUERY, UPSERT, or DELETE.
Default: QUERY.

Host
Required. Text. PostgreSQL hostname or IP. Purpose: TCP connect target. Accepted value: non-empty host. Default 127.0.0.1.
Allowed values: text, unless the description above names a tighter set.
Default: 127.0.0.1.

Port
Optional. A number. PostgreSQL port. Purpose: TCP connect. Accepted values: positive integers. Default 5432.
Allowed values: a number.
Default: 5432.

Database
Required. Text. Database name in the startup message. Purpose: which catalog to open. Accepted value: non-empty identifier-like name. Default postgres.
Allowed values: text, unless the description above names a tighter set.
Default: postgres.

User
Required. Text. PostgreSQL role. Purpose: startup user. Accepted value: non-empty. Default postgres.
Allowed values: text, unless the description above names a tighter set.
Default: postgres.

Password
Optional. Secret text. Role password. Purpose: cleartext, MD5, or SCRAM-SHA-256 after startup. StudioQuack secret. Never on INPUT, never logged, never returned.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Schema
Optional. Text. Schema of the vector table. Purpose: quoted identifier. Accepted values: an identifier that starts with a letter or underscore, then letters, digits, or underscore. Default public.
Allowed values: text, unless the description above names a tighter set.
Default: public.

Table
Required. Text. Vector table name. Purpose: FROM/INSERT/DELETE target. REQUIRED. Accepted values: an identifier that starts with a letter or underscore, then letters, digits, or underscore.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Id Column
Optional. Text. Primary-key column. Purpose: SELECT/UPSERT/DELETE id. Accepted values: an identifier that starts with a letter or underscore, then letters, digits, or underscore. Default id.
Allowed values: text, unless the description above names a tighter set.
Default: id.

Document Column
Optional. Text. Text column retrieved and used for the no-embedding QUERY fallback. Accepted values: an identifier that starts with a letter or underscore, then letters, digits, or underscore. Default document. Example: 'document'.
Allowed values: text, unless the description above names a tighter set.
Default: document.

Embedding Column
Optional. Text. pgvector column used with cosine distance on QUERY/UPSERT. Accepted values: an identifier that starts with a letter or underscore, then letters, digits, or underscore. Default embedding. Example: 'embedding'.
Allowed values: text, unless the description above names a tighter set.
Default: embedding.

Metadata Column
Optional. Text. jsonb column for filter and UPSERT metadata. Accepted values: an identifier that starts with a letter or underscore, then letters, digits, or underscore. Default metadata. Example: 'metadata'.
Allowed values: text, unless the description above names a tighter set.
Default: metadata.

Top K
Optional. A number. Stored name: topK. Default QUERY LIMIT when input.topK is missing or not a positive integer. Accepted values: integers ≥ 1. Default 5. Example: 5.
Allowed values: a number.
Default: 5.

Ssl Mode
Optional. A choice. Stored name: sslmode. TLS to Postgres. EXACT: disable (plain TCP) or require (TLS). require checks the server certificate unless verify_tls is false. Default for a newly added node: require. A saved node keeps the sslmode value it stored. The run log warns when the connection does not use TLS or does not check the certificate.
Allowed values: disable or require.
Default: require.

Verify Tls
Optional. Text. Certificate check when sslmode=require. Purpose: default true. Blank/other → true. Example: 'true'.
Allowed values: text, unless the description above names a tighter set.
Default: yes.

Timeout Seconds
Optional. A number. Connect + read budget in seconds. Purpose: bound a hung Postgres. Accepted values: positive integers. Blank/0/negative → 25.
Allowed values: a number.
Default: 25.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
