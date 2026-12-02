ActiveCampaign

What this node is for

ActiveCampaign, CRM + email automation (REST v3). Official ActiveCampaign REST API v3 (/api/3). Account API host from Settings to Developer (US typically.api-us1.com).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting api_key is sent in the Api-Token header. Contact to organization endpoints are deprecated, use Account to Contact. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

contact.create
Contact Create. Method POST. Path {api_url}/api/3/contacts. The call requires contact. Body fields: contact, email, firstName, lastName, and phone. The body is sent as application/json.

contact.get
Contact Get. Method GET. Path {api_url}/api/3/contacts/{contactId}. The call requires contactId.

contact.list
Contact List. Method GET. Path {api_url}/api/3/contacts. Query fields: email, listid, limit, and offset.

contact.update
Contact Update. Method PUT. Path {api_url}/api/3/contacts/{contactId}. The call requires contactId. Body fields: contact, email, firstName, lastName, and phone. The body is sent as application/json.

contact.delete
Contact Delete. Method DELETE. Path {api_url}/api/3/contacts/{contactId}. The call requires contactId.

contactList.add
ContactList Add. Method POST. Path {api_url}/api/3/contactLists. Body fields: contactList, contactId, list, and status. The body is sent as application/json.

contactList.remove
ContactList Remove. Method POST. Path {api_url}/api/3/contactLists. Body fields: contactList, contactId, list, and status. The body is sent as application/json.

contactTag.add
ContactTag Add. Method POST. Path {api_url}/api/3/contactTags. Body fields: contactTag. The body is sent as application/json.

contactTag.remove
ContactTag Remove. Method DELETE. Path {api_url}/api/3/contactTags/{contactTagId}. The call requires contactTagId.

account.create
Account Create. Method POST. Path {api_url}/api/3/accounts. Body fields: account and name. The body is sent as application/json.

account.get
Account Get. Method GET. Path {api_url}/api/3/accounts/{accountId}. The call requires accountId.

account.list
Account List. Method GET. Path {api_url}/api/3/accounts. Query fields: search, limit, and offset.

account.update
Account Update. Method PUT. Path {api_url}/api/3/accounts/{accountId}. The call requires accountId. Body fields: account and name. The body is sent as application/json.

account.delete
Account Delete. Method DELETE. Path {api_url}/api/3/accounts/{accountId}. The call requires accountId.

accountContact.create
AccountContact Create. Method POST. Path {api_url}/api/3/accountContacts. Body fields: accountContact. The body is sent as application/json.

accountContact.update
AccountContact Update. Method PUT. Path {api_url}/api/3/accountContacts/{accountContactId}. The call requires accountContactId. Body fields: accountContact. The body is sent as application/json.

accountContact.delete
AccountContact Delete. Method DELETE. Path {api_url}/api/3/accountContacts/{accountContactId}. The call requires accountContactId.

deal.create
Deal Create. Method POST. Path {api_url}/api/3/deals. Body fields: deal. The body is sent as application/json.

deal.get
Deal Get. Method GET. Path {api_url}/api/3/deals/{dealId}. The call requires dealId.

deal.list
Deal List. Method GET. Path {api_url}/api/3/deals. Query fields: limit and offset.

deal.update
Deal Update. Method PUT. Path {api_url}/api/3/deals/{dealId}. The call requires dealId. Body fields: deal. The body is sent as application/json.

deal.delete
Deal Delete. Method DELETE. Path {api_url}/api/3/deals/{dealId}. The call requires dealId.

deal.note.create
Deal Note Create. Method POST. Path {api_url}/api/3/notes. Body fields: note. The body is sent as application/json.

deal.note.update
Deal Note Update. Method PUT. Path {api_url}/api/3/notes/{noteId}. The call requires noteId. Body fields: note. The body is sent as application/json.

list.list
List List. Method GET. Path {api_url}/api/3/lists. Query fields: limit and offset.

tag.create
Tag Create. Method POST. Path {api_url}/api/3/tags. Body fields: tag. The body is sent as application/json.

