# Open-Meteo Weather

## Overview

Open-Meteo Weather reads weather from Open-Meteo. Category: `weather`. Version 1. Label: Open-Meteo Weather. Job type: `custom-script-executor`. It has no BPMN type.

Open-Meteo publishes a forecast API that does not use an API key. This built-in is that weather read, executed in the sandbox.

## Execution

The node runs as a sandbox script on the engine the workflow is deployed to. Calls leave the host only as that engine's egress to Open-Meteo. No key is part of the published built-in metadata.

## Configuration

Palette icon key: `weather_cloud`. The catalog row records name, label, category `weather`, version 1, and job type `custom-script-executor`.

## Usage notes

- Use Open-Meteo Weather when a run needs a forecast or current conditions and the caller does not have a separate weather-vendor key.
- Do not send secrets in the request. Open-Meteo does not authenticate this call with a customer API key.
- Treat location inputs as operational data. Keep them to the place the workflow actually needs.
