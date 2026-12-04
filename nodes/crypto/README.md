CRYPTO

What this node is for
This node hashes, signs, and encrypts data on the engine. It also makes random bytes and UUIDs. Nothing is sent to an outside service. Prefer AES-GCM for encryption. MD5 and SHA-1 exist only so older checksums can be checked. They are not for protecting secrets. Keys are never written to the log.

How it works
Choose hash, hmac, sign, encrypt, decrypt, random, or uuid. hash and hmac read data and the algorithm. sign uses SHA256withRSA and the key. encrypt and decrypt use the cipher you select. The default cipher is aes-256-gcm. random returns the number of bytes you ask for. uuid returns a new identifier and does not need data.

The key and the passphrase stay in the settings. They are secrets.

A successful run returns status and data. http_status is absent. A bad input raises a workflow error. The result in data is encoded with the encoding you chose.

Input port: input
This port is required. Send one object.

operation
Which crypto action to run. Optional here. When you set it, it overrides the Operation setting.
Allowed values: hash, hmac, sign, verify, encrypt, decrypt, random, uuid, keygen, kem_encapsulate, kem_decapsulate, wc_mac_sign, wc_mac_verify.

data
The text to hash, sign, encrypt, or decrypt. Optional for random and uuid.
Allowed values: a string. The encoding setting says how that text is turned into bytes. Leave it empty for random and uuid.

length
How many random bytes to produce for the random operation. Optional.
Default when you omit it: 32.
Allowed values: a positive whole number. The stored placeholder 0 means you did not set a length, and the node then uses 32.

Output port: output
You receive this object when the action finishes.

status
The success flag.
Allowed values: the exact word ok.

data
The result. A hash, HMAC, signature, ciphertext, or plaintext is encoded as hex, base64, or UTF-8, according to the encoding setting. random and uuid return their values here as well.
Allowed values: an object. It does not contain the key.

http_status
Present only for an HTTP call. This node does not make one.
Allowed values: absent on a normal run.

Settings

Operation
Which action this instance runs. Required. An operation on the input overrides this when the input sets one.
Default: hash.
Allowed values: hash, hmac, sign, verify, encrypt, decrypt, random, uuid, keygen, kem_encapsulate, kem_decapsulate, wc_mac_sign, wc_mac_verify.

Algorithm
The hash or HMAC algorithm, and the signature algorithm for sign. Optional.
Default: sha256.
Allowed values: sha256, sha384, sha512 for hash and hmac. sha1 and md5 are accepted only as legacy checksums, not for security. sign uses SHA256withRSA.

Encoding
How input text and the result are encoded. Optional.
Default: hex.
Allowed values: hex, base64, utf8.

Key
The secret key for hmac, sign, encrypt, and decrypt. Optional on the form. Those four actions need a key or a passphrase. Store it as a secret. It is never logged.
Allowed values: the key material for the action you chose. Leave it empty for hash, random, and uuid.

Passphrase
A password that is turned into key material. Optional. Store it as a secret. It is never logged.
Allowed values: a passphrase, or empty when you set Key instead.

Cipher
The authenticated cipher for encrypt and decrypt. Optional.
Default: aes-256-gcm.
Allowed values: aes-256-gcm, aes-128-gcm, chacha20-poly1305.

Timeout Seconds
How long the action may run. Optional. A blank, 0, or negative value is treated as 25.
Default: 25.
Allowed values: a positive number of seconds. Keep it inside the run time limit.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT when the operation is unknown, the algorithm does not match the action, or encrypt and decrypt are missing a key.

Check the operation, the algorithm, and the cipher. hmac and sign need a key. decrypt must use the same cipher and key that produced the ciphertext, and the encoding must match how data was stored. A hash made with md5 or sha1 can be compared with an old checksum. Do not use those two algorithms to protect a secret.
