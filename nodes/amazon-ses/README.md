Amazon SES

What this node is for

Amazon SES, AWS SESv2 SendEmail. Amazon SES via the official AWS SESv2 REST API. Base https://email.{region}.amazonaws.com signed with AWS SigV4 (service ses).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. Requests are signed with AWS Signature Version 4 using access_key_id and aws_secret_access_key. The service address starts at https://email.{region}.amazonaws.com. Docs: https://docs.aws.amazon.com/ses/latest/APIReference-V2/API_SendEmail.html. Sandbox until production access. Auth secrets access_key_id, secret_access_key, optional session_token are instance config only. listen = SNS/configuration-set events as workflow message events. the engine (the operation list). Attachments use type file (ref-id).

The calls you can run

send-email
Send email. Method POST. Path /v2/email/outbound-emails. Body fields: FromEmailAddress, Destination, Content, ConfigurationSetName, ReplyToAddresses, FeedbackForwardingEmailAddress, EmailTags, ToAddresses, CcAddresses, and BccAddresses. The body is sent as application/json.

send-templated-email
Send templated email. Method POST. Path /v2/email/outbound-emails. Body fields: FromEmailAddress, Destination, Content, ConfigurationSetName, ReplyToAddresses, FeedbackForwardingEmailAddress, EmailTags, ToAddresses, CcAddresses, BccAddresses, TemplateName, and TemplateData. The body is sent as application/json.

create-template
Create template. Method POST. Path /v2/email/templates. The call requires TemplateName and TemplateContent. Body fields: TemplateName and TemplateContent. The body is sent as application/json.

get-template
Get template. Method GET. Path /v2/email/templates/{TemplateName}. The call requires TemplateName. The body is sent as application/json.

list-templates
List templates. Method GET. Path /v2/email/templates. Query fields: PageSize and NextToken. The body is sent as application/json.

update-template
Update template. Method PUT. Path /v2/email/templates/{TemplateName}. The call requires TemplateName and TemplateContent. Body fields: TemplateContent. The body is sent as application/json.

delete-template
Delete template. Method DELETE. Path /v2/email/templates/{TemplateName}. The call requires TemplateName. The body is sent as application/json.

create-custom-verification-template
Create custom verification template. Method POST. Path /v2/email/custom-verification-email-templates. The call requires TemplateName, FromEmailAddress, TemplateSubject, TemplateContent, SuccessRedirectionURL, and FailureRedirectionURL. Body fields: TemplateName, FromEmailAddress, TemplateSubject, TemplateContent, SuccessRedirectionURL, and FailureRedirectionURL. The body is sent as application/json.

get-custom-verification-template
Get custom verification template. Method GET. Path /v2/email/custom-verification-email-templates/{TemplateName}. The call requires TemplateName. The body is sent as application/json.

list-custom-verification-templates
List custom verification templates. Method GET. Path /v2/email/custom-verification-email-templates. Query fields: PageSize and NextToken. The body is sent as application/json.

update-custom-verification-template
Update custom verification template. Method PUT. Path /v2/email/custom-verification-email-templates/{TemplateName}. The call requires TemplateName, FromEmailAddress, TemplateSubject, TemplateContent, SuccessRedirectionURL, and FailureRedirectionURL. Body fields: FromEmailAddress, TemplateSubject, TemplateContent, SuccessRedirectionURL, and FailureRedirectionURL. The body is sent as application/json.

delete-custom-verification-template
Delete custom verification template. Method DELETE. Path /v2/email/custom-verification-email-templates/{TemplateName}. The call requires TemplateName. The body is sent as application/json.

create-identity
Create identity. Method POST. Path /v2/email/identities. The call requires EmailIdentity. Body fields: EmailIdentity. The body is sent as application/json.

listen
Listen. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. One Amazon SES operation. Set operation plus the fields that operation needs. Do not put secrets on this port. File payloads are type file. Example: {"operation":"send-email"}.

operation
Which official call to run. Accepted values: send-email, send-templated-email, create-template, get-template, list-templates, update-template, delete-template, create-custom-verification-template, get-custom-verification-template, list-custom-verification-templates, update-custom-verification-template, delete-custom-verification-template, create-identity, listen. listen / send-and-wait are kind:ingress, the node does not open its own listener; use a workflow message start/catch/boundary event. Example: first verb.
Required.
Allowed values: send-email, send-templated-email, create-template, get-template, list-templates, update-template, delete-template, create-custom-verification-template, get-custom-verification-template, list-custom-verification-templates, update-custom-verification-template, delete-custom-verification-template, create-identity, or listen. Default is send-email.

FromEmailAddress
Verified From identity for send-email / send-templated-email and custom verification templates. Example: Ada.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Destination
SESv2 Destination envelope escape hatch. Purpose fields ToAddresses/CcAddresses/BccAddresses merge as Destination. via mapped fields. Example: {"ToAddresses":["ada@example.com"]}.
Optional.
Allowed values: an object. Default is an empty object.

ToAddresses
To addresses on send-email / send-templated-email. Nested as Destination.ToAddresses. Example: ["ada@example.com"].
Optional.
Allowed values: a list. Default is an empty list.

