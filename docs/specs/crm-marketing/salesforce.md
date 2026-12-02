SALESFORCE

What this node is for

Official Salesforce REST API v67.0 at https://{instance_url}/services/data/v67.0.
Create/update send named sObject fields (Name, LastName, Company, StageName,.).
customObject operations merge INPUT fields at the JSON root. Bearer access_token minted
outside this node.

How it works

Choose the operation in the settings. You can send a different operation on the input.
If the input omits it, or sends it blank, the setting is used.

The node sends the Access token on the Authorization header, with the prefix Bearer.

The vendor address starts from https://{instance_url}/services/data/v67.0. Fill the
braced name from the matching setting. Use HTTPS.

Timeout (seconds) limits how long the node waits. A blank or non-positive value uses 30
seconds.

Send one object on the input with the fields that operation needs. Leave out fields you
are not using. Do not put secrets on the input.

A successful call returns status, http_status, and data. status is ok. http_status is
the vendor status code. data is the vendor body. JSON is parsed into an object. Any
other body is returned as text.

A listen operation does not call the vendor. Selecting it blocks the input port. The
inbound event is returned on the output. The workflow starts from a message start or a
message boundary event.

Salesforce documents REST as the HTTP interface for records, query, and metadata. This
node calls version 67.0 on your instance address. You supply the access token. This node
does not mint one.

Operations

account.create
Account Create. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Account. Text in braces is filled
from the setting or the input field with that name. The body also includes Name,
FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description,
Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName,
CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry,
LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId,
Body, ContentType, and VersionData when those values are set.

account.upsert
Account Upsert. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Account/{external_id_field}/{external_id}.
Text in braces is filled from the setting or the input field with that name. Required:
external_id_field and external_id. The body also includes Name, FirstName, LastName,
Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type,
Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate,
BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource,
AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body,
ContentType, and VersionData when those values are set.

account.get
Account Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/Account/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

account.list
Account List. The node calls GET https://{instance_url}/services/data/v67.0/query. Text
in braces is filled from the setting or the input field with that name. The query string
includes q.

account.update
Account Update. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Account/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id. The body also
includes Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId,
Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount,
StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode,
BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate,
WhoId, WhatId, Body, ContentType, and VersionData when those values are set.

account.delete
Account Delete. The node calls DELETE
https://{instance_url}/services/data/v67.0/sobjects/Account/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

account.addNote
ParentId = Account Id. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Note. Text in braces is filled from
the setting or the input field with that name. Required: ParentId, Title, and Body.

account.metadata
Field describe. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/Account/describe. Text in braces is
filled from the setting or the input field with that name.

contact.create
Contact Create. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Contact. Text in braces is filled
from the setting or the input field with that name. The body also includes Name,
FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description,
Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName,
CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry,
LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId,
Body, ContentType, and VersionData when those values are set.

contact.upsert
Contact Upsert. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Contact/{external_id_field}/{external_id}.
Text in braces is filled from the setting or the input field with that name. Required:
external_id_field and external_id. The body also includes Name, FirstName, LastName,
Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type,
Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate,
BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource,
AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body,
ContentType, and VersionData when those values are set.

contact.get
Contact Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/Contact/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

contact.list
Contact List. The node calls GET https://{instance_url}/services/data/v67.0/query. Text
in braces is filled from the setting or the input field with that name. The query string
includes q.

contact.update
Contact Update. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Contact/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id. The body also
includes Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId,
Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount,
StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode,
BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate,
WhoId, WhatId, Body, ContentType, and VersionData when those values are set.

contact.delete
Contact Delete. The node calls DELETE
https://{instance_url}/services/data/v67.0/sobjects/Contact/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

contact.addNote
Contact AddNote. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Note. Text in braces is filled from
the setting or the input field with that name. Required: ParentId, Title, and Body.

contact.addToCampaign
Contact AddToCampaign. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/CampaignMember. Text in braces is
filled from the setting or the input field with that name. Required: CampaignId. The
body also includes ContactId and Status when those values are set.

lead.create
Lead Create. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Lead. Text in braces is filled from
the setting or the input field with that name. The body also includes Name, FirstName,
LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status,
Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate,
BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource,
AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body,
ContentType, and VersionData when those values are set.

