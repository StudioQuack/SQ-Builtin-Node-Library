Odoo

What this node is for
This node calls an Odoo 19 database through the JSON-2 external API. One call can search and read, create, update, or delete records, or call a named method on a model.

How it works
Set Store Host to the hostname only, with no https:// and no path. Example: mycompany.odoo.com. The node posts to https://{store_host}/json/2/{model}/{method}. The API key is sent as a bearer token. The database name is sent as the header X-Odoo-Database. Both stay on the node. Do not put the key on the input.

Odoo requires the database header when one host serves more than one database. Keys last at most three months. Rotate them. Create the key in the user preferences, under account security.

The body is a JSON object of named arguments. This API does not take positional arguments. The older JSON-RPC and XML-RPC endpoints are not used by this node. Odoo has scheduled those RPC APIs for removal in Odoo 22 (fall 2028) and Odoo Online 21.1 (winter 2027).

Leave operation blank on the input to use the Operation setting. Leave model blank to use the Model setting. The default model is res.partner.

search_read posts to /json/2/{model}/search_read. model is required. You can send domain, fields, limit, offset, order, and context. domain is a list of clauses, such as a clause that checks is_company equals true.

create posts to /json/2/{model}/create. Send vals_list, a list of record objects, and an optional context.

write posts to /json/2/{model}/write. Send ids and vals. vals is the fields to change. context is optional.

unlink posts to /json/2/{model}/unlink. Send ids. This deletes those records.

call_kw posts to /json/2/{model}/{method}. model and method are required. The body can include ids, context, domain, fields, vals_list, and vals. Use this when the method is not one of the four above.

Accounting and other apps are just other model names on the same API.

Input port: input
This port is required. Send one object. Do not put the API key here.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: search_read, create, write, unlink, call_kw.

model
The Odoo model name. Text. Required for every call. When this is blank, the Model setting is used. Example: res.partner.

method
The method name for call_kw. Text. Required for call_kw. Examples: search_read, create, write, unlink, or another public method on that model.

domain
The search domain. List. Optional. Used by search_read and call_kw. Example: a list whose one clause is is_company, the equals sign, and true.

fields
Which fields to return. List. Optional. Example: name and email.

vals_list
Records to create. List. Optional. Used by create and call_kw. Example: one object with name and email.

ids
Record ids. List. Optional. Required in practice for write and unlink. Example: 1 and 2.

vals
Fields to write. Object. Optional. Used by write and call_kw. Example: an object with a new email.

context
The Odoo context. Object. Optional. Example: an object with lang set to en_US.

limit
The most rows search_read should return. Number. Optional. Example: 80. A stored 0 means you have not set a limit.

offset
How many rows search_read should skip. Number. Optional. Example: 0.

order
The sort clause for search_read. Text. Optional. Example: name asc.

Output port: output
You receive this object when Odoo returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range.

http_status
Number. The HTTP status from Odoo.

data
Object. The parsed JSON body. The API key is not included. search_read returns the matching records. create returns the new ids. A business error from Odoo can also appear here, so read it before you assume the write succeeded.

Settings

Operation
Required. The call used when the input does not set operation.
Default: search_read.
Allowed values: search_read, create, write, unlink, call_kw.

Db
Required. Stored as db. The Odoo database name, sent as X-Odoo-Database.

Api Key
Required. Stored as api_key. The user API key, sent as Authorization Bearer. Store it as a secret. It cannot last more than three months.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 25 seconds.
Allowed values: a number of seconds.

Store Host
Required. Stored as store_host. The hostname only, with no scheme and no path. Example: mycompany.odoo.com.

Model
Required. Stored as model. The model used when the input does not send one.
Default: res.partner.

When the call fails
Check the error on the error boundary event, and read data when status is ok. INVALID_INPUT means model is missing, or method is missing on call_kw. AUTH_FAILED means the key was rejected or has expired. Rotate a key that is older than three months. RATE_LIMITED means Odoo throttled the call. An error named HTTP_ and a status code means Odoo returned that status. REQUEST_FAILED means the call did not finish, including a timeout or a host that included https://. A missing database header on a multi-database host fails. A domain or field name the model does not have comes back as an error in the body. unlink deletes records and cannot be undone.
