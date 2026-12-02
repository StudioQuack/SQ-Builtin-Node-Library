LDAP

What this node is for
This node searches, compares, creates, updates, deletes, and renames entries in an LDAP directory you run. Use LDAPS, or LDAP with StartTLS. A cleartext connection is off unless you turn it on for a lab. The bind password is never logged. Filter values and name parts built from input are escaped before they are sent.

How it works
Set the directory address, the bind DN, and the bind password. The address is an ldap or ldaps URL. StartTLS defaults to true and upgrades an ldap address before the bind. It is ignored for ldaps. Allow plain LDAP defaults to false. Leave it false outside a lab.

Search uses a filter and a base DN. Compare checks one attribute. Create adds an entry. Update replaces attributes. Delete removes an entry. Rename moves it to a new DN.

If you build the DN from a type and a value, the value is escaped. Prefer that when the value comes from input. A hand-written DN is used when you set dn. A parent DN falls back to the base DN setting.

There is no vendor HTTP API and no webhook listener.

The operation is required on the setting. Default search. The input can override it.

Input port: input
This port is required. Send one object. Do not put the bind password on this port.

filter
A search filter you write yourself. Optional. Used when you are not building the filter from an attribute and a value.
Allowed values: an LDAP filter, such as a uid equality.

filter_attribute
The attribute for a built equality filter. Optional. Combined with filter_value. The value is escaped.
Allowed values: an attribute type, such as uid.

filter_value
The value for that equality filter. Optional. It is escaped, including star, parenthesis, backslash, and a null character.
Allowed values: text, such as ada.

dn
The target entry. Optional. Used as the search base, or the entry to compare, create, update, delete, or rename.
Allowed values: a distinguished name. Prefer rdn_type and rdn_value when the value comes from input.

rdn_type
The attribute of a relative name you build. Optional. The value is escaped.
Allowed values: an attribute type, such as uid.

rdn_value
The value of that relative name. Optional. It is escaped.
Allowed values: text, such as ada.

parent_dn
The parent appended after a built relative name. Optional. If empty, the base DN setting is used.
Allowed values: a distinguished name, such as ou=people,dc=example,dc=org.

new_dn
The destination name for a rename. Optional. Required for rename.
Allowed values: a distinguished name.

attributes
The attributes to add or replace. Optional. Sent on create and update.
Allowed values: an object. Each value is text or a list of text. An example includes objectClass and cn.

attribute
The attribute to compare. Optional. Required for compare.
Allowed values: an attribute type, such as employeeNumber.

value
The value to compare. Optional. Required for compare. It is escaped.
Allowed values: text, such as 42.

scope
How far a search looks. Optional. Default sub.
Allowed values: base, object, one, onelevel, or sub.

return_attributes
Which attributes a search returns. Optional.
Allowed values: a list of attribute names, such as cn and mail. An empty list uses the server default.

Output port: output
You receive this object when the step succeeds. The bind password is never included.

status
Whether the step succeeded.
Allowed values: the exact word ok.

data
The result. A search has entries, a count, and whether the result was truncated. A compare has matched and the dn. Create, update, and delete have the dn. Rename has the dn and the new dn.
Allowed values: an object. Entries can contain personal data. Do not log them.

Settings

Operation
Required. The action used when the input does not set one. Default search.
Allowed values: search, compare, create, update, delete, rename.

Url
Required. The directory address.
Allowed values: an ldaps address, or an ldap address that you upgrade with StartTLS. An example is ldaps://dir.example.org:636.

Bind Dn
Required. The account that binds.
Allowed values: a distinguished name, such as cn=workflow,dc=example,dc=org.

Bind Password
Required. The bind password. Never log it.
Allowed values: the password for that bind DN.

Start Tls
Optional. Whether to upgrade an ldap address before bind. Default true. Ignored for ldaps.
Allowed values: true or false.

Allow Plain Ldap
Optional. Whether to allow a cleartext ldap address with no StartTLS. Default false. Use this only in a lab.
Allowed values: true or false.

Base Dn
Optional. The search base, and the parent DN when the input does not set dn or parent_dn.
Allowed values: a distinguished name, or empty.

Timeout Seconds
Optional. The connect, read, and search time limit. Default 25. A value of 0 or below uses 25 seconds. The limit is capped at 60 seconds.
Allowed values: a positive number of seconds up to 60.

When the call fails
Success sets status to ok and puts the result in data. A failure raises an error the workflow can catch, and the bind password is removed from the message.

INVALID_INPUT means a search has no filter and no attribute and value, a compare is missing the attribute or the value, a write is missing a DN, or a rename is missing new_dn. Scope must be one of the values above.

AUTH_FAILED means the bind DN or password was rejected, or the account cannot perform that operation.

RATE_LIMITED is not a typical LDAP response. A server can still refuse a busy connection.

A name that starts with HTTP_ does not apply. Directory errors come back as the step error. A missing entry is a failed search or compare result in data, with matched false on a compare.

REQUEST_FAILED means the directory did not answer in time, the certificate check failed, or a cleartext address was refused because Allow Plain Ldap is false and StartTLS did not run.
