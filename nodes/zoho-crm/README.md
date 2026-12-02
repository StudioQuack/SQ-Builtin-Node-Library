ZOHO CRM

What this node is for

Official Zoho CRM REST API v8 at https://www.zohoapis.com/crm/v8 (US default). Auth
header Authorization: Zoho-oauthtoken {access_token} (not RFC 6750 Bearer). Pick
api_host from the token api_domain hostname (US/EU/IN/AU/CN/JP/CA; SA accounts at
accounts.zoho.sa). Records are PII. Customer owns the Zoho CRM org. Minimize; never log
access_token or field values. https://www.zoho.com/crm/developer/docs/api/v8/

How it works

Choose an operation in the settings, or send operation on the input to override it. The
node calls https://{api_host}/crm/v8. The Access token setting is sent in the
Authorization header after the prefix Zoho-oauthtoken. On success the output has status
ok, the HTTP status, and data with the parsed body. Leave optional fields blank when you
are not using them. Keep credentials in the settings. A listen or trigger operation does
not call the vendor. The input port is not used. Set the webhook key. The event starts a
message event. Zoho CRM v8 is a REST API for module records. This node sends
Authorization: Zoho-oauthtoken and the host you set. The US host is www.zohoapis.com.
Use the host that matches the account.

Operations

Each name below is a value of operation. The call uses the fields named on that
operation.

account.list

GET https://{api_host}/crm/v8/Accounts. No input field is marked required. Query fields:
fields, page, per_page, ids, cvid, sort_by, and sort_order.

account.get

GET https://{api_host}/crm/v8/Accounts/{id}. Requires id. Path fields: id.

account.create

POST https://{api_host}/crm/v8/Accounts. Requires Account_Name. Body fields: data,
Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields,
and trigger. Field placement: data is sent as data[0], Last_Name is sent as
data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

account.upsert

POST https://{api_host}/crm/v8/Accounts/upsert. Requires Account_Name. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

account.update

PUT https://{api_host}/crm/v8/Accounts/{id}. Requires id. Path fields: id. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

account.delete

DELETE https://{api_host}/crm/v8/Accounts/{id}. Requires id. Path fields: id.

contact.list

GET https://{api_host}/crm/v8/Contacts. No input field is marked required. Query fields:
fields, page, per_page, ids, cvid, sort_by, and sort_order.

contact.get

GET https://{api_host}/crm/v8/Contacts/{id}. Requires id. Path fields: id.

contact.create

POST https://{api_host}/crm/v8/Contacts. Requires Last_Name. Body fields: data,
Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields,
and trigger. Field placement: data is sent as data[0], Last_Name is sent as
data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

contact.upsert

POST https://{api_host}/crm/v8/Contacts/upsert. Requires Last_Name. Body fields: data,
Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields,
and trigger. Field placement: data is sent as data[0], Last_Name is sent as
data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

contact.update

PUT https://{api_host}/crm/v8/Contacts/{id}. Requires id. Path fields: id. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

contact.delete

DELETE https://{api_host}/crm/v8/Contacts/{id}. Requires id. Path fields: id.

deal.list

GET https://{api_host}/crm/v8/Deals. No input field is marked required. Query fields:
fields, page, per_page, ids, cvid, sort_by, and sort_order.

deal.get

GET https://{api_host}/crm/v8/Deals/{id}. Requires id. Path fields: id.

deal.create

POST https://{api_host}/crm/v8/Deals. No input field is marked required. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, trigger, and Pipeline. Field placement: data is sent as data[0],
Last_Name is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email
is sent as data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, Description is sent as data[0].Description, and Pipeline is sent
as data[0].Pipeline.

deal.upsert

POST https://{api_host}/crm/v8/Deals/upsert. No input field is marked required. Body
fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, trigger, and Pipeline. Field placement: data is sent as data[0],
Last_Name is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email
is sent as data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, Description is sent as data[0].Description, and Pipeline is sent
as data[0].Pipeline.

deal.update

PUT https://{api_host}/crm/v8/Deals/{id}. Requires id. Path fields: id. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, trigger, and Pipeline. Field placement: data is sent as data[0],
Last_Name is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email
is sent as data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, Description is sent as data[0].Description, and Pipeline is sent
as data[0].Pipeline.

