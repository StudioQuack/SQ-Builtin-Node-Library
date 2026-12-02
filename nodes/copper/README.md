COPPER

What this node is for

Copper Developer API v1 via this node. API-key auth uses headers X-PW-AccessToken, X-PW-UserEmail, and X-PW-Application: developer_api (https://developer.copper.com/introduction/requests.html).

How it works

Use it for Copper Developer API v1. people, companies, pipeline. Calls go to https://api.copper.com/developer_api/v1. The node sends the header X-PW-AccessToken set to the access_token setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation. This node has 33 calls. The names are listed on the Operation setting. Each field below says which calls use it. trigger.listen does not call the service. It waits for a workflow message on a message start, catch, or boundary event. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets here.

operation
Overrides config operation when non-blank. EXACT: company.create, company.get, company.list, company.update, company.delete, person.create, person.get, person.list, person.update, person.delete, lead.create, lead.get, lead.list, lead.update, lead.delete, opportunity.create, opportunity.get, opportunity.list, opportunity.update, opportunity.delete, project.create, project.get, project.list, project.update, project.delete, task.create, task.get, task.list, task.update, task.delete, customerSource.list, user.list, trigger.listen.
Optional.
Allowed values: text.

id
Copper numeric id for get/update/delete.
Optional on the form. Required for company.get, company.update, company.delete, person.get, person.update, person.delete, and 12 more.
Allowed values: a number.

name
Display name (required on most creates).
Optional.
Also sent on company.create, company.list, company.update, person.create, person.list, person.update, and 12 more.
Allowed values: text.

emails
[{email, category}]. Unique per person. Minimize.
Optional.
Also sent on person.create, person.list, person.update, lead.create, and lead.update.
Allowed values: an object.

email_domain
Company unique domain key.
Optional.
Also sent on company.create and company.update.
Allowed values: text.

phone_numbers
[{number, category}]. Minimize.
Optional.
Also sent on company.create, company.update, person.create, person.update, lead.create, and lead.update.
Allowed values: an object.

address
street/city/state/postal_code/country. Minimize.
Optional.
Also sent on company.create, company.update, person.create, person.update, lead.create, and lead.update.
Allowed values: an object.

assignee_id
Owner user id.
Optional.
Also sent on company.create, company.update, person.create, person.update, lead.create, lead.update, and 6 more.
Allowed values: a number.

company_id
Related company for a person.
Optional.
Also sent on person.create, person.update, and opportunity.create.
Allowed values: a number.

pipeline_id
Opportunity pipeline.
Optional.
Also sent on opportunity.create and opportunity.update.
Allowed values: a number.

pipeline_stage_id
Opportunity stage.
Optional.
Also sent on opportunity.create and opportunity.update.
Allowed values: a number.

monetary_value
Opportunity amount.
Optional.
Also sent on opportunity.create and opportunity.update.
Allowed values: a number.

due_date
Task due date (Unix timestamp).
Optional.
Also sent on task.create and task.update.
Allowed values: a number.

page_size
Search page size (Copper typical max 200).
Optional.
Also sent on company.list, person.list, lead.list, opportunity.list, project.list, task.list, and user.list.
Allowed values: a number.

page_number
Search page.
Optional.
Also sent on company.list, person.list, lead.list, opportunity.list, project.list, task.list, and user.list.
Allowed values: a number.

sort_by
Search sort field.
Optional.
Also sent on company.list, person.list, lead.list, opportunity.list, project.list, and task.list.
Allowed values: text.

sort_direction
asc, desc.
Optional.
Also sent on company.list, person.list, lead.list, opportunity.list, project.list, and task.list.
Allowed values: text.

custom_fields
[{custom_field_definition_id, value}]. No government ids.
Optional.
Also sent on company.create, company.update, person.create, person.update, lead.create, lead.update, and 6 more.
Allowed values: an object.

tags
Tag string array.
Optional.
Also sent on company.create, company.list, company.update, person.create, person.list, person.update, and 7 more.
Allowed values: an object.

details
details goes in the request body for company.create, company.update, person.create, person.update, lead.create, lead.update, opportunity.create, opportunity.update, project.create, project.update, task.create, task.update.
Optional.
Also sent on company.create, company.update, person.create, person.update, lead.create, lead.update, and 6 more.
Allowed values: text.

assignee_ids
assignee_ids goes in the request body for company.list, person.list, lead.list, opportunity.list, project.list, task.list.
Optional.
Also sent on company.list, person.list, lead.list, opportunity.list, project.list, and task.list.
Allowed values: a list.

customer_source_id
customer_source_id goes in the request body for lead.create.
Optional.
Also sent on lead.create.
Allowed values: text.

primary_contact_id
primary_contact_id goes in the request body for opportunity.create.
Optional.
Also sent on opportunity.create.
Allowed values: text.

pipeline_ids
pipeline_ids goes in the request body for opportunity.list.
Optional.
Also sent on opportunity.list.
Allowed values: a list.

priority
priority goes in the request body for task.create, task.update.
Optional.
Also sent on task.create and task.update.
Allowed values: a number.

status
status goes in the request body for task.create, task.update.
Optional.
Also sent on task.create and task.update.
Allowed values: text.

related_resource
related_resource goes in the request body for task.create.
Optional.
Also sent on task.create.
Allowed values: text.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data. Inbound webhook events (:listen) emit normalized event data on output.

status
Exact 'ok' on HTTP 2xx.
Optional.
Also sent on task.create and task.update.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. Log ids only. bodies may contain PII.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. EXACT: company.create, company.get, company.list, company.update, company.delete, person.create, person.get, person.list, person.update, person.delete, lead.create, lead.get, lead.list, lead.update, lead.delete, opportunity.create, opportunity.get, opportunity.list, opportunity.update, opportunity.delete, project.create, project.get, project.list, project.update, project.delete, task.create, task.get, task.list, task.update, task.delete, customerSource.list, user.list, trigger.listen.
Required.
Default: person.get.
Allowed values: company.create:Company Create, company.get:Company Get, company.list:Company List, company.update:Company Update, company.delete:Company Delete, person.create:Person Create, person.get:Person Get, person.list:Person List, person.update:Person Update, person.delete:Person Delete, lead.create:Lead Create, lead.get:Lead Get, lead.list:Lead List, lead.update:Lead Update, lead.delete:Lead Delete, opportunity.create:Opportunity Create, opportunity.get:Opportunity Get, opportunity.list:Opportunity List, opportunity.update:Opportunity Update, opportunity.delete:Opportunity Delete, project.create:Project Create, project.get:Project Get, project.list:Project List, project.update:Project Update, project.delete:Project Delete, task.create:Task Create, task.get:Task Get, task.list:Task List, task.update:Task Update, task.delete:Task Delete, customerSource.list:CustomerSource List, user.list:User List, trigger.listen:Listen (Incoming):listen.

Access Token
Copper API key sent as X-PW-AccessToken (StudioQuack secret). Never log or place on INPUT. System settings to API Keys.
Required.
Allowed values: a secret value. It is never logged.

User Email
Email of the token owner, sent as X-PW-UserEmail (required with API-key auth). Example: 'owner@example.com'.
Required.
Allowed values: text.

Timeout (seconds)
Per-request HTTP timeout. Positive number; 0 or less to 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

Webhook Key
A setting for this node.
Optional.
Allowed values: text.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later. The message operation does not use HTTP, so an HTTP status does not apply to it.
