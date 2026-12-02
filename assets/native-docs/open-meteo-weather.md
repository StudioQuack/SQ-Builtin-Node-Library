OPEN-METEO WEATHER

What this node is for
Open-Meteo Weather reads weather from Open-Meteo. Category: weather. Version 1. The
label is Open-Meteo Weather. It has no BPMN type.

How it works
The public Open-Meteo forecast documentation asks for a latitude, a longitude, and the
weather variables you want, and it does not use an API key. Forecasts default to 7 days
and can run out to 16 days. This built-in is that weather read, executed as a sandbox
script on the engine the workflow is deployed to. Calls leave the host only as that
engine's egress to Open-Meteo. The node library does not publish those request names as
settings, so do not assume a field that is not on the node. No key is part of the
published built-in metadata. The palette icon key is weather_cloud.

Input port
The catalog does not name the input fields. Treat location inputs as operational data.
Keep them to the place the workflow actually needs. Do not send a secret. Open-Meteo
does not authenticate this call with a customer API key.

Output port
The catalog does not name the output fields. You receive the forecast or current
conditions the script read.

Settings
The catalog row records the name, the label, the category weather, version 1, and the
script job type. It does not publish further parameters.

When the call fails
Check the location you sent and that the engine is allowed to reach Open-Meteo. Do not
add an API key. This node is for a forecast or current conditions when you do not have a
separate weather-vendor key.
