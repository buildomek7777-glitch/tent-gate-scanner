# Festival wristband (camera gate)

## The problem

Links a wristband to the face of the person it was issued to, so lost or swapped bands are caught. Face paint, glitter and hats are the whole point of a festival. Be ready for a higher manual rate.

## What this does

Watches the live camera at the wristband tent and reports one decision per guest per cooldown window.

A CameraX `ImageAnalysis` analyzer throttles frames, converts each with `CameraFrameUtils.fromImageProxy`, and runs `FaceGallery.identify` on the engine worker with liveness on. A per-person cooldown stops one person triggering a stream of decisions.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

## Try it

1. Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
2. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
3. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
4. Deploy to a phone, not an emulator.
5. Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## FAQ

**Can a band be reassigned?**
Delete the old record and enrol again. The gallery has no edit-in-place for the face itself.

**Why does it sometimes take two seconds?**
The frame gap, engine time and the liveness check add up. Raise the gap if the phone gets warm.

## More from FaceOnLive

Need the document step as well? See [idv-agent](https://github.com/faceonlive/idv-agent), an identity-verification agent from FaceOnLive that runs document, liveness and face match as one flow. More on-device and server SDKs are at https://solutions.faceonlive.si.
