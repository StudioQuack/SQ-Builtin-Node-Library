AGILE CRM

What this node is for

Official Agile CRM REST at https://{domain}.agilecrm.com/dev/api. HTTP Basic (email +
rest_api_key). Contacts vs companies share /api/contacts distinguished by type PERSON vs
COMPANY.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node uses HTTP basic authentication. The username is the Email. The password is the Rest Api
Key.

Calls go to https://.

Timeout Seconds limits how long the node waits. A blank or non-positive value uses 25
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

Agile CRM documents an HTTPS API on your account subdomain. Sign-in is basic
authentication, with the account email as the username and the API key as the password.
This node sends those two settings that way.

Operations

contact.create
Create type=PERSON. The node calls POST https:/{domain}.agilecrm.com/dev/api/contacts.
Text in braces is filled from the setting or the input field with that name. Required:
first_name. The body also includes type, last_name, email, properties, tags, lead_score,
and star_value when those values are set. The body is JSON.

contact.get
Fetch one contact. The node calls GET
https:/{domain}.agilecrm.com/dev/api/contacts/{id}. Text in braces is filled from the
setting or the input field with that name. Required: id.

contact.list
Page contacts (page_size, cursor). The node calls GET
https:/{domain}.agilecrm.com/dev/api/contacts. Text in braces is filled from the setting
or the input field with that name. The query string includes page_size and cursor.

contact.update
Partial property update by id. The node calls PUT
https:/{domain}.agilecrm.com/dev/api/contacts/edit-properties. Text in braces is filled
from the setting or the input field with that name. Required: id. The body also includes
properties and tags when those values are set. The body is JSON.

contact.delete
Delete contact. The node calls DELETE
https:/{domain}.agilecrm.com/dev/api/contacts/{id}. Text in braces is filled from the
setting or the input field with that name. Required: id.

company.create
Create type=COMPANY. The node calls POST https:/{domain}.agilecrm.com/dev/api/contacts.
Text in braces is filled from the setting or the input field with that name. Required:
type. The body also includes properties and star_value when those values are set. The
body is JSON.

company.get
Fetch company. The node calls GET https:/{domain}.agilecrm.com/dev/api/contacts/{id}.
Text in braces is filled from the setting or the input field with that name. Required:
id.

company.list
List companies (application/x-www-form-urlencoded page_size, cursor, global_sort_key).
The node calls POST https:/{domain}.agilecrm.com/dev/api/contacts/companies/list. Text
in braces is filled from the setting or the input field with that name. The body also
includes page_size, cursor, and global_sort_key when those values are set. The body is
form fields.

company.update
Partial update type=COMPANY. The node calls PUT
https:/{domain}.agilecrm.com/dev/api/contacts/edit-properties. Text in braces is filled
from the setting or the input field with that name. Required: id. The body also includes
properties when those values are set. The body is JSON.

company.delete
Delete company. The node calls DELETE
https:/{domain}.agilecrm.com/dev/api/contacts/{id}. Text in braces is filled from the
setting or the input field with that name. Required: id.

deal.create
Create a deal. The node calls POST https:/{domain}.agilecrm.com/dev/api/opportunity.
Text in braces is filled from the setting or the input field with that name. Required:
name. The body also includes contact_ids, milestone, expected_value, probability,
close_date, pipeline_id, and owner_id when those values are set. The body is JSON.

deal.get
Fetch one deal. The node calls GET
https:/{domain}.agilecrm.com/dev/api/opportunity/{id}. Text in braces is filled from the
setting or the input field with that name. Required: id.

deal.list
Page deals (page_size, cursor). The node calls GET
https:/{domain}.agilecrm.com/dev/api/opportunity. Text in braces is filled from the
setting or the input field with that name. The query string includes page_size and
cursor.

deal.update
Partial deal update. The node calls PUT
https:/{domain}.agilecrm.com/dev/api/opportunity/partial-update. Text in braces is
filled from the setting or the input field with that name. Required: id. The body also
includes name, milestone, expected_value, probability, close_date, contact_ids,
pipeline_id, and owner_id when those values are set. The body is JSON.

