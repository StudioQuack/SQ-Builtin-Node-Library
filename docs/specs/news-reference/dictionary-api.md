DICTIONARY API

What this node is for
This node looks up one headword in a Merriam-Webster reference, using the Collegiate Dictionary JSON API by default. The only call is define. There is no random-word call. This node does not call dictionaryapi.dev.

How it works
The call is GET https://www.dictionaryapi.com/api/v3/references/ and the reference /json/ and the word. The key is sent as the query key. The collegiate product page shows that same path and the key query.

The reference defaults to collegiate. A free Merriam-Webster key is non-commercial and is limited to 1000 calls a day. Commercial use needs a licence, and the publisher may require a logo.

There is no operation field and no webhook listener. Every run is a definition lookup.

Input port: input
This port is required. Send one object. Do not put the key on this port.

word
The headword to look up. Optional on the port. Required for the call. A blank input uses the Word setting.
Allowed values: text, such as ubiquitous.

ref
Which reference set to use. Optional. A blank input uses the ref setting, whose default is collegiate.
Allowed values: collegiate, intermediate, learners, spanish, medical, collegiate-thesaurus, or schdil.

Output port: output
You receive this object when the call succeeds. The key is never included.

status
Whether the call succeeded.
Allowed values: the exact word ok when Merriam-Webster returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Merriam-Webster.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. A hit is the dictionary entry. A miss may be a list of suggestions. Read the body before you treat it as a definition.
Allowed values: an object.

Settings

Key
Required. Sent as the query key. Never log it.
Allowed values: the key from Merriam-Webster for the reference you chose.

ref
Optional. The reference used when the input ref is empty. Default collegiate.
Allowed values: collegiate, intermediate, learners, spanish, medical, collegiate-thesaurus, or schdil.

Word
Optional. The headword used when the input word is empty.
Allowed values: a headword, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means the word is missing, or ref is not one of the values above.

AUTH_FAILED means the key was rejected or it does not match that reference.

RATE_LIMITED means Merriam-Webster asked you to slow down. A free key is about 1000 calls a day and is not for commercial use.

A name that starts with HTTP_ and a status number means Merriam-Webster returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
