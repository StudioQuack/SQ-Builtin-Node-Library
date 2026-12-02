ACTIVECAMPAIGN

What this node is for

Official ActiveCampaign REST API v3 (/api/3). Header Api-Token. Account API host from
Settings to Developer (US typically.api-us1.com).

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Api Key on the Api-Token header.

Calls go to https://.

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

Operations

contact.create
Create a contact (email typical). The node calls POST https:/{api_url}/api/3/contacts.
Text in braces is filled from the setting or the input field with that name. Required:
contact. The body also includes email, firstName, lastName, and phone when those values
are set. Placement: email is placed at contact.email, firstName is placed at
contact.firstName, lastName is placed at contact.lastName, and phone is placed at
contact.phone. The body is JSON.

contact.get
Fetch one contact. The node calls GET https:/{api_url}/api/3/contacts/{contactId}. Text
in braces is filled from the setting or the input field with that name. Required:
contactId.

contact.list
List/search/filter (email, list, account,.). The node calls GET
https:/{api_url}/api/3/contacts. Text in braces is filled from the setting or the input
field with that name. The query string includes email, listid, limit, and offset.

contact.update
Update; prefer POST /api/3/contact/sync when upsert-by-email is intended. The node calls
PUT https:/{api_url}/api/3/contacts/{contactId}. Text in braces is filled from the
setting or the input field with that name. Required: contactId. The body also includes
contact, email, firstName, lastName, and phone when those values are set. Placement:
email is placed at contact.email, firstName is placed at contact.firstName, lastName is
placed at contact.lastName, and phone is placed at contact.phone. The body is JSON.

contact.delete
Delete a contact. The node calls DELETE https:/{api_url}/api/3/contacts/{contactId}.
Text in braces is filled from the setting or the input field with that name. Required:
contactId.

contactList.add
Subscribe/unsubscribe a contact to a list (status). The node calls POST
https:/{api_url}/api/3/contactLists. Text in braces is filled from the setting or the
input field with that name. The body also includes contactList, contactId, list, and
status when those values are set. Placement: contactId is placed at contactList.contact,
list is placed at contactList.list, and status is placed at contactList.status. The body
is JSON.

contactList.remove
Unsubscribe: same resource with status: 2. The node calls POST
https:/{api_url}/api/3/contactLists. Text in braces is filled from the setting or the
input field with that name. The body also includes contactList, contactId, list, and
status when those values are set. Placement: contactId is placed at contactList.contact,
list is placed at contactList.list, and status is placed at contactList.status. The body
is JSON.

contactTag.add
Attach tag id to contact id. The node calls POST https:/{api_url}/api/3/contactTags.
Text in braces is filled from the setting or the input field with that name. The body
also includes contactTag when those values are set. The body is JSON.

contactTag.remove
Remove a contactTag row. The node calls DELETE
https:/{api_url}/api/3/contactTags/{contactTagId}. Text in braces is filled from the
setting or the input field with that name. Required: contactTagId.

account.create
Create a CRM account (organization). The node calls POST
https:/{api_url}/api/3/accounts. Text in braces is filled from the setting or the input
field with that name. The body also includes account and name when those values are set.
Placement: name is placed at account.name. The body is JSON.

account.get
Fetch one account. The node calls GET https:/{api_url}/api/3/accounts/{accountId}. Text
in braces is filled from the setting or the input field with that name. Required:
accountId.

account.list
List accounts. The node calls GET https:/{api_url}/api/3/accounts. Text in braces is
filled from the setting or the input field with that name. The query string includes
search, limit, and offset.

account.update
Update an account. The node calls PUT https:/{api_url}/api/3/accounts/{accountId}. Text
in braces is filled from the setting or the input field with that name. Required:
accountId. The body also includes account and name when those values are set. Placement:
name is placed at account.name. The body is JSON.

account.delete
Delete an account. The node calls DELETE https:/{api_url}/api/3/accounts/{accountId}.
Text in braces is filled from the setting or the input field with that name. Required:
accountId.

