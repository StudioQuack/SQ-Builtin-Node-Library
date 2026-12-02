DUCKBOT END

What this node is for
DuckBot End is the conversation boundary that returns the DuckBot reply and closes the
turn. Category: conversion. Version 1. Node role: end.

How it works
The turn ends by publishing the reply. The template is stamped as a message end because
of that, and that stamp is not the BPMN Message End node. BPMN Message End lives in BPMN
Events. DuckBot End lives in conversion. Match by name and category together. Seeded
agent workflows map the agent final answer onto msg and produced files onto files.
Generation treats this node as the conversation boundary because of its category and end
role. Attachments wired here are the files the reply exposes. A store rejection on an
attachment does not by itself fail the node.

Input port
This port is required. Send the reply for this turn.

msg
The reply text shown for the turn. In a seeded agent flow this is the agent's final
answer. The port type stays text. Conversation mode sends the thread as a JSON array
string of role and content. A normal reply is the text the screen reads.
This field is optional.
Allowed values: any text.

files
Files attached to the reply.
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
Voice clips attached to the reply, as file items. Kind is audio. Empty when the turn has
no voice clip.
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
This node has no settings.

When the call fails
Map the agent's final answer to msg. Map produced documents to files when the person
should receive them. Docling's file output is a normal attachment source. Do not replace
this node with BPMN Message End. Message End publishes a correlated BPMN message and
ends a token. DuckBot End ends a chat turn.
