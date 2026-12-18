package dev.orbit.restarc.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import dev.orbit.restarc.mainApp

class SpatialApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
