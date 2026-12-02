CODE

What this node is for
Code runs JavaScript or Python in the sandbox. The label is Sandbox JavaScript / Python.
Category: Utilities and Core. Version 1.0.0. It has no BPMN type.

How it works
This is the built-in code step. It is not a hosted third-party runtime. The node is
dispatched as a sandbox script on the engine the workflow is deployed to. The script
sees the mapped inputs for that step and writes its outputs back. It does not receive a
copy of host credentials, and it does not execute on the host outside the sandbox. The
node library does not publish a field list for this built-in.

Input port
The catalog does not name the input fields. Map the values the script reads. Keep
secrets in secret bindings the script's parameters reference. Do not inline a secret in
the script text.

Output port
The catalog does not name the output fields. The script writes the values the next node
should read. Use Code to return a value. A branch belongs on an exclusive, inclusive, or
event-based gateway.

Settings
The catalog does not publish configuration parameters beyond the script itself. There is
no palette icon key on the catalog row.

When the call fails
Check that the script stays inside the sandbox, that every secret is a binding rather
than text in the script, and that the script returns the value the next node maps. A
gateway, not this node, should decide which path runs.