CcAddresses
Cc addresses on send-email / send-templated-email. Nested as Destination.CcAddresses. Example: ["cc@example.com"].
Optional.
Allowed values: a list. Default is an empty list.

BccAddresses
Bcc addresses on send-email / send-templated-email. Nested as Destination.BccAddresses. Example: ["bcc@example.com"].
Optional.
Allowed values: a list. Default is an empty list.

Content
SES v2 Content for send-email (Simple) or send-templated-email (Template). Simple: {Simple:{Subject:{Data},Body:{Text:{Data},Html:{Data}}}}. Template: {Template:{TemplateName,TemplateData}} where TemplateData is a JSON-encoded STRING of variable values (send it here; TemplateName may come from the TemplateName field). Example Simple: {"Simple":{"Subject":{"Data":"Hi"},"Body":{"Text":{"Data":"Hello"}}}}. Example Template: {"Template":{"TemplateData":"{\"name\":\"Ana\"}"}}.
Optional.
Allowed values: an object. Default is an empty object.

TemplateName
Template name for create/get/update/delete-template and send-templated-email (wired to Content.Template.TemplateName on send). Example: welcome.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

EmailIdentity
Domain or email for create-identity. Example: example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ConfigurationSetName
Optional configuration set for send-email / send-templated-email. Example: transactional.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

TemplateContent
Template content. create-template / update-template (required): object {Subject, Html, Text}, e.g. {"Subject":"Hi","Text":"Hello","Html":" Hello "}. create/update-custom-verification-template (required): the HTML body as a string, e.g. Click to verify.
Optional.
Allowed values: an object. Default is an empty object.

PageSize
Page size for list-templates / list-custom-verification-templates. Example: 20.
Optional.
Allowed values: a number. Default is 0.

NextToken
Pagination token for list-templates / list-custom-verification-templates.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

TemplateSubject
Subject line for create/update-custom-verification-template (required there). Example: Verify your email.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

SuccessRedirectionURL
URL the recipient is redirected to after successful verification; required by create/update-custom-verification-template. Example: https://example.com/verified.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

FailureRedirectionURL
URL the recipient is redirected to when verification fails; required by create/update-custom-verification-template. Example: https://example.com/verify-failed.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

ReplyToAddresses
Top-level ReplyToAddresses for send-email / send-templated-email. JSON array of emails. Example: ["noreply@example.com"].
Optional.
Allowed values: a list. Default is an empty list.

FeedbackForwardingEmailAddress
Verified address that receives bounces/complaints for send-email / send-templated-email. Example: bounce@example.com.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

EmailTags
EmailTags [{Name,Value}] for send-email / send-templated-email. Example: [{"Name":"campaign","Value":"welcome"}].
Optional.
Allowed values: a list. Default is an empty list.

TemplateData
Template variable values JSON for send-templated-email. Wired to Content.Template.TemplateData. Example: {"name":"Ada"}.
Optional.
Allowed values: an object. Default is an empty object.

Output port: output

This port is required. You receive one object. Result object. Success: {status:'ok', http_status, data}. Ingress operations return a message telling the operator to use a workflow message event. Secrets never appear. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success.
Optional.
Allowed values: ok. Leave it empty when you do not need it.

http_status
Upstream HTTP status. Example: 200.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when INPUT omits operation. Accepted values: send-email, send-templated-email, create-template, get-template, list-templates, update-template, delete-template, create-custom-verification-template, get-custom-verification-template, list-custom-verification-templates, update-custom-verification-template, delete-custom-verification-template, create-identity, listen. listen/send-and-wait instruct the operator to use workflow message events.
Required.
Allowed values: send-email, send-templated-email, create-template, get-template, list-templates, update-template, delete-template, create-custom-verification-template, get-custom-verification-template, list-custom-verification-templates, update-custom-verification-template, delete-custom-verification-template, create-identity, or listen. Default is send-email.

AWS access key
IAM access key ID used as the SigV4 credential. StudioQuack secret. Never log. Prefer IAM least privilege ses:SendEmail. Never put on INPUT.
Required.
Allowed values: the secret value.

region
AWS region for https://email.{region}.amazonaws.com (SESv2). Example: us-east-1. Required for SigV4.
Required.
Allowed values: any text. Default is us-east-1.

Aws Secret Access Key
IAM secret access key for SigV4 signing (StudioQuack secret). Never log. Never put on INPUT.
Required.
Allowed values: the secret value.

AWS session token
Optional STS session token. When set, the engine adds x-amz-security-token. Empty for long-lived keys. StudioQuack secret. Never logged.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

ConfigurationSetName
Default ConfigurationSetName on send-email / send-templated-email when INPUT omits it.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

TemplateData
Template variable values JSON for send-templated-email. Wired to Content.Template.TemplateData. Example: {"name":"Ada"}.
Optional.
Allowed values: an object. Default is an empty object.

Timeout (seconds)
Connect+read timeout for each official HTTPS call. Positive integer. Default 25. 0/blank to 25.
Optional.
Allowed values: a number. Default is 25.

FromEmailAddress
Default verified sender when INPUT FromEmailAddress is empty.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
