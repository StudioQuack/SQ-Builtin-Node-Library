AWS TRANSCRIBE

What this node is for
This node starts, reads, lists, and deletes Amazon Transcribe batch jobs. The audio file stays in S3. Use listen when a streaming session arrives as a workflow message.

How it works
Pick an operation. The batch operations post JSON to https://transcribe.REGION.amazonaws.com, signed with Signature Version 4. The target header is Transcribe.StartTranscriptionJob, Transcribe.GetTranscriptionJob, Transcribe.ListTranscriptionJobs, or Transcribe.DeleteTranscriptionJob. The API version is 2017-10-26.

start_job needs a job name and a Media object whose MediaFileUri is an s3 address. The job is asynchronous. Call get_job until the job status in data is COMPLETED or FAILED. The transcript itself is written to S3, either a bucket you name or a bucket Transcribe manages.

listen does not call the batch API. It is a streaming ingress. Use a message event. There is no socket to open on this node.

Keep the access key, secret key, and session token in the settings. They are never logged.

A successful call returns status, http_status, and data. A failed call raises a workflow error.

Input port: input
This port is required. Send one object.

TranscriptionJobName
The name of the transcription job. Required for start_job, get_job, and delete_job. The name is also the default transcript file name unless you set OutputKey.
Allowed values: from 1 to 200 characters. Letters, digits, period, underscore, and hyphen. The name must be unique in the account.

Media
Where the audio file is, for start_job. Required for start_job.
Allowed values: an object with MediaFileUri set to an s3 address, such as s3://bucket/audio.flac.

LanguageCode
The language spoken in the file, for start_job. The node does not mark this field required. Amazon rejects the job unless you send exactly one of LanguageCode, IdentifyLanguage, or IdentifyMultipleLanguages. Sending more than one of those three also fails the job.
Allowed values: a Transcribe language code. Examples include en-US, en-GB, es-US, fr-FR, de-DE, pt-BR, ja-JP, and zh-CN. Amazon publishes the full list on the StartTranscriptionJob page. Leave it empty when you turn on language identification.

IdentifyLanguage
Asks Transcribe to detect one language in the file. Optional on this node. Use it instead of LanguageCode when you do not know the language. Use IdentifyMultipleLanguages when the file contains more than one language.
Allowed values: true or false. The stored default is false.

MediaFormat
The format of the media file for start_job. Optional. Transcribe can often detect the format from the file.
Allowed values: mp3, mp4, wav, flac, ogg, amr, webm, m4a. Leave it empty to omit it.

MediaSampleRateHertz
The audio sample rate in hertz for start_job. Optional. If you omit it, Transcribe detects the rate. If you set it, it must match the rate Transcribe detects, or the job fails.
Allowed values: a whole number from 8000 to 48000. Leave it empty to let Transcribe detect the rate.

OutputBucketName
The S3 bucket that receives the transcript JSON for start_job. Optional. This is the bucket name only, not a folder and not an s3 address. If you omit it, Transcribe writes the transcript to a service-managed bucket and returns a URI.
Allowed values: an S3 bucket name. Leave it empty to use the service bucket.

OutputKey
The object key or folder for the transcript, used with OutputBucketName. Optional. The default file name is the job name.
Allowed values: a key such as my-transcript.json or a prefix such as test-files/. Leave it empty to use the job name as the file name.

IdentifyMultipleLanguages
Asks Transcribe to detect more than one language in the file. Optional. Send this instead of LanguageCode and instead of IdentifyLanguage when the recording switches languages.
Allowed values: true or false. The stored default is false.

Settings
Extra transcription settings for start_job, such as a custom vocabulary or a vocabulary filter, when you are not using automatic language identification. Optional.
Allowed values: an object. Include VocabularyName, VocabularyFilterName, or both when you use them. Leave it empty to use no custom vocabulary.

Status
Filters list_jobs by job state. Optional.
Allowed values: QUEUED, IN_PROGRESS, FAILED, COMPLETED. Leave it empty to list every state.

JobNameContains
Returns only jobs whose name contains this text. Optional. Used by list_jobs.
Allowed values: a string. Leave it empty to skip the name filter.

MaxResults
How many jobs to return for list_jobs. Optional.
Allowed values: a number. Leave it empty to use Amazon's page size. When more jobs remain, data includes NextToken.

NextToken
The continuation token from a previous list_jobs response. Optional.
Allowed values: the token from data. Leave it empty on the first page.

Output port: output
You receive this object when the call succeeds. A new job that is still running is still a successful response. Read the job status inside data.

status
The success flag for the HTTP call.
Allowed values: the exact word ok. Absent when the call fails.

http_status
The HTTP status code from Transcribe.
Allowed values: a number. Success is a code in the 200 range.

data
The parsed Transcribe response. start_job, get_job, and delete_job center on a TranscriptionJob object. list_jobs returns the job page and NextToken when the page is incomplete. The transcript text lives in S3, not only in this object. COMPLETED means the transcript is ready. FAILED means the job failed. Read the failure reason inside the job object.
Allowed values: an object.

Settings

Operation
Which Transcribe call this instance runs. Required.
Default: start_job.
Allowed values: start_job, get_job, list_jobs, delete_job, listen. listen does not post to the batch API.

AWS access key ID
The access key that signs the request. Required. Store it as a secret. It is never an input field and it is never logged.
Allowed values: an IAM access key id.

AWS secret access key
The secret key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: the secret that belongs to the access key.

AWS session token
A temporary token from AWS STS. Optional. When you set it, the node adds the header x-amz-security-token. Leave it empty for a long-lived key.
Allowed values: a session token, or empty.

Region
The region in the host name transcribe.REGION.amazonaws.com. Required for signing.
Default: us-east-1.
Allowed values: an AWS region where Transcribe is available. Example: us-east-1.

Timeout (seconds)
How long to wait for the connection and the response. Optional. This limits the HTTP call, not how long a transcription job may run.
Default: 30.
Allowed values: a number of seconds. The smallest useful value is 1.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED.

Check the access key, secret key, and region. start_job needs TranscriptionJobName and Media.MediaFileUri. Also send exactly one of LanguageCode, IdentifyLanguage, or IdentifyMultipleLanguages. Amazon rejects the job when none of them is set and when more than one is set. If you set MediaSampleRateHertz, it must match the file. get_job and delete_job need TranscriptionJobName. A job you started can still finish as FAILED inside data even though this node returned ok. Read that job's failure reason. An access denied error means the key cannot call Transcribe or cannot read the S3 media object.