accountContact.create
Link contact ↔ account. The node calls POST https:/{api_url}/api/3/accountContacts. Text
in braces is filled from the setting or the input field with that name. The body also
includes accountContact when those values are set. The body is JSON.

accountContact.update
Update the link. The node calls PUT
https:/{api_url}/api/3/accountContacts/{accountContactId}. Text in braces is filled from
the setting or the input field with that name. Required: accountContactId. The body also
includes accountContact when those values are set. The body is JSON.

accountContact.delete
Unlink. The node calls DELETE https:/{api_url}/api/3/accountContacts/{accountContactId}.
Text in braces is filled from the setting or the input field with that name. Required:
accountContactId.

deal.create
Create a deal. The node calls POST https:/{api_url}/api/3/deals. Text in braces is
filled from the setting or the input field with that name. The body also includes deal
when those values are set. The body is JSON.

deal.get
Fetch one deal. The node calls GET https:/{api_url}/api/3/deals/{dealId}. Text in braces
is filled from the setting or the input field with that name. Required: dealId.

deal.list
List deals. The node calls GET https:/{api_url}/api/3/deals. Text in braces is filled
from the setting or the input field with that name. The query string includes limit and
offset.

deal.update
Update a deal. The node calls PUT https:/{api_url}/api/3/deals/{dealId}. Text in braces
is filled from the setting or the input field with that name. Required: dealId. The body
also includes deal when those values are set. The body is JSON.

deal.delete
Delete a deal. The node calls DELETE https:/{api_url}/api/3/deals/{dealId}. Text in
braces is filled from the setting or the input field with that name. Required: dealId.

deal.note.create
Note with reltype=Deal + relid. The node calls POST https:/{api_url}/api/3/notes. Text
in braces is filled from the setting or the input field with that name. The body also
includes note when those values are set. The body is JSON.

deal.note.update
Update a note. The node calls PUT https:/{api_url}/api/3/notes/{noteId}. Text in braces
is filled from the setting or the input field with that name. Required: noteId. The body
also includes note when those values are set. The body is JSON.

list.list
List mailing lists. The node calls GET https:/{api_url}/api/3/lists. Text in braces is
filled from the setting or the input field with that name. The query string includes
limit and offset.

tag.create
Create a tag. The node calls POST https:/{api_url}/api/3/tags. Text in braces is filled
from the setting or the input field with that name. The body also includes tag when
those values are set. The body is JSON.

tag.get
Fetch one tag. The node calls GET https:/{api_url}/api/3/tags/{tagId}. Text in braces is
filled from the setting or the input field with that name. Required: tagId.

tag.list
List tags. The node calls GET https:/{api_url}/api/3/tags. Text in braces is filled from
the setting or the input field with that name. The query string includes limit and
offset.

tag.update
Update a tag. The node calls PUT https:/{api_url}/api/3/tags/{tagId}. Text in braces is
filled from the setting or the input field with that name. Required: tagId. The body
also includes tag when those values are set. The body is JSON.

tag.delete
Delete a tag. The node calls DELETE https:/{api_url}/api/3/tags/{tagId}. Text in braces
is filled from the setting or the input field with that name. Required: tagId.

ecommerce.order.create
Deep Data order. The node calls POST https:/{api_url}/api/3/ecomOrders. Text in braces
is filled from the setting or the input field with that name. The body also includes
ecomOrder when those values are set. The body is JSON.

ecommerce.order.get
Fetch order. The node calls GET https:/{api_url}/api/3/ecomOrders/{id}. Text in braces
is filled from the setting or the input field with that name. Required: id.

ecommerce.order.list
List orders. The node calls GET https:/{api_url}/api/3/ecomOrders. Text in braces is
filled from the setting or the input field with that name. The query string includes
limit and offset.

ecommerce.order.update
Update order. The node calls PUT https:/{api_url}/api/3/ecomOrders/{id}. Text in braces
is filled from the setting or the input field with that name. Required: id. The body
also includes ecomOrder when those values are set. The body is JSON.