tag.get
Tag Get. Method GET. Path {api_url}/api/3/tags/{tagId}. The call requires tagId.

tag.list
Tag List. Method GET. Path {api_url}/api/3/tags. Query fields: limit and offset.

tag.update
Tag Update. Method PUT. Path {api_url}/api/3/tags/{tagId}. The call requires tagId. Body fields: tag. The body is sent as application/json.

tag.delete
Tag Delete. Method DELETE. Path {api_url}/api/3/tags/{tagId}. The call requires tagId.

ecommerce.order.create
Ecommerce Order Create. Method POST. Path {api_url}/api/3/ecomOrders. Body fields: ecomOrder. The body is sent as application/json.

ecommerce.order.get
Ecommerce Order Get. Method GET. Path {api_url}/api/3/ecomOrders/{id}. The call requires id.

ecommerce.order.list
Ecommerce Order List. Method GET. Path {api_url}/api/3/ecomOrders. Query fields: limit and offset.

ecommerce.order.update
Ecommerce Order Update. Method PUT. Path {api_url}/api/3/ecomOrders/{id}. The call requires id. Body fields: ecomOrder. The body is sent as application/json.

ecommerce.order.delete
Ecommerce Order Delete. Method DELETE. Path {api_url}/api/3/ecomOrders/{id}. The call requires id.

ecommerce.customer.create
Ecommerce Customer Create. Method POST. Path {api_url}/api/3/ecomCustomers. Body fields: ecomCustomer. The body is sent as application/json.

ecommerce.customer.get
Ecommerce Customer Get. Method GET. Path {api_url}/api/3/ecomCustomers/{id}. The call requires id.

ecommerce.customer.list
Ecommerce Customer List. Method GET. Path {api_url}/api/3/ecomCustomers. Query fields: limit and offset.

ecommerce.customer.update
Ecommerce Customer Update. Method PUT. Path {api_url}/api/3/ecomCustomers/{id}. The call requires id. Body fields: ecomCustomer. The body is sent as application/json.

ecommerce.customer.delete
Ecommerce Customer Delete. Method DELETE. Path {api_url}/api/3/ecomCustomers/{id}. The call requires id.

ecommerce.orderProduct.get
Ecommerce OrderProduct Get. Method GET. Path {api_url}/api/3/ecomOrderProducts/{id}. The call requires id.

ecommerce.orderProduct.list
Ecommerce OrderProduct List. Method GET. Path {api_url}/api/3/ecomOrderProducts. Query fields: limit and offset.

connection.create
Connection Create. Method POST. Path {api_url}/api/3/connections. Body fields: connection. The body is sent as application/json.

connection.get
Connection Get. Method GET. Path {api_url}/api/3/connections/{id}. The call requires id.

connection.list
Connection List. Method GET. Path {api_url}/api/3/connections. Query fields: limit and offset.

connection.update
Connection Update. Method PUT. Path {api_url}/api/3/connections/{id}. The call requires id. Body fields: connection. The body is sent as application/json.

connection.delete
Connection Delete. Method DELETE. Path {api_url}/api/3/connections/{id}. The call requires id.

trigger.listen
Listen (Incoming). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Set operation to override config.