deal.delete

DELETE https://{api_host}/crm/v8/Deals/{id}. Requires id. Path fields: id.

lead.list

GET https://{api_host}/crm/v8/Leads. No input field is marked required. Query fields:
fields, page, per_page, ids, cvid, sort_by, and sort_order.

lead.get

GET https://{api_host}/crm/v8/Leads/{id}. Requires id. Path fields: id.

lead.create

POST https://{api_host}/crm/v8/Leads. Requires Last_Name. Body fields: data, Last_Name,
First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, and
trigger. Field placement: data is sent as data[0], Last_Name is sent as
data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

lead.upsert

POST https://{api_host}/crm/v8/Leads/upsert. Requires Last_Name. Body fields: data,
Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields,
and trigger. Field placement: data is sent as data[0], Last_Name is sent as
data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

lead.update

PUT https://{api_host}/crm/v8/Leads/{id}. Requires id. Path fields: id. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

lead.delete

DELETE https://{api_host}/crm/v8/Leads/{id}. Requires id. Path fields: id.

product.list

GET https://{api_host}/crm/v8/Products. No input field is marked required. Query fields:
fields, page, per_page, ids, cvid, sort_by, and sort_order.

product.get

GET https://{api_host}/crm/v8/Products/{id}. Requires id. Path fields: id.

product.create

POST https://{api_host}/crm/v8/Products. No input field is marked required. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

product.upsert

POST https://{api_host}/crm/v8/Products/upsert. No input field is marked required. Body
fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

product.update

PUT https://{api_host}/crm/v8/Products/{id}. Requires id. Path fields: id. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

product.delete

DELETE https://{api_host}/crm/v8/Products/{id}. Requires id. Path fields: id.

invoice.list

GET https://{api_host}/crm/v8/Invoices. No input field is marked required. Query fields:
fields, page, per_page, ids, cvid, sort_by, and sort_order.

invoice.get

GET https://{api_host}/crm/v8/Invoices/{id}. Requires id. Path fields: id.

invoice.create

POST https://{api_host}/crm/v8/Invoices. Requires Invoiced_Items. Body fields: data,
Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields,
trigger, and Invoiced_Items. Field placement: data is sent as data[0], Last_Name is sent
as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, Description is sent as data[0].Description, and Invoiced_Items is
sent as data[0].Invoiced_Items.

invoice.upsert

POST https://{api_host}/crm/v8/Invoices/upsert. No input field is marked required. Body
fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

invoice.update

PUT https://{api_host}/crm/v8/Invoices/{id}. Requires id. Path fields: id. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, trigger, and Invoiced_Items. Field placement: data is sent as
data[0], Last_Name is sent as data[0].Last_Name, First_Name is sent as
data[0].First_Name, Email is sent as data[0].Email, Phone is sent as data[0].Phone,
Account_Name is sent as data[0].Account_Name, Description is sent as
data[0].Description, and Invoiced_Items is sent as data[0].Invoiced_Items.

invoice.delete

DELETE https://{api_host}/crm/v8/Invoices/{id}. Requires id. Path fields: id.

quote.list

GET https://{api_host}/crm/v8/Quotes. No input field is marked required. Query fields:
fields, page, per_page, ids, cvid, sort_by, and sort_order.

quote.get

GET https://{api_host}/crm/v8/Quotes/{id}. Requires id. Path fields: id.

quote.create

POST https://{api_host}/crm/v8/Quotes. Requires Quoted_Items. Body fields: data,
Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields,
trigger, and Quoted_Items. Field placement: data is sent as data[0], Last_Name is sent
as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, Description is sent as data[0].Description, and Quoted_Items is
sent as data[0].Quoted_Items.

quote.update

PUT https://{api_host}/crm/v8/Quotes/{id}. Requires id. Path fields: id. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, trigger, and Quoted_Items. Field placement: data is sent as
data[0], Last_Name is sent as data[0].Last_Name, First_Name is sent as
data[0].First_Name, Email is sent as data[0].Email, Phone is sent as data[0].Phone,
Account_Name is sent as data[0].Account_Name, Description is sent as
data[0].Description, and Quoted_Items is sent as data[0].Quoted_Items.

