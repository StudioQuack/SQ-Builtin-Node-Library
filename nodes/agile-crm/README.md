Agile CRM

What this node is for

Agile CRM, contacts, companies, deals. Official Agile CRM REST at https://{domain}.agilecrm.com/dev/api. HTTP Basic (email + rest_api_key).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The settings email and rest_api_key are sent as HTTP Basic authentication. Contacts vs companies share /api/contacts distinguished by type PERSON vs COMPANY. No public webhook subscribe API. Customer owns the Agile CRM domain. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

contact.create
Contact.create. Method POST. Path {domain}.agilecrm.com/dev/api/contacts. The call requires first_name. Body fields: type, first_name, last_name, email, properties, tags, lead_score, and star_value. The body is sent as application/json.

contact.get
Contact.get. Method GET. Path {domain}.agilecrm.com/dev/api/contacts/{id}. The call requires id.

contact.list
Contact.list. Method GET. Path {domain}.agilecrm.com/dev/api/contacts. Query fields: page_size and cursor.

contact.update
Contact.update. Method PUT. Path {domain}.agilecrm.com/dev/api/contacts/edit-properties. The call requires id. Body fields: id, properties, and tags. The body is sent as application/json.

contact.delete
Contact.delete. Method DELETE. Path {domain}.agilecrm.com/dev/api/contacts/{id}. The call requires id.

company.create
Company.create. Method POST. Path {domain}.agilecrm.com/dev/api/contacts. The call requires type. Body fields: type, properties, and star_value. The body is sent as application/json.

company.get
Company.get. Method GET. Path {domain}.agilecrm.com/dev/api/contacts/{id}. The call requires id.

company.list
Company.list. Method POST. Path {domain}.agilecrm.com/dev/api/contacts/companies/list. Body fields: page_size, cursor, and global_sort_key. The body is sent as application/x-www-form-urlencoded.

company.update
Company.update. Method PUT. Path {domain}.agilecrm.com/dev/api/contacts/edit-properties. The call requires id. Body fields: id and properties. The body is sent as application/json.

company.delete
Company.delete. Method DELETE. Path {domain}.agilecrm.com/dev/api/contacts/{id}. The call requires id.

deal.create
Deal.create. Method POST. Path {domain}.agilecrm.com/dev/api/opportunity. The call requires name. Body fields: name, contact_ids, milestone, expected_value, probability, close_date, pipeline_id, and owner_id. The body is sent as application/json.

deal.get
Deal.get. Method GET. Path {domain}.agilecrm.com/dev/api/opportunity/{id}. The call requires id.

deal.list
Deal.list. Method GET. Path {domain}.agilecrm.com/dev/api/opportunity. Query fields: page_size and cursor.

deal.update
Deal.update. Method PUT. Path {domain}.agilecrm.com/dev/api/opportunity/partial-update. The call requires id. Body fields: id, name, milestone, expected_value, probability, close_date, contact_ids, pipeline_id, and owner_id. The body is sent as application/json.

deal.delete
Deal.delete. Method DELETE. Path {domain}.agilecrm.com/dev/api/opportunity/{id}. The call requires id.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here. Set operation to override config.

operation
When this is not empty, it overrides the setting. Accepted catalog verb.
Optional.
Allowed values: contact.create, contact.get, contact.list, contact.update, contact.delete, company.create, company.get, company.list, company.update, company.delete, deal.create, deal.get, deal.list, deal.update, or deal.delete. Default is contact.create.

first_name
Contact first name for contact.create. Example: Ada.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

type
PERSON for contacts or COMPANY for company ops. Company create/update must send COMPANY.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

last_name
Contact last name for contact.create. Example: Lovelace.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

email
Contact email for contact.create. Example: ada@example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

properties
Agile CRM properties array [{name, type: SYSTEM, CUSTOM, subtype, value}] for contact/company create/update. Example: [{"name":"email","value":"ada@example.com","type":"SYSTEM"}].
Optional.
Allowed values: an object. Default is an empty object.

tags
Tag names for contact.create/update. JSON array of strings.
Optional.
Allowed values: a list. Default is an empty list.

lead_score
Lead score integer for contact.create.
Optional.
Allowed values: a number. Default is 0.

star_value
Star value 1 to 5 for contact.create / company.create.
Optional.
Allowed values: a number. Default is 0.

id
Contact, company, or deal id.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

page_size
Per-operation field page_size. Omit when unused. Never put secrets here.
Optional.
Allowed values: a number. Default is 0.

cursor
Per-operation field cursor. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

global_sort_key
Per-operation field global_sort_key. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

name
Per-operation field name. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

contact_ids
Per-operation field contact_ids. Omit when unused. Never put secrets here.
Optional.
Allowed values: a list. Default is an empty list.

milestone
Per-operation field milestone. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

pipeline_id
Track (pipeline) id of the deal on deal.create / deal.update; Agile CRM lists it as mandatory and milestone must belong to this track. Numeric id from Admin Settings > Deals > Tracks. Example: 5730082031140864.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

owner_id
Id of the Agile CRM domain user who owns the deal on deal.create / deal.update (listed as mandatory by Agile CRM). Example: 6263975862861824.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

expected_value
Per-operation field expected_value. Omit when unused. Never put secrets here.
Optional.
Allowed values: a number. Default is 0.

probability
Per-operation field probability. Omit when unused. Never put secrets here.
Optional.
Allowed values: a number. Default is 0.

close_date
Per-operation field close_date. Omit when unused. Never put secrets here.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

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
Default operation when input.operation is blank. Accepted values: contact.create, contact.get, contact.list, contact.update, contact.delete, company.create, company.get, company.list, company.update, company.delete, deal.create, deal.get, deal.list, deal.update, deal.delete.
Required.
Allowed values: contact.create, contact.get, contact.list, contact.update, contact.delete, company.create, company.get, company.list, company.update, company.delete, deal.create, deal.get, deal.list, deal.update, or deal.delete. Default is contact.create.

domain
Subdomain label only (acme to https://acme.agilecrm.com). No scheme, no path. Shared production suffix is agilecrm.com.
Required.
Allowed values: any text.

email
Agile user email (Basic username). Never log.
Required.
Allowed values: the secret value.

Rest Api Key
REST client API key (Basic password). Never log.
Required.
Allowed values: the secret value.

Timeout Seconds
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