operation
When this is not empty, it overrides the setting. Accepted catalog verb. trigger.listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update), contact.delete (Contact Delete), contactList.add (ContactList Add), contactList.remove (ContactList Remove), contactTag.add (ContactTag Add), contactTag.remove (ContactTag Remove), account.create (Account Create), account.get (Account Get), account.list (Account List), account.update (Account Update), account.delete (Account Delete), accountContact.create (AccountContact Create), accountContact.update (AccountContact Update), accountContact.delete (AccountContact Delete), deal.create (Deal Create), deal.get (Deal Get), deal.list (Deal List), deal.update (Deal Update), deal.delete (Deal Delete), deal.note.create (Deal Note Create), deal.note.update (Deal Note Update), list.list (List List), tag.create (Tag Create), tag.get (Tag Get), tag.list (Tag List), tag.update (Tag Update), tag.delete (Tag Delete), ecommerce.order.create (Ecommerce Order Create), ecommerce.order.get (Ecommerce Order Get), ecommerce.order.list (Ecommerce Order List), ecommerce.order.update (Ecommerce Order Update), ecommerce.order.delete (Ecommerce Order Delete), ecommerce.customer.create (Ecommerce Customer Create), ecommerce.customer.get (Ecommerce Customer Get), ecommerce.customer.list (Ecommerce Customer List), ecommerce.customer.update (Ecommerce Customer Update), ecommerce.customer.delete (Ecommerce Customer Delete), ecommerce.orderProduct.get (Ecommerce OrderProduct Get), ecommerce.orderProduct.list (Ecommerce OrderProduct List), connection.create (Connection Create), connection.get (Connection Get), connection.list (Connection List), connection.update (Connection Update), connection.delete (Connection Delete), or trigger.listen (Listen (Incoming)). Default is contact.create.

contact
V3 contact envelope escape hatch for contact.create/update. Purpose fields email/firstName/lastName/phone merge into contact via mapped fields. Custom fieldValues stay here. Example: {"fieldValues":[{"field":1,"value":"x"}]}.
Optional.
Allowed values: an object. Default is an empty object.

contactId
Contact id for get/update/delete and nested as contactList.contact on contactList.add/remove. Example: 123.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

email
Contact email for contact.create/update (nested as contact.email; required on create) and contact.list filter. Example: ada@example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

firstName
Contact first name on contact.create/update. Nested as contact.firstName. Example: Ada.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

lastName
Contact last name on contact.create/update. Nested as contact.lastName. Example: Lovelace.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

phone
Contact phone on contact.create/update. Nested as contact.phone. Example: +12025550100.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

list
List id on contactList.add/remove. Nested as contactList.list. Example: 2.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

status
List subscription status on contactList.add/remove. Nested as contactList.status.  Example: 1.
Optional.
Allowed values: 1 subscribe or 2 unsubscribe. Default is 0.

name
Account name on account.create/update. Nested as account.name. Example: Acme.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

listid
List id query filter for contact.list. Example: 2.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

limit
Per-operation field limit. Omit when unused. Never put secrets here.
Optional.
Allowed values: a number. Default is 0.

offset
Per-operation field offset. Omit when unused. Never put secrets here.
Optional.
Allowed values: a number. Default is 0.

contactList
{contact, list, status} escape hatch for contactList.add/remove. Purpose fields contactId/list/status merge in via mapped fields. status
Optional.
Allowed values: 1 subscribe or 2 unsubscribe. Default is an empty object.

contactTag
{contact, tag} integer ids.
Optional.
Allowed values: an object. Default is an empty object.

contactTagId
Per-operation field contactTagId. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

account
V3 account envelope escape hatch for account.create/update. Purpose field name merges as account.name. Example: {"accountUrl":"https://acme.com"}.
Optional.
Allowed values: an object. Default is an empty object.

accountId
Per-operation field accountId. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

search
Per-operation field search. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

accountContact
AccountContact.create/update body {account, contact} using flat scalar IDs (not nested objects). Example: {"account":1,"contact":2}.
Optional.
Allowed values: an object. Default is an empty object.

accountContactId
Per-operation field accountContactId. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

deal
Deal.create/update body {title, value (cents), currency (lowercase), group (pipeline id), stage, owner, status (0 open, 1 won, 2 lost), contact}. Requires pipeline/currency configured in account.
Optional.
Allowed values: an object. Default is an empty object.

dealId
Per-operation field dealId. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

note
Deal.note.create/update body {note, relid, reltype}. Example: {"note":"Follow up","relid":12,"reltype":"Deal"}.
Optional.
Allowed values: an object. Default is an empty object.

noteId
Per-operation field noteId. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

