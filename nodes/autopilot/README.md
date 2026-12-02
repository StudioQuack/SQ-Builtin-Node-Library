Autopilot

What this node is for

Autopilot, legacy REST v1 (not Ortto). Official Autopilot REST v1 at https://api2.autopilothq.com/v1 only. Header autopilotapikey.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the autopilotapikey header. The service address starts at https://api2.autopilothq.com/v1. Autopilot API is not the Ortto API, do not point this node at Ortto hosts. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

contact.upsert
Contact Upsert. Method POST. Path /contact. The call requires contact. Body fields: contact. The body is sent as application/json.

contact.get
Contact Get. Method GET. Path /contact/{contact_id_or_email}. The call requires contact_id_or_email.

contact.list
Contact List. Method GET. Path /contacts. Query fields: bookmark.

contact.delete
Contact Delete. Method DELETE. Path /contact/{contact_id_or_email}. The call requires contact_id_or_email.

list.create
List Create. Method POST. Path /list. The call requires name. Body fields: name. The body is sent as application/json.

list.list
List List. Method GET. Path /lists.

list.add
List Add. Method POST. Path /list/{list_id}/contact/{contact_id_or_email}. The call requires list_id and contact_id_or_email.

list.remove
List Remove. Method DELETE. Path /list/{list_id}/contact/{contact_id_or_email}. The call requires list_id and contact_id_or_email.

list.contains
List Contains. Method GET. Path /list/{list_id}/contact/{contact_id_or_email}. The call requires list_id and contact_id_or_email.

list.contacts
List Contacts. Method GET. Path /list/{list_id}. The call requires list_id. Query fields: bookmark.

journey.add
Journey Add. Method POST. Path /trigger/{trigger_id}/contact/{contact_id_or_email}. The call requires trigger_id and contact_id_or_email.

trigger.listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Set operation to override config.

operation
When this is not empty, it overrides the setting. Accepted catalog verb. trigger.listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list (Contact List), contact.delete (Contact Delete), list.create (List Create), list.list (List List), list.add (List Add), list.remove (List Remove), list.contains (List Contains), list.contacts (List Contacts), journey.add (Journey Add), or trigger.listen (Listen (Incoming)). Default is contact.upsert.

contact
Contact document for contact.upsert. Email is required. Standard fields: FirstName, LastName, Email, custom fields as custom/Name.
Optional.
Allowed values: an object. Default is an empty object.

contact_id_or_email
Person_… id or email for contact.get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

bookmark
Pagination bookmark from the previous contacts page.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

name
New list name for list.create.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

list_id
Contactlist_… id for list ops.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

trigger_id
API trigger id for the journey (journey.add).
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound webhook events () emit normalized event data on output. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON body. Minimize retained PII.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: contact.upsert, contact.get, contact.list, contact.delete, list.create, list.list, list.add, list.remove, list.contains, list.contacts, journey.add, trigger.listen. Selecting trigger.listen (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list (Contact List), contact.delete (Contact Delete), list.create (List Create), list.list (List List), list.add (List Add), list.remove (List Remove), list.contains (List Contains), list.contacts (List Contacts), journey.add (Journey Add), or trigger.listen (Listen (Incoming)). Default is contact.upsert.

Api Key
Autopilot API key (Settings to Autopilot API). Header autopilotapikey. Never log. Do not use Ortto keys here.
Required.
Allowed values: the secret value.

Timeout Seconds
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional. The form shows this when the operation is trigger.listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