deal.delete
Delete deal. The node calls DELETE
https:/{domain}.agilecrm.com/dev/api/opportunity/{id}. Text in braces is filled from the
setting or the input field with that name. Required: id.

Input port: input

This port is required. Send one object.
Per-operation fields. Do not put secrets here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: contact.create, contact.get, contact.list, contact.update,
contact.delete, company.create, company.get, company.list, company.update,
company.delete, deal.create, deal.get, deal.list, deal.update, deal.delete. Default is
contact.create.

first_name
Contact first name for contact.create. Example: Ada. Required for contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

type
PERSON for contacts or COMPANY for company ops. Company create/update must send COMPANY.
Required for company.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

last_name
Contact last name for contact.create. Example: Lovelace. Used when the operation is
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

email
Contact email for contact.create. Example: ada@example.com. Used when the operation is
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

properties
Agile CRM properties array [{name, type: SYSTEM, CUSTOM, subtype, value}] for
contact/company create/update. Example: [{"name":"email", "value":"ada@example.com",
"type":"SYSTEM"}]. Used when the operation is contact.create, contact.update,
company.create, and company.update.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

tags
Tag names for contact.create/update. JSON array of strings. Used when the operation is
contact.create and contact.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

lead_score
Lead score integer for contact.create. Used when the operation is contact.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

star_value
Star value 1, 5 for contact.create and company.create. Used when the operation is
contact.create and company.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

id
Contact, company, or deal id. Contact/company id. Id in the edit-properties body. Deal
id. Agile id. Required for contact.get, contact.update, contact.delete, company.get,
company.update, company.delete, deal.get, deal.update, and deal.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

page_size
Per-operation field page_size. Never put secrets here. Used when the operation is
contact.list, company.list, and deal.list.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

cursor
Per-operation field cursor. Never put secrets here. Used when the operation is
contact.list, company.list, and deal.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

global_sort_key
Per-operation field global_sort_key. Never put secrets here. Used when the operation is
company.list.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

name
Per-operation field name. Never put secrets here. Required for deal.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

contact_ids
Per-operation field contact_ids. Never put secrets here. Used when the operation is
deal.create and deal.update.
Optional. The value is a list.
Allowed values: a list. Leave it empty to omit it.

milestone
Per-operation field milestone. Never put secrets here. Used when the operation is
deal.create and deal.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

pipeline_id
Track (pipeline) id of the deal on deal.create and deal.update; Agile CRM lists it as
mandatory and milestone must belong to this track. Numeric id from Admin Settings >
Deals > Tracks. Example: 5730082031140864. Used when the operation is deal.create and
deal.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

owner_id
Id of the Agile CRM domain user who owns the deal on deal.create and deal.update (listed
as mandatory by Agile CRM). Example: 6263975862861824. Used when the operation is
deal.create and deal.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

expected_value
Per-operation field expected_value. Never put secrets here. Used when the operation is
deal.create and deal.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

probability
Per-operation field probability. Never put secrets here. Used when the operation is
deal.create and deal.update.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

close_date
Per-operation field close_date. Never put secrets here. Used when the operation is
deal.create and deal.update.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON).

status
HTTP status.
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
Default operation when input.operation is blank.
Required. The value is one of the listed choices.
Allowed values: contact.create, contact.get, contact.list, contact.update,
contact.delete, company.create, company.get, company.list, company.update,
company.delete, deal.create, deal.get, deal.list, deal.update, deal.delete. Default is
contact.create.

Domain
Subdomain label only (acme to https://acme.agilecrm.com). No scheme, no path. Shared
production suffix is agilecrm.com.
Required. The value is text.
Allowed values: text. There is no default.

Email
Agile user email (Basic username). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Rest Api Key
Stored as rest_api_key. REST client API key (Basic password). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout Seconds
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; <=0 to 25.
Optional. The value is a number.
Allowed values: a number. Default is 25.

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