tag
Tag.create/update body {tag, tagType}. Use key 'tag' (not 'name'). tagType  Example: {"tag":"vip","tagType":"contact"}.
Optional.
Allowed values: contact or template. Default is an empty object.

tagId
Per-operation field tagId. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ecomOrder
Deep Data order (connectionid, email, externalid, totalPrice, currency, orderProducts).
Optional.
Allowed values: an object. Default is an empty object.

id
Per-operation field id. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ecomCustomer
Ecommerce.customer.create/update body {connectionid, externalid, email} (requires an existing connection id). Example: {"connectionid":"1","externalid":"cust-1","email":"ada@example.com"}.
Optional.
Allowed values: an object. Default is an empty object.

connection
Connection.create/update body {service, externalid, name, logoUrl, linkUrl}. Example: {"service":"shopify","externalid":"store-1","name":"Acme","logoUrl":"https://example.com/logo.png","linkUrl":"https://example.com"}.
Optional.
Allowed values: an object. Default is an empty object.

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
Default operation when input.operation is blank. Accepted values: contact.create, contact.get, contact.list, contact.update, contact.delete, contactList.add, contactList.remove, contactTag.add, contactTag.remove, account.create, account.get, account.list, account.update, account.delete, accountContact.create, accountContact.update, accountContact.delete, deal.create, deal.get, deal.list, deal.update, deal.delete, deal.note.create, deal.note.update, list.list, tag.create, tag.get, tag.list, tag.update, tag.delete, ecommerce.order.create, ecommerce.order.get, ecommerce.order.list, ecommerce.order.update, ecommerce.order.delete, ecommerce.customer.create, ecommerce.customer.get, ecommerce.customer.list, ecommerce.customer.update, ecommerce.customer.delete, ecommerce.orderProduct.get, ecommerce.orderProduct.list, connection.create, connection.get, connection.list, connection.update, connection.delete, trigger.listen. Selecting trigger.listen (incoming webhook) reveals webhook_key (the webhook key), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: contact.create (Contact Create), contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update), contact.delete (Contact Delete), contactList.add (ContactList Add), contactList.remove (ContactList Remove), contactTag.add (ContactTag Add), contactTag.remove (ContactTag Remove), account.create (Account Create), account.get (Account Get), account.list (Account List), account.update (Account Update), account.delete (Account Delete), accountContact.create (AccountContact Create), accountContact.update (AccountContact Update), accountContact.delete (AccountContact Delete), deal.create (Deal Create), deal.get (Deal Get), deal.list (Deal List), deal.update (Deal Update), deal.delete (Deal Delete), deal.note.create (Deal Note Create), deal.note.update (Deal Note Update), list.list (List List), tag.create (Tag Create), tag.get (Tag Get), tag.list (Tag List), tag.update (Tag Update), tag.delete (Tag Delete), ecommerce.order.create (Ecommerce Order Create), ecommerce.order.get (Ecommerce Order Get), ecommerce.order.list (Ecommerce Order List), ecommerce.order.update (Ecommerce Order Update), ecommerce.order.delete (Ecommerce Order Delete), ecommerce.customer.create (Ecommerce Customer Create), ecommerce.customer.get (Ecommerce Customer Get), ecommerce.customer.list (Ecommerce Customer List), ecommerce.customer.update (Ecommerce Customer Update), ecommerce.customer.delete (Ecommerce Customer Delete), ecommerce.orderProduct.get (Ecommerce OrderProduct Get), ecommerce.orderProduct.list (Ecommerce OrderProduct List), connection.create (Connection Create), connection.get (Connection Get), connection.list (Connection List), connection.update (Connection Update), connection.delete (Connection Delete), or trigger.listen (Listen (Incoming)). Default is contact.create.

API URL host
Host only from Settings to Developer, no scheme (example: acme.api-us1.com). US accounts use.api-us1.com; EU and other DCs show a different host on that tab. Interpolated as https://{api_url}/api/3/…
Required.
Allowed values: any text.

Api Key
Per-user API key from Settings to Developer. Header Api-Token. Never log or place on INPUT.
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
