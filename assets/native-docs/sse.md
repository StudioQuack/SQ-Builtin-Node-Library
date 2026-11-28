# SSE

## Overview

SSE is a Server-Sent Events client. Label: Server-Sent Events client. Category: Utilities & Core. Version 1.0.0. Job type: `custom-script-executor`. It has no BPMN type and no palette icon key.

The node subscribes to an event stream the customer chooses. It does not open a public listener on the engine, and it is not the product's inbound webhook ingress. Inbound StudioQuack webhooks correlate onto message events. This node is the outbound client of someone else's SSE endpoint.

## Execution

The client runs through the sandbox script executor on the engine the workflow is deployed to. The stream is read under that engine's egress policy.

## Usage notes

- Point the client at an endpoint you operate or are authorized to read.
- Prefer a message catch when the event should arrive through StudioQuack's own ingress and wake a waiting token.
- Do not log stream payloads that contain credentials or personal data.
