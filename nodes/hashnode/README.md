HASHNODE

What this node is for

This node publishes a post, reads a post, creates a draft, or reads a publication through Hashnode GraphQL at gql.hashnode.com. Hashnode's API docs describe the Authorization value as the personal access token. This node sends Bearer in front of that token, because that is how the node is defined. As of 2026-05-13, GraphQL queries and mutations against a publication require Hashnode Pro (https://hashnode.com/changelog/2026-05-13-graphql-api-paid-access).

How it works

The node calls https://gql.hashnode.com. The access token in settings is sent as a Bearer authorization header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

post_publish
Sends POST https://gql.hashnode.com/. You must send query.

post_get
Sends POST https://gql.hashnode.com/. You must send query.

draft_create
Sends POST https://gql.hashnode.com/. You must send query.

publication_get
Sends POST https://gql.hashnode.com/. You must send query.

Input port: input

This port is required. Send one object. Hashnode GraphQL POST. Send query plus publicationId/title/contentMarkdown (mapped into variables.input) or a variables object. Do not put personal_access_token here. Example: {"operation":"post_publish","query":"mutation …","publicationId":"…","title":"Hi","contentMarkdown":" Hi"}.

operation
Overrides config operation when non-blank. EXACT: post_publish or post_get or draft_create or publication_get. Same HTTP path for all.
Optional. Text.
Allowed values: post_publish, post_get, draft_create, or publication_get.

query
Non-empty GraphQL document (query / mutation / subscription). Optional variables object may ride alongside bodyMap fields. Cover images: set coverImageOptions inside variables (no cover_image input field). Example: query { __typename }.
Optional. Text. Required when you run post_publish, post_get, draft_create, or publication_get.
Allowed values: Text this field accepts. Leave it empty to omit it.

publicationId
PublishPostInput / CreateDraftInput publicationId (ObjectId). post_publish / draft_create. Example: 65a8e6b1c2d3e4f5a6b7c8d9. On post_publish, the node writes it to variables.input.publicationId. On draft_create, the node writes it to variables.input.publicationId.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

title
Post or draft title. post_publish / draft_create. Example: Shipping GraphQL in production. On post_publish, the node writes it to variables.input.title. On draft_create, the node writes it to variables.input.title.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

contentMarkdown
Post body as Markdown (contentMarkdown). post_publish / draft_create. On post_publish, the node writes it to variables.input.contentMarkdown. On draft_create, the node writes it to variables.input.contentMarkdown.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

subtitle
Optional subtitle / brief. post_publish / draft_create. On post_publish, the node writes it to variables.input.subtitle. On draft_create, the node writes it to variables.input.subtitle.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

slug
URL slug. post_publish / draft_create / post_get. Generated from title when omitted on publish. On post_publish, the node writes it to variables.input.slug. On post_get, the node writes it to variables.slug. On draft_create, the node writes it to variables.input.slug.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

tags
PublishPostInput.tags, list of {slug, name?} (max 15). post_publish / draft_create. Example: [{"slug":"graphql","name":"GraphQL"}]. On post_publish, the node writes it to variables.input.tags. On draft_create, the node writes it to variables.input.tags.
Optional. List.
Allowed values: A list. Leave it empty to omit it.

id
GraphQL id for post_get (variables.id) or publication_get (variables.id). On post_get, the node writes it to variables.id. On publication_get, the node writes it to variables.id.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

host
Publication host without scheme. post_get / publication_get. Example: blog.example.com. On post_get, the node writes it to variables.host. On publication_get, the node writes it to variables.host.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (GraphQL JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON. Secrets never included.
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. Catalog verb. All four POST / on gql.hashnode.com.
Required. Choice. Default is post_publish.
Allowed values: post_publish, post_get, draft_create, or publication_get.

Personal access token
Stored as personal_access_token. Hashnode PAT. Sent as Authorization: Bearer. Never log or place on input. Store this as a secret. Keep it off the input.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Default publication id
Default Hashnode publication ObjectId when input publicationId is empty. Used by post_publish / draft_create. On post_publish, the node writes it to variables.input.publicationId. On draft_create, the node writes it to variables.input.publicationId.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 then 30.
Optional. Number. Default is 30.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
