package app.morphe.patches.youtube.misc.localvideo

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patches.youtube.misc.extension.sharedExtensionPatch
import app.morphe.patches.youtube.shared.Constants.COMPATIBILITY_YOUTUBE

private const val ACTIVITY =
    "app.morphe.extension.youtube.localvideo.LocalVideoActivity"

@Suppress("unused")
val localVideoPatch = patch(
    name = "Local video playback",
    description = "Adds local video playback to YouTube.",
) {
    dependsOn(sharedExtensionPatch)
    compatibleWith(COMPATIBILITY_YOUTUBE)

    execute {
        resourceXml("AndroidManifest.xml").use { manifest ->
            manifest.elements("application").first().appendChild("activity") {
                setAttribute("android:name", ACTIVITY)
                setAttribute("android:exported", "true")
                setAttribute("android:label", "Local video")

                appendChild("intent-filter") {
                    appendChild("action") {
                        setAttribute("android:name", "android.intent.action.VIEW")
                    }
                    appendChild("category") {
                        setAttribute("android:name", "android.intent.category.DEFAULT")
                    }
                    appendChild("data") {
                        setAttribute("android:mimeType", "video/*")
                    }
                }
            }
        }
    }
}
