package dev.orbit.restarc.content

data class Preset(val label: String, val effort: Int, val rest: Int, val rounds: Int)
val presets = listOf(Preset("Quick", 20, 10, 4), Preset("Steady", 45, 15, 6), Preset("Focus", 300, 60, 3))

data class Interval(val preset: Preset, val banked: Long = 0, val start: Long? = null,
    val paused: Boolean = false) {
    val cycle = (preset.effort + preset.rest) * 1000L
    val total = cycle * preset.rounds - preset.rest * 1000L
    fun selectPreset(selected: Preset) = if (selected == preset) this else Interval(selected)
    fun elapsed(now: Long) = (banked + (start?.let { now - it } ?: 0L)).coerceIn(0L, total)
    fun toggle(now: Long) = when {
        elapsed(now) == total -> Interval(preset, start = now)
        start == null -> copy(start = now, paused = false)
        else -> copy(banked = elapsed(now), start = null, paused = true)
    }
    fun read(now: Long): Display {
        val time = elapsed(now)
        if (time == total) return Display("Complete", preset.rounds, 0, 1f)
        val offset = time % cycle
        val active = offset < preset.effort * 1000L
        val left = (if (active) preset.effort * 1000L else cycle) - offset
        return Display(if (active) "Work" else "Rest", 1 + (time / cycle).toInt(),
            ((left + 999) / 1000).toInt(), time.toFloat() / total)
    }
}
data class Display(val phase: String, val round: Int, val seconds: Int, val progress: Float)