lead.upsert
Lead Upsert. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Lead/{external_id_field}/{external_id}.
Text in braces is filled from the setting or the input field with that name. Required:
external_id_field and external_id. The body also includes Name, FirstName, LastName,
Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type,
Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate,
BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource,
AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body,
ContentType, and VersionData when those values are set.

lead.get
Lead Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/Lead/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id.

lead.list
Lead List. The node calls GET https://{instance_url}/services/data/v67.0/query. Text in
braces is filled from the setting or the input field with that name. The query string
includes q.

lead.update
Lead Update. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Lead/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id. The body also includes
Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title,
Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount,
StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode,
BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate,
WhoId, WhatId, Body, ContentType, and VersionData when those values are set.

lead.delete
Lead Delete. The node calls DELETE
https://{instance_url}/services/data/v67.0/sobjects/Lead/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id.

lead.addNote
Lead AddNote. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Note. Text in braces is filled from
the setting or the input field with that name. Required: ParentId, Title, and Body.

lead.addToCampaign
Lead AddToCampaign. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/CampaignMember. Text in braces is
filled from the setting or the input field with that name. Required: CampaignId. The
body also includes LeadId and Status when those values are set.

opportunity.create
Opportunity Create. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Opportunity. Text in braces is
filled from the setting or the input field with that name. The body also includes Name,
FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description,
Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName,
CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry,
LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId,
Body, ContentType, and VersionData when those values are set.

opportunity.upsert
Opportunity Upsert. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Opportunity/{external_id_field}/{external_id}.
Text in braces is filled from the setting or the input field with that name. Required:
external_id_field and external_id. The body also includes Name, FirstName, LastName,
Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status, Type,
Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate,
BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource,
AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body,
ContentType, and VersionData when those values are set.

opportunity.get
Opportunity Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/Opportunity/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

opportunity.list
Opportunity List. The node calls GET https://{instance_url}/services/data/v67.0/query.
Text in braces is filled from the setting or the input field with that name. The query
string includes q.

opportunity.update
Opportunity Update. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Opportunity/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id. The body also
includes Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId,
Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount,
StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode,
BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate,
WhoId, WhatId, Body, ContentType, and VersionData when those values are set.

opportunity.delete
Opportunity Delete. The node calls DELETE
https://{instance_url}/services/data/v67.0/sobjects/Opportunity/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

opportunity.addNote
Opportunity AddNote. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Note. Text in braces is filled from
the setting or the input field with that name. Required: ParentId, Title, and Body.

case.create
Case Create. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Case. Text in braces is filled from
the setting or the input field with that name. The body also includes Name, FirstName,
LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status,
Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate,
BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource,
AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body,
ContentType, and VersionData when those values are set.

case.get
Case Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/Case/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id.

case.list
Case List. The node calls GET https://{instance_url}/services/data/v67.0/query. Text in
braces is filled from the setting or the input field with that name. The query string
includes q.

case.update
Case Update. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Case/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id. The body also includes
Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title,
Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount,
StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode,
BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate,
WhoId, WhatId, Body, ContentType, and VersionData when those values are set.

case.delete
Case Delete. The node calls DELETE
https://{instance_url}/services/data/v67.0/sobjects/Case/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id.

case.addComment
Case AddComment. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/CaseComment. Text in braces is
filled from the setting or the input field with that name. Required: ParentId and
CommentBody.

task.create
Task Create. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Task. Text in braces is filled from
the setting or the input field with that name. The body also includes Name, FirstName,
LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description, Status,
Type, Industry, Website, Subject, Origin, Priority, Amount, StageName, CloseDate,
BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry, LeadSource,
AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId, Body,
ContentType, and VersionData when those values are set.

task.get
Task Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/Task/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id.

task.list
Task List. The node calls GET https://{instance_url}/services/data/v67.0/query. Text in
braces is filled from the setting or the input field with that name. The query string
includes q.

task.update
Task Update. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Task/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id. The body also includes
Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title,
Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount,
StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode,
BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate,
WhoId, WhatId, Body, ContentType, and VersionData when those values are set.

