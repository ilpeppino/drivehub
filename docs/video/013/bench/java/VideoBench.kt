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
        player?.open("https://m.youtube.com/results?search_query=nature")
    }
    override fun onStop() {
        player?.close()
        super.onStop()
    }
}
