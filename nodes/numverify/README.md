Numverify

What this node is for
This node checks whether a phone number is valid and returns the country, formats, carrier, and line type when Numverify has them.

How it works
The node calls GET https://apilayer.net/api/validate. The access key is sent as the query parameter access_key and stays on the node. Some current APILayer examples use https://api.apilayer.net/numverify/validate instead. This node uses the classic host https://apilayer.net/api. It does not call the countries list, and it does not send a JSONP callback. Those exist at Numverify and are not operations here.

number is required. Send an international number, such as 14158586273, without country_code. If the number is national, also send country_code as the two-letter country code. Do not send country_code together with an international number.

The phone number is personal data. The key is not written to the output.

Numverify can return HTTP 200 with success set to false and an error object. This node sets status to ok whenever the HTTP status is in the 200 range. Read data.valid and data.error before you treat the number as valid.

A successful body can include valid, number, local_format, international_format, country_prefix, country_code, country_name, location, carrier, and line_type. Location and carrier are sometimes missing.

Input port: input
This port is required. Send one object. Do not put the access key here.

country_code
The two-letter country code when number is a national number. Text. Optional. Example: US. Required by Numverify for a national number. Omit it for an international number. An unknown code comes back as an error inside data.

format
Whether to pretty-print the JSON. Number. Optional.
Default: 1.
Allowed value: 1, which pretty-prints the body. Numverify documents that form for debugging. It makes the payload larger. This node does not list another format value.

number
The phone number to check. Text. Required. Use international digits, or a national number plus country_code. Example: 14158586273.

Output port: output
You receive this object when Numverify returns a successful HTTP status. That can still be a logical failure inside data. A transport or authentication failure raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range. Also read data.valid and data.error.

http_status
Number. The HTTP status from Numverify.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. The access key is not included. Check valid. If success is false, the error object has a code, a type, and an info message. Common types include a missing number, a number that is not numeric, and an invalid country code.

Settings

Access Key
Required. Stored as access_key. Your Numverify access key, sent as the query parameter access_key. Store it as a secret.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 20 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget.

When the call fails
Check the error on the error boundary event, then check data even when status is ok. INVALID_INPUT means number was missing. AUTH_FAILED means the access key was missing or rejected. Numverify uses HTTP 403 for a bad key, and it can also return HTTP 200 with an error type for a missing key. RATE_LIMITED means the plan limit was hit. An error named HTTP_ and a status code means Numverify returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A national number without country_code, or country_code on an international number, comes back as an unsuccessful validation. Do not log the phone number.
