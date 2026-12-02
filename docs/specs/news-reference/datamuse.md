DATAMUSE

What this node is for
This node finds words that match a meaning, a sound, a spelling, or a relation, and it suggests words from a prefix. Use it for autocomplete, word games, or writing help. Datamuse asks for attribution when you can give it.

How it works
Words are GET https://api.datamuse.com/words. Suggestions are GET https://api.datamuse.com/sug. The suggestion call requires s, the prefix.

The API page says a key is not required today, with a limit of 100,000 requests a day, and that a key will be required starting February 1, 2027. This node says the key is required from 2027-01-01. Until you set a key, the node omits it. When the key is set, it is sent as the query api_key. The page's February date and this node's January date are not the same. The node is what decides when this product expects the key.

There is no webhook listener.

If the input leaves operation blank, the operation setting is used.

Input port: input
This port is required. Send one object. Do not put the key on this port.

operation
Which call to make. Optional here. A blank value uses the operation setting.
Allowed values: words, suggest.

ml
Words with a similar meaning. Optional. Sent on words.
Allowed values: text, such as ringing in the ears.

sl
Words that sound like this. Optional. Sent on words.
Allowed values: text, such as jirraf.

sp
Words spelled like this, or a spelling pattern. Optional. Sent on words. On the API page, a question mark stands for one letter, and the any-length mark stands for any number of letters. An example with two unknown letters is t, then two question marks, then k.
Allowed values: text or a pattern.

rel_syn
Synonyms of this word. Optional. Sent on words. The page code is syn.
Allowed values: text, such as ocean.

rel_ant
Antonyms of this word. Optional. Sent on words. The page code is ant.
Allowed values: text, such as late.

rel_trg
Words triggered by this word. Optional. Sent on words. The page code is trg.
Allowed values: text, such as cow. The page has more relation codes than these three. This node sends only these three.

topics
A topic hint that changes the order of results. Optional. Sent on words. The page says at most 5 words, nouns work best, and you can separate them with spaces or commas.
Allowed values: text, such as temperature.

lc
The word to the left of the target. Optional. Sent on words. The page says one word.
Allowed values: text, such as drink.

rc
The word to the right of the target. Optional. Sent on words. Pair it with lc. A blank input uses the Rc setting.
Allowed values: text, such as milk.

max
How many words to return. Optional. Sent on words and suggest. The stored default is 0. The page says not to exceed 1000. The words default on the page is 100. The suggestion default on the page is 10.
Allowed values: a number from 1 to 1000.

md
Extra facts to include. Optional. Sent on words.
Allowed values: a string of letters with no separator. d is definitions, p is part of speech, s is syllable count, r is pronunciation, and f is frequency. An example is dp.

s
The prefix for suggestions. Optional on the port. Required for suggest.
Allowed values: text, such as rawand. The page says the results are sorted by popularity and may correct spelling.

v
Which vocabulary to use. Optional. Sent on suggest. The page also allows v on words. This node sends it only on suggest.
Allowed values: text. es is the Spanish vocabulary. Leave it empty for the English vocabulary.

Output port: output
You receive this object when the call succeeds.

status
Whether the call succeeded.
Allowed values: the exact word ok when Datamuse returns a status from 200 to 299. It is absent when the call fails.

http_status
The status code from Datamuse.
Allowed values: a number. The stored default before a call is 0.

data
The parsed body. The page says the body is a list of word objects with a word and a score.
Allowed values: an object. The list may be inside that object.

Settings

Operation
Required. The call used when input operation is blank. Default words.
Allowed values: words, suggest.

API Key
Optional today. Sent as the query api_key when it is not blank. A blank key is omitted. Never log it. This node says the key is required from 2027-01-01. The API page says February 1, 2027.
Allowed values: a Datamuse key, or empty.

Rc
Optional. The right-context word used when the input rc is blank.
Allowed values: one word, or empty.

Timeout Seconds
Optional. How long to wait for connect and read. Default 25. A value of 0 or below uses 25 seconds.
Allowed values: a number of seconds.

When the call fails
Success sets status to ok and puts the body in data. A failure raises an error the workflow can catch, and the key is removed from the message.

INVALID_INPUT means suggest is missing s, or max is above 1000.

AUTH_FAILED means a key was sent and rejected. Before the key date, leave the key empty.

RATE_LIMITED means Datamuse asked you to slow down. The page names 100,000 requests a day once a key is in use.

A name that starts with HTTP_ and a status number means Datamuse returned an error status. Read http_status.

REQUEST_FAILED means the call did not finish, such as a timeout.
