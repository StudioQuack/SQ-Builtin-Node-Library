AWS REKOGNITION

What this node is for
This node reads labels, faces, and text in an image, and it can compare a face in one image with faces in another. It calls the Amazon Rekognition Image API. Face and biometric results are personal data. Use them only with a completed privacy assessment, and do not use this node for covert surveillance.

How it works
Pick detect_labels, detect_faces, detect_text, or compare_faces. Send the image fields for that operation. The node signs the call with Signature Version 4 and posts JSON to https://rekognition.REGION.amazonaws.com, where REGION is the region setting. Each operation sets the Rekognition target header for DetectLabels, DetectFaces, DetectText, or CompareFaces.

Prefer an image that is already in your S3 bucket. Send S3Object with Bucket and Name. You can send Bytes, but keep those bytes out of the saved workflow graph.

A successful call returns status, http_status, and data. A failed call raises a workflow error. Keep face geometry and landmarks only as long as the workflow needs them.

Input port: input
This port is required. Send one object.

operation
Which Rekognition call to run. Optional here. When you set it, it overrides the Operation setting.
Allowed values: detect_labels, detect_faces, detect_text, compare_faces.

Image
The picture for detect_labels, detect_faces, and detect_text. Amazon requires it for those three calls. Leave it empty for compare_faces.
Allowed values: an object with Bytes, or an object with S3Object. S3Object has Bucket, Name, and an optional Version. The file is JPEG or PNG. Prefer S3Object.

SourceImage
The picture that contains the face to compare. Required for compare_faces. Amazon uses the largest face in this image.
Allowed values: the same shape as Image. JPEG or PNG.

TargetImage
The picture whose faces are compared with the source face. Required for compare_faces. Amazon looks at the 100 largest faces.
Allowed values: the same shape as Image. JPEG or PNG.

MaxLabels
How many labels to return for detect_labels. Optional. Used only when the feature list includes GENERAL_LABELS, or when you leave Features empty. If you omit it, Amazon returns up to 1000 labels, highest confidence first.
Allowed values: a whole number from 0 to 1000. Leave it empty to use Amazon's default.

MinConfidence
The lowest label confidence to return for detect_labels. Optional. Used only with GENERAL_LABELS. If you omit it, Amazon uses 55.
Allowed values: a number from 0 to 100.

Attributes
Which face details to add for detect_faces. Optional. Bounding box, confidence, pose, quality, and landmarks always come back.
Allowed values: a list of DEFAULT, ALL, AGE_RANGE, BEARD, EMOTIONS, EYE_DIRECTION, EYEGLASSES, EYES_OPEN, GENDER, MOUTH_OPEN, MUSTACHE, FACE_OCCLUDED, SMILE, SUNGLASSES. ALL asks for every attribute. Leave the list empty to receive the default set.

SimilarityThreshold
The lowest similarity score that counts as a match for compare_faces. Optional. If you omit it, Amazon uses 80. Faces under the threshold are returned as unmatched.
Allowed values: a number from 0 to 100.

Features
Which label analysis to run for detect_labels. Optional. If you omit it, Amazon uses GENERAL_LABELS.
Allowed values: a list of GENERAL_LABELS, IMAGE_PROPERTIES, or both. At most 2 entries. GENERAL_LABELS returns object, scene, and concept labels. IMAGE_PROPERTIES returns sharpness, brightness, contrast, and dominant colors.

Settings
Filters for detect_labels. Optional. Use it with GENERAL_LABELS, IMAGE_PROPERTIES, or both.
Allowed values: an object. GeneralLabels can include LabelInclusionFilters, LabelExclusionFilters, LabelCategoryInclusionFilters, and LabelCategoryExclusionFilters. ImageProperties can include MaxDominantColors. Leave it empty to skip filtering.

Filters
Filters for detect_text. Optional.
Allowed values: an object. RegionsOfInterest is a list of areas, each with a BoundingBox (Height, Left, Top, Width) or a Polygon of X and Y points. WordFilter can set MinBoundingBoxHeight, MinBoundingBoxWidth, and MinConfidence. Leave it empty to return every detected word and line. Amazon returns at most 100 words, and the text must sit within 90 degrees of horizontal.

QualityFilter
Drops low-quality faces before compare_faces scores them. Optional. If you omit it, Amazon uses NONE.
Allowed values: NONE, AUTO, LOW, MEDIUM, HIGH. NONE compares every detected face. AUTO lets Amazon choose the bar.

Output port: output
You receive this object when the call succeeds.

status
The success flag.
Allowed values: the exact word ok.

http_status
The HTTP status code from Rekognition.
Allowed values: a number. Success is a code in the 200 range.

data
The parsed Rekognition response. detect_labels puts labels in Labels. detect_faces puts faces in FaceDetails. detect_text puts words and lines in TextDetections. compare_faces puts matches in FaceMatches and the other faces in UnmatchedFaces.
Allowed values: an object. Treat face details as biometric data.

Settings

Operation
Which Rekognition call this instance runs. Required. An operation on the input overrides this value.
Default: detect_labels.
Allowed values: detect_labels, detect_faces, detect_text, compare_faces.

AWS access key ID
The access key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: an IAM access key id.

AWS secret access key
The secret key that signs the request. Required. Store it as a secret. It is never logged.
Allowed values: the secret that belongs to the access key.

AWS session token
A temporary token from AWS STS. Optional. When you set it, the node adds the header x-amz-security-token. Leave it empty for a long-lived key.
Allowed values: a session token, or empty.

AWS region
The region in the host name rekognition.REGION.amazonaws.com. Required.
Default: us-east-1.
Allowed values: an AWS region where Rekognition Image is available. Example: us-east-1.

Timeout (seconds)
How long to wait for the connection and the response. Optional.
Default: 60.
Allowed values: a number of seconds. The smallest useful value is 1.

When the call fails
The workflow raises an error for an error boundary event. The code is INVALID_INPUT, AUTH_FAILED, RATE_LIMITED, HTTP_ plus the status code, or REQUEST_FAILED.

Check the access key, secret key, region, and that the key may call rekognition:DetectLabels, rekognition:DetectFaces, rekognition:DetectText, or rekognition:CompareFaces. Send Image for the three single-image calls, and both SourceImage and TargetImage for compare_faces. Use JPEG or PNG. If Amazon cannot read the S3 object, check the bucket, the object name, and that Rekognition can read that object. compare_faces fails when either image has no detectable face. A throttling error means you have passed the account throughput limit. Retry later.
