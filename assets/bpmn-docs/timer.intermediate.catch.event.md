TIMER CATCH

What this node is for
BPMN Timer Intermediate Catch Event: waits mid-process until a date, duration, or cycle
timer fires. Arms from the input/config, then emits timer_info when due.

How it works
Cron expressions are refused; the engine enforces minimum interval and maximum repeat
bounds.

Input port: trigger
This port is optional. Flow connection handle only, carries no data fields. The timer
type (date, duration, cycle) and value are set in the node's configuration parameters
and arm the wait at deploy time.

This port has no fields.

Output port: timer_info
This port is required. Outbound timer fire details. Purpose: tells downstream nodes when
and how the catch timer fired. Exact value set: object with firedAt (ISO-8601 string),
kind (date, duration, cycle), due (ISO-8601 string or duration/cycle echo as produced by
the engine). Usage example:
{"firedAt":"2026-08-11T12:05:00.000Z","kind":"duration","due":"PT5M"}.

firedAt
Purpose: timestamp when the timer catch fired. Exact value set: ISO-8601 datetime string
with timezone offset or Z. Usage example: "2026-08-11T12:05:00.000Z".
This field is required.
Allowed values: any text.

kind
Purpose: which timer kind produced this fire. Exact value set: one of "date",
"duration", "cycle". Usage example: "duration".
This field is required.
Allowed values: date, duration, or cycle.

due
Purpose: the due expression or resolved due instant associated with the fire. Exact
value set: ISO-8601 datetime for date timers, or the duration/cycle value string used to
arm the wait. Usage example: "PT5M".
This field is required.
Allowed values: any text.

Settings

Timer Type
Stored name: type. Purpose: the timer kind for this catch. Deploy-time only, the Trigger
input port is a flow handle and carries no data fields. Exact value set: required one of
"date", "duration", "cycle". Cron expressions are refused. Min interval and max repeat
for cycle are enforced by the engine. Usage example: "duration".
This setting is required. The default is duration.
Allowed values: date, duration, or cycle.

Timer Value
Stored name: value. Purpose: default bounded timer value for the selected type. Exact
value set: required string, date: ISO-8601 instant; duration: ISO-8601 duration (e.g.
PT5M); cycle: bounded repeating form accepted by the engine (not cron). Engine enforces
minimum interval and maximum repeat. Usage example: "PT5M".
This setting is required.
Allowed values: any text.

When the call fails
When this step does not continue, read the run error. Then check every required setting
and every required input field above. A name or code that must match another node has to
match character for character. A gateway with no true branch and no default fails the
run.
