# Form

## Overview

Form is a form hosted by StudioQuack. Label: StudioQuack hosted form. Category: Utilities & Core. Version 1.0.0. Job type: `custom-script-executor`. It has no BPMN type and no palette icon key.

The form is served by StudioQuack. It is not a third-party form product and it does not post submissions to an outside form vendor.

## Execution

The node runs through the sandbox script executor on the engine the workflow is deployed to. Submission handling stays on that engine.

## Usage notes

- Use Form when the run must collect fields from a person on a StudioQuack-hosted form.
- A third-party form account (Formstack, Google Forms, and the other packaged form nodes) is a different node.
- Treat submitted fields as the person's data. Map onward only what the next node needs.
