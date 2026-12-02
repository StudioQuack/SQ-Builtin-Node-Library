ABUSEIPDB

What this node is for
This node checks one IP address, reports an address, reads the blacklist, and checks a network block in AbuseIPDB API v2. An IP address can be personal data. Do not file a report unless a person has reviewed the evidence. Do not send passwords in the comment.

How it works
Calls go to https://api.abuseipdb.com/api/v2. The key is sent in the header Key, with no prefix. It is not put on the query string.

Check is GET /check and requires ipAddress. Report is POST /report as a form and requires ip and categories. Blacklist is GET /blacklist. Check block is GET /check-block and requires network, a CIDR. Encode the slash in the network if you build the address yourself. The node sends it as a query.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: check, report, blacklist, check-block.

ipAddress
The address to check. Optional on the port. Required for check.
Allowed values: an IPv4 or IPv6 address.

maxAgeInDays
How far back to look. Optional. Sent on check and check-block.
Allowed values: a number from 1 to 365. If you omit it, AbuseIPDB uses 30 days.

verbose
Whether check includes recent reports. Optional. Sent on check.
Allowed values: true or false.

ip
The address to report. Optional on the port. Required for report.
Allowed values: an IPv4 or IPv6 address.

categories
Why you are reporting the address. Optional on the port. Required for report.
Allowed values: a comma-separated list of category ids from the AbuseIPDB category list.

comment
Evidence for the report. Optional. Sent on report.
Allowed values: text. Keep personal data out of it. Do not include credentials.

timestamp
When the abuse happened. Optional. Sent on report.
Allowed values: an ISO 8601 time. Leave it empty and the server uses the current time.

confidenceMinimum
The lowest confidence to include on the blacklist. Optional. Sent on blacklist.
Allowed values: a number from 25 to 100. The default is 100.

limit
How many blacklist rows to return. Optional. Sent on blacklist. The plan caps this.
Allowed values: a number.

network
The block to check. Optional on the port. Required for check-block.
Allowed values: an IPv4 or IPv6 CIDR. The plan caps how large the block can be. Encode the slash.

onlyCountries
Countries to include on the blacklist. Optional. Sent on blacklist.
Allowed values: a comma-separated list of ISO 3166-1 alpha-2 codes, such as US,DE.

exceptCountries
Countries to leave off the blacklist. Optional. Sent on blacklist.
Allowed values: a comma-separated list of ISO 3166-1 alpha-2 codes.

ipVersion
Which IP version the blacklist returns. Optional. Sent on blacklist. The stored default is 0.
Allowed values: 4 or 6.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when AbuseIPDB returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from AbuseIPDB.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. It can identify an address and the reports about it.
Allowed values: an object.

Settings

Operation
Required. The call used when input operation is blank. Default check.
Allowed values: check, report, blacklist, check-block.

API key
Required. Sent as the header Key. Never log it. Never put it on the query string.
Allowed values: the API v2 key.

Timeout (seconds)
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a positive number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means check is missing ipAddress, report is missing ip or categories, check-block is missing network, maxAgeInDays is outside 1 to 365, or confidenceMinimum is outside 25 to 100.

AUTH_FAILED means the key was rejected.

RATE_LIMITED means AbuseIPDB asked you to slow down. Daily checks depend on the plan.

A name that starts with HTTP_ and a status number means AbuseIPDB returned an error status. Read http_status. A blacklist or block that is too large for the plan fails this way.

REQUEST_FAILED means the call did not finish, such as a timeout.