task.delete
Task Delete. The node calls DELETE
https://{instance_url}/services/data/v67.0/sobjects/Task/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id.

attachment.create
Attachment Create. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/Attachment. Text in braces is filled
from the setting or the input field with that name. The body also includes Name,
FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId, Title, Description,
Status, Type, Industry, Website, Subject, Origin, Priority, Amount, StageName,
CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode, BillingCountry,
LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate, WhoId, WhatId,
Body, ContentType, and VersionData when those values are set.

attachment.get
Attachment Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/Attachment/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

attachment.list
Attachment List. The node calls GET https://{instance_url}/services/data/v67.0/query.
Text in braces is filled from the setting or the input field with that name. The query
string includes q.

attachment.update
Attachment Update. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/Attachment/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id. The body also
includes Name, FirstName, LastName, Email, Phone, MobilePhone, Company, AccountId,
Title, Description, Status, Type, Industry, Website, Subject, Origin, Priority, Amount,
StageName, CloseDate, BillingStreet, BillingCity, BillingState, BillingPostalCode,
BillingCountry, LeadSource, AnnualRevenue, NumberOfEmployees, Probability, ActivityDate,
WhoId, WhatId, Body, ContentType, and VersionData when those values are set.

attachment.delete
Attachment Delete. The node calls DELETE
https://{instance_url}/services/data/v67.0/sobjects/Attachment/{id}. Text in braces is
filled from the setting or the input field with that name. Required: id.

customObject.create
CustomObject Create. The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/{sobject}. Text in braces is filled
from the setting or the input field with that name. Required: sobject and fields.
Placement: fields is placed at the root of the JSON body. The body is JSON.

customObject.upsert
CustomObject Upsert. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/{sobject}/{external_id_field}/{external_id}.
Text in braces is filled from the setting or the input field with that name. Required:
sobject, external_id_field, external_id, and fields. Placement: fields is placed at the
root of the JSON body. The body is JSON.

customObject.get
CustomObject Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/{sobject}/{id}. Text in braces is
filled from the setting or the input field with that name. Required: sobject and id.

customObject.list
CustomObject List. The node calls GET https://{instance_url}/services/data/v67.0/query.
Text in braces is filled from the setting or the input field with that name. The query
string includes q.

customObject.update
CustomObject Update. The node calls PATCH
https://{instance_url}/services/data/v67.0/sobjects/{sobject}/{id}. Text in braces is
filled from the setting or the input field with that name. Required: sobject, id, and
fields. Placement: fields is placed at the root of the JSON body. The body is JSON.

customObject.delete
CustomObject Delete. The node calls DELETE
https://{instance_url}/services/data/v67.0/sobjects/{sobject}/{id}. Text in braces is
filled from the setting or the input field with that name. Required: sobject and id.

document.upload
Files (preferred over Attachment). The node calls POST
https://{instance_url}/services/data/v67.0/sobjects/ContentVersion. Text in braces is
filled from the setting or the input field with that name. Required: Title, VersionData,
and PathOnClient. The body also includes FirstPublishLocationId and ContentLocation when
those values are set.

flow.list
Invocable flows. The node calls GET
https://{instance_url}/services/data/v67.0/actions/custom/flow. Text in braces is filled
from the setting or the input field with that name.

flow.invoke
Run a flow. The node calls POST
https://{instance_url}/services/data/v67.0/actions/custom/flow/{api_name}. Text in
braces is filled from the setting or the input field with that name. Required: api_name.
The body also includes inputs when those values are set.

search.soql
SOQL; follow nextRecordsUrl. The node calls GET
https://{instance_url}/services/data/v67.0/query. Text in braces is filled from the
setting or the input field with that name. Required: q. The query string includes q.

user.get
User Get. The node calls GET
https://{instance_url}/services/data/v67.0/sobjects/User/{id}. Text in braces is filled
from the setting or the input field with that name. Required: id.

user.list
User List. The node calls GET https://{instance_url}/services/data/v67.0/query. Text in
braces is filled from the setting or the input field with that name. The query string
includes q.

