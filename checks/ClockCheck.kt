import dev.orbit.restarc.content.*

fun main() {
    for (p in presets) {
        val clock = Interval(p).toggle(0)
        check(clock.read(p.effort * 1000L - 1).seconds == 1)
        check(clock.read(p.effort * 1000L).phase == "Rest")
        check(clock.read(clock.cycle).round == 2)
        check(clock.toggle(500).toggle(5000).elapsed(5500) == 1000L)
        check(clock.read(clock.total).phase == "Complete")
        check(clock.toggle(clock.total).elapsed(clock.total) == 0L)
        println(p.label + " passed")
    }
}
