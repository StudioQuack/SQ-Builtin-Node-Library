ZOHO CRM

What this node is for

This node is for Zoho CRM. Zoho CRM, REST API v8 (Zoho-oauthtoken, DC hosts).
Official Zoho CRM REST API v8 at https://www.zohoapis.com/crm/v8 (US default).
Auth header Authorization: Zoho-oauthtoken {access_token} (not RFC 6750 Bearer).
Pick api_host from the token api_domain hostname (US/EU/IN/AU/CN/JP/CA; SA accounts at accounts.zoho.sa).
Records are PII.
Customer owns the Zoho CRM org.

How it works

Set the credential and the default operation in the settings. Send operation on the input when you want to override that default. Fill only the fields that operation needs, and leave the others empty. The node calls the vendor and, when the call succeeds, returns one object on the output. Secrets stay in the settings.
The setting access_token is sent on the Authorization header after Zoho-oauthtoken.
The base address is https://{api_host}/crm/v8.
Choosing trigger.listen waits for an incoming webhook and does not use the input port. The incoming request must carry the secret in the x-zoho-webhook-token header.

Operations

account.list
GET https://{api_host}/crm/v8/Accounts
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

account.get
GET https://{api_host}/crm/v8/Accounts/{id}
Required fields: id.

account.create
POST https://{api_host}/crm/v8/Accounts
Required fields: Account_Name.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

account.upsert
POST https://{api_host}/crm/v8/Accounts/upsert
Required fields: Account_Name.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

account.update
PUT https://{api_host}/crm/v8/Accounts/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

account.delete
DELETE https://{api_host}/crm/v8/Accounts/{id}
Required fields: id.

contact.list
GET https://{api_host}/crm/v8/Contacts
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

contact.get
GET https://{api_host}/crm/v8/Contacts/{id}
Required fields: id.

contact.create
POST https://{api_host}/crm/v8/Contacts
Required fields: Last_Name.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

contact.upsert
POST https://{api_host}/crm/v8/Contacts/upsert
Required fields: Last_Name.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

contact.update
PUT https://{api_host}/crm/v8/Contacts/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

contact.delete
DELETE https://{api_host}/crm/v8/Contacts/{id}
Required fields: id.

deal.list
GET https://{api_host}/crm/v8/Deals
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

deal.get
GET https://{api_host}/crm/v8/Deals/{id}
Required fields: id.

deal.create
POST https://{api_host}/crm/v8/Deals
Required fields: none.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Pipeline.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Pipeline is sent as data[0].Pipeline.

deal.upsert
POST https://{api_host}/crm/v8/Deals/upsert
Required fields: none.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Pipeline.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Pipeline is sent as data[0].Pipeline.

deal.update
PUT https://{api_host}/crm/v8/Deals/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Pipeline.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Pipeline is sent as data[0].Pipeline.

deal.delete
DELETE https://{api_host}/crm/v8/Deals/{id}
Required fields: id.

lead.list
GET https://{api_host}/crm/v8/Leads
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

lead.get
GET https://{api_host}/crm/v8/Leads/{id}
Required fields: id.

lead.create
POST https://{api_host}/crm/v8/Leads
Required fields: Last_Name.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

lead.upsert
POST https://{api_host}/crm/v8/Leads/upsert
Required fields: Last_Name.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

lead.update
PUT https://{api_host}/crm/v8/Leads/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

lead.delete
DELETE https://{api_host}/crm/v8/Leads/{id}
Required fields: id.

product.list
GET https://{api_host}/crm/v8/Products
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

product.get
GET https://{api_host}/crm/v8/Products/{id}
Required fields: id.

product.create
POST https://{api_host}/crm/v8/Products
Required fields: none.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

product.upsert
POST https://{api_host}/crm/v8/Products/upsert
Required fields: none.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

product.update
PUT https://{api_host}/crm/v8/Products/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

product.delete
DELETE https://{api_host}/crm/v8/Products/{id}
Required fields: id.

invoice.list
GET https://{api_host}/crm/v8/Invoices
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

invoice.get
GET https://{api_host}/crm/v8/Invoices/{id}
Required fields: id.