trigger.listen
Listen (Incoming). This operation does not call the vendor. An inbound event arrives
through the webhook key in settings. While this operation is selected, the input port is
blocked. The event is returned on the output, and the workflow can start from a message
start or a message boundary event.

Input port: input

This port is required. Send one object. A listen operation blocks this port.
Per-operation fields. Do not put secrets (access_token) here.

operation
Which call to run. A value here overrides the operation setting when it is not blank.
Optional on this port. When you omit it, the operation setting is used. The value is
text.
Allowed values: account.create (Account Create), account.upsert (Account Upsert),
account.get (Account Get), account.list (Account List), account.update (Account Update),
account.delete (Account Delete), account.addNote (Account AddNote), account.metadata
(Account Metadata), contact.create (Contact Create), contact.upsert (Contact Upsert),
contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update),
contact.delete (Contact Delete), contact.addNote (Contact AddNote),
contact.addToCampaign (Contact AddToCampaign), lead.create (Lead Create), lead.upsert
(Lead Upsert), lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update),
lead.delete (Lead Delete), lead.addNote (Lead AddNote), lead.addToCampaign (Lead
AddToCampaign), opportunity.create (Opportunity Create), opportunity.upsert (Opportunity
Upsert), opportunity.get (Opportunity Get), opportunity.list (Opportunity List),
opportunity.update (Opportunity Update), opportunity.delete (Opportunity Delete),
opportunity.addNote (Opportunity AddNote), case.create (Case Create), case.get (Case
Get), case.list (Case List), case.update (Case Update), case.delete (Case Delete),
case.addComment (Case AddComment), task.create (Task Create), task.get (Task Get),
task.list (Task List), task.update (Task Update), task.delete (Task Delete),
attachment.create (Attachment Create), attachment.get (Attachment Get), attachment.list
(Attachment List), attachment.update (Attachment Update), attachment.delete (Attachment
Delete), customObject.create (CustomObject Create), customObject.upsert (CustomObject
Upsert), customObject.get (CustomObject Get), customObject.list (CustomObject List),
customObject.update (CustomObject Update), customObject.delete (CustomObject Delete),
document.upload (Document Upload), flow.list (Flow List), flow.invoke (Flow Invoke),
search.soql (Search Soql), user.get (User Get), user.list (User List), trigger.listen
(Listen (Incoming)). Default is account.create.

id
Salesforce Id for get/update/delete and CampaignMember/CaseComment parent. Required for
account.get, account.update, account.delete, contact.get, contact.update,
contact.delete, lead.get, lead.update, lead.delete, opportunity.get, opportunity.update,
opportunity.delete, case.get, case.update, case.delete, task.get, task.update,
task.delete, attachment.get, attachment.update, attachment.delete, customObject.get,
customObject.update, customObject.delete, and user.get.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

external_id_field
External Id field API name for upsert. Required for account.upsert, contact.upsert,
lead.upsert, opportunity.upsert, and customObject.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

external_id
External Id match value for upsert. Required for account.upsert, contact.upsert,
lead.upsert, opportunity.upsert, and customObject.upsert.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

q
Full SOQL for.list and search.soql. GET /query?q=. Cap 16000 chars. Reject DML. Minimize
SELECT. Required for search.soql.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

sobject
API name for customObject operations (e.g. MyThing__c). Required for
customObject.create, customObject.upsert, customObject.get, customObject.update, and
customObject.delete.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ParentId
Note.ParentId or CaseComment.ParentId. Required for.addNote and case.addComment.
Required for account.addNote, contact.addNote, lead.addNote, opportunity.addNote, and
case.addComment.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Title
Job title (Contact/Lead) or ContentVersion/Note Title (document.upload and addNote).
Required for account.addNote, contact.addNote, lead.addNote, opportunity.addNote, and
document.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Body
Note.Body (addNote) or Attachment.Body (base64) on attachment.create. Do not log.
Required for account.addNote, contact.addNote, lead.addNote, and opportunity.addNote.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ContactId
CampaignMember.ContactId for contact.addToCampaign. Used when the operation is
contact.addToCampaign.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

LeadId
CampaignMember.LeadId for lead.addToCampaign. Used when the operation is
lead.addToCampaign.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

