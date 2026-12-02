AWS Comprehend

What this node is for

Amazon Comprehend, real-time NLP. Official Amazon Comprehend JSON 1.1 API (2017-11-27). POST https://comprehend.{region}.amazonaws.com/ signed with AWS SigV4 (service comprehend).

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. Requests are signed with AWS Signature Version 4 using access_key_id and secret_access_key. The service address starts at https://comprehend.{region}.amazonaws.com. Content-Type application/x-amz-json-1.1 and X-Amz-Target Comprehend_20171127.{Action} are set per operation. operation selects DetectSentiment, DetectEntities, DetectKeyPhrases, DetectDominantLanguage (catalog detect_language), DetectSyntax, DetectPiiEntities. IAM keys are StudioQuack secrets (access_key_id, secret_access_key, optional session_token). Docs: https://docs.aws.amazon.com/comprehend/latest/APIReference/Welcome.html. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

The calls you can run

detect_sentiment
Detect sentiment. Method POST. Path /. The call requires Text. Body fields: Text and LanguageCode. The body is sent as application/x-amz-json-1.1.

detect_entities
Detect entities. Method POST. Path /. The call requires Text. Body fields: Text and LanguageCode. The body is sent as application/x-amz-json-1.1.

detect_key_phrases
Detect key phrases. Method POST. Path /. The call requires Text. Body fields: Text and LanguageCode. The body is sent as application/x-amz-json-1.1.

detect_language
Detect language. Method POST. Path /. The call requires Text. Body fields: Text. The body is sent as application/x-amz-json-1.1.

detect_syntax
Detect syntax. Method POST. Path /. The call requires Text. Body fields: Text and LanguageCode. The body is sent as application/x-amz-json-1.1.

detect_pii
Detect pii. Method POST. Path /. The call requires Text. Body fields: Text and LanguageCode. The body is sent as application/x-amz-json-1.1.

Input port: input

This port is required. Send one object. Official Comprehend JSON fields for the selected operation. Use AWS names Text and LanguageCode. Do not put access_key_id or secret_access_key here. Example: {"Text":"The product works well.","LanguageCode":"en"}.

operation
When this is not empty, it overrides the setting. Accepted values: detect_sentiment, detect_entities, detect_key_phrases, detect_language, detect_syntax, detect_pii.
Optional.
Allowed values: detect_sentiment, detect_entities, detect_key_phrases, detect_language, detect_syntax, or detect_pii. Default is detect_sentiment.

Text
UTF-8 text. Required for every operation. Sentiment/key phrases/syntax max 5 KB; entities/PII max 100 KB.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

LanguageCode
AWS LanguageCode. Sentiment/entities/key phrases: en, es, fr, de, it, pt, ar, hi, ja, ko, zh, zh-TW.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (Comprehend JSON). A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (Sentiment, Entities, KeyPhrases, Languages, SyntaxTokens, Entities for PII).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default Comprehend action when input.operation is blank. Accepted values: detect_sentiment, detect_entities, detect_key_phrases, detect_language, detect_syntax, detect_pii. Maps to X-Amz-Target Comprehend_20171127.{Action} (DetectDominantLanguage for detect_language).
Required.
Allowed values: detect_sentiment, detect_entities, detect_key_phrases, detect_language, detect_syntax, or detect_pii. Default is detect_sentiment.

AWS access key ID
IAM access key ID used as the SigV4 credential. StudioQuack secret. Never on INPUT. Never logged.
Required.
Allowed values: the secret value.

AWS secret access key
IAM secret access key used to sign SigV4. StudioQuack secret. Never logged.
Required.
Allowed values: the secret value.

AWS session token
Optional STS session token. When set, the engine adds x-amz-security-token. Empty for long-lived keys. StudioQuack secret. Never logged.
Optional.
Allowed values: the secret value. Leave it empty when you do not need it.

AWS region
Region in the official host comprehend.{region}.amazonaws.com. Example: us-east-1. Required.
Required.
Allowed values: any text. Default is us-east-1.

Timeout (seconds)
HTTP timeout. Default 25. Floor 1.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
