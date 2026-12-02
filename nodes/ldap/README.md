LDAP

What this node is for

This node searches and edits entries in an LDAP directory you host. Use it when a workflow needs
to look up or change a directory record.

How it works

You point the node at your directory and bind with a directory account. Use LDAPS or StartTLS.
Plain LDAP is refused unless you explicitly allow it. The bind password stays in settings.
Search filters and names built from input are escaped. Fields you send on the input override the
same fields in settings when they are not blank. Secrets stay in settings.

Input port: input

This port is required. Send one object. One LDAP operation. Set operation (or rely on settings).
Secrets stay in settings. Example operation: 'search'.

filter
operator-authored RFC 4515 filter for search when not building from
filter_attribute+filter_value. Example: '(uid=ada)'.
Optional. Text.
Allowed values: text, as described above.

filter_attribute
attribute type used to build an equality filter. Combined with filter_value; the value is
escaped (RFC 4515). Example: 'uid'.
Optional. Text.
Allowed values: text, as described above.

filter_value
assertion value for a built equality filter. Escaped per RFC 4515 ( \ and NUL). Example: 'ada'.
Optional. Text.
Allowed values: text, as described above.

dn
operator-authored target DN for search base, compare, create, update, delete, rename. Prefer
rdn_type+rdn_value when the value comes from input. Example: 'uid=ada,dc=example,dc=org'.
Optional. Text.
Allowed values: text, as described above.

rdn_type
RDN attribute type when assembling a DN from input. Value is escaped (RFC 4514). Example: 'uid'.
Optional. Text.
Allowed values: text, as described above.

rdn_value
RDN attribute value when assembling a DN from input. Escaped per RFC 4514. Example: 'ada'.
Optional. Text.
Allowed values: text, as described above.

parent_dn
parent DN appended after a built RDN. Falls back to settings base_dn. Example:
'ou=people,dc=example,dc=org'.
Optional. Text.
Allowed values: text, as described above.

new_dn
destination DN for rename. Example: 'uid=ada-l,ou=people,dc=example,dc=org'.
Optional. Text.
Allowed values: text, as described above.

attributes
attribute map for create (Add) and update (Modify REPLACE). Values are strings or string lists.
Example: {"objectClass":["inetOrgPerson"],"cn":"Ada"}.
Optional. An object.
Allowed values: an object, as described above.

attribute
attribute type for compare. Example: 'employeeNumber'.
Optional. Text.
Allowed values: text, as described above.

value
assertion value for compare. Escaped per RFC 4515. Example: '42'.
Optional. Text.
Allowed values: text, as described above.

scope
search scope. Accepted values: base or object or one or onelevel or sub (default). Example:
'sub'.
Optional. Text. The stored default is sub.
Allowed values: base or object or one or onelevel or sub (default).

return_attributes
attribute types to return on search. Empty means the server default. Example: ["cn","mail"].
Optional. A list.
Allowed values: a list, as described above.

Output port: output

You receive one object on this port. Result as JSON (status/data). Search returns
entries/count/truncated; compare returns matched; create/update/delete/rename return dn. A
failed call raises an error the workflow can catch on an error boundary.

status
Present on success. The only accepted value is 'ok'.
Optional. Text.
Allowed values: ok.

data
Operation payload. search: {entries, count, truncated}. compare: {matched, dn}.
create/update/delete: {dn}. rename: {dn, new_dn}.
Optional. An object.
Allowed values: an object, as described above.

Settings

Operation
The stored name is operation. Which capability to run. Accepted values: search or compare or
create or update or delete or rename. Required. Example: 'search'.
Required. A choice. The stored default is search.
Allowed values: search, compare, create, update, delete, rename.

Url
The stored name is url. ldap:// or ldaps:// URL (RFC 4516). Required. Use ldaps:// or ldap://
with start_tls. Example: 'ldaps://dir.example.org:636'.
Required. Text.
Allowed values: text, as described above.

Bind Dn
The stored name is bind_dn. Bind DN. Required. Example: 'cn=workflow,dc=example,dc=org'.
Required. Text.
Allowed values: text, as described above.

Bind Password
The stored name is bind_password. Bind password. Secret. Must stay type password; never logged
or echoed.
Required. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Start Tls
The stored name is start_tls. Upgrade ldap:// with StartTLS before bind. Default true. Ignored
for ldaps://.
Optional. A choice. The stored default is true.
Allowed values: false, true.

Allow Plain Ldap
The stored name is allow_plain_ldap. Permit cleartext ldap:// without StartTLS. Default false.
Lab only.
Optional. A choice. The stored default is false.
Allowed values: false, true.

Base Dn
The stored name is base_dn. Default search base and parent DN when input omits dn / parent_dn.
Optional. Text.
Allowed values: text, as described above.

Timeout Seconds
The stored name is timeout_seconds. Connect+read / search timeLimit in seconds. Positive
integer. Blank/0/negative becomes 25. Capped at 60.
Optional. A number. The stored default is 25.
Allowed values: a number, as described above.

When the call fails

On success, status is ok. data is the payload when the operation returns one. http_status is
present when the call used HTTP, and it is absent for work that stays inside the workflow. A
failed call raises an error the workflow can catch on an error boundary. Look for INVALID_INPUT
when a required field is missing or a value is not allowed, AUTH_FAILED when the credential was
rejected, RATE_LIMITED when the service is throttling, HTTP_ followed by the status when the
service returned an error status, REQUEST_FAILED when the call could not be completed. The error
does not include secrets. Check the operation, the required fields for that operation, the
credential, and the identifiers the call needs, such as an id or a host. If the service returns
a message inside data, read that message before you retry.