CampaignId
CampaignMember.CampaignId. Required for contact.addToCampaign and lead.addToCampaign.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Status
Status picklist on Lead/Case/Task/CampaignMember. Org-defined values, e.g. Open,
Working, Closed. Used by 20 operations, including account.create, account.upsert,
account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

CommentBody
CaseComment.CommentBody. Required for case.addComment.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

PathOnClient
ContentVersion.PathOnClient filename for document.upload. Required for document.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

FirstPublishLocationId
Optional ContentVersion first-publish linked entity id. Used when the operation is
document.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

api_name
Flow API name for flow.invoke. Required for flow.invoke.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

inputs
Official invocable flow inputs body. Used when the operation is flow.invoke.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

ContentLocation
Request-body parameter ContentLocation for operation: document.upload. Used when the
operation is document.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Name
sObject Name. Required on account.create (Account.Name) and opportunity.create. Used on
Account/Opportunity/Attachment create/update/upsert. Example: Acme Ltd. Used by 18
operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

FirstName
First name for contact.create and lead.create (and update/upsert). Example: Ada. Used by
18 operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

LastName
Last name. Required by Salesforce on contact.create and lead.create. Example: Lovelace.
Used by 18 operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Email
Email on Contact/Lead create/update/upsert. Example: ada@example.com. Used by 18
operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Phone
Phone on Account/Contact/Lead create/update/upsert. Used by 18 operations, including
account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

MobilePhone
Mobile on Contact/Lead create/update/upsert. Used by 18 operations, including
account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Company
Company. Required on lead.create. Example: Analytical Engines. Used by 18 operations,
including account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

AccountId
Related Account Id on Contact/Opportunity/Case create/update. Used by 18 operations,
including account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Description
Description on Account/Lead/Opportunity/Case/Task create/update. Used by 18 operations,
including account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Type
Type picklist on Account/Opportunity/Case. Org-defined, e.g. Customer, Prospect. Used by
18 operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Industry
Industry picklist on Account/Lead. Used by 18 operations, including account.create,
account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Website
Website URL on Account/Lead. Example: https://example.com. Used by 18 operations,
including account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Subject
Subject on Case/Task create/update. Example: Reset password. Used by 18 operations,
including account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Origin
Case Origin picklist on case.create/update, e.g. Phone, Email, Web. Used by 18
operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Priority
Priority on Case/Task, e.g. High, Medium, Low. Used by 18 operations, including
account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

Amount
Opportunity Amount on opportunity.create/update/upsert. Example: 25000. Used by 18
operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

StageName
Opportunity StageName. Required on opportunity.create. Org-defined, e.g. Prospecting.
Used by 18 operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

CloseDate
Opportunity CloseDate YYYY-MM-DD. Required on opportunity.create. Example: 2026-12-31.
Used by 18 operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

BillingStreet
Account BillingStreet on account.create/update/upsert. Used by 18 operations, including
account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

BillingCity
Account BillingCity on account.create/update/upsert. Example: London. Used by 18
operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

BillingState
Account BillingState on account.create/update/upsert. Used by 18 operations, including
account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

BillingPostalCode
Account BillingPostalCode on account.create/update/upsert. Used by 18 operations,
including account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

BillingCountry
Account BillingCountry on account.create/update/upsert. Example: United Kingdom. Used by
18 operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

LeadSource
LeadSource picklist on Lead/Opportunity. Used by 18 operations, including
account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

AnnualRevenue
Account/Lead AnnualRevenue. Used by 18 operations, including account.create,
account.upsert, account.update, and contact.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

NumberOfEmployees
Account/Lead NumberOfEmployees. Used by 18 operations, including account.create,
account.upsert, account.update, and contact.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

Probability
Opportunity Probability 0, 100. Used by 18 operations, including account.create,
account.upsert, account.update, and contact.create.
Optional. The value is a number.
Allowed values: a number. Leave it empty to omit it.

ActivityDate
Task ActivityDate YYYY-MM-DD on task.create/update. Used by 18 operations, including
account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

WhoId
Task WhoId (Contact or Lead Id) on task.create/update. Used by 18 operations, including
account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

