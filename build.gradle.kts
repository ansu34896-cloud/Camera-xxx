dependencies {
    // CameraX ImageAnalysis (നിലവിലുള്ള CameraX ലൈബ്രറികൾക്കൊപ്പം)
    implementation("androidx.camera:camera-core:1.3.4")
    implementation("androidx.camera:camera-camera2:1.3.4")
    implementation("androidx.camera:camera-lifecycle:1.3.4")
    implementation("androidx.camera:camera-video:1.3.4")
    implementation("androidx.camera:camera-view:1.3.4")

    // ML Kit Selfie Segmentation (മുടിയുടെ അരികുകൾ ഉൾപ്പെടെ വേർതിരിക്കാൻ)
    implementation("com.google.mlkit:segmentation-selfie:16.0.0-beta6")
}
