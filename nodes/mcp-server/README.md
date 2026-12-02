MCP SERVER

What this node is for

This node calls one remote MCP server over HTTP. Use it to list or call the tools, resources,
and prompts that server exposes.

How it works

You point the node at one remote MCP server address and choose a method. Each run initializes a
session, sends that one method, and closes the session when the server issued a session id. This
node does not start a local process, and it does not listen for inbound calls. Fields you send
on the input override the same fields in settings when they are not blank. Secrets stay in
settings.

Input port: input

This port is required. Send one object. One MCP call. operation and server_url override settings
when set. Secrets stay in settings. Example operation: call_tool.

operation
list_tools or call_tool or list_resources or read_resource or list_resource_templates or
list_prompts or get_prompt or ping. Overrides settings. Blank uses settings, then list_tools.
Optional. Text.
Allowed values: text, as described above.

server_url
Absolute http or https MCP endpoint for this call. Overrides settings. No userinfo. Must not
contain auth_token.
Optional. Text.
Allowed values: text, as described above.

tool_name
Tool name for call_tool. Required for that operation. Max 256 characters. No control characters.
Optional. Text.
Allowed values: text, as described above.

arguments
JSON object passed as tools/call arguments. Omit or {} when the tool takes none. A JSON object
string is accepted. Max 256 KiB.
Optional. An object.
Allowed values: an object, as described above.

uri
Resource URI for read_resource. Required for that operation. Sent to the MCP server as a string;
this node does not fetch the URI itself.
Optional. Text.
Allowed values: text, as described above.

prompt_name
Prompt name for get_prompt. Required for that operation. Max 256 characters.
Optional. Text.
Allowed values: text, as described above.

prompt_arguments
JSON object passed as prompts/get arguments. Omit or {} when unused.
Optional. An object.
Allowed values: an object, as described above.

cursor
Opaque pagination cursor for list_tools, list_resources, list_resource_templates, or
list_prompts. Max 1024 characters.
Optional. Text.
Allowed values: text, as described above.

Output port: output

You receive one object on this port. JSON-RPC result as {status, data, http_status}. data is the
result object (tools, contents, messages, or a ping object). Errors raise a BPMN error
(INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_status, REQUEST_FAILED). The auth token is
redacted.

status
Present on success. The only accepted value is ok.
Optional. Text.
Allowed values: ok.

data
JSON-RPC result object. call_tool returns the tool result, including isError when the tool
itself failed. Non-object results are wrapped as {value}.
Optional. An object.
Allowed values: an object, as described above.

http_status
HTTP status of the method POST (not the initialize POST).
Optional. A number.
Allowed values: a number, as described above.

Settings

Server URL
The stored name is server_url. Absolute http or https URL of the MCP Streamable HTTP endpoint.
Required unless input server_url is set. No userinfo. Example: https://mcp.example.com/mcp
Required. Text.
Allowed values: text, as described above.

Operation
The stored name is operation. Default method when input operation is blank. Accepted values:
list_tools, call_tool, list_resources, read_resource, list_resource_templates, list_prompts,
get_prompt, ping.
Optional. A choice. The stored default is list_tools.
Allowed values: list_tools, call_tool, list_resources, read_resource, list_resource_templates,
list_prompts, get_prompt, ping.

Auth Type
The stored name is auth_type. none or bearer or header. bearer sends Authorization: Bearer
auth_token. header sends auth_header: auth_token. Default none.
Optional. A choice. The stored default is none.
Allowed values: none, bearer, header.

Auth Token
The stored name is auth_token. Secret for auth_type bearer or header. Password-typed settings
only. Never logged. Required when auth_type is bearer or header. Not read from the input port.
Optional. A secret.
Allowed values: a secret, as described above.
This is a secret. Keep it in settings. Do not send it on the input, and do not expect it in the
output.

Auth Header
The stored name is auth_header. Header name when auth_type=header. Default X-Api-Key. Letters,
digits, and hyphen only, max 64. Host, Authorization, Content-Type, and MCP session headers are
rejected.
Optional. Text. The stored default is X-Api-Key.
Allowed values: text, as described above.

Protocol Version
The stored name is protocol_version. MCP-Protocol-Version offered in initialize. Accepted
values: 2024-11-05, 2025-03-26, 2025-06-18. Default 2025-06-18. Later calls use the version the
server agreed to when that version is in this list.
Optional. A choice. The stored default is 2025-06-18.
Allowed values: 2024-11-05, 2025-03-26, 2025-06-18.

Timeout Seconds
The stored name is timeout_seconds. Budget for the whole invoke (initialize, initialized
notification, method, and session DELETE). Blank, 0, or negative becomes 30. Cap 60.
Optional. A number. The stored default is 30.
Allowed values: a number, as described above.

Verify TLS
The stored name is verify_tls. Verify the server certificate. Default true. EXACT disable value:
false. Any other value verifies. false is lab-only.
Optional. A choice. The stored default is true.
Allowed values: true, false.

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
