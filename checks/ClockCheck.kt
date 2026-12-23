import dev.orbit.restarc.content.*

fun main() {
    for (p in presets) {
        val clock = Interval(p).toggle(0)
        check(clock.read(p.effort * 1000L - 1).seconds == 1)
        check(clock.read(p.effort * 1000L).phase == "Rest")
        check(clock.read(clock.cycle).round == 2)
        val paused = clock.toggle(500)
        check(clock.toggle(0).paused && clock.toggle(0).banked == 0L)
        check(!clock.toggle(0).toggle(0).paused)
        check(paused.paused)
        check(paused.selectPreset(p) == paused)
        check(paused.selectPreset(p).toggle(5000).elapsed(5500) == 1000L)
        val other = presets.first { it != p }
        check(paused.selectPreset(other) == Interval(other))
        check(clock.read(clock.total).phase == "Complete")
        check(clock.toggle(clock.total).elapsed(clock.total) == 0L)
        println(p.label + " passed")
    }
}