quote.delete

DELETE https://{api_host}/crm/v8/Quotes/{id}. Requires id. Path fields: id.

salesOrder.list

GET https://{api_host}/crm/v8/Sales_Orders. No input field is marked required. Query
fields: fields, page, per_page, ids, cvid, sort_by, and sort_order.

salesOrder.get

GET https://{api_host}/crm/v8/Sales_Orders/{id}. Requires id. Path fields: id.

salesOrder.create

POST https://{api_host}/crm/v8/Sales_Orders. Requires Ordered_Items. Body fields: data,
Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields,
trigger, and Ordered_Items. Field placement: data is sent as data[0], Last_Name is sent
as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, Description is sent as data[0].Description, and Ordered_Items is
sent as data[0].Ordered_Items.

salesOrder.update

PUT https://{api_host}/crm/v8/Sales_Orders/{id}. Requires id. Path fields: id. Body
fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, trigger, and Ordered_Items. Field placement: data is sent as
data[0], Last_Name is sent as data[0].Last_Name, First_Name is sent as
data[0].First_Name, Email is sent as data[0].Email, Phone is sent as data[0].Phone,
Account_Name is sent as data[0].Account_Name, Description is sent as
data[0].Description, and Ordered_Items is sent as data[0].Ordered_Items.

salesOrder.delete

DELETE https://{api_host}/crm/v8/Sales_Orders/{id}. Requires id. Path fields: id.

purchaseOrder.list

GET https://{api_host}/crm/v8/Purchase_Orders. No input field is marked required. Query
fields: fields, page, per_page, ids, cvid, sort_by, and sort_order.

purchaseOrder.get

GET https://{api_host}/crm/v8/Purchase_Orders/{id}. Requires id. Path fields: id.

purchaseOrder.create

POST https://{api_host}/crm/v8/Purchase_Orders. Requires Purchased_Items. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, trigger, and Purchased_Items. Field placement: data is sent as
data[0], Last_Name is sent as data[0].Last_Name, First_Name is sent as
data[0].First_Name, Email is sent as data[0].Email, Phone is sent as data[0].Phone,
Account_Name is sent as data[0].Account_Name, Description is sent as
data[0].Description, and Purchased_Items is sent as data[0].Purchased_Items.

purchaseOrder.update

PUT https://{api_host}/crm/v8/Purchase_Orders/{id}. Requires id. Path fields: id. Body
fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, trigger, and Purchased_Items. Field placement: data is sent as
data[0], Last_Name is sent as data[0].Last_Name, First_Name is sent as
data[0].First_Name, Email is sent as data[0].Email, Phone is sent as data[0].Phone,
Account_Name is sent as data[0].Account_Name, Description is sent as
data[0].Description, and Purchased_Items is sent as data[0].Purchased_Items.

purchaseOrder.delete

DELETE https://{api_host}/crm/v8/Purchase_Orders/{id}. Requires id. Path fields: id.

vendor.list

GET https://{api_host}/crm/v8/Vendors. No input field is marked required. Query fields:
fields, page, per_page, ids, cvid, sort_by, and sort_order.

vendor.get

GET https://{api_host}/crm/v8/Vendors/{id}. Requires id. Path fields: id.

vendor.create

POST https://{api_host}/crm/v8/Vendors. No input field is marked required. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

vendor.upsert

POST https://{api_host}/crm/v8/Vendors/upsert. No input field is marked required. Body
fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

vendor.update

PUT https://{api_host}/crm/v8/Vendors/{id}. Requires id. Path fields: id. Body fields:
data, Last_Name, First_Name, Email, Phone, Account_Name, Description,
duplicate_check_fields, and trigger. Field placement: data is sent as data[0], Last_Name
is sent as data[0].Last_Name, First_Name is sent as data[0].First_Name, Email is sent as
data[0].Email, Phone is sent as data[0].Phone, Account_Name is sent as
data[0].Account_Name, and Description is sent as data[0].Description.

vendor.delete

DELETE https://{api_host}/crm/v8/Vendors/{id}. Requires id. Path fields: id.

