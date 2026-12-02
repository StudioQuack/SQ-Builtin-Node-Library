SSE

What this node is for
SSE is a Server-Sent Events client. The label is Server-Sent Events client. Category:
Utilities and Core. Version 1.0.0. It has no BPMN type and no palette icon key.

How it works
The node subscribes to an event stream you choose. It does not open a public listener on
the engine, and it is not the product's inbound webhook ingress. Inbound StudioQuack
webhooks correlate onto message events. This node is the outbound client of someone
else's event stream. The client runs through the sandbox script executor on the engine
the workflow is deployed to. The stream is read under that engine's egress policy. The
node library does not publish a field list for this built-in.

Input port
The catalog does not name the input fields. Point the client at an endpoint you operate
or are authorized to read.

Output port
The catalog does not name the output fields. You receive events from that stream.

Settings
The catalog does not publish configuration parameters.

When the call fails
Check the stream address, that the engine may open that connection, and that you are
allowed to read it. Prefer a message catch when the event should arrive through
StudioQuack's own ingress and wake a waiting token. Do not log stream payloads that
contain credentials or personal data.
