AZURE COSMOS DB

What this node is for
This node reads, creates, and queries items in one Azure Cosmos DB NoSQL container. You own the account and the data. Send only the fields the workflow needs.

How it works
The host is https://ACCOUNT.documents.azure.com. item.get reads one item at /dbs/DB/colls/CONTAINER/docs/ID. item.create posts one document to the docs path and sends the document object as the whole body. item.query posts the query to that same docs path, with the header x-ms-documentdb-isquery set to True and content type application/query+json.

Every call sends x-ms-version 2018-12-31 and x-ms-date in RFC 1123 form. The partition key is sent as the header x-ms-documentdb-partitionkey when you set it. Leave it empty to omit that header.

The access token stays in the settings. This node sends Authorization Bearer and the token. Azure's documented data-plane header is a different string, type=aad&ver=1.0&sig= followed by the token. This node sends Bearer. Master-key signatures are not supported.

A successful call returns status, http_status, and data. A failed call raises a workflow error. Secret values are not copied into data.

Input port: input
This port is required. Send one object. You can leave a field empty when the same value is set in the settings.

operation
Which Cosmos call to run. Optional here. When you set it, it overrides the Operation setting.
Allowed values: item.get, item.create, item.query.

db
The database id. Required for every operation. This is the id you gave the database, not the system resource id.
Allowed values: a database id.

coll
The container id. Required for every operation.
Allowed values: a container id.

id
The item id for item.get. Required for that operation.
Allowed values: the item id string.

partition_key
The partition key header for the item. Required for item.get and item.create on a partitioned container. Optional for item.query, where it limits the query to one partition. A blank value omits the header.
Allowed values: a JSON array with one value that matches the container partition key path. Example: ["ada"].

document
The item body for item.create. Required for that operation. The node sends this object as the entire request body.
Allowed values: a JSON object. It must include a string id of at most 255 characters, and the partition key property. Example: an object with id, pk, and the other fields you store.

query
The SQL text for item.query. Required for that operation.
Allowed values: a Cosmos SQL string. Example: SELECT c.id FROM c WHERE c.pk = @pk.

parameters
The named parameters for item.query. Optional when the query has no parameters.
Allowed values: a list of objects with name and value. Example: one object whose name is @pk and whose value is ada.

Output port: output
You receive this object when the call succeeds.

status
The success flag.
Allowed values: the exact word ok.

http_status
The HTTP status code from Cosmos DB.
Allowed values: a number. Create success is 201. Read and query success are in the 200 range.

data
The parsed JSON body. A create returns the stored document, including the system fields Cosmos adds. A query returns the query result. The response charge is a response header, not a field this node adds.
Allowed values: an object. Secrets are not copied here.

Settings

Operation
Which Cosmos call this instance runs. Required when the input leaves operation empty.
Default: item.get.
Allowed values: item.get, item.create, item.query.

Access Token
The Azure AD access token. Required. Store it as a secret. The node sends it as Authorization Bearer. Azure's documented data-plane form is type=aad&ver=1.0&sig= and the token. This node sends Bearer.
Allowed values: an access token.

Account
The Cosmos account name used in the host. Required.
Allowed values: the account name only, without a scheme or domain. Example: contoso-orders.

Db
The same database id as the input field db. Optional here. The operation still requires a database id.
Allowed values: a database id.

ID
The same item id as the input field id. Optional. item.get still requires an id.
Allowed values: an item id.

Partition Key
The same partition key header as the input field. Optional. A blank value omits the header. Partitioned item.get and item.create still need it.
Allowed values: a JSON array with one value. Example: ["ada"].

Document
The same create body as the input field document. Optional here. item.create still requires a document.
Allowed values: a JSON object with a string id of at most 255 characters and the partition key property.

Coll
The same container id as the input field coll. Optional here. Every operation still requires a container id.
Allowed values: a container id.

Parameters
The same query parameters as the input field. Optional.
Allowed values: a list of name and value objects.

Query
The same SQL text as the input field. Optional here. item.query still requires a query.
Allowed values: a Cosmos SQL string.

Timeout Seconds
How long to wait for one HTTP call. Optional. A value of 0 or less is treated as 25.
Default: 25.
Allowed values: a positive number of seconds.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED.

Check the account name, the database id, the container id, and the access token. If Azure rejects the Authorization header, the token is being sent as Bearer, which is what this node does, and Azure's data-plane header uses a different form. item.get needs id and, on a partitioned container, partition_key. item.create needs a document whose id is a string of at most 255 characters. A 409 means that id already exists in the partition. A 413 means the document is over the size limit. item.query needs query text. A 400 on create usually means the JSON or the partition key does not match the container.
