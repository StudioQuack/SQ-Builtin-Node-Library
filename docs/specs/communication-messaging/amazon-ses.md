AMAZON SES

What this node is for
Amazon SES via the official AWS SESv2 REST API. Base
https://email.{region}.amazonaws.com signed with AWS SigV4 (service ses).

How it works
Docs: https://docs.aws.amazon.com/ses/latest/APIReference-V2/API_SendEmail.html. Sandbox
until production access. Auth secrets access_key_id, secret_access_key, optional
session_token are instance config only. listen = SNS/configuration-set events as BPMN
message events. this node (api_spec.json). Attachments use type file (ref-id). Inbound
provider events are BPMN message events (operation listen), not a Webhook node. Errors
raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted. The host comes from
the settings, because the definition does not fix a single address. Each request is
signed with AWS Signature Version 4 using the access_key_id and aws_secret_access_key
settings. If timeout_seconds is empty, the call waits 25 seconds. Each operation does
one call. The public SES SendEmail action accepts a simple message, a raw MIME message,
or a template, and it returns a message id. This node calls POST
/v2/email/outbound-emails for send, and the other operations listed here.

send-email
Sends POST /v2/email/outbound-emails. This call has no required input fields of its own.

send-templated-email
Sends POST /v2/email/outbound-emails. This call has no required input fields of its own.

create-template
Sends POST /v2/email/templates. This call needs TemplateName, TemplateContent.

get-template
Sends GET /v2/email/templates/{TemplateName}. This call needs TemplateName.

list-templates
Sends GET /v2/email/templates. This call has no required input fields of its own.

update-template
Sends PUT /v2/email/templates/{TemplateName}. This call needs TemplateName,
TemplateContent.

delete-template
Sends DELETE /v2/email/templates/{TemplateName}. This call needs TemplateName.

create-custom-verification-template
Sends POST /v2/email/custom-verification-email-templates. This call needs TemplateName,
FromEmailAddress, TemplateSubject, TemplateContent, SuccessRedirectionURL,
FailureRedirectionURL.

get-custom-verification-template
Sends GET /v2/email/custom-verification-email-templates/{TemplateName}. This call needs
TemplateName.

list-custom-verification-templates
Sends GET /v2/email/custom-verification-email-templates. This call has no required input
fields of its own.

update-custom-verification-template
Sends PUT /v2/email/custom-verification-email-templates/{TemplateName}. This call needs
TemplateName, FromEmailAddress, TemplateSubject, TemplateContent, SuccessRedirectionURL,
FailureRedirectionURL.

delete-custom-verification-template
Sends DELETE /v2/email/custom-verification-email-templates/{TemplateName}. This call
needs TemplateName.

create-identity
Sends POST /v2/email/identities. This call needs EmailIdentity.

listen
listen waits for an inbound event. It does not send an outbound HTTP call. Use it when
the workflow should start or resume from that event.

Input port: input
This port is required. One Amazon SES operation. Set operation plus the fields that
operation needs. Do not put secrets on this port. File payloads are type file. Example:
{"operation":"send-email"}.

operation
Which official call to run. EXACT values: send-email, send-templated-email,
create-template, get-template, list-templates, update-template, delete-template,
create-custom-verification-template, get-custom-verification-template,
list-custom-verification-templates, update-custom-verification-template,
delete-custom-verification-template, create-identity, listen. listen / send-and-wait are
kind:ingress, the handler does not open a socket; use a BPMN message
start/catch/boundary event. Example: first verb.
This field is required. The default is send-email.
Allowed values: any text.

FromEmailAddress
Verified From identity for send-email / send-templated-email and custom verification
templates. Example: Ada <ada@example.com>.
This field is optional.
Allowed values: any text.

Destination
SESv2 Destination envelope escape hatch. Purpose fields
ToAddresses/CcAddresses/BccAddresses merge as Destination.any via bodyMap. Example:
{"ToAddresses":["ada@example.com"]}.
This field is optional. The default is an empty object.
Allowed values: an object.

ToAddresses
To addresses on send-email / send-templated-email. Nested as Destination.ToAddresses.
Example: ["ada@example.com"].
This field is optional. The default is an empty list.
Allowed values: a list.

CcAddresses
Cc addresses on send-email / send-templated-email. Nested as Destination.CcAddresses.
Example: ["cc@example.com"].
This field is optional. The default is an empty list.
Allowed values: a list.

BccAddresses
Bcc addresses on send-email / send-templated-email. Nested as Destination.BccAddresses.
Example: ["bcc@example.com"].
This field is optional. The default is an empty list.
Allowed values: a list.

Content
SES v2 Content for send-email (Simple) or send-templated-email (Template). Simple:
{Simple:{Subject:{Data},Body:{Text:{Data},Html:{Data}}}}. Template:
{Template:{TemplateName,TemplateData}} where TemplateData is a JSON-encoded STRING of
variable values (send it here; TemplateName may come from the TemplateName field).
Example Simple: {"Simple":{"Subject":{"Data":"Hi"},"Body":{"Text":{"Data":"Hello"}}}}.
Example Template: {"Template":{"TemplateData":"{\"name\":\"Ana\"}"}}.
This field is optional. The default is an empty object.
Allowed values: an object.

