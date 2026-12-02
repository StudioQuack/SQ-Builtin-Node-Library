ngrok

What this node is for
This node lists and reads ngrok cloud endpoints, lists reserved domains, and can read a deprecated edge. It can also receive an inbound webhook.

How it works
The node calls https://api.ngrok.com on port 443. Every request sends the header Ngrok-Version with the value 2, and your API key as a bearer token. The key stays on the node. Responses are JSON. List calls use limit and before_id. Results are newest first. If you omit limit, ngrok uses 100. The maximum limit is 100. Each list includes a next page address. If there are no more results, that value is null. This node does not follow that address for you. Send the id you want to start before as before_id.

Leave operation blank on the input to use the Operation setting.

tunnel_list reads GET /endpoints. It can send limit and before_id. These are cloud endpoints, not a live tunnel you open from this node.

tunnel_get reads GET /endpoints/{id}. id is required.

edge_get reads GET /edges/{edge_type}/{id}. edge_type and id are required. Edges were sunset on 31 December 2025. This operation is deprecated. Prefer endpoints.

reserved_domain_list reads GET /reserved_domains. It can send limit and before_id.

listen does not call ngrok. It receives a webhook through a message event. The input is not an HTTP call for that operation.

ngrok allows 120 requests in a rolling 60 seconds. Over that, it returns HTTP 429 and an error code. The API can also be limited to certain IP addresses on your ngrok account. A key can be limited to certain scopes.

Input port: input
This port is required for the HTTP operations. Send one object. Do not put the API key here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: tunnel_list, tunnel_get, edge_get, reserved_domain_list, listen.
edge_get is deprecated. listen does not make an HTTP call. Use a message event for inbound events.

id
The endpoint id, or the edge id for edge_get. Text. Required for tunnel_get and edge_get.

limit
How many items to return. Number. Optional. Used by tunnel_list and reserved_domain_list. ngrok allows at most 100. If you omit it, ngrok uses 100. A stored 0 means you have not set a limit.

before_id
Return items created before this id. Text. Optional. Used by the two list operations. Leave it empty for the first page.

edge_type
The edge protocol for edge_get. Text. Optional on other operations.
Default: https.
Allowed values: https, tcp, tls.
The Edge Type setting is used when the input leaves this blank.

Output port: output
You receive this object when ngrok returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. Absent when the call fails.

http_status
Number. The HTTP status from ngrok.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. List results include the items and the next page address. Error bodies include error_code, status_code, and msg. The API key is not included.

Settings

Operation
Required. The call used when the input does not set operation.
Default: tunnel_list.
Allowed values: tunnel_list, tunnel_get, edge_get, reserved_domain_list, listen.

Api Key
Required. Stored as api_key. An ngrok API key or access token, sent as Authorization Bearer. Store it as a secret. An access token can call only the operations its scopes allow.

Edge Type
Optional. Stored as edge_type. The protocol placed in the edge_get path.
Default: https.
Allowed values: https, tcp, tls.

Timeout (seconds)
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget.

When the call fails
Check the error on the error boundary event, and read data when a body came back. INVALID_INPUT means id or edge_type was missing. AUTH_FAILED means the key was rejected or the token scope does not allow that call. RATE_LIMITED means you passed 120 requests in 60 seconds. An error named HTTP_ and a status code means ngrok returned that status. A missing Ngrok-Version header is an error from ngrok. This node always sends version 2. REQUEST_FAILED means the call did not finish, including a timeout. IP restrictions on the ngrok account reject calls from other addresses. edge_get fails when the edge product is no longer available. A limit above 100 is rejected.
