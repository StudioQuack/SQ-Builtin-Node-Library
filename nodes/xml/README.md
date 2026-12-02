XML

What this node is for

Converts JSON to XML 1.0 and back. External entities and DTD fetch are disabled (XXE).

How it works

Set the operation on the node, or send operation on the input. XML runs that operation
and returns the output fields below. The payload is in data. json_to_xml reads item and
writes an XML 1.0 document. xml_to_json reads xml and writes JSON. External entities and
DTD fetching stay off.

Operations

Each name below is a value of the operation setting.

json_to_xml

Turns the item object into an XML 1.0 document. root_name is the root element. attr_key
marks attributes. cdata wraps text as character data when true.

xml_to_json

Turns the xml string into JSON.

Input port: input

This port is required. Send one object. Do not put secrets on this port. One XML
operation. Set operation (or rely on config). Secrets stay in settings. Example
operation: 'json_to_xml'.

item

JSON for json_to_xml. Optional.
Allowed values: an object.

xml

XML document for xml_to_json. Optional.
Allowed values: text.

Output port: output

The node returns one object on this port. Result as JSON (status/data). Secrets
redacted. File-producing ops also set file (type file). Errors raise a workflow error
for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status
code, REQUEST_FAILED); secrets are redacted.

status

Present on success. Accepted values: 'ok'. Optional.
Allowed values: ok.

data

Operation payload (parsed JSON or engine result). Absent when unused. Optional.
Allowed values: an object.

http_status

HTTP status when the op is an official HTTP call. Absent for in-process ops. Optional.
Allowed values: a number.

Settings

These values are stored on the node. A matching input field overrides the setting when
the call says it does.

Operation

Which capability to run. Accepted values: json_to_xml or xml_to_json. Required. Example:
'json_to_xml'.
Allowed values: json_to_xml and xml_to_json.
Default: json_to_xml.

Property

Wrapper property name when converting a fragment. Optional.
Allowed values: text.

Root Name

Root element name for json_to_xml. Default 'root'. Optional.
Allowed values: text.
Default: root.

Attr Key

JSON key prefix treated as attributes. Default '@'. Optional.
Allowed values: text.
Default: @.

Cdata

Wrap text in CDATA. Default false. Optional.
Allowed values: false and true.
Default: false.

Item

JSON object or array to encode. INPUT wins. Optional.
Allowed values: an object.

Xml

XML document. INPUT wins. Optional.
Allowed values: text.

Timeout Seconds

Connect+read / run budget in seconds. Positive integer. Blank/0/negative → 25. Keep at
or below the sandbox request budget. Example: 25. Optional.
Allowed values: a number. Leave it blank when you do not want to send one.
Default: 25.

When the call fails

A failed call raises a workflow error that an error boundary event can catch. The code
is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP followed by the status code, or
REQUEST_FAILED. Secrets are removed from the message. Check the credential, the
operation or action name, and every field that the chosen call requires. If the call
times out, raise the timeout setting or send a smaller request. Result as JSON
(status/data). Secrets redacted. File-producing ops also set file (type file). Errors
raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED,
RATE_LIMITED, an HTTP status code, REQUEST_FAILED); secrets are redacted.
