Spotify

What this node is for

Official Spotify Web API at this node. Auth is OAuth bearer access_token minted outside StudioQuack. Feb 2026 search: limit default 5, max 10. Customer owns the Spotify app and grant. Never log tokens.

How it works

Set the operation and the other settings on the node. Send one object on the input port. If you fill in operation on the input, that value overrides the setting. The node runs that operation and returns one object on the output port. The service address is https://api.spotify.com/v1. The node sends the access_token setting as a bearer token in the Authorization header.

Spotify documents bearer access tokens. As of February 2026, search limit defaults to 5 and the maximum is 10.

Operations

search

Sends GET to /search. Required input: q, type. Query fields: q, type, limit, offset, market.

track_get

Sends GET to /tracks/{track_id}. Required input: track_id.

playlist_get

Sends GET to /playlists/{playlist_id}. Required input: playlist_id.

playlist_add

Sends POST to /playlists/{playlist_id}/items. Required input: playlist_id, uris. Body fields: uris, position.

player_state

Sends GET to /me/player.

trigger

This operation does not send an HTTP request. An inbound message starts the workflow, and the input port is not used for that call.

Input port: input

This port is required. Send one object. Per-operation fields. search needs q + type (limit, market optional). track_get needs track_id. playlist_get / playlist_add need playlist_id; playlist_add also needs uris. player_state has no extra fields. Do not put access_token here. Example: {"operation":"search","q":"radiohead","type":"track","limit":5}.

operation
Overrides config operation when non-blank.
Optional.
Allowed values: search, track_get, playlist_get, playlist_add, player_state, or trigger.

q
Search query for search (GET /search). Required with type. Example: 'radiohead'.
Optional.
Allowed values: text.

type
Spotify search type(s) for search. Comma-separated: album, artist, playlist, track, show, episode, audiobook. Required. Example: 'track'.
Optional.
Allowed values: text.

limit
Search page size. Spotify (Feb 2026): default 5, maximum 10. This node forwards the value; Spotify 400s above 10. Example: 5.
Optional.
Default: 0.
Allowed values: a number.

market
ISO 3166-1 alpha-2 market for search. Optional. Example: 'US'.
Optional.
Allowed values: text.

track_id
Spotify track id for track_get (GET /tracks/{track_id}). Example: '11dFghVXANMlKmJXsNCbNl'.
Optional.
Allowed values: text.

playlist_id
Playlist id for playlist_get and playlist_add. Example: '3cEYpjA9oz9GiPac4AsH4n'.
Optional.
Allowed values: text.

uris
Spotify track/episode URIs for playlist_add. Required. Example: ["spotify:track:4iV5W9uYEdYUVa79Axb7Rh"].
Optional.
Allowed values: a list.

offset
search offset (0-based).
Optional.
Allowed values: a number.

position
playlist_add insert position (0 = top).
Optional.
Allowed values: a number.

Output port: output

You receive one object on this port when the node finishes. Success: status=ok, http_status, data (provider JSON). trigger returns the workflow message-event instruction. it does not open a socket. Errors raise a workflow error for the error boundary event (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP status error, REQUEST_FAILED); secrets are redacted.

status
player_state may be HTTP 204 with empty data when nothing is playing.
Optional.
Allowed values: ok' on HTTP 2xx.

http_status
Upstream status code.
Optional.
Allowed values: a number.

data
Provider JSON (search page, Track, Playlist, snapshot, or playback state).
Optional.
Allowed values: an object.

Settings

Operation
Default operation when input.operation is blank.
Required.
Default: search.
Allowed values: search, track_get, playlist_get, playlist_add, player_state, or trigger.

OAuth access token
Spotify OAuth access token minted outside StudioQuack (StudioQuack secret). Sent as Authorization: Bearer. playlist_add needs playlist-modify-public or playlist-modify-private; player_state needs user-read-playback-state. Never log or place on INPUT.
Required.
Allowed values: a secret. Do not put this value on the input port.

Q
Search query for search (GET /search). Required with type. Example: 'radiohead'.
Optional.
Allowed values: text.

Limit
Search page size. Spotify (Feb 2026): default 5, maximum 10. This node forwards the value; Spotify 400s above 10. Example: 5.
Optional.
Allowed values: a number.

Market
ISO 3166-1 alpha-2 market for search. Optional. Example: 'US'.
Optional.
Allowed values: text.

Offset
search offset (0-based).
Optional.
Allowed values: a number.

Type
Spotify search type(s) for search. Comma-separated: album, artist, playlist, track, show, episode, audiobook. Required. Example: 'track'.
Optional.
Allowed values: text.

Track ID
Spotify track id for track_get (GET /tracks/{track_id}). Example: '11dFghVXANMlKmJXsNCbNl'.
Optional.
Allowed values: text.

Playlist ID
Playlist id for playlist_get and playlist_add. Example: '3cEYpjA9oz9GiPac4AsH4n'.
Optional.
Allowed values: text.

Position
playlist_add insert position (0 = top).
Optional.
Allowed values: a number.

Uris
Spotify track/episode URIs for playlist_add. Required. Example: ["spotify:track:4iV5W9uYEdYUVa79Axb7Rh"].
Optional.
Allowed values: a list.

Timeout (seconds)
Per-request HTTP timeout. Positive number; =0 becomes 25. Keep below the daemon invoke budget.
Optional.
Default: 25.
Allowed values: a number.

When the call fails

Check the error on the boundary event. INVALID_INPUT means a field is missing or not usable. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP status error means the service returned an error status. REQUEST_FAILED means the call did not complete, which includes a timeout. The error does not include secrets. Confirm the operation, the credential, and every field that operation requires.
