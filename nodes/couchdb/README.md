COUCHDB

What this node is for

CouchDB. official HTTP REST.

How it works

Calls go to http://localhost:5984. The node sends HTTP Basic authentication using the credentials in the settings. The password or API key is a secret and is never logged. Pick an operation, then send the fields that operation needs. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

doc.get
GET /{db}/{docid}. Requires db and docid. Query fields: rev, revs, and conflicts.

doc.put
PUT /{db}/{docid}. Requires db, docid, and document. Also sends _id and _rev. Query fields: rev, batch, and new_edits. Document is the entire request body.

doc.delete
DELETE /{db}/{docid}. Requires db, docid, and rev. Query fields: rev.

doc.find
POST /{db}/_find. Requires db and selector. Also sends limit, skip, fields, sort, bookmark, use_index, and execution_stats.

db.allDocs
GET /{db}/_all_docs. Requires db. Query fields: include_docs, limit, skip, startkey, endkey, and descending.

trigger.listen
This does not call the service. It waits for a workflow message. Use a message start event, a message catch event, or a message boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put password here.

operation
Official CouchDB HTTP verb. EXACT: doc.get, doc.put, doc.delete, doc.find, db.allDocs, trigger.listen. Example: doc.put.
Optional.
Allowed values: text.

db
Database name (path). Required by every HTTP op. Example: orders.
Optional on the form. Required for doc.get, doc.put, doc.delete, doc.find, and db.allDocs.
Allowed values: text.

docid
Document id (path) for get/put/delete. Example: order-100.
Optional on the form. Required for doc.get, doc.put, and doc.delete.
Allowed values: text.

rev
Revision. doc.delete required query rev. doc.put / doc.get optional query rev.
Optional on the form. Required for doc.delete.
Also sent on doc.get, doc.put, and doc.delete.
Allowed values: text.

selector
doc.find required Mango selector. Example: {"status":"open"}.
Optional on the form. Required for doc.find.
Allowed values: an object.

include_docs
db.allDocs query include_docs. Example: true.
Optional.
Also sent on db.allDocs.
Allowed values: true or false.

limit
doc.find / db.allDocs page size. Example: 25.
Optional.
Also sent on doc.find and db.allDocs.
Allowed values: a number.

skip
doc.find / db.allDocs skip. Example: 0.
Optional.
Also sent on doc.find and db.allDocs.
Allowed values: a number.

fields
doc.find body fields (projection). Example: ["_id","status"].
Optional.
Also sent on doc.find.
Allowed values: a list.

_id
doc.put body _id (usually matches path docid). Example: order-100.
Optional.
Also sent on doc.put.
Allowed values: text.

_rev
doc.put body _rev required when updating an existing document. Example: 1-967a00dff5e02add41819138abb3284d.
Optional.
Also sent on doc.put.
Allowed values: text.

document
CouchDB document merged at the JSON root for doc.put (PUT /{db}/{docid}). Include application fields here. Named _id / _rev win on conflict.
Optional on the form. Required for doc.put.
The node sends this value as the entire request body.
Allowed values: an object.

sort
doc.find body sort. Example: [{"created": "desc"}].
Optional.
Also sent on doc.find.
Allowed values: a list.

bookmark
doc.find body bookmark from the previous response.
Optional.
Also sent on doc.find.
Allowed values: text.

use_index
doc.find body use_index (design-doc or index name).
Optional.
Also sent on doc.find.
Allowed values: text.

execution_stats
doc.find body execution_stats. Example: true.
Optional.
Also sent on doc.find.
Allowed values: true or false.

startkey
db.allDocs query startkey.
Optional.
Also sent on db.allDocs.
Allowed values: text.

endkey
db.allDocs query endkey.
Optional.
Also sent on db.allDocs.
Allowed values: text.

descending
db.allDocs query descending. Example: true.
Optional.
Also sent on db.allDocs.
Allowed values: true or false.

batch
doc.put query batch. Official: ok for async commit.
Optional.
Also sent on doc.put.
Allowed values: text.

new_edits
doc.put query new_edits. false is for replication-style inserts.
Optional.
Also sent on doc.put.
Allowed values: true or false.

revs
doc.get query revs. Example: true.
Optional.
Also sent on doc.get.
Allowed values: true or false.

conflicts
doc.get query conflicts. Example: true.
Optional.
Also sent on doc.get.
Allowed values: true or false.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: text.

http_status
Upstream HTTP status code.
Optional.
Allowed values: a number.

data
Provider JSON body. Secrets never copied here.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: doc.get, doc.put, doc.delete, doc.find, db.allDocs, trigger.listen.
Required.
Default: doc.get.
Allowed values: doc.get, doc.put, doc.delete, doc.find, db.allDocs, trigger.listen.

Password
CouchDB password. HTTP Basic with username.
Required.
Allowed values: a secret value. It is never logged.

Username
HTTP Basic username. Example: admin.
Required.
Allowed values: text.

Timeout Seconds
Per-request HTTP timeout. Positive number; 0 or less to 25.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