lead.fields

GET https://{api_host}/crm/v8/settings/fields. Requires module. Query fields: module.

trigger.listen

This choice does not call the vendor. It receives an inbound webhook and the workflow
starts from a message event. The input port is not used on that path. Set the webhook
key so the engine can route the call.

Input port: input

This port is required. Send one object. Do not put secrets on this port. Per-operation
fields. Create/upsert/update bodies go in data as Zoho {data: [.]}. id for
get/update/delete. Do not put access_token here. Example:
{"operation":"contact.list","fields":"Last_Name,Email","per_page":"20"}.

operation

Overrides config operation when non-blank. EXACT catalog verbs: module.create or.upsert
or.get or.list or.update or.delete (quote/salesOrder/purchaseOrder have no upsert), plus
lead.fields and trigger.listen. Optional.
Allowed values: account.create, account.upsert, account.get, account.list, account.update, account.delete, contact.create, contact.upsert, contact.get, contact.list, contact.update, contact.delete, deal.create, deal.upsert, deal.get, deal.list, deal.update, deal.delete, lead.create, lead.upsert, lead.get, lead.list, lead.update, lead.delete, lead.fields, product.create, product.upsert, product.get, product.list, product.update, product.delete, invoice.create, invoice.upsert, invoice.get, invoice.list, invoice.update, invoice.delete, quote.create, quote.get, quote.list, quote.update, quote.delete, salesOrder.create, salesOrder.get, salesOrder.list, salesOrder.update, salesOrder.delete, purchaseOrder.create, purchaseOrder.get, purchaseOrder.list, purchaseOrder.update, purchaseOrder.delete, vendor.create, vendor.upsert, vendor.get, vendor.list, vendor.update, vendor.delete, and trigger.listen.

id

Record id for get/update/delete. Optional here. Required for account.get,
account.update, account.delete, contact.get, contact.update, contact.delete, deal.get,
and deal.update.
Allowed values: text.

data

One Zoho record object escape hatch merged into data[0] on create/upsert/update. Named
Last_Name/Email/Company/… win. Custom module fields stay here. Example:
{"Last_Name":"Ada","Email":"ada@example.com","Custom_Field":"x"}. Optional.
Allowed values: an object.

fields

Comma-separated API field names for list/get. Optional.
Allowed values: text.

page

Page. Account.list can send it as a query parameter. contact.list can send it as a query
parameter. deal.list can send it as a query parameter. lead.list can send it as a query
parameter. product.list can send it as a query parameter. invoice.list can send it as a
query parameter. quote.list can send it as a query parameter. salesOrder.list can send
it as a query parameter. 2 more operations also use it. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

per_page

List page size (Zoho max 200). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

ids

Comma-separated record ids filter. Optional.
Allowed values: text.

cvid

Custom view id for list. Optional.
Allowed values: text.

sort_by

List sort field. Optional.
Allowed values: text.

sort_order

asc or desc. Optional.
Allowed values: asc and desc.

duplicate_check_fields

upsert duplicate-check field names as documented. Optional.
Allowed values: an object.

module

lead.fields: Zoho module API name. Example: Leads. Optional here. Required for
lead.fields.
Allowed values: text.

trigger

Trigger. Account.create can send it in the JSON body. account.upsert can send it in the
JSON body. account.update can send it in the JSON body. contact.create can send it in
the JSON body. contact.upsert can send it in the JSON body. contact.update can send it
in the JSON body. deal.create can send it in the JSON body. deal.upsert can send it in
the JSON body. 19 more operations also use it. Optional.
Allowed values: text.

Last_Name

Contacts/Leads Last_Name. Wired to data[0].Last_Name. Required on contact/lead
create/upsert. Optional here. Required for contact.create, contact.upsert, lead.create,
and lead.upsert.
Allowed values: text.

First_Name

First_Name. Wired to data[0].First_Name. Optional.
Allowed values: text.

Email

Email. Wired to data[0].Email. Example: ada@example.com. Optional.
Allowed values: text.

Phone

Phone. Wired to data[0].Phone. Optional.
Allowed values: text.

Account_Name

