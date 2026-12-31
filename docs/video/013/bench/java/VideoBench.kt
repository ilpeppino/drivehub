package com.andrerinas.openheadunit.aap

import android.os.Bundle
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class VideoBench : AppCompatActivity() {
    private var player: VideoWeb? = null
    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        check(android.os.Build.MODEL.contains("sdk", true))
        val stage = FrameLayout(this)
        setContentView(stage)
        player = VideoWeb(stage, { true }, {}, { android.util.Log.i("Bench", it) })
        fun probe() {
            if (player == null) return
            val column = stage.getChildAt(0) as android.widget.LinearLayout
            val browser = column.getChildAt(1) as android.webkit.WebView
            browser.evaluateJavascript("""
                (() => {
                    const v = document.querySelector('video')
                    if (!v) return location.pathname
                    return [v.currentTime, v.paused, v.videoHeight, v.muted, v.volume,
                        v.textTracks.length, !!document.fullscreenElement,
                        v.getVideoPlaybackQuality().droppedVideoFrames, v.readyState]
                })()
            """.trimIndent()) { android.util.Log.i("Bench", it) }
            stage.postDelayed({ probe() }, 2000)
        }
        stage.postDelayed({ probe() }, 2000)
        player?.open("https://m.youtube.com/results?search_query=nature")
    }
    override fun onStop() {
        player?.close()
        player = null
        super.onStop()
    }
}
