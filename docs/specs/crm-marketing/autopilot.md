AUTOPILOT

What this node is for

Official Autopilot REST v1 at https://api2.autopilothq.com/v1 only. Header
autopilotapikey. Autopilot API is not the Ortto API, do not point this node at Ortto
hosts.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key on the autopilotapikey header.

Calls go to https://api2.autopilothq.com/v1.

Timeout Seconds limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Autopilot documents contact calls at https://api2.autopilothq.com/v1 with the
autopilotapikey header. Email identifies a contact. This node uses that host and that
header.

Operations

contact.upsert
Create or update by Email; optional journey trigger on the same body. The node calls
POST https://api2.autopilothq.com/v1/contact. Required: contact. The body is JSON.

contact.get
Fetch one contact. The node calls GET
https://api2.autopilothq.com/v1/contact/{contact_id_or_email}. Text in braces is filled
from the setting or the input field with that name. Required: contact_id_or_email.

contact.list
Page contacts (bookmark cursor). The node calls GET
https://api2.autopilothq.com/v1/contacts. The query string includes bookmark.

contact.delete
Delete a contact. The node calls DELETE
https://api2.autopilothq.com/v1/contact/{contact_id_or_email}. Text in braces is filled
from the setting or the input field with that name. Required: contact_id_or_email.

list.create
Create a static list. The node calls POST https://api2.autopilothq.com/v1/list.
Required: name. The body is JSON.

list.list
List all lists. The node calls GET https://api2.autopilothq.com/v1/lists.

list.add
Add contact to list. The node calls POST
https://api2.autopilothq.com/v1/list/{list_id}/contact/{contact_id_or_email}. Text in
braces is filled from the setting or the input field with that name. Required: list_id
and contact_id_or_email.

list.remove
Remove from list. The node calls DELETE
https://api2.autopilothq.com/v1/list/{list_id}/contact/{contact_id_or_email}. Text in
braces is filled from the setting or the input field with that name. Required: list_id
and contact_id_or_email.

list.contains
Membership check (404 to not on list). The node calls GET
https://api2.autopilothq.com/v1/list/{list_id}/contact/{contact_id_or_email}. Text in
braces is filled from the setting or the input field with that name. Required: list_id
and contact_id_or_email.

list.contacts
Contacts on a list. The node calls GET https://api2.autopilothq.com/v1/list/{list_id}.
Text in braces is filled from the setting or the input field with that name. Required:
list_id. The query string includes bookmark.

journey.add
Enroll in a journey trigger. The node calls POST
https://api2.autopilothq.com/v1/trigger/{trigger_id}/contact/{contact_id_or_email}. Text
in braces is filled from the setting or the input field with that name. Required:
trigger_id and contact_id_or_email.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list
(Contact List), contact.delete (Contact Delete), list.create (List Create), list.list
(List List), list.add (List Add), list.remove (List Remove), list.contains (List
Contains), list.contacts (List Contacts), journey.add (Journey Add), trigger.listen
(Listen (Incoming)). Default is contact.upsert.

contact
Contact document for contact.upsert. Email is required. Standard fields: FirstName,
LastName, Email, custom fields as custom/Name. Required for contact.upsert.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

contact_id_or_email
person_. id or email for contact.get. Required for contact.get, contact.delete,
list.add, list.remove, list.contains, and journey.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

bookmark
Pagination bookmark from the previous contacts page. Used when the operation is
contact.list and list.contacts.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
New list name for list.create. Required for list.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list_id
contactlist_. id for list ops. Required for list.add, list.remove, list.contains, and
list.contacts.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

trigger_id
API trigger id for the journey (journey.add). Required for journey.add.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
Value for this call.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON body. Minimize retained PII.
Returned with the result. The value is an object.
Allowed values: an object.

Settings

Settings stay on the node. A secret is not returned on the output and should not be sent
on the input.

Operation
Default operation when input.operation is blank. Selecting trigger.listen reveals
webhook_key (the webhook key), blocks the input port, and compiles as a
webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required. The value is one of the listed choices.
Allowed values: contact.upsert (Contact Upsert), contact.get (Contact Get), contact.list
(Contact List), contact.delete (Contact Delete), list.create (List Create), list.list
(List List), list.add (List Add), list.remove (List Remove), list.contains (List
Contains), list.contacts (List Contacts), journey.add (Journey Add), trigger.listen
(Listen (Incoming)). Default is contact.upsert.

Api Key
Stored as api_key. Autopilot API key (Settings to Autopilot API). Header
autopilotapikey. Do not use Ortto keys here. This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

Webhook Key
Stored as webhook_key. The webhook key that routes an inbound call to this node.
Optional. The value is a webhook key.
Allowed values: a webhook key. Leave it empty to omit it.

When the call fails

The output does not include secret settings. A failure is a workflow error you can catch
with an error boundary event.

Invalid input means a required value is missing or a value is not one this node accepts.
The node does not call the vendor.

Authentication failed means the vendor rejected the credential. Check the secret
settings, the account permissions, and the host.

Rate limited means the vendor is throttling the account. Wait, then try again.

An HTTP error means the vendor returned an error status. The error name includes that
status, such as HTTP_400, HTTP_401, or HTTP_422. Read the vendor message to see which
field it rejected.

Request failed means the call did not finish. Check the timeout setting, the address,
and that the vendor can be reached.

A listen operation fails closed when the shared secret or signature does not match. The
event is not delivered.
