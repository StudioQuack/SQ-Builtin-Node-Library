Hashnode

What this node is for

Hashnode Public GraphQL API. Official Hashnode GraphQL at https://gql.hashnode.com via the engine. POST entire input JSON (query + variables).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting personal_access_token is sent as Authorization Bearer. The service address starts at https://gql.hashnode.com. Every call also sends Accept set to application/json. Bearer personal_access_token. As of 2026-05-13, GraphQL queries and mutations against a publication require Hashnode Pro (https://hashnode.com/changelog/2026-05-13-graphql-api-paid-access). Hashnode's public API page shows the personal access token as the whole Authorization value. This node sends Authorization Bearer and then the token. Publication queries and mutations require Hashnode Pro.

The calls you can run

post_publish
Post publish. Method POST. Path /. The call requires query. Body fields: query, variables, publicationId, title, contentMarkdown, subtitle, slug, and tags.

post_get
Post get. Method POST. Path /. The call requires query. Body fields: query, variables, id, host, and slug.

draft_create
Draft create. Method POST. Path /. The call requires query. Body fields: query, variables, publicationId, title, contentMarkdown, subtitle, slug, and tags.

publication_get
Publication get. Method POST. Path /. The call requires query. Body fields: query, variables, host, and id.

Input port: input

This port is required. Send one object. Hashnode GraphQL POST. Send query plus publicationId/title/contentMarkdown (mapped into variables.input) or a variables object. Do not put personal_access_token here. Example: {"operation":"post_publish","query":"mutation …","publicationId":"…","title":"Hi","contentMarkdown":" Hi"}.

operation
When this is not empty, it overrides the setting. Accepted values: post_publish, post_get, draft_create, publication_get. Same HTTP path for all.
Optional.
Allowed values: post_publish, post_get, draft_create, or publication_get. Default is post_publish.

query
Non-empty GraphQL document (query / mutation / subscription). Optional variables object may ride alongside mapped fields fields. Cover images: set coverImageOptions inside variables (no cover_image INPUT field). Example: query { __typename }.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

publicationId
PublishPostInput / CreateDraftInput publicationId (ObjectId). post_publish / draft_create. Example: 65a8e6b1c2d3e4f5a6b7c8d9.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

title
Post or draft title. post_publish / draft_create. Example: Shipping GraphQL in production.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

contentMarkdown
Post body as Markdown (contentMarkdown). post_publish / draft_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

subtitle
Optional subtitle / brief. post_publish / draft_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

slug
URL slug. post_publish / draft_create / post_get. Generated from title when omitted on publish.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

tags
PublishPostInput.tags, list of {slug, name?} (max 15). post_publish / draft_create. Example: [{"slug":"graphql","name":"GraphQL"}].
Optional.
Allowed values: a list. Default is an empty list.

id
GraphQL id for post_get (variables.id) or publication_get (variables.id).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

host
Publication host without scheme. post_get / publication_get. Example: blog.example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (GraphQL JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON. Secrets never included.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Catalog verb. All four POST / on gql.hashnode.com.
Required.
Allowed values: post_publish, post_get, draft_create, or publication_get. Default is post_publish.

Personal access token
Hashnode PAT. Sent as Authorization: Bearer. Never log or place on INPUT.
Required.
Allowed values: the secret value.

Default publication id
Default Hashnode publication ObjectId when INPUT publicationId is empty. Used by post_publish / draft_create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 30.
Optional.
Allowed values: a number. Default is 30.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error. Also read data, because an HTTP success can still carry an error inside the body.