WhatId
Task WhatId (Account/Opportunity/Case Id) on task.create/update. Used by 18 operations,
including account.create, account.upsert, account.update, and contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

ContentType
Attachment ContentType on attachment.create, e.g. application/pdf. Used by 18
operations, including account.create, account.upsert, account.update, and
contact.create.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

VersionData
ContentVersion VersionData (base64) for document.upload. Required with PathOnClient. Do
not log. Required for document.upload.
Optional. The value is text.
Allowed values: text. Leave it empty to omit it.

fields
customObject.create and update and upsert: sObject field API names merged at the JSON
root (bodyMap $). Example: {"Name":"Widget", "My_Field__c":"x"}. Required for
customObject.create, customObject.upsert, and customObject.update. On
customObject.create the node places it at the root of the JSON body. On
customObject.upsert the node places it at the root of the JSON body. On
customObject.update the node places it at the root of the JSON body.
Optional. The value is an object.
Allowed values: an object. Leave it empty to omit it.

Output port: output

You receive one object. Success: status=ok, http_status, data (provider JSON). Inbound
webhook events ( listen) emit normalized event data on output.

status
CampaignMember.Status. ok.
Returned with the result. The value is text.
Allowed values: text.

http_status
Upstream status code.
Returned with the result. The value is a number.
Allowed values: a number.

data
Provider JSON. PII may be present, do not log bodies.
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
Allowed values: account.create (Account Create), account.upsert (Account Upsert),
account.get (Account Get), account.list (Account List), account.update (Account Update),
account.delete (Account Delete), account.addNote (Account AddNote), account.metadata
(Account Metadata), contact.create (Contact Create), contact.upsert (Contact Upsert),
contact.get (Contact Get), contact.list (Contact List), contact.update (Contact Update),
contact.delete (Contact Delete), contact.addNote (Contact AddNote),
contact.addToCampaign (Contact AddToCampaign), lead.create (Lead Create), lead.upsert
(Lead Upsert), lead.get (Lead Get), lead.list (Lead List), lead.update (Lead Update),
lead.delete (Lead Delete), lead.addNote (Lead AddNote), lead.addToCampaign (Lead
AddToCampaign), opportunity.create (Opportunity Create), opportunity.upsert (Opportunity
Upsert), opportunity.get (Opportunity Get), opportunity.list (Opportunity List),
opportunity.update (Opportunity Update), opportunity.delete (Opportunity Delete),
opportunity.addNote (Opportunity AddNote), case.create (Case Create), case.get (Case
Get), case.list (Case List), case.update (Case Update), case.delete (Case Delete),
case.addComment (Case AddComment), task.create (Task Create), task.get (Task Get),
task.list (Task List), task.update (Task Update), task.delete (Task Delete),
attachment.create (Attachment Create), attachment.get (Attachment Get), attachment.list
(Attachment List), attachment.update (Attachment Update), attachment.delete (Attachment
Delete), customObject.create (CustomObject Create), customObject.upsert (CustomObject
Upsert), customObject.get (CustomObject Get), customObject.list (CustomObject List),
customObject.update (CustomObject Update), customObject.delete (CustomObject Delete),
document.upload (Document Upload), flow.list (Flow List), flow.invoke (Flow Invoke),
search.soql (Search Soql), user.get (User Get), user.list (User List), trigger.listen
(Listen (Incoming)). Default is account.get.

Access token
Stored as access_token. Salesforce access_token. Sent as Authorization: Bearer. Obtain
via External Client App OAuth refresh or JWT bearer outside this node. Do not put it on
the input. My Domain base is in this node (replace yourinstance). This is a secret.
Required. The value is a secret.
Allowed values: a secret. There is no default.

Timeout (seconds)
Stored as timeout_seconds. Per-request HTTP timeout. Positive number; 0 or less uses the
default timeout.
Optional. The value is a number.
Allowed values: a number. Default is 30.

Instance URL host
Stored as instance_url. My Domain host only (no scheme), from the token response
instance_url host. Example: mycompany.my.salesforce.com. Substituted into
https://{instance_url}/services/data/v67.0.
Required. The value is text.
Allowed values: text. There is no default.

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
