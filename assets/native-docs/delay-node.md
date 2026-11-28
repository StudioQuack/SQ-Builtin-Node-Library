# Delay Node

## Overview

Delay Node is a built-in utility that holds the token for a delay and then lets the path continue. Category: Utilities. Version 1. Job type: `custom-script-executor`. It has no BPMN type of its own. Waiting on the diagram as a timer event is Timer Catch or Timer Start; this node is the utility delay.

## Execution

The node runs through the sandbox script executor on the engine the workflow is deployed to. It does not call the control plane to sleep, and it does not run a timer on the host outside the sandbox.

## Configuration

Palette icon key: `clock`. No further parameter contract is published on the built-in catalog row beyond the name, label, category, and job type.

## Usage notes

- Place Delay Node on a path that must pause before the next node runs.
- Use Timer Catch when the wait must be a BPMN intermediate catch (date, duration, or cycle) with a `timer_info` output.
- Use a message or signal catch when the path should resume because something arrived, not because time passed.