ecommerce.order.delete
Delete order. The node calls DELETE https:/{api_url}/api/3/ecomOrders/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

ecommerce.customer.create
Deep Data customer. The node calls POST https:/{api_url}/api/3/ecomCustomers. Text in
braces is filled from the setting or the input field with that name. The body also
includes ecomCustomer when those values are set. The body is JSON.

ecommerce.customer.get
Fetch customer. The node calls GET https:/{api_url}/api/3/ecomCustomers/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

ecommerce.customer.list
List customers. The node calls GET https:/{api_url}/api/3/ecomCustomers. Text in braces
is filled from the setting or the input field with that name. The query string includes
limit and offset.

ecommerce.customer.update
Update customer. The node calls PUT https:/{api_url}/api/3/ecomCustomers/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes ecomCustomer when those values are set. The body is JSON.

ecommerce.customer.delete
Delete customer. The node calls DELETE https:/{api_url}/api/3/ecomCustomers/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.

ecommerce.orderProduct.get
Fetch line item. The node calls GET https:/{api_url}/api/3/ecomOrderProducts/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.

ecommerce.orderProduct.list
List line items. The node calls GET https:/{api_url}/api/3/ecomOrderProducts. Text in
braces is filled from the setting or the input field with that name. The query string
includes limit and offset.

connection.create
Deep Data connection. The node calls POST https:/{api_url}/api/3/connections. Text in
braces is filled from the setting or the input field with that name. The body also
includes connection when those values are set. The body is JSON.

connection.get
Fetch connection. The node calls GET https:/{api_url}/api/3/connections/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id.

connection.list
List connections. The node calls GET https:/{api_url}/api/3/connections. Text in braces
is filled from the setting or the input field with that name. The query string includes
limit and offset.

connection.update
Update connection. The node calls PUT https:/{api_url}/api/3/connections/{id}. Text in
braces is filled from the setting or the input field with that name. Required: id. The
body also includes connection when those values are set. The body is JSON.

connection.delete
Delete connection. The node calls DELETE https:/{api_url}/api/3/connections/{id}. Text
in braces is filled from the setting or the input field with that name. Required: id.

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
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
contactList.add (ContactList Add), contactList.remove (ContactList Remove),
contactTag.add (ContactTag Add), contactTag.remove (ContactTag Remove), account.create
(Account Create), account.get (Account Get), account.list (Account List), account.update
(Account Update), account.delete (Account Delete), accountContact.create (AccountContact
Create), accountContact.update (AccountContact Update), accountContact.delete
(AccountContact Delete), deal.create (Deal Create), deal.get (Deal Get), deal.list (Deal
List), deal.update (Deal Update), deal.delete (Deal Delete), deal.note.create (Deal Note
Create), deal.note.update (Deal Note Update), list.list (List List), tag.create (Tag
Create), tag.get (Tag Get), tag.list (Tag List), tag.update (Tag Update), tag.delete
(Tag Delete), ecommerce.order.create (Ecommerce Order Create), ecommerce.order.get
(Ecommerce Order Get), ecommerce.order.list (Ecommerce Order List),
ecommerce.order.update (Ecommerce Order Update), ecommerce.order.delete (Ecommerce Order
Delete), ecommerce.customer.create (Ecommerce Customer Create), ecommerce.customer.get
(Ecommerce Customer Get), ecommerce.customer.list (Ecommerce Customer List),
ecommerce.customer.update (Ecommerce Customer Update), ecommerce.customer.delete
(Ecommerce Customer Delete), ecommerce.orderProduct.get (Ecommerce OrderProduct Get),
ecommerce.orderProduct.list (Ecommerce OrderProduct List), connection.create (Connection
Create), connection.get (Connection Get), connection.list (Connection List),
connection.update (Connection Update), connection.delete (Connection Delete),
trigger.listen (Listen (Incoming)). Default is contact.create.