TemplateName
Template name for create/get/update/delete-template and send-templated-email (wired to
Content.Template.TemplateName on send). Example: welcome.
This field is optional.
Allowed values: any text.

EmailIdentity
Domain or email for create-identity. Example: example.com.
This field is optional.
Allowed values: any text.

ConfigurationSetName
Optional configuration set for send-email / send-templated-email. Example:
transactional.
This field is optional.
Allowed values: any text.

TemplateContent
Template content. create-template / update-template (required): object {Subject, Html,
Text}, e.g. {"Subject":"Hi","Text":"Hello","Html":"<p>Hello</p>"}.
create/update-custom-verification-template (required): the HTML body as a string, e.g.
<p>Click to verify</p>.
This field is optional. The default is an empty object.
Allowed values: an object.

PageSize
Page size for list-templates / list-custom-verification-templates. Example: 20.
This field is optional. The default is 0.
Allowed values: a number.

NextToken
Pagination token for list-templates / list-custom-verification-templates.
This field is optional.
Allowed values: any text.

TemplateSubject
Subject line for create/update-custom-verification-template (required there). Example:
Verify your email.
This field is optional.
Allowed values: any text.

SuccessRedirectionURL
URL the recipient is redirected to after successful verification; required by
create/update-custom-verification-template. Example: https://example.com/verified.
This field is optional.
Allowed values: any text.

FailureRedirectionURL
URL the recipient is redirected to when verification fails; required by
create/update-custom-verification-template. Example: https://example.com/verify-failed.
This field is optional.
Allowed values: any text.

ReplyToAddresses
Top-level ReplyToAddresses for send-email / send-templated-email. JSON array of emails.
Example: ["noreply@example.com"].
This field is optional. The default is an empty list.
Allowed values: a list.

FeedbackForwardingEmailAddress
Verified address that receives bounces/complaints for send-email / send-templated-email.
Example: bounce@example.com.
This field is optional.
Allowed values: any text.

EmailTags
EmailTags [{Name,Value}] for send-email / send-templated-email. Example:
[{"Name":"campaign","Value":"welcome"}].
This field is optional. The default is an empty list.
Allowed values: a list.

TemplateData
Template variable values JSON for send-templated-email. Wired to
Content.Template.TemplateData. Example: {"name":"Ada"}.
This field is optional. The default is an empty object.
Allowed values: an object.

Output port: output
This port is required. Result object. Success: {status:'ok', http_status, data}. Ingress
operations return a message telling the operator to use a BPMN message event. Secrets
never appear. Errors raise a BPMN error for the error boundary event (INVALID_INPUT,
AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Present on HTTP success. EXACT: ok.
This field is optional.
Allowed values: any text.

http_status
Upstream HTTP status. Example: 200.
This field is optional. The default is 0.
Allowed values: a number.

data
Parsed JSON body from the provider, or raw text if not JSON. Never contains secrets.
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Default operation when INPUT omits operation. EXACT: send-email, send-templated-email,
create-template, get-template, list-templates, update-template, delete-template,
create-custom-verification-template, get-custom-verification-template,
list-custom-verification-templates, update-custom-verification-template,
delete-custom-verification-template, create-identity, listen. listen/send-and-wait
instruct the operator to use BPMN message events.
This setting is required. The default is send-email.
Allowed values: send-email, send-templated-email, create-template, get-template,
list-templates, update-template, delete-template, create-custom-verification-template,
get-custom-verification-template, list-custom-verification-templates,
update-custom-verification-template, delete-custom-verification-template,
create-identity, or listen.

AWS access key
Stored name: access_key_id. IAM access key ID used as the SigV4 credential. StudioQuack
secret. Never log. Prefer IAM least privilege ses:SendEmail. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

region
AWS region for https://email.{region}.amazonaws.com (SESv2). Example: us-east-1.
Required for SigV4.
This setting is required. The default is us-east-1.
Allowed values: any text.

Aws Secret Access Key
Stored name: aws_secret_access_key. IAM secret access key for SigV4 signing (StudioQuack
secret). Never log. Never put on INPUT.
This setting is required.
Allowed values: a secret value.

AWS session token
Stored name: session_token. Optional STS session token. When set, this node adds
x-amz-security-token. Empty for long-lived keys. StudioQuack secret. Never logged.
This setting is optional.
Allowed values: a secret value.

ConfigurationSetName
Default ConfigurationSetName on send-email / send-templated-email when INPUT omits it.
This setting is optional.
Allowed values: any text.

Templatedata
Template variable values JSON for send-templated-email. Wired to
Content.Template.TemplateData. Example: {"name":"Ada"}.
This setting is optional. The default is an empty object.
Allowed values: an object.

Timeout (seconds)
Stored name: timeout_seconds. Connect+read timeout for each official HTTPS call.
Positive integer. Default 25. 0/blank → 25.
This setting is optional. The default is 25.
Allowed values: a number.

FromEmailAddress
Default verified sender when INPUT FromEmailAddress is empty.
This setting is optional.
Allowed values: any text.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