invoice.create
POST https://{api_host}/crm/v8/Invoices
Required fields: Invoiced_Items.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Invoiced_Items.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Invoiced_Items is sent as data[0].Invoiced_Items.

invoice.upsert
POST https://{api_host}/crm/v8/Invoices/upsert
Required fields: none.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

invoice.update
PUT https://{api_host}/crm/v8/Invoices/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Invoiced_Items.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Invoiced_Items is sent as data[0].Invoiced_Items.

invoice.delete
DELETE https://{api_host}/crm/v8/Invoices/{id}
Required fields: id.

quote.list
GET https://{api_host}/crm/v8/Quotes
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

quote.get
GET https://{api_host}/crm/v8/Quotes/{id}
Required fields: id.

quote.create
POST https://{api_host}/crm/v8/Quotes
Required fields: Quoted_Items.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Quoted_Items.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Quoted_Items is sent as data[0].Quoted_Items.

quote.update
PUT https://{api_host}/crm/v8/Quotes/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Quoted_Items.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Quoted_Items is sent as data[0].Quoted_Items.

quote.delete
DELETE https://{api_host}/crm/v8/Quotes/{id}
Required fields: id.

salesOrder.list
GET https://{api_host}/crm/v8/Sales_Orders
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

salesOrder.get
GET https://{api_host}/crm/v8/Sales_Orders/{id}
Required fields: id.

salesOrder.create
POST https://{api_host}/crm/v8/Sales_Orders
Required fields: Ordered_Items.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Ordered_Items.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Ordered_Items is sent as data[0].Ordered_Items.

salesOrder.update
PUT https://{api_host}/crm/v8/Sales_Orders/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Ordered_Items.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Ordered_Items is sent as data[0].Ordered_Items.

salesOrder.delete
DELETE https://{api_host}/crm/v8/Sales_Orders/{id}
Required fields: id.

purchaseOrder.list
GET https://{api_host}/crm/v8/Purchase_Orders
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

purchaseOrder.get
GET https://{api_host}/crm/v8/Purchase_Orders/{id}
Required fields: id.

purchaseOrder.create
POST https://{api_host}/crm/v8/Purchase_Orders
Required fields: Purchased_Items.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Purchased_Items.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Purchased_Items is sent as data[0].Purchased_Items.

purchaseOrder.update
PUT https://{api_host}/crm/v8/Purchase_Orders/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger, Purchased_Items.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.
Purchased_Items is sent as data[0].Purchased_Items.

purchaseOrder.delete
DELETE https://{api_host}/crm/v8/Purchase_Orders/{id}
Required fields: id.

vendor.list
GET https://{api_host}/crm/v8/Vendors
Required fields: none.
Query fields: fields, page, per_page, ids, cvid, sort_by, sort_order.

vendor.get
GET https://{api_host}/crm/v8/Vendors/{id}
Required fields: id.

vendor.create
POST https://{api_host}/crm/v8/Vendors
Required fields: none.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

vendor.upsert
POST https://{api_host}/crm/v8/Vendors/upsert
Required fields: none.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

vendor.update
PUT https://{api_host}/crm/v8/Vendors/{id}
Required fields: id.
Body fields: data, Last_Name, First_Name, Email, Phone, Account_Name, Description, duplicate_check_fields, trigger.
data is sent as data[0].
Last_Name is sent as data[0].Last_Name.
First_Name is sent as data[0].First_Name.
Email is sent as data[0].Email.
Phone is sent as data[0].Phone.
Account_Name is sent as data[0].Account_Name.
Description is sent as data[0].Description.

vendor.delete
DELETE https://{api_host}/crm/v8/Vendors/{id}
Required fields: id.

lead.fields
GET https://{api_host}/crm/v8/settings/fields
Required fields: module.
Query fields: module.

trigger.listen
This operation waits for an incoming webhook. It does not call the vendor when the workflow reaches the node.


Input port: input

This port is required. Send one object. Do not put secrets on this port.
Per-operation fields.
Create/upsert/update bodies go in data as Zoho {data: [ and similar values]}.

