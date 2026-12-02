AWS COMPREHEND

What this node is for
Official Amazon Comprehend JSON 1.1 API (2017-11-27). POST
https://comprehend.{region}.amazonaws.com/ signed with AWS SigV4 (service comprehend).

How it works
Content-Type application/x-amz-json-1.1 and X-Amz-Target Comprehend_20171127.{Action}
are set per operation. operation selects DetectSentiment, DetectEntities,
DetectKeyPhrases, DetectDominantLanguage (catalog detect_language), DetectSyntax,
DetectPiiEntities. IAM keys are StudioQuack secrets (access_key_id, secret_access_key,
optional session_token). Never log credentials. Docs:
https://docs.aws.amazon.com/comprehend/latest/APIReference/Welcome.html. Errors raise a
BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED,
HTTP_status, REQUEST_FAILED); secrets are redacted. The host comes from the settings,
because the definition does not fix a single address. Each request is signed with AWS
Signature Version 4 using the access_key_id and secret_access_key settings. If
timeout_seconds is empty, the call waits 25 seconds. Each operation does one call. The
public Comprehend API reference is the set of detect actions for sentiment, entities,
key phrases, language, syntax, and PII. This node calls those actions and signs each
request with AWS Signature Version 4.

detect_sentiment
Sends POST /. This call needs Text.

detect_entities
Sends POST /. This call needs Text.

detect_key_phrases
Sends POST /. This call needs Text.

detect_language
Sends POST /. This call needs Text.

detect_syntax
Sends POST /. This call needs Text.

detect_pii
Sends POST /. This call needs Text.

Input port: input
This port is required. Official Comprehend JSON fields for the selected operation. Use
AWS names Text and LanguageCode. Do not put access_key_id or secret_access_key here.
Example: {"Text":"The product works well.","LanguageCode":"en"}.

operation
Overrides config operation when non-blank. EXACT: detect_sentiment, detect_entities,
detect_key_phrases, detect_language, detect_syntax, detect_pii.
This field is optional. The default is detect_sentiment.
Allowed values: any text.

Text
UTF-8 text. Required for every operation. Sentiment/key phrases/syntax max 5 KB;
entities/PII max 100 KB.
This field is optional.
Allowed values: any text.

LanguageCode
AWS LanguageCode. Sentiment/entities/key phrases: en, es, fr, de, it, pt, ar, hi, ja,
ko, zh, zh-TW.
This field is optional.
Allowed values: any text.

Output port: output
This port is required. Success: status=ok, http_status, data (Comprehend JSON). Errors
raise a BPMN error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, HTTP_status, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
This field is optional.
Allowed values: any text.

http_status
Upstream status code.
This field is optional. The default is 0.
Allowed values: a number.

data
Provider JSON (Sentiment, Entities, KeyPhrases, Languages, SyntaxTokens, Entities for
PII).
This field is optional. The default is an empty object.
Allowed values: an object.

Settings

Operation
Default Comprehend action when input.operation is blank. EXACT: detect_sentiment,
detect_entities, detect_key_phrases, detect_language, detect_syntax, detect_pii. Maps to
X-Amz-Target Comprehend_20171127.{Action} (DetectDominantLanguage for detect_language).
This setting is required. The default is detect_sentiment.
Allowed values: detect_sentiment, detect_entities, detect_key_phrases, detect_language,
detect_syntax, or detect_pii.

AWS access key ID
Stored name: access_key_id. IAM access key ID used as the SigV4 credential. StudioQuack
secret. Never on INPUT. Never logged.
This setting is required.
Allowed values: a secret value.

AWS secret access key
Stored name: secret_access_key. IAM secret access key used to sign SigV4. StudioQuack
secret. Never logged.
This setting is required.
Allowed values: a secret value.

AWS session token
Stored name: session_token. Optional STS session token. When set, this node adds
x-amz-security-token. Empty for long-lived keys. StudioQuack secret. Never logged.
This setting is optional.
Allowed values: a secret value.

AWS region
Stored name: region. Region in the official host comprehend.{region}.amazonaws.com.
Example: us-east-1. Required.
This setting is required. The default is us-east-1.
Allowed values: any text.

Timeout (seconds)
Stored name: timeout_seconds. HTTP timeout. Default 25. Floor 1.
This setting is optional. The default is 25.
Allowed values: a number.

When the call fails
When the call fails, read the output and the run error. A success includes status. The
vendor body is in data when the call succeeds. Check every required setting, every
required input field, the host, and the credential. A rate limit or an HTTP error from
the vendor stops the call. The error text should not contain the secret.
