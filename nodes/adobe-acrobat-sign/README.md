Adobe Acrobat Sign

What this node is for

Acrobat Sign REST API v6. Official API https://developer.adobe.com/acrobat-sign/docs/overview/developer_guide/apiusage.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.{shard}.adobesign.com/api/rest/v6. One node; pick operation. Upload/download/convert/sign payloads use type file (a platform file Never inline bytes or base64 as the stored type.) the engine + the operation list. Discover api_access_point via GET /base_uris. Enterprise provisioned; regional shards.

The calls you can run

agreement_create
Agreement Create. Method POST. Path /agreements. Body fields: name, fileInfos, participantSetsInfo, signatureType, and state. The body is sent as application/json.

agreement_get
Agreement Get. Method GET. Path /agreements/{agreement_id}. The call requires agreement_id. The body is sent as application/json.

agreement_cancel
Agreement Cancel. Method PUT. Path /agreements/{agreement_id}/state. The call requires agreement_id. Body fields: state and comment. The body is sent as application/json.

agreement_documents
Agreement Documents. Method GET. Path /agreements/{agreement_id}/combinedDocument. The call requires agreement_id. The body is sent as application/json.

webhook_listen
Listen (Webhook). This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

group_get
Group Get. Method GET. Path /groups/{group_id}. The call requires group_id. The body is sent as application/json.

workflow_get
Workflow Get. Method GET. Path /workflows/{workflow_id}. The call requires workflow_id. The body is sent as application/json.

webform_get
Webform Get. Method GET. Path /widgets/{widget_id}. The call requires widget_id. The body is sent as application/json.

megasign_get
Megasign Get. Method GET. Path /megaSigns/{megasign_id}. The call requires megasign_id. The body is sent as application/json.

Input port: input

This port is required. Send one object. Per-operation fields. Do not put secrets on this port.

operation
Overrides config operation. Accepted: agreement_create, agreement_get, agreement_cancel, agreement_documents, webhook_listen, group_get, workflow_get, webform_get, megasign_get. webhook_listen (incoming webhook) is configured on the node via webhook_key (the webhook key) for inbound webhooks (does not use the input port).
Optional.
Allowed values: agreement_create (Agreement Create), agreement_get (Agreement Get), agreement_cancel (Agreement Cancel), agreement_documents (Agreement Documents), webhook_listen (Listen (Webhook)), group_get (Group Get), workflow_get (Workflow Get), webform_get (Webform Get), or megasign_get (Megasign Get). Default is agreement_create.

name
Agreement name for agreement_create. Example: NDA.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

fileInfos
Documents for agreement_create. JSON array of {libraryDocumentId} or {transientDocumentId} or {urlFileInfo:{url}}. Example: [{"libraryDocumentId":"CBJCHBCAABAA…"}].
Optional.
Allowed values: a list. Default is an empty list.

participantSetsInfo
Signer sets for agreement_create. JSON array of {memberInfos:[{email}], role, order}. role  Example: [{"memberInfos":[{"email":"ada@example.com"}],"role":"SIGNER","order":1}].
Optional.
Allowed values: SIGNER, APPROVER, ACCEPTOR, CERTIFIED_RECIPIENT, FORM_FILLER, or DELEGATE_TO_SIGNER. Default is an empty list.

signatureType
Agreement_create signatureType.  Example: ESIGN.
Optional.
Allowed values: ESIGN or WRITTEN. Leave it empty when you do not need it.

state
Agreement_create: IN_PROCESS, DRAFT. agreement_cancel: CANCELLED. Example: IN_PROCESS.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

agreementId
URL path parameter agreementId for operations: agreement_get, agreement_cancel, agreement_documents. Required by: agreement_get, agreement_cancel, agreement_documents.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

comment
Cancel comment for agreement_cancel.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

groupId
URL path parameter groupId for operation: group_get. Required by: group_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

workflowId
URL path parameter workflowId for operation: workflow_get. Required by: workflow_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

widgetId
URL path parameter widgetId for operation: webform_get. Required by: webform_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

megaSignId
URL path parameter megaSignId for operation: megasign_get. Required by: megasign_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

agreement_id
Agreement id for agreement_get/cancel/documents.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

group_id
Group id for group_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

workflow_id
Workflow id for workflow_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

widget_id
Widget (web form) id for webform_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

megasign_id
MegaSign id for megasign_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success {status, http_status, data, file?}. Inbound webhook events () emit normalized event data on output. Secrets redacted. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Ok on success.
Required.
Allowed values: any text.

http_status
Upstream HTTP status.
Optional.
Allowed values: a number. Default is 0.

data
Parsed JSON body or text.
Optional.
Allowed values: an object. Default is an empty object.

file
Downloaded or converted bytes. a platform file Never inline bytes or base64 as the stored type.
Optional.
Allowed values: a platform file, not the raw file bytes. Leave it empty when you do not need it.

Settings

operation
Official HTTP verb for this invoke. Selecting webhook_listen (incoming webhook) reveals webhook_key (the webhook key) and provider verification fields (webhook_secret), does not use the input port, and The incoming webhook is delivered to this node.
Required.
Allowed values: agreement_create (Agreement Create), agreement_get (Agreement Get), agreement_cancel (Agreement Cancel), agreement_documents (Agreement Documents), webhook_listen (Listen (Webhook)), group_get (Group Get), workflow_get (Workflow Get), webform_get (Webform Get), or megasign_get (Megasign Get). Default is agreement_create.

Access Token
OAuth access token minted outside StudioQuack. Set shard to the account apiAccessPoint host fragment. StudioQuack secret binding. Never log.
Required.
Allowed values: the secret value.

shard
Account shard from GET /baseUris apiAccessPoint (na1, eu1, na4, …). Host is api.{shard}.adobesign.com.
Optional.
Allowed values: any text. Default is na1.

Agreement ID
Agreement id for agreement_get/cancel/documents.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Group ID
Group id for group_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Workflow ID
Workflow id for workflow_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Widget ID
Widget (web form) id for webform_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Megasign ID
MegaSign id for megasign_get.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Timeout Seconds
Connect+read timeout seconds. Default 60.
Optional.
Allowed values: a number. Default is 60.

Webhook Key
Engine Node-scoped API Key binding (the webhook key) routing inbound HTTP webhooks to this node via full URL key (.../runtime/message-events/ ) or X-SQ-WEBHOOK-KEY header (verified alongside the provider's secret header).
Optional. The form shows this when the operation is webhook_listen.
Allowed values: a webhook key for this node. Leave it empty when you do not need it.

Adobe Sign Client ID
Provider webhook secret verified in constant time against inbound header X-AdobeSign-ClientId. Never logged.
Optional. The form shows this when the operation is webhook_listen.
Allowed values: the secret value. Leave it empty when you do not need it.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