operation
Optional. Text. Overrides config operation when non-blank.
Allowed values:
account.create (Account Create)
account.upsert (Account Upsert)
account.get (Account Get)
account.list (Account List)
account.update (Account Update)
account.delete (Account Delete)
contact.create (Contact Create)
contact.upsert (Contact Upsert)
contact.get (Contact Get)
contact.list (Contact List)
contact.update (Contact Update)
contact.delete (Contact Delete)
deal.create (Deal Create)
deal.upsert (Deal Upsert)
deal.get (Deal Get)
deal.list (Deal List)
deal.update (Deal Update)
deal.delete (Deal Delete)
lead.create (Lead Create)
lead.upsert (Lead Upsert)
lead.get (Lead Get)
lead.list (Lead List)
lead.update (Lead Update)
lead.delete (Lead Delete)
lead.fields (Lead Fields)
product.create (Product Create)
product.upsert (Product Upsert)
product.get (Product Get)
product.list (Product List)
product.update (Product Update)
product.delete (Product Delete)
invoice.create (Invoice Create)
invoice.upsert (Invoice Upsert)
invoice.get (Invoice Get)
invoice.list (Invoice List)
invoice.update (Invoice Update)
invoice.delete (Invoice Delete)
quote.create (Quote Create)
quote.get (Quote Get)
quote.list (Quote List)
quote.update (Quote Update)
quote.delete (Quote Delete)
salesOrder.create (SalesOrder Create)
salesOrder.get (SalesOrder Get)
salesOrder.list (SalesOrder List)
salesOrder.update (SalesOrder Update)
salesOrder.delete (SalesOrder Delete)
purchaseOrder.create (PurchaseOrder Create)
purchaseOrder.get (PurchaseOrder Get)
purchaseOrder.list (PurchaseOrder List)
purchaseOrder.update (PurchaseOrder Update)
purchaseOrder.delete (PurchaseOrder Delete)
vendor.create (Vendor Create)
vendor.upsert (Vendor Upsert)
vendor.get (Vendor Get)
vendor.list (Vendor List)
vendor.update (Vendor Update)
vendor.delete (Vendor Delete)
trigger.listen (Listen (Incoming))

id
Optional. Text. Record id for get/update/delete.
Allowed values: text. Leave it empty to omit it.
Required when the operation is account.get, account.update, account.delete, contact.get, contact.update, contact.delete, deal.get, deal.update, deal.delete, lead.get, lead.update, lead.delete, product.get, product.update, product.delete, invoice.get, invoice.update, invoice.delete, quote.get, quote.update, quote.delete, salesOrder.get, salesOrder.update, salesOrder.delete, purchaseOrder.get, purchaseOrder.update, purchaseOrder.delete, vendor.get, vendor.update, or vendor.delete.

data
Optional. An object. One Zoho record object escape hatch merged into data[0] on create/upsert/update. Named Last_Name/Email/Company/ and similar values win. Custom module fields stay here.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on:
account.create as body
account.upsert as body
account.update as body
contact.create as body
contact.upsert as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.create as body
lead.upsert as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

fields
Optional. Text. Comma-separated API field names for list/get.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.list as query
contact.list as query
deal.list as query
lead.list as query
product.list as query
invoice.list as query
quote.list as query
salesOrder.list as query
purchaseOrder.list as query
vendor.list as query

page
Optional. A number. List page.
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on:
account.list as query
contact.list as query
deal.list as query
lead.list as query
product.list as query
invoice.list as query
quote.list as query
salesOrder.list as query
purchaseOrder.list as query
vendor.list as query

per_page
Optional. A number. List page size (Zoho max 200).
Allowed values: a number. Leave it empty when you are not setting it.
Stored default: 0.
Also sent on:
account.list as query
contact.list as query
deal.list as query
lead.list as query
product.list as query
invoice.list as query
quote.list as query
salesOrder.list as query
purchaseOrder.list as query
vendor.list as query

ids
Optional. Text. Comma-separated record ids filter.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.list as query
contact.list as query
deal.list as query
lead.list as query
product.list as query
invoice.list as query
quote.list as query
salesOrder.list as query
purchaseOrder.list as query
vendor.list as query

