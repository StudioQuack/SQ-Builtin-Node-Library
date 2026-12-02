OECD

What this node is for
This node reads the OECD SDMX catalog and one dataflow. Cite the OECD when you use the numbers.

How it works
The node calls https://sdmx.oecd.org/public/rest/v2. There is no API key. The old host stats.oecd.org went offline on 1 July 2024. Version 1 paths still exist under /public/rest. This node uses version 2 only.

Leave operation blank on the input to use the Operation setting.

dataflow_list reads the structure catalog with GET /structure/dataflow and a wildcard in the agency, dataflow, and version segments, so the call asks for every agency, every dataflow, and every version. The accept header asks for SDMX structure JSON, version 2.0.0. This list can be large.

data_get reads GET /data/dataflow/{agencyID}/{dataflowID}/{version}/{key}. agencyID, dataflowID, version, and key are required. The accept header asks for SDMX data JSON, version 2.0.0. time_period is sent as the query name c[TIME_PERIOD], not as time_period. The OECD SDMX API also has availability and registration calls. This node does not make those.

Use the dataflow list to find agencyID, dataflowID, and version before you request data. For the latest version, the node accepts a plus sign in version.

Input port: input
This port is required. Send one object.

operation
Which call to run. Optional. When this is blank, the Operation setting is used.
Allowed values: dataflow_list, data_get.

agencyID
The SDMX agency id. Text. Required for data_get. Example: OECD.SDD.NAD.

dataflowID
The dataflow id. Text. Required for data_get. Example: DSD_NAMAIN1@DF_QNA.

dimensionAtObservation
How observations are arranged. Text. Optional. Used by data_get.
Allowed values: TIME_PERIOD, AllDimensions.

key
The series key. Text. Required for data_get. Example: AUS.A.G. The asterisk character means every series in that position.

version
The dataflow version. Text. Required for data_get. Example: 1.0. A plus sign means the latest version.

time_period
A time filter for data_get. Text. Optional. It is sent as c[TIME_PERIOD]. Operators are ge:, le:, and eq:, joined with a plus sign. Example: ge:2020-Q1+le:2024-Q4.

firstNObservations
How many observations to keep from the start of each series. Number. Optional. Example: 1.

lastNObservations
How many observations to keep from the end of each series. Number. Optional. Example: 1. This is the most recent observations.

detail
How much of the data message to return. Text. Optional.
Allowed values: full, dataonly, serieskeysonly, nodata.
Default when you omit it: full.

includeHistory
Whether to include earlier versions of the data. Boolean. Optional.
Default: false.
Allowed values: true or false.

asOf
Return the data as it was at this time. Text. Optional. Use an ISO 8601 time. Example: 2024-01-01T00:00:00Z.

attributes
Which attributes to include. Text. Optional.
Allowed values: all, none, dsds.

measures
Which measures to include. Text. Optional.
Allowed values: all, none.

updatedAfter
Return only data updated after this time. Text. Optional. Use an ISO 8601 time.

Output port: output
You receive this object when the OECD returns a successful HTTP status. On failure the node raises an error instead.

status
Text. The word ok when the HTTP status is in the 200 range.

http_status
Number. The HTTP status from the OECD.

data
Object. The parsed JSON body, or the raw text when the body is not JSON. A dataflow list is a structure message. A data call is an SDMX data message. Cite the OECD when you publish figures from this object.

Settings

Operation
Required. The call used when the input does not set operation.
Default: dataflow_list.
Allowed values: dataflow_list, data_get.

Timeout Seconds
Optional. Stored as timeout_seconds. How long to wait for the connection and the response.
Default: 45 seconds.
Allowed values: a number of seconds. Keep it inside the engine request budget. A full catalog or a wide key can be slow. Narrow the key, or set firstNObservations or lastNObservations, before you raise the timeout.

When the call fails
Check the error on the error boundary event. INVALID_INPUT means agencyID, dataflowID, version, or key is missing on data_get. RATE_LIMITED means the OECD throttled the call. An error named HTTP_ and a status code means the OECD returned that status. REQUEST_FAILED means the call did not finish, including a timeout. A wrong agency or dataflow id, or a version that does not exist, is an HTTP error. A time filter must use the ge:, le:, or eq: form. There is no key to fix if the call is unauthorized. This API is public. A huge wildcard key can time out. Ask for a narrower key.
