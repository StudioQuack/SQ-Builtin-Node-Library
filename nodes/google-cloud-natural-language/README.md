GOOGLE CLOUD NATURAL LANGUAGE

What this node is for

This node analyzes text with Cloud Natural Language. It can score sentiment, find entities, classify the text, and moderate it. operation: analyze_sentiment (POST /v2/documents:analyzeSentiment), analyze_entities (POST /v2/documents:analyzeEntities), classify (POST /v2/documents:classifyText), moderate_text (POST /v2/documents:moderateText). analyze_syntax is v1-only and is omitted.

How it works

The node calls https://language.googleapis.com. The credential in settings is sent in the x-goog-api-key header. Set the operation on the node, or send operation on the input to override it. A blank field is left out of the request. The reply is on the output port.

analyze_sentiment
Sends POST https://language.googleapis.com/v2/documents:analyzeSentiment. No input field is required beyond the settings.

analyze_entities
Sends POST https://language.googleapis.com/v2/documents:analyzeEntities. No input field is required beyond the settings.

classify
Sends POST https://language.googleapis.com/v2/documents:classifyText. No input field is required beyond the settings.

moderate_text
Sends POST https://language.googleapis.com/v2/documents:moderateText. No input field is required beyond the settings.

Input port: input

This port is required. Send one object. Natural Language v2 call. Set operation plus document or type+content (or gcsContentUri). Do not put api_key here. Example: {"operation":"classify","type":"PLAIN_TEXT","content":"The restaurant was excellent."}.

operation
Overrides config operation. EXACT: analyze_sentiment or analyze_entities or classify or moderate_text.
Optional. Text.
Allowed values: analyze_sentiment, analyze_entities, classify, or moderate_text.

document
Official Document object escape hatch {type, content or gcsContentUri, languageCode}. Merged with type/content/languageCode/gcsContentUri via bodyMap. Example: {"type":"PLAIN_TEXT","content":"Great product."}.
Optional. Object.
Allowed values: One object. Leave it empty to omit it.

encodingType
Offset encoding for sentiment/entities. EXACT: NONE or UTF8 or UTF16 or UTF32. Omit to use API default.
Optional. Text.
Allowed values: NONE or UTF8 or UTF16 or UTF32.

modelVersion
Optional moderate_text modelVersion. EXACT: MODEL_VERSION_UNSPECIFIED or MODEL_VERSION_1 or MODEL_VERSION_2. v2 adds severity for a subset of categories. Omit then API default (v1 confidence only).
Optional. Text.
Allowed values: MODEL_VERSION_UNSPECIFIED or MODEL_VERSION_1 or MODEL_VERSION_2.

type
Document.type for every operation. EXACT: PLAIN_TEXT or HTML. Required by the API when building document from content (not when a full document object is sent). Example: PLAIN_TEXT. On classify, the node writes it to document.type.
Optional. Text.
Allowed values: PLAIN_TEXT or HTML.

content
Document.content, the text to analyse. Use this or gcsContentUri (not both). Example: The restaurant was excellent. Used by analyze_sentiment, analyze_entities, classify, moderate_text. On classify, the node writes it to document.content.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

languageCode
Document.languageCode (ISO / BCP-47). Omit to auto-detect. Example: en. Used by all four operations. On classify, the node writes it to document.languageCode.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

gcsContentUri
Document.gcsContentUri when the text lives in Cloud Storage. Form: gs://bucket/object. Mutually exclusive with content. On classify, the node writes it to document.gcsContentUri.
Optional. Text.
Allowed values: Text this field accepts. Leave it empty to omit it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (v2 JSON). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Present when the result includes it. Text.
Allowed values: Text this field accepts.

http_status
Upstream status code.
Present when the result includes it. Number.
Allowed values: A number.

data
Provider JSON (documentSentiment, entities, categories, moderationCategories).
Present when the result includes it. Object.
Allowed values: One object.

Settings

Operation
Stored as operation. Default v2 method. EXACT: analyze_sentiment or analyze_entities or classify or moderate_text. classify = POST /v2/documents:classifyText. moderate_text = POST /v2/documents:moderateText. analyze_syntax is not in v2.
Required. Choice. Default is analyze_sentiment.
Allowed values: analyze_sentiment, analyze_entities, classify, or moderate_text.

API key
Stored as api_key. Google Cloud API key with Cloud Natural Language API enabled. Sent as x-goog-api-key. StudioQuack secret. Never on input. Never logged. OAuth access tokens are not minted by the connector.
Required. Secret text.
Allowed values: Secret text. Keep it in settings.

Timeout (seconds)
Stored as timeout_seconds. HTTP timeout. Default 25. Floor 1.
Optional. Number. Default is 25.
Allowed values: A number. Leave it empty to omit it.

When the call fails

Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error that includes the status code, REQUEST_FAILED); secrets are redacted. Check the credential in settings, the operation you chose, and every field that operation requires. A 401 or 403 means the credential is missing or not permitted. A 404 means an id or address does not match. A 429 means the provider rate limit was hit. A timeout means the provider did not answer inside the timeout setting. The error text leaves secrets out.