cvid
Optional. Text. Custom view id for list.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.list as query
contact.list as query
deal.list as query
lead.list as query
product.list as query
invoice.list as query
quote.list as query
salesOrder.list as query
purchaseOrder.list as query
vendor.list as query

sort_by
Optional. Text. List sort field.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.list as query
contact.list as query
deal.list as query
lead.list as query
product.list as query
invoice.list as query
quote.list as query
salesOrder.list as query
purchaseOrder.list as query
vendor.list as query

sort_order
Optional. Text. asc or desc.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.list as query
contact.list as query
deal.list as query
lead.list as query
product.list as query
invoice.list as query
quote.list as query
salesOrder.list as query
purchaseOrder.list as query
vendor.list as query

duplicate_check_fields
Optional. An object. upsert duplicate-check field names as documented.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty object.
Also sent on:
account.create as body
account.upsert as body
account.update as body
contact.create as body
contact.upsert as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.create as body
lead.upsert as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

module
Optional. Text. lead.fields: Zoho module API name. Example: Leads.
Allowed values: text. Leave it empty to omit it.
Required when the operation is lead.fields.

trigger
Optional. Text. Request-body parameter trigger for operations: account.create, account.upsert, account.update, contact.create, contact.upsert, contact.update, deal.create, deal.upsert, deal.update, lead.create, lead.upsert, lead.update, product.create, product.upsert, product.update, invoice.create, invoice.upsert, invoice.update, quote.create, quote.update, salesOrder.create, salesOrder.update, purchaseOrder.create, purchaseOrder.update, vendor.create, vendor.upsert, vendor.update.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.create as body
account.upsert as body
account.update as body
contact.create as body
contact.upsert as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.create as body
lead.upsert as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

Last_Name
Optional. Text. Contacts/Leads Last_Name. Wired to data[0].Last_Name. Required on contact/lead create/upsert.
Allowed values: text. Leave it empty to omit it.
Required when the operation is contact.create, contact.upsert, lead.create, or lead.upsert.
Also sent on:
account.create as body
account.upsert as body
account.update as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

First_Name
Optional. Text. First_Name. Wired to data[0].First_Name.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.create as body
account.upsert as body
account.update as body
contact.create as body
contact.upsert as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.create as body
lead.upsert as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

Email
Optional. Text. Wired to data[0].Email. Example: ada@example.com.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.create as body
account.upsert as body
account.update as body
contact.create as body
contact.upsert as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.create as body
lead.upsert as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

Phone
Optional. Text. Wired to data[0].Phone.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.create as body
account.upsert as body
account.update as body
contact.create as body
contact.upsert as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.create as body
lead.upsert as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

Account_Name
Optional. Text. Accounts Account_Name. Wired to data[0].Account_Name. Required on account create/upsert.
Allowed values: text. Leave it empty to omit it.
Required when the operation is account.create or account.upsert.
Also sent on:
account.update as body
contact.create as body
contact.upsert as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.create as body
lead.upsert as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

Description
Optional. Text. Description. Wired to data[0].Description.
Allowed values: text. Leave it empty to omit it.
Also sent on:
account.create as body
account.upsert as body
account.update as body
contact.create as body
contact.upsert as body
contact.update as body
deal.create as body
deal.upsert as body
deal.update as body
lead.create as body
lead.upsert as body
lead.update as body
product.create as body
product.upsert as body
product.update as body
invoice.create as body
invoice.upsert as body
invoice.update as body
quote.create as body
quote.update as body
salesOrder.create as body
salesOrder.update as body
purchaseOrder.create as body
purchaseOrder.update as body
vendor.create as body
vendor.upsert as body
vendor.update as body

Quoted_Items
Optional. An object. Mandatory Quote line-item subform for quote.create. Array of line items. Example: [{"Product_Name":"P1","Quantity":1}].
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is quote.create.
Also sent on quote.update as body.

Invoiced_Items
Optional. An object. Mandatory Invoice line-item subform for invoice.create.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is invoice.create.
Also sent on invoice.update as body.

Ordered_Items
Optional. An object. Mandatory Sales Order line-item subform for salesOrder.create.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is salesOrder.create.
Also sent on salesOrder.update as body.