Accounts Account_Name. Wired to data[0].Account_Name. Required on account create/upsert.
Optional here. Required for account.create and account.upsert.
Allowed values: text.

Description

Description. Wired to data[0].Description. Optional.
Allowed values: text.

Quoted_Items

Mandatory Quote line-item subform for quote.create. Array of line items. Example:
[{"Product_Name":"P1","Quantity":1}]. Optional here. Required for quote.create.
Allowed values: an object.

Invoiced_Items

Mandatory Invoice line-item subform for invoice.create. Optional here. Required for
invoice.create.
Allowed values: an object.

Ordered_Items

Mandatory Sales Order line-item subform for salesOrder.create. Optional here. Required
for salesOrder.create.
Allowed values: an object.

Purchased_Items

Mandatory Purchase Order line-item subform for purchaseOrder.create. Optional here.
Required for purchaseOrder.create.
Allowed values: an object.

Pipeline

Deal pipeline name/id for deal.create when pipelines enabled. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Success: status=ok, http_status, data
(provider JSON). Inbound webhook events (:listen) emit normalized event data on output.
Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.

status

Exact 'ok' on HTTP 2xx. Optional.
Allowed values: ok.

http_status

Upstream status code. Optional.
Allowed values: a number.

data

Provider JSON. May contain PII, never log values. Optional.
Allowed values: an object.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Default operation when input.operation is blank. Accepted values: account.create or
account.upsert or account.get or account.list or account.update or account.delete or
contact.create or contact.upsert or contact.get or contact.list or contact.update or
contact.delete or deal.create or deal.upsert or deal.get or deal.list or deal.update or
deal.delete or lead.create or lead.upsert or lead.get or lead.list or lead.update or
lead.delete or lead.fields or product.create or product.upsert or product.get or
product.list or product.update or product.delete or invoice.create or invoice.upsert or
invoice.get or invoice.list or invoice.update or invoice.delete or quote.create or
quote.get or quote.list or quote.update or quote.delete or salesOrder.create or
salesOrder.get or salesOrder.list or salesOrder.update or salesOrder.delete or
purchaseOrder.create or purchaseOrder.get or purchaseOrder.list or purchaseOrder.update
or purchaseOrder.delete or vendor.create or vendor.upsert or vendor.get or vendor.list
or vendor.update or vendor.delete or trigger.listen. Pick api_host for the org DC.
Required.
Allowed values: account.create, account.upsert, account.get, account.list, account.update, account.delete, contact.create, contact.upsert, contact.get, contact.list, contact.update, contact.delete, deal.create, deal.upsert, deal.get, deal.list, deal.update, deal.delete, lead.create, lead.upsert, lead.get, lead.list, lead.update, lead.delete, lead.fields, product.create, product.upsert, product.get, product.list, product.update, product.delete, invoice.create, invoice.upsert, invoice.get, invoice.list, invoice.update, invoice.delete, quote.create, quote.get, quote.list, quote.update, quote.delete, salesOrder.create, salesOrder.get, salesOrder.list, salesOrder.update, salesOrder.delete, purchaseOrder.create, purchaseOrder.get, purchaseOrder.list, purchaseOrder.update, purchaseOrder.delete, vendor.create, vendor.upsert, vendor.get, vendor.list, vendor.update, vendor.delete, and trigger.listen.
Default: contact.list.

Access token

Zoho OAuth 2 access token (StudioQuack secret). Sent as Authorization: Zoho-oauthtoken
{token}. Refresh outside this node (~1h). Never log or place on INPUT. Store this as a
credential. Do not send it on the input. Required.
Allowed values: a secret.

API host

Hostname only (no scheme), from the token api_domain. US www.zohoapis.com · EU
www.zohoapis.eu · IN www.zohoapis.in · AU www.zohoapis.com.au · CN www.zohoapis.com.cn ·
JP www.zohoapis.jp · CA www.zohoapis.ca. SA OAuth is accounts.zoho.sa, use that token's
api_domain host. Must match the token DC. Required.
Allowed values: text.
Default: www.zohoapis.com.

Page

