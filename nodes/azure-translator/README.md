AZURE TRANSLATOR

What this node is for

Official Azure Translator REST api-version=2026-06-06 (GA, not backward compatible with v3.0) on INPUT input to OUTPUT output. Remaining operations: translate (POST /translate) and transliterate (POST /transliterate).

How it works

Calls go to https://api.cognitive.microsofttranslator.com. The node sends the header Ocp-Apim-Subscription-Key set to the subscription_key setting, with no scheme added in front. Store it as a secret. It is never logged. Pick an operation, then send the fields that operation needs. A successful call returns the output fields below. A failed call raises a workflow error you can catch with an error boundary event.

Operations

translate
POST /translate?api-version=2026-06-06. Requires inputs.

transliterate
POST /transliterate?api-version=2026-06-06. Requires language, fromScript, toScript, and inputs. Query fields: language, fromScript, and toScript.

Input port: input

This port is required. Send one object. Per-operation fields. translate requires body inputs (official array of {text, language?, targets:[{language}]}).

language
transliterate query language (ISO). Example: ja.
Optional on the form. Required for transliterate.
Allowed values: text.

fromScript
transliterate source script. Example: Jpan.
Optional on the form. Required for transliterate.
Allowed values: text.

toScript
transliterate target script. Example: Latn.
Optional on the form. Required for transliterate.
Allowed values: text.

inputs
Official Translator JSON array. translate: [{"text":"Hello","targets":["es"]}]. transliterate: [{"text":"こんにちは","language":"ja","fromScript":"Jpan","toScript":"Latn"}].
Optional on the form. Required for translate and transliterate.
Allowed values: an object.

Output port: output

You receive this object when the call succeeds. Success: status=ok, http_status, data (Translator JSON array). Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ and the status code, REQUEST_FAILED); secrets are redacted.

status
ok on HTTP 2xx. Absent on failure.
Optional.
Allowed values: text.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Parsed Translator JSON.
Optional.
Allowed values: an object.

Settings

Operation
Official Translator 2026-06-06 verb. EXACT: translate, transliterate. Default translate = POST /translate?api-version=2026-06-06.
Required.
Default: translate.
Allowed values: translate, transliterate.

Subscription Key
Azure Translator / Foundry key. Sent as Ocp-Apim-Subscription-Key. StudioQuack secret only.
Required.
Allowed values: a secret value. It is never logged.

Region
Resource region for multi-service / regional keys (e.g. westeurope). Sent as Ocp-Apim-Subscription-Region when set; omitted when blank.
Optional.
Allowed values: text.

Inputs
Official Translator JSON array. translate: [{"text":"Hello","targets":["es"]}]. transliterate: [{"text":"こんにちは","language":"ja","fromScript":"Jpan","toScript":"Latn"}].
Optional.
Allowed values: an object.

Toscript
transliterate target script. Example: Latn.
Optional.
Allowed values: text.

Language
transliterate query language (ISO). Example: ja.
Optional.
Allowed values: text.

Fromscript
transliterate source script. Example: Jpan.
Optional.
Allowed values: text.

Timeout (seconds)
HTTP timeout. Default 25. Floor 1.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED. Secrets are removed from the message. Check the credential in the settings and every field that operation requires. A 401 or 403 means the credential is missing, expired, or not allowed to call that action. A 404 means the id or path does not match a record. A 429 means the vendor is limiting the call. Retry later.