Purchased_Items
Optional. An object. Mandatory Purchase Order line-item subform for purchaseOrder.create.
Allowed values: an object. Leave it empty when you are not setting it.
Stored default: an empty list.
Required when the operation is purchaseOrder.create.
Also sent on purchaseOrder.update as body.

Pipeline
Optional. Text. Deal pipeline name/id for deal.create when pipelines enabled.
Allowed values: text. Leave it empty to omit it.
Also sent on deal.create as body, deal.upsert as body, deal.update as body.

Output port: output

This port is required. You receive one object when the call succeeds.
Success: status=ok, http_status, data (provider JSON).
Inbound webhook events (:listen) emit normalized event data on output.

status
Returned when the call succeeds. Text. The node passes this value through.
Allowed values: ok' on HTTP 2xx.

http_status
Returned when the call succeeds. A number. Upstream status code.
Allowed values: a number.

data
Returned when the call succeeds. An object. Provider JSON. May contain PII, never log values.
Allowed values: an object.

Settings

Operation
Required. A choice. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values:
account.create (Account Create)
account.upsert (Account Upsert)
account.get (Account Get)
account.list (Account List)
account.update (Account Update)
account.delete (Account Delete)
contact.create (Contact Create)
contact.upsert (Contact Upsert)
contact.get (Contact Get)
contact.list (Contact List)
contact.update (Contact Update)
contact.delete (Contact Delete)
deal.create (Deal Create)
deal.upsert (Deal Upsert)
deal.get (Deal Get)
deal.list (Deal List)
deal.update (Deal Update)
deal.delete (Deal Delete)
lead.create (Lead Create)
lead.upsert (Lead Upsert)
lead.get (Lead Get)
lead.list (Lead List)
lead.update (Lead Update)
lead.delete (Lead Delete)
lead.fields (Lead Fields)
product.create (Product Create)
product.upsert (Product Upsert)
product.get (Product Get)
product.list (Product List)
product.update (Product Update)
product.delete (Product Delete)
invoice.create (Invoice Create)
invoice.upsert (Invoice Upsert)
invoice.get (Invoice Get)
invoice.list (Invoice List)
invoice.update (Invoice Update)
invoice.delete (Invoice Delete)
quote.create (Quote Create)
quote.get (Quote Get)
quote.list (Quote List)
quote.update (Quote Update)
quote.delete (Quote Delete)
salesOrder.create (SalesOrder Create)
salesOrder.get (SalesOrder Get)
salesOrder.list (SalesOrder List)
salesOrder.update (SalesOrder Update)
salesOrder.delete (SalesOrder Delete)
purchaseOrder.create (PurchaseOrder Create)
purchaseOrder.get (PurchaseOrder Get)
purchaseOrder.list (PurchaseOrder List)
purchaseOrder.update (PurchaseOrder Update)
purchaseOrder.delete (PurchaseOrder Delete)
vendor.create (Vendor Create)
vendor.upsert (Vendor Upsert)
vendor.get (Vendor Get)
vendor.list (Vendor List)
vendor.update (Vendor Update)
vendor.delete (Vendor Delete)
trigger.listen (Listen (Incoming))
Default: contact.list.
Choosing trigger.listen waits for an incoming webhook and does not use the input port.

Access token
Required. Secret text. Zoho OAuth 2 access token (StudioQuack secret). Sent as Authorization: Zoho-oauthtoken {token}. Refresh outside this node (~1h). Never log or place on INPUT.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

API host
Required. Text. Hostname only (no scheme), from the token api_domain. US www.zohoapis.com. EU www.zohoapis.eu. IN www.zohoapis.in.
Allowed values: text, unless the description above names a tighter set.
Default: www.zohoapis.com.

Page
Optional. A number. List page.
Allowed values: a number.
Default: empty.

Per Page
Optional. A number. List page size (Zoho max 200).
Allowed values: a number.
Default: empty.

Sort By
Optional. Text. List sort field.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Ids
Optional. Text. Comma-separated record ids filter.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Sort Order
Optional. Text. asc or desc.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Fields
Optional. Text. Comma-separated API field names for list/get.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Cvid
Optional. Text. Custom view id for list.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