Page. Account.list can send it as a query parameter. contact.list can send it as a query
parameter. deal.list can send it as a query parameter. lead.list can send it as a query
parameter. product.list can send it as a query parameter. invoice.list can send it as a
query parameter. quote.list can send it as a query parameter. salesOrder.list can send
it as a query parameter. 2 more operations also use it. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Per Page

List page size (Zoho max 200). Optional.
Allowed values: a number. Leave it blank when you do not want to send one.

Sort By

List sort field. Optional.
Allowed values: text.

Ids

Comma-separated record ids filter. Optional.
Allowed values: text.

Sort Order

asc or desc. Optional.
Allowed values: asc and desc.

Fields

Comma-separated API field names for list/get. Optional.
Allowed values: text.

Cvid

Custom view id for list. Optional.
Allowed values: text.

ID

Record id for get/update/delete. Optional here. Required for account.get,
account.update, account.delete, contact.get, contact.update, contact.delete, deal.get,
and deal.update.
Allowed values: text.

Account Name

Accounts Account_Name. Wired to data[0].Account_Name. Required on account create/upsert.
Optional here. Required for account.create and account.upsert.
Allowed values: text.

Email

Email. Wired to data[0].Email. Example: ada@example.com. Optional.
Allowed values: text.

Phone

Phone. Wired to data[0].Phone. Optional.
Allowed values: text.

Trigger

Trigger. Account.create can send it in the JSON body. account.upsert can send it in the
JSON body. account.update can send it in the JSON body. contact.create can send it in
the JSON body. contact.upsert can send it in the JSON body. contact.update can send it
in the JSON body. deal.create can send it in the JSON body. deal.upsert can send it in
the JSON body. 19 more operations also use it. Optional.
Allowed values: text.

First Name

First_Name. Wired to data[0].First_Name. Optional.
Allowed values: text.

Description

Description. Wired to data[0].Description. Optional.
Allowed values: text.

Duplicate Check Fields

upsert duplicate-check field names as documented. Optional.
Allowed values: an object.

Last Name

Contacts/Leads Last_Name. Wired to data[0].Last_Name. Required on contact/lead
create/upsert. Optional here. Required for contact.create, contact.upsert, lead.create,
and lead.upsert.
Allowed values: text.

Data

One Zoho record object escape hatch merged into data[0] on create/upsert/update. Named
Last_Name/Email/Company/… win. Custom module fields stay here. Example:
{"Last_Name":"Ada","Email":"ada@example.com","Custom_Field":"x"}. Optional.
Allowed values: an object.

Module

lead.fields: Zoho module API name. Example: Leads. Optional here. Required for
lead.fields.
Allowed values: text.

Quoted Items

Mandatory Quote line-item subform for quote.create. Array of line items. Example:
[{"Product_Name":"P1","Quantity":1}]. Optional here. Required for quote.create.
Allowed values: an object.
Default: [].

Invoiced Items

Mandatory Invoice line-item subform for invoice.create. Optional here. Required for
invoice.create.
Allowed values: an object.
Default: [].

Ordered Items

Mandatory Sales Order line-item subform for salesOrder.create. Optional here. Required
for salesOrder.create.
Allowed values: an object.
Default: [].

Purchased Items

Mandatory Purchase Order line-item subform for purchaseOrder.create. Optional here.
Required for purchaseOrder.create.
Allowed values: an object.
Default: [].

Pipeline

Deal pipeline name/id for deal.create when pipelines enabled. Optional.
Allowed values: text.

Timeout (seconds)

Per-request HTTP timeout. Positive number; =0 → 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

Webhook Key

Webhook key. The engine uses this key to route an inbound webhook to this node.
Optional.
Allowed values: a webhook key.

Notification Channel Token

Provider webhook secret verified in constant time against inbound header
X-Zoho-Webhook-Token. Never logged. Store this as a credential. Do not send it on the
input. Optional.
Allowed values: a secret.

Webhook Auth Header Name

HTTP header name carrying the provider webhook secret (default: X-Zoho-Webhook-Token).
Optional.
Allowed values: text.
Default: X-Zoho-Webhook-Token.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Success: status=ok,
http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized
event data on output. Errors raise a workflow error for the error boundary event
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets
are redacted.
