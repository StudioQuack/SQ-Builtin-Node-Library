DELAY NODE

What this node is for
Delay Node holds the token for a delay and then lets the path continue. Category:
Utilities. Version 1. It has no BPMN type of its own.

How it works
The node runs through the sandbox script executor on the engine the workflow is deployed
to. It does not call the control plane to sleep, and it does not run a timer on the host
outside the sandbox. Waiting on the diagram as a timer event is Timer Catch or Timer
Start. This node is the utility delay. The palette icon key is clock.

Input port
The catalog does not publish input fields. Place the node on a path that must pause
before the next node runs.

Output port
The catalog does not publish output fields. When the delay ends, the path continues.

Settings
No further parameter contract is published on the built-in catalog row beyond the name,
label, category, and job type.

When the call fails
Check that this node is the utility delay you meant. Use Timer Catch when the wait must
be a BPMN intermediate catch (a date, a duration, or a cycle) with a timer info output.
Use a message or signal catch when the path should resume because something arrived, not
because time passed.
