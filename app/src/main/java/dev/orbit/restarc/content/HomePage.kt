package dev.orbit.restarc.content

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.os.SystemClock
import kotlinx.coroutines.delay

@Composable
private fun caption(value: String, size: Int = 22, color: Color = Color.White) {
    BasicText(value, style = TextStyle(color = color, fontSize = size.sp))
}

@Composable
private fun control(text: String, selected: Boolean, action: () -> Unit) {
    Box(Modifier.padding(6.dp).background(
        if (selected) Color(0xff704bc0) else Color(0xff343347), RoundedCornerShape(26.dp))
        .clickable(onClick = action).padding(26.dp, 15.dp)) { caption(text) }
}

@Composable
fun HomePage() {
    var clock by remember { mutableStateOf(Interval(presets.first())) }
    var now by remember { mutableStateOf(SystemClock.elapsedRealtime()) }
    LaunchedEffect(clock) {
        while (clock.start != null && clock.elapsed(now) < clock.total) {
            delay(100)
            now = SystemClock.elapsedRealtime()
        }
    }
    val view = clock.read(now)
    val done = view.phase == "Complete"
    val running = clock.start != null && !done
    val accent = if (view.phase == "Rest") Color(0xff72e9cc) else Color(0xffffc98c)
    Column(Modifier.fillMaxSize().background(Color(0xff191827)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically)) {
        caption("REST ARC     /     ROUND ${view.round} OF ${clock.preset.rounds}", 20, accent)
        caption(if (!running && clock.banked > 0) "Paused" else view.phase, 32)
        caption("%02d:%02d".format(view.seconds / 60, view.seconds % 60), 88)
        Box(Modifier.width(410.dp).height(9.dp).background(Color(0xff403d55))) {
            Box(Modifier.fillMaxHeight().fillMaxWidth(view.progress).background(accent))
        }
        Row {
            control(if (done) "Again" else if (running) "Pause" else if (clock.banked > 0) "Resume" else "Start", true) {
                now = SystemClock.elapsedRealtime()
                clock = clock.toggle(now)
            }
            control("Reset", false) { clock = Interval(clock.preset) }
        }
        caption("${clock.preset.effort}s work   /   ${clock.preset.rest}s rest", 19, accent)
        if (!running) Row {
            presets.forEach { p ->
                control(p.label, p == clock.preset) { clock = clock.selectPreset(p) }
            }
        }
    }
}