contact
v3 contact envelope escape hatch for contact.create/update. Purpose fields
email/firstName/lastName/phone merge into contact via bodyMap. Custom fieldValues stay
here. Example: {"fieldValues":[{"field":1, "value":"x"}]}. Required for contact.create.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

contactId
Contact id for get/update/delete and nested as contactList.contact on
contactList.add/remove. Example: 123. Required for contact.get, contact.update, and
contact.delete. On contactList.add the node places it at contactList.contact. On
contactList.remove the node places it at contactList.contact.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email for contact.create/update (nested as contact.email; required on create)
and contact.list filter. Example: ada@example.com. Used when the operation is
contact.create, contact.list, and contact.update. On contact.create the node places it
at contact.email. On contact.update the node places it at contact.email.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

firstName
Contact first name on contact.create/update. Nested as contact.firstName. Example: Ada.
Used when the operation is contact.create and contact.update. On contact.create the node
places it at contact.firstName. On contact.update the node places it at
contact.firstName.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

lastName
Contact last name on contact.create/update. Nested as contact.lastName. Example:
Lovelace. Used when the operation is contact.create and contact.update. On
contact.create the node places it at contact.lastName. On contact.update the node places
it at contact.lastName.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

phone
Contact phone on contact.create/update. Nested as contact.phone. Example: +12025550100.
Used when the operation is contact.create and contact.update. On contact.create the node
places it at contact.phone. On contact.update the node places it at contact.phone.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

list
List id on contactList.add/remove. Nested as contactList.list. Example: 2. Used when the
operation is contactList.add and contactList.remove. On contactList.add the node places
it at contactList.list. On contactList.remove the node places it at contactList.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

status
List subscription status on contactList.add/remove. Nested as contactList.status.
Example: 1. Used when the operation is contactList.add and contactList.remove. On
contactList.add the node places it at contactList.status. On contactList.remove the node
places it at contactList.status.
Optional. The value is a number.
Allowed values: 1 subscribe, 2 unsubscribe. Leave it empty to omit it.

name
Account name on account.create/update. Nested as account.name. Example: Acme. Used when
the operation is account.create and account.update. On account.create the node places it
at account.name. On account.update the node places it at account.name.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

listid
List id query filter for contact.list. Example: 2. Used when the operation is
contact.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

limit
Per-operation field limit. Never put secrets here. Used by 9 operations, including
contact.list, account.list, deal.list, and list.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

offset
Per-operation field offset. Never put secrets here. Used by 9 operations, including
contact.list, account.list, deal.list, and list.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

contactList
{contact, list, status} escape hatch for contactList.add/remove. Purpose fields
contactId/list/status merge in via bodyMap. status. Used when the operation is
contactList.add and contactList.remove.
Optional. The value is an object.
Allowed values: 1 subscribe, 2 unsubscribe. Leave it empty to omit it.

contactTag
{contact, tag} integer ids. Used when the operation is contactTag.add.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

contactTagId
Per-operation field contactTagId. Never put secrets here. Required for
contactTag.remove.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

account
v3 account envelope escape hatch for account.create/update. Purpose field name merges as
account.name. Example: {"accountUrl":"https://acme.com"}. Used when the operation is
account.create and account.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

accountId
Per-operation field accountId. Never put secrets here. Required for account.get,
account.update, and account.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

search
Per-operation field search. Never put secrets here. Used when the operation is
account.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

accountContact
accountContact.create/update body {account, contact} using flat scalar IDs (not nested
objects). Example: {"account":1, "contact":2}. Used when the operation is
accountContact.create and accountContact.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

accountContactId
Per-operation field accountContactId. Never put secrets here. Required for
accountContact.update and accountContact.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

deal
deal.create/update body {title, value (cents), currency (lowercase), group (pipeline
id), stage, owner, status (0 open, 1 won, 2 lost), contact}. Requires pipeline/currency
configured in account. Used when the operation is deal.create and deal.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

dealId
Per-operation field dealId. Never put secrets here. Required for deal.get, deal.update,
and deal.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

