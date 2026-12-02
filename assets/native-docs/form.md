FORM

What this node is for
Form is a form hosted by StudioQuack. The label is StudioQuack hosted form. Category:
Utilities and Core. Version 1.0.0. It has no BPMN type and no palette icon key.

How it works
The form is served by StudioQuack. It is not a third-party form product and it does not
post submissions to an outside form vendor. The node runs through the sandbox script
executor on the engine the workflow is deployed to. Submission handling stays on that
engine. The node library does not publish a field list for this built-in.

Input port
The catalog does not name the input fields. Use Form when the run must collect fields
from a person on a StudioQuack-hosted form.

Output port
The catalog does not name the output fields. Treat submitted fields as the person's
data. Map onward only what the next node needs.

Settings
The catalog does not publish configuration parameters.

When the call fails
Check that you meant the StudioQuack-hosted form and not a third-party form account.
Formstack, Google Forms, and the other packaged form nodes are different nodes.
