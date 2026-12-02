Salesforce

What this node is for

Official Salesforce REST API v67.0. Create/update send named sObject fields (Name, LastName, Company, StageName, …). CustomObject. Merge INPUT fields at the JSON root. Bearer access_token minted outside this node. Never log access_token or VersionData/Body. Inbound webhooks: selecting the :listen operation (trigger.listen) via webhook_key (the webhook key) blocks the canvas INPUT port and compiles as a webhook-triggered Message Start (or binds to any Activity's MESSAGE Boundary Event).

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://{instance_url}/services/data/v67.0. The node sends the access_token setting as a bearer token in the Authorization header.

Salesforce documents sObject create, read, update, and delete with a bearer token under /services/data. This node calls version 67.0.

Operations

account.create

Sends POST to /sobjects/Account. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

account.upsert

Sends PATCH to /sobjects/Account/{external_id_field}/{external_id}. Required input: external_id_field, external_id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

account.get

Sends GET to /sobjects/Account/{id}. Required input: id.

account.list

Sends GET to /query. Query fields: q.

account.update

Sends PATCH to /sobjects/Account/{id}. Required input: id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

account.delete

Sends DELETE to /sobjects/Account/{id}. Required input: id.

account.addNote

Sends POST to /sobjects/Note. Required input: ParentId, Title, Body. Body fields: ParentId, Title, Body.

account.metadata

Sends GET to /sobjects/Account/describe.

contact.create

Sends POST to /sobjects/Contact. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

contact.upsert

Sends PATCH to /sobjects/Contact/{external_id_field}/{external_id}. Required input: external_id_field, external_id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

contact.get

Sends GET to /sobjects/Contact/{id}. Required input: id.

contact.list

Sends GET to /query. Query fields: q.

contact.update

Sends PATCH to /sobjects/Contact/{id}. Required input: id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

contact.delete

Sends DELETE to /sobjects/Contact/{id}. Required input: id.

contact.addNote

Sends POST to /sobjects/Note. Required input: ParentId, Title, Body. Body fields: ParentId, Title, Body.

contact.addToCampaign

Sends POST to /sobjects/CampaignMember. Required input: CampaignId. Body fields: ContactId, CampaignId, Status.

lead.create

Sends POST to /sobjects/Lead. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

lead.upsert

Sends PATCH to /sobjects/Lead/{external_id_field}/{external_id}. Required input: external_id_field, external_id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

lead.get

Sends GET to /sobjects/Lead/{id}. Required input: id.

lead.list

Sends GET to /query. Query fields: q.

lead.update

Sends PATCH to /sobjects/Lead/{id}. Required input: id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

lead.delete

Sends DELETE to /sobjects/Lead/{id}. Required input: id.

lead.addNote

Sends POST to /sobjects/Note. Required input: ParentId, Title, Body. Body fields: ParentId, Title, Body.

lead.addToCampaign

Sends POST to /sobjects/CampaignMember. Required input: CampaignId. Body fields: LeadId, CampaignId, Status.

opportunity.create

Sends POST to /sobjects/Opportunity. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

opportunity.upsert

Sends PATCH to /sobjects/Opportunity/{external_id_field}/{external_id}. Required input: external_id_field, external_id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

opportunity.get

Sends GET to /sobjects/Opportunity/{id}. Required input: id.

opportunity.list

Sends GET to /query. Query fields: q.

opportunity.update

Sends PATCH to /sobjects/Opportunity/{id}. Required input: id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

opportunity.delete

Sends DELETE to /sobjects/Opportunity/{id}. Required input: id.

opportunity.addNote

Sends POST to /sobjects/Note. Required input: ParentId, Title, Body. Body fields: ParentId, Title, Body.

case.create

Sends POST to /sobjects/Case. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

case.get

Sends GET to /sobjects/Case/{id}. Required input: id.

case.list

Sends GET to /query. Query fields: q.

case.update

Sends PATCH to /sobjects/Case/{id}. Required input: id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

case.delete

Sends DELETE to /sobjects/Case/{id}. Required input: id.

case.addComment

Sends POST to /sobjects/CaseComment. Required input: ParentId, CommentBody. Body fields: ParentId, CommentBody.

task.create

Sends POST to /sobjects/Task. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

task.get

Sends GET to /sobjects/Task/{id}. Required input: id.

task.list

Sends GET to /query. Query fields: q.

task.update

Sends PATCH to /sobjects/Task/{id}. Required input: id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

task.delete

Sends DELETE to /sobjects/Task/{id}. Required input: id.

attachment.create

Sends POST to /sobjects/Attachment. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

attachment.get

Sends GET to /sobjects/Attachment/{id}. Required input: id.

attachment.list

Sends GET to /query. Query fields: q.

attachment.update

Sends PATCH to /sobjects/Attachment/{id}. Required input: id. Body fields: Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body, ContentType, VersionData.

attachment.delete

Sends DELETE to /sobjects/Attachment/{id}. Required input: id.

customObject.create

Sends POST to /sobjects/{sobject}. Required input: sobject, fields. Body fields: fields. Body format: application/json.

customObject.upsert

Sends PATCH to /sobjects/{sobject}/{external_id_field}/{external_id}. Required input: sobject, external_id_field, external_id, fields. Body fields: fields. Body format: application/json.

customObject.get

Sends GET to /sobjects/{sobject}/{id}. Required input: sobject, id.

customObject.list

Sends GET to /query. Query fields: q.

customObject.update

Sends PATCH to /sobjects/{sobject}/{id}. Required input: sobject, id, fields. Body fields: fields. Body format: application/json.

customObject.delete

Sends DELETE to /sobjects/{sobject}/{id}. Required input: sobject, id.

document.upload

Sends POST to /sobjects/ContentVersion. Required input: Title, VersionData, PathOnClient. Body fields: Title, PathOnClient, FirstPublishLocationId, ContentLocation, VersionData.

flow.list

Sends GET to /actions/custom/flow.

flow.invoke

Sends POST to /actions/custom/flow/{api_name}. Required input: api_name. Body fields: inputs.

search.soql

Sends GET to /query. Required input: q. Query fields: q.

user.get

Sends GET to /sobjects/User/{id}. Required input: id.

user.list

Sends GET to /query. Query fields: q.

trigger.listen

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets (access_token) here. Example: {"operation":"account.get"}.

operation
Overrides config operation when non-blank. trigger.listen (:listen role) is configured on the node via webhook_key (the webhook key) for inbound webhooks (blocks the canvas INPUT port).
Optional.
Allowed values: account.create, account.upsert, account.get, account.list, account.update, account.delete, account.addNote, account.metadata, contact.create, contact.upsert, contact.get, contact.list, contact.update, contact.delete, contact.addNote, contact.addToCampaign, lead.create, lead.upsert, lead.get, lead.list, lead.update, lead.delete, lead.addNote, lead.addToCampaign, opportunity.create, opportunity.upsert, opportunity.get, opportunity.list, opportunity.update, opportunity.delete, opportunity.addNote, case.create, case.get, case.list, case.update, case.delete, case.addComment, task.create, task.get, or task.list.

id
Salesforce Id for get/update/delete and CampaignMember/CaseComment parent.
Optional.
Allowed values: text.

external_id_field
External Id field API name for upsert.
Optional.
Allowed values: text.

external_id
External Id match value for upsert.
Optional.
Allowed values: text.

q
Full SOQL for.list and search.soql. GET /query?q=. Cap 16000 chars. Reject DML. Minimize SELECT.
Optional.
Allowed values: text.

sobject
API name for customObject. (e.g. MyThing__c).
Optional.
Allowed values: text.

ParentId
Note.ParentId or CaseComment.ParentId. Required for.addNote and case.addComment.
Optional.
Allowed values: text.

Title
Job title (Contact/Lead) or ContentVersion/Note Title (document.upload / addNote).
Optional.
Allowed values: text.

Body
Note.Body (addNote) or Attachment.Body (base64) on attachment.create. Do not log.
Optional.
Allowed values: text.

ContactId
CampaignMember.ContactId for contact.addToCampaign.
Optional.
Allowed values: text.

LeadId
CampaignMember.LeadId for lead.addToCampaign.
Optional.
Allowed values: text.

CampaignId
CampaignMember.CampaignId. Required for contact.addToCampaign / lead.addToCampaign.
Optional.
Allowed values: text.

Status
Status picklist on Lead/Case/Task/CampaignMember. Org-defined values, e.g. Open or Working or Closed.
Optional.
Allowed values: text.

CommentBody
CaseComment.CommentBody. Required for case.addComment.
Optional.
Allowed values: text.

PathOnClient
ContentVersion.PathOnClient filename for document.upload.
Optional.
Allowed values: text.

FirstPublishLocationId
Optional ContentVersion first-publish linked entity id.
Optional.
Allowed values: text.

api_name
Flow API name for flow.invoke.
Optional.
Allowed values: text.

inputs
Official invocable flow inputs body.
Optional.
Allowed values: an object.

ContentLocation
Request-body parameter ContentLocation for operation: document.upload.
Optional.
Allowed values: text.

Name
sObject Name. Required on account.create (Account.Name) and opportunity.create. Used on Account/Opportunity/Attachment create/update/upsert. Example: Acme Ltd.
Optional.
Allowed values: text.

FirstName
First name for contact.create / lead.create (and update/upsert). Example: Ada.
Optional.
Allowed values: text.

LastName
Last name. Required by Salesforce on contact.create and lead.create. Example: Lovelace.
Optional.
Allowed values: text.

Email
Email on Contact/Lead create/update/upsert. Example: ada@example.com.
Optional.
Allowed values: text.

Phone
Phone on Account/Contact/Lead create/update/upsert.
Optional.
Allowed values: text.

MobilePhone
Mobile on Contact/Lead create/update/upsert.
Optional.
Allowed values: text.

Company
Company. Required on lead.create. Example: Analytical Engines.
Optional.
Allowed values: text.

AccountId
Related Account Id on Contact/Opportunity/Case create/update.
Optional.
Allowed values: text.

Description
Description on Account/Lead/Opportunity/Case/Task create/update.
Optional.
Allowed values: text.

Type
Type picklist on Account/Opportunity/Case. Org-defined, e.g. Customer or Prospect.
Optional.
Allowed values: text.

Industry
Industry picklist on Account/Lead.
Optional.
Allowed values: text.

Website
Website URL on Account/Lead. Example:.
Optional.
Allowed values: text.

Subject
Subject on Case/Task create/update. Example: Reset password.
Optional.
Allowed values: text.

Origin
Case Origin picklist on case.create/update, e.g. Phone or Email or Web.
Optional.
Allowed values: text.

Priority
Priority on Case/Task, e.g. High or Medium or Low.
Optional.
Allowed values: text.

Amount
Opportunity Amount on opportunity.create/update/upsert. Example: 25000.
Optional.
Allowed values: a number.

StageName
Opportunity StageName. Required on opportunity.create. Org-defined, e.g. Prospecting.
Optional.
Allowed values: text.

CloseDate
Opportunity CloseDate YYYY-MM-DD. Required on opportunity.create. Example: 2026-12-31.
Optional.
Allowed values: text.

BillingStreet
Account BillingStreet on account.create/update/upsert.
Optional.
Allowed values: text.

BillingCity
Account BillingCity on account.create/update/upsert. Example: London.
Optional.
Allowed values: text.

BillingState
Account BillingState on account.create/update/upsert.
Optional.
Allowed values: text.

BillingPostalCode
Account BillingPostalCode on account.create/update/upsert.
Optional.
Allowed values: text.

BillingCountry
Account BillingCountry on account.create/update/upsert. Example: United Kingdom.
Optional.
Allowed values: text.

LeadSource
LeadSource picklist on Lead/Opportunity.
Optional.
Allowed values: text.

AnnualRevenue
Account/Lead AnnualRevenue.
Optional.
Allowed values: a number.

NumberOfEmployees
Account/Lead NumberOfEmployees.
Optional.
Allowed values: a number.

Probability
Opportunity Probability 0, 100.
Optional.
Allowed values: a number.

ActivityDate
Task ActivityDate YYYY-MM-DD on task.create/update.
Optional.
Allowed values: text.

WhoId
Task WhoId (Contact or Lead Id) on task.create/update.
Optional.
Allowed values: text.

WhatId
Task WhatId (Account/Opportunity/Case Id) on task.create/update.
Optional.
Allowed values: text.

ContentType
Attachment ContentType on attachment.create, e.g. application/pdf.
Optional.
Allowed values: text.

VersionData
ContentVersion VersionData (base64) for document.upload. Required with PathOnClient. Do not log.
Optional.
Allowed values: text.

fields
customObject.create / update / upsert: sObject field API names merged at the JSON root (bodyMap $). Example: {"Name":"Widget","My_Field__c":"x"}.
Optional.
Allowed values: an object.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). Inbound webhook events (:listen) emit normalized event data on output. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
This is the status value.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON. PII may be present. do not log bodies.
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank. Selecting trigger.listen (:listen role) reveals webhook_key (the webhook key), blocks the canvas INPUT port, and compiles as a webhook-triggered Message Start or Activity MESSAGE Boundary Event.
Required.
Default: account.get.
Allowed values: account.create:Account Create, account.upsert:Account Upsert, account.get:Account Get, account.list:Account List, account.update:Account Update, account.delete:Account Delete, account.addNote:Account AddNote, account.metadata:Account Metadata, contact.create:Contact Create, contact.upsert:Contact Upsert, contact.get:Contact Get, contact.list:Contact List, contact.update:Contact Update, contact.delete:Contact Delete, contact.addNote:Contact AddNote, contact.addToCampaign:Contact AddToCampaign, lead.create:Lead Create, lead.upsert:Lead Upsert, lead.get:Lead Get, lead.list:Lead List, lead.update:Lead Update, lead.delete:Lead Delete, lead.addNote:Lead AddNote, lead.addToCampaign:Lead AddToCampaign, opportunity.create:Opportunity Create, opportunity.upsert:Opportunity Upsert, opportunity.get:Opportunity Get, opportunity.list:Opportunity List, opportunity.update:Opportunity Update, opportunity.delete:Opportunity Delete, opportunity.addNote:Opportunity AddNote, case.create:Case Create, case.get:Case Get, case.list:Case List, case.update:Case Update, case.delete:Case Delete, case.addComment:Case AddComment, task.create:Task Create, task.get:Task Get, task.list:Task List, task.update:Task Update, task.delete:Task Delete, attachment.create:Attachment Create, attachment.get:Attachment Get, attachment.list:Attachment List, attachment.update:Attachment Update, attachment.delete:Attachment Delete, customObject.create:CustomObject Create, customObject.upsert:CustomObject Upsert, customObject.get:CustomObject Get, customObject.list:CustomObject List, customObject.update:CustomObject Update, customObject.delete:CustomObject Delete, document.upload:Document Upload, flow.list:Flow List, flow.invoke:Flow Invoke, search.soql:Search Soql, user.get:User Get, user.list:User List, or trigger.listen:Listen (Incoming):listen.

Access token
Salesforce access_token (StudioQuack secret). Sent as Authorization: Bearer. Obtain via External Client App OAuth refresh or JWT bearer outside this node. Never log or place on INPUT. My Domain base is in the operation list (replace yourinstance).
Required.
Allowed values: a secret. Do not put this value on the input port.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 uses api_spec default. Keep below the daemon invoke budget.
Optional.
Default: 30.
Allowed values: a number.

Instance URL host
My Domain host only (no scheme), from the token response instance_url host. Example: mycompany.my.salesforce.com. Substituted into.
Required.
Allowed values: text.

Webhook Key
Engine Webhook API Key binding (the webhook key) routing inbound HTTP webhooks to this node.
Optional.
Allowed values: a webhook key for this environment.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