ID
Optional. Text. Record id for get/update/delete.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Account Name
Optional. Text. Accounts Account_Name. Wired to data[0].Account_Name. Required on account create/upsert.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Email
Optional. Text. Wired to data[0].Email. Example: ada@example.com.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Phone
Optional. Text. Wired to data[0].Phone.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Trigger
Optional. Text. Request-body parameter trigger for operations: account.create, account.upsert, account.update, contact.create, contact.upsert, contact.update, deal.create, deal.upsert, deal.update, lead.create, lead.upsert, lead.update, product.create, product.upsert, product.update, invoice.create, invoice.upsert, invoice.update, quote.create, quote.update, salesOrder.create, salesOrder.update, purchaseOrder.create, purchaseOrder.update, vendor.create, vendor.upsert, vendor.update.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

First Name
Optional. Text. First_Name. Wired to data[0].First_Name.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Description
Optional. Text. Description. Wired to data[0].Description.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Duplicate Check Fields
Optional. An object. upsert duplicate-check field names as documented.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Last Name
Optional. Text. Contacts/Leads Last_Name. Wired to data[0].Last_Name. Required on contact/lead create/upsert.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Data
Optional. An object. One Zoho record object escape hatch merged into data[0] on create/upsert/update. Named Last_Name/Email/Company/ and similar values win. Custom module fields stay here. Example: {"Last_Name":"Ada","Email":"ada@example.com","Custom_Field":"x"}.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Module
Optional. Text. lead.fields: Zoho module API name. Example: Leads.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Quoted Items
Optional. An object. Mandatory Quote line-item subform for quote.create. Array of line items. Example: [{"Product_Name":"P1","Quantity":1}].
Allowed values: text, unless the description above names a tighter set.
Default: [].

Invoiced Items
Optional. An object. Mandatory Invoice line-item subform for invoice.create.
Allowed values: text, unless the description above names a tighter set.
Default: [].

Ordered Items
Optional. An object. Mandatory Sales Order line-item subform for salesOrder.create.
Allowed values: text, unless the description above names a tighter set.
Default: [].

Purchased Items
Optional. An object. Mandatory Purchase Order line-item subform for purchaseOrder.create.
Allowed values: text, unless the description above names a tighter set.
Default: [].

Pipeline
Optional. Text. Deal pipeline name/id for deal.create when pipelines enabled.
Allowed values: text, unless the description above names a tighter set.
Default: empty.

Timeout (seconds)
Optional. A number. Stored name: timeout_seconds. Per-request HTTP timeout. Positive number; <=0 → 25. Keep below the daemon invoke budget.
Allowed values: a number.
Default: 25.

Webhook Key
Optional. A webhook key. The webhook key that routes an incoming call to this node. Set it when you choose a listen operation. The input port is not used for that call.
Allowed values: a webhook key from this environment.
Default: empty.

Notification Channel Token
Optional. Secret text. Stored name: webhook_secret. Provider webhook secret verified in constant time against inbound header X-Zoho-Webhook-Token. Never logged.
Allowed values: the secret from the vendor. It is not shown again after you save it.
Default: empty.

Webhook Auth Header Name
Optional. Text. Stored name: webhook_header_name. HTTP header name carrying the provider webhook secret (default: X-Zoho-Webhook-Token).
Allowed values: text, unless the description above names a tighter set.
Default: X-Zoho-Webhook-Token.

When the call fails

A successful call fills the output port. A failed call raises an error instead of that success object.
INVALID_INPUT means a required field is missing or a value is not one of the allowed values, AUTH_FAILED means the secret or the login was rejected, RATE_LIMITED means the vendor asked you to wait, a name that starts with HTTP_ and a status code means the vendor returned that status, or REQUEST_FAILED means the call did not finish.
The error text should not include the token, the password, or other secrets.
Check the operation, the fields that operation requires, the ids, and the timeout. A 401 or 403 usually means the credential is missing, expired, or not allowed. A 404 usually means an id was not found. A 429 means the vendor is limiting you.