note
deal.note.create/update body {note, relid, reltype}. Example: {"note":"Follow up",
"relid":12, "reltype":"Deal"}. Used when the operation is deal.note.create and
deal.note.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

noteId
Per-operation field noteId. Never put secrets here. Required for deal.note.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

tag
tag.create/update body {tag, tagType}. Use key 'tag' (not 'name'). tagType. Example:
{"tag":"vip", "tagType":"contact"}. Used when the operation is tag.create and
tag.update.
Optional. The value is an object.
Allowed values: contact, template. Leave it empty to omit it.

tagId
Per-operation field tagId. Never put secrets here. Required for tag.get, tag.update, and
tag.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ecomOrder
Deep Data order (connectionid, email, externalid, totalPrice, currency, orderProducts).
Used when the operation is ecommerce.order.create and ecommerce.order.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

id
Per-operation field id. Never put secrets here. Required for ecommerce.order.get,
ecommerce.order.update, ecommerce.order.delete, ecommerce.customer.get,
ecommerce.customer.update, ecommerce.customer.delete, ecommerce.orderProduct.get,
connection.get, connection.update, and connection.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ecomCustomer
ecommerce.customer.create/update body {connectionid, externalid, email} (requires an
existing connection id). Example: {"connectionid":"1", "externalid":"cust-1",
"email":"ada@example.com"}. Used when the operation is ecommerce.customer.create and
ecommerce.customer.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

connection
connection.create/update body {service, externalid, name, logoUrl, linkUrl}. Example:
{"service":"shopify", "externalid":"store-1", "name":"Acme",
"logoUrl":"https://example.com/logo.png", "linkUrl":"https://example.com"}. Used when
the operation is connection.create and connection.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
1 subscribe, 2 unsubscribe (official contactList statuses). HTTP status (200/201).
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
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list
(Contact List), contact.update (Contact Update), contact.delete (Contact Delete),
contactList.add (ContactList Add), contactList.remove (ContactList Remove),
contactTag.add (ContactTag Add), contactTag.remove (ContactTag Remove), account.create
(Account Create), account.get (Account Get), account.list (Account List), account.update
(Account Update), account.delete (Account Delete), accountContact.create (AccountContact
Create), accountContact.update (AccountContact Update), accountContact.delete
(AccountContact Delete), deal.create (Deal Create), deal.get (Deal Get), deal.list (Deal
List), deal.update (Deal Update), deal.delete (Deal Delete), deal.note.create (Deal Note
Create), deal.note.update (Deal Note Update), list.list (List List), tag.create (Tag
Create), tag.get (Tag Get), tag.list (Tag List), tag.update (Tag Update), tag.delete
(Tag Delete), ecommerce.order.create (Ecommerce Order Create), ecommerce.order.get
(Ecommerce Order Get), ecommerce.order.list (Ecommerce Order List),
ecommerce.order.update (Ecommerce Order Update), ecommerce.order.delete (Ecommerce Order
Delete), ecommerce.customer.create (Ecommerce Customer Create), ecommerce.customer.get
(Ecommerce Customer Get), ecommerce.customer.list (Ecommerce Customer List),
ecommerce.customer.update (Ecommerce Customer Update), ecommerce.customer.delete
(Ecommerce Customer Delete), ecommerce.orderProduct.get (Ecommerce OrderProduct Get),
ecommerce.orderProduct.list (Ecommerce OrderProduct List), connection.create (Connection
Create), connection.get (Connection Get), connection.list (Connection List),
connection.update (Connection Update), connection.delete (Connection Delete),
trigger.listen (Listen (Incoming)). Default is contact.create.

API URL host
Stored as api_url. Host only from Settings to Developer, no scheme (example:
acme.api-us1.com). US accounts use.api-us1.com; EU and other DCs show a different host
on that tab. Interpolated as https://{api_url}/api/3/.
Required. The value is text.
Allowed values: text. There is no default.

Api Key
Stored as api_key. Per-user API key from Settings to Developer. Header Api-Token. Do not
put it on the input. This is a secret.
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
