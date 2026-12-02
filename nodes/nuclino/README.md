Nuclino

What this node is for
This node creates, reads, updates, lists, and searches items in Nuclino, and it lists workspaces and reads one user.

How it works
The node calls https://api.nuclino.com/v0. The API key is sent as the Authorization header with no Bearer prefix. That is what Nuclino expects, and it is what this node sends. The key stays on the node.

Leave operation blank on the input to use the Operation setting.

item_create sends POST /items. The body can include workspaceId, parentId, title, and content. content is Markdown.

item_get sends GET /items/{itemId}. itemId is required.

item_update sends PUT /items/{itemId}. itemId is required. The body can include title and content.

item_list sends GET /items. It can filter with workspaceId, limit, and after. after is an item id to start after, not a page number.

item_search sends GET /items with workspaceId and search.

collection_list sends GET /workspaces. It does not take a workspace id. The name says collection. The call returns workspaces.

user_list sends GET /users/{userId}. userId is required. Nuclino does not offer a list-all-users call on this path. The operation name says list. This node reads one user.

A value of listen or trigger does not open a connection. Those words are not operations you can select.

Input port: input
This port is required. Send one object. Do not put the API key here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: item_create, item_get, item_update, item_list, item_search, collection_list, user_list.

workspaceId
The workspace id. Text. Optional. Used by item_create, item_list, and item_search. Example: a workspace id from Nuclino.

parentId
The parent item or collection id for item_create. Text. Optional.

title
The item title. Text. Optional. Used by item_create and item_update. Example: Runbook.

content
The item body as Markdown. Text. Optional. Used by item_create and item_update.

itemId
The item id. Text. Required for item_get and item_update.

limit
How many items item_list returns. Number. Optional. Example: 20. A stored 0 means you have not set a limit.

after
The item id to start after, for item_list. Text. Optional. Use an id from the previous page.

search
The search text for item_search. Text. Optional. Example: oncall.

userId
The user id for user_list. Text. Required for that operation. Example: abc-123. This reads one user. It does not list every user.

Output port: output
You receive this object when Nuclino returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range.

http_status
Number. The HTTP status from Nuclino. Example: 200.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. The API key is not included.

Settings

Operation
Required. The call used when the input does not set operation.
Default: item_create.
Allowed values: item_create, item_get, item_update, item_list, item_search, collection_list, user_list.

Api Key
Required. Stored as api_key. Your Nuclino team API key, sent as the Authorization header with no Bearer word in front. Store it as a secret.

User Id
Optional. Stored as userId. The user id used by user_list when the input does not send one.

Timeout (seconds)
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds. Zero or a negative number also uses 25.
Allowed values: a positive number of seconds.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means itemId or userId is missing. AUTH_FAILED means the key was rejected or does not belong to that team. RATE_LIMITED means Nuclino throttled the call. An error named HTTP_ and a status code means Nuclino returned that status. REQUEST_FAILED means the call did not finish, including a timeout. user_list fails if you expected a directory of users. Pass one user id. item_search with an empty search returns whatever Nuclino returns for that query. A bad workspace id is an HTTP error.
