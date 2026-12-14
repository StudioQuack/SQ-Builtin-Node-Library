DUCKBOT START

What this node is for
DuckBot Start is the conversation boundary that begins a DuckBot flow when a chat
message arrives. Category: conversion. Version 1. Node role: start.

How it works
A chat message starts the flow. The template is stamped as a message start because of
that, and that stamp is not the BPMN Message Start node. BPMN Message Start lives in
BPMN Events. DuckBot Start lives in conversion. Matching an icon or a document to this
node must use the name and the category together. Seeded agent workflows begin here and
map msg, files, and voices into the AI Agent. Generation treats this node as the
conversation boundary because of its category and start role. The run executes on the
engine. The chat trigger does not start a separate BPMN message subscription.

Output port
This port is required. You receive the turn that started the chat.

msg
The chat message that started the turn. Conversation mode, which is the default, sends
the whole thread as a JSON array string of role and content, newest last. Completion
mode sends only the latest message. The port type stays text.
This field is optional.
Allowed values: any text.

files
Files attached to the turn.
This field is optional. It is a file.
Allowed values: file items.

kind
Part of files. The kind of file.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of files. The media type, such as application/pdf or image/png.
This field is optional.
Allowed values: any text.

source
Part of files. How the bytes are carried.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of files. The base64 payload when source is base64, or an absolute URL when source is url.
This field is optional.
Allowed values: any text.

name
Part of files. The original file name.
This field is optional.
Allowed values: any text.

voices
Voice notes on the turn, as file items. Kind is audio. Empty when the turn has no voice clip.
This field is optional. It is a file.
Allowed values: file items.

kind
Part of voices. The kind of file.
This field is optional.
Allowed values: image, document, audio, or video.

mime_type
Part of voices. The media type, such as application/pdf or image/png.
This field is optional.
Allowed values: any text.

source
Part of voices. How the bytes are carried.
This field is optional. The default is base64.
Allowed values: base64 or url.

data
Part of voices. The base64 payload when source is base64, or an absolute URL when source is url.
This field is optional.
Allowed values: any text.

name
Part of voices. The original file name.
This field is optional.
Allowed values: any text.

Settings

webhook_key
Stored on the Secrets tab, not the Parameters tab. Optional. Binds a node-scoped key
for the DuckBot External API. A caller that presents this key can trigger this
workflow and manage the DuckBot conversation: open and continue the chat, follow the
turn over a server-sent event stream, and submit approval decisions for a DuckBot
Approval step in that same conversation. Leave the field empty when only the DuckBot
screen starts the chat. The key is never written on the output port.
This field is optional.
Allowed values: a node-scoped key chosen on the Secrets tab.

When the call fails
Pair DuckBot Start with DuckBot End. Start opens the turn. End returns the reply. Map
files into Docling when the model should read an uploaded document. Keep this node in
category conversion. Moving it onto the BPMN Message Start template makes it a different
node.
