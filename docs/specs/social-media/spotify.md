Spotify

What this node is for

Spotify Web API, search, tracks, playlists, player. Official Spotify Web API at https://api.spotify.com/v1. Feb 2026 search: limit default 5, max 10.

How it works

Choose the operation in the settings. You can also send operation on the input. When that value is not empty, it overrides the setting. Put secrets in the settings. Do not send secrets on the input. The setting access_token is sent as Authorization Bearer. The service address starts at https://api.spotify.com/v1. Customer owns the Spotify app and grant. Docs: https://developer.spotify.com/documentation/web-api.

The calls you can run

search
Search. Method GET. Path /search. The call requires q and type. Query fields: q, type, limit, offset, and market.

track_get
Track get. Method GET. Path /tracks/{track_id}. The call requires track_id.

playlist_get
Playlist get. Method GET. Path /playlists/{playlist_id}. The call requires playlist_id.

playlist_add
Playlist add. Method POST. Path /playlists/{playlist_id}/items. The call requires playlist_id and uris. Body fields: uris and position.

player_state
Player state. Method GET. Path /me/player.

trigger
Trigger. This waits for an incoming webhook instead of calling the service. Set the webhook key. The event arrives on the output. This operation does not use the input port.

Input port: input

This port is required. Send one object. Per-operation fields. search needs q + type (limit, market optional). track_get needs track_id. playlist_get / playlist_add need playlist_id; playlist_add also needs uris. player_state has no extra fields. Do not put access_token here. Example: {"operation":"search","q":"radiohead","type":"track","limit":5}.

operation
When this is not empty, it overrides the setting. Accepted values: search, track_get, playlist_get, playlist_add, player_state, trigger.
Optional.
Allowed values: search, track_get, playlist_get, playlist_add, player_state, or trigger. Default is search.

q
Search query for search (GET /search). Required with type. Example: 'radiohead'.
Optional. The form shows this when the operation is search.
Allowed values: any text. Leave it empty when you do not need it.

type
Spotify search type(s) for search. Comma-separated: album, artist, playlist, track, show, episode, audiobook. Required. Example: 'track'.
Optional. The form shows this when the operation is search.
Allowed values: any text. Leave it empty when you do not need it.

limit
Search page size. Spotify (Feb 2026): default 5, maximum 10. This node forwards the value; Spotify 400s above 10. Example: 5.
Optional. The form shows this when the operation is search.
Allowed values: a number. Default is 0.

market
ISO 3166-1 alpha-2 market for search. Optional. Example: 'US'.
Optional. The form shows this when the operation is search.
Allowed values: any text. Leave it empty when you do not need it.

track_id
Spotify track id for track_get (GET /tracks/{track_id}). Example: '11dFghVXANMlKmJXsNCbNl'.
Optional. The form shows this when the operation is track_get.
Allowed values: any text. Leave it empty when you do not need it.

playlist_id
Playlist id for playlist_get and playlist_add. Example: '3cEYpjA9oz9GiPac4AsH4n'.
Optional. The form shows this when the operation is playlist_get or playlist_add.
Allowed values: any text. Leave it empty when you do not need it.

uris
Spotify track/episode URIs for playlist_add. Required. Example: ["spotify:track:4iV5W9uYEdYUVa79Axb7Rh"].
Optional. The form shows this when the operation is playlist_add.
Allowed values: a list. Default is an empty list.

offset
Search offset (0-based).
Optional. The form shows this when the operation is search.
Allowed values: a number. Default is 0.

position
Playlist_add insert position (0 = top).
Optional. The form shows this when the operation is playlist_add.
Allowed values: a number. Default is 0.

Output port: output

This port is required. You receive one object. Success: status=ok, http_status, data (provider JSON). trigger returns the workflow message-event instruction, it does not open its own listener. A failure raises an error you can catch (INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, an HTTP error and the status code, REQUEST_FAILED); secrets are redacted.

status
Exact 'ok' on HTTP 2xx. player_state may be HTTP 204 with empty data when nothing is playing.
Optional.
Allowed values: any text. Leave it empty when you do not need it.

http_status
Upstream status code.
Optional.
Allowed values: a number. Default is 0.

data
Provider JSON (search page, Track, Playlist, snapshot, or playback state).
Optional.
Allowed values: an object. Default is an empty object.

Settings

operation
Default operation when input.operation is blank. Accepted values: search, track_get, playlist_get, playlist_add, player_state, trigger.
Required.
Allowed values: search, track_get, playlist_get, playlist_add, player_state, or trigger. Default is search.

OAuth access token
Spotify OAuth access token minted outside StudioQuack (StudioQuack secret). Sent as Authorization: Bearer. playlist_add needs playlist-modify-public or playlist-modify-private; player_state needs user-read-playback-state. Never log or place on INPUT.
Required.
Allowed values: the secret value.

q
Search query for search (GET /search). Required with type. Example: 'radiohead'.
Optional. The form shows this when the operation is search.
Allowed values: any text. Leave it empty when you do not need it.

limit
Search page size. Spotify (Feb 2026): default 5, maximum 10. This node forwards the value; Spotify 400s above 10. Example: 5.
Optional. The form shows this when the operation is search.
Allowed values: a number. Leave it empty when you do not need it.

market
ISO 3166-1 alpha-2 market for search. Optional. Example: 'US'.
Optional. The form shows this when the operation is search.
Allowed values: any text. Leave it empty when you do not need it.

offset
Search offset (0-based).
Optional. The form shows this when the operation is search.
Allowed values: a number. Leave it empty when you do not need it.

type
Spotify search type(s) for search. Comma-separated: album, artist, playlist, track, show, episode, audiobook. Required. Example: 'track'.
Optional. The form shows this when the operation is search.
Allowed values: any text. Leave it empty when you do not need it.

Track ID
Spotify track id for track_get (GET /tracks/{track_id}). Example: '11dFghVXANMlKmJXsNCbNl'.
Optional. The form shows this when the operation is track_get.
Allowed values: any text. Leave it empty when you do not need it.

Playlist ID
Playlist id for playlist_get and playlist_add. Example: '3cEYpjA9oz9GiPac4AsH4n'.
Optional. The form shows this when the operation is playlist_get or playlist_add.
Allowed values: any text. Leave it empty when you do not need it.

position
Playlist_add insert position (0 = top).
Optional. The form shows this when the operation is playlist_add.
Allowed values: a number. Leave it empty when you do not need it.

uris
Spotify track/episode URIs for playlist_add. Required. Example: ["spotify:track:4iV5W9uYEdYUVa79Axb7Rh"].
Optional. The form shows this when the operation is playlist_add.
Allowed values: a list. Leave it empty when you do not need it.

Timeout (seconds)
Per-request HTTP timeout. Positive number; <=0 to 25. Keep below the daemon invoke budget.
Optional.
Allowed values: a number. Default is 25.

When the call fails

A failed call does not come back with status ok. The workflow raises an error you can catch. INVALID_INPUT means a required value is missing or not one of the accepted values. AUTH_FAILED means the credential was rejected. RATE_LIMITED means the service asked you to slow down. An HTTP error includes the status code from the service. REQUEST_FAILED means the call did not finish, including a timeout. Secrets are left out of the error.
