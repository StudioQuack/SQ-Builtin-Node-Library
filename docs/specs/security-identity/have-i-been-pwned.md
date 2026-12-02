HAVE I BEEN PWNED

What this node is for
This node checks whether an account appears in a breach or a paste, checks a verified domain, checks a password by a short hash prefix, and reads the subscription status. Email addresses are personal data. Never send a full password or a full email hash. For a password, send only the first 5 characters of the SHA-1 hash. For the account range, send only the first 6 characters of the SHA-1 hash of the email.

How it works
Account, domain, paste, and subscription calls go to https://haveibeenpwned.com/api/v3. The password range goes to https://api.pwnedpasswords.com/range/ and the prefix. The key is sent in the header hibp-api-key. It must be a 32-character hexadecimal subscription key for the paid calls. The password range does not need that key in the same way, but this node still has the key as a required setting.

Breached account is GET /breachedAccount/ and the account. Breached domain is GET /breachedDomain/ and the domain. Paste account is GET /pasteAccount/ and the account. Subscription status is GET /subscription/status. The account range is GET /breachedaccount/range/ and the prefix.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used. The default is breached-account.

Input port: input
This port is required. Send one object. Do not put the API key or a password on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: breached-account, breached-domain, paste-account, pwned-password, subscription-status, breached-account-range.

account
The email or username. Optional on the port. Required for breached-account and paste-account. This is personal data. Do not log it.
Allowed values: an email address or a username.

domain
A verified domain, or a domain filter on a breached account. Optional on the port. Required for breached-domain. Also sent on breached-account when set.
Allowed values: a domain you have verified with Have I Been Pwned.

truncateResponse
Whether the breached-account response is shortened. Optional. Sent on breached-account.
Allowed values: the value the account call accepts, or empty.

includeUnverified
Whether to include unverified breaches. Optional. Sent on breached-account.
Allowed values: the value the account call accepts, or empty.

prefix
The hash prefix. Optional on the port. Required for pwned-password and breached-account-range.
Allowed values: for a password, the first 5 hexadecimal characters of the SHA-1 hash. If mode is ntlm, the first 5 characters of the NTLM hash. For an account range, the first 6 hexadecimal characters of the SHA-1 hash of the email. Never send the rest of the hash or the password.

mode
How the password range is hashed. Optional. Sent on pwned-password.
Allowed values: leave it empty for SHA-1 suffixes. Send ntlm for an NTLM prefix.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when the service returns a status from 200 to 299. It is absent when the call fails. A password range returns text, not a JSON object of breaches. Read data.

http_status
The status code from the service.
Allowed values: a number. A 404 on an account call means that account was not found in a breach. Treat that as not breached, not as a bad key.

data
The parsed body, or the raw text of a password range.
Allowed values: an object, or text for the range response.

Settings

Operation
Required. The call used when input operation is blank. Default breached-account.
Allowed values: breached-account, breached-domain, paste-account, pwned-password, subscription-status, breached-account-range.

HIBP API key
Required on this node. Sent as hibp-api-key. Never log it. Account, domain, paste, and subscription calls need a 32-character hexadecimal key from a paid plan.
Allowed values: a 32-character hexadecimal subscription key.

Timeout (seconds)
Optional. How long to wait. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message. Do not log the account or the hash prefix together with a result in a way that rebuilds the password.

INVALID_INPUT means an account, domain, or prefix is missing, or the prefix is not the short length named above.

AUTH_FAILED means the key was rejected or it is not a 32-character hexadecimal subscription key.

RATE_LIMITED means Have I Been Pwned asked you to slow down. The plan sets the rate.

A name that starts with HTTP_ and a status number means the service returned an error status. Read http_status. 404 on an account is a clean result. 401 is a bad key.

REQUEST_FAILED means the call did not finish, such as a timeout.
