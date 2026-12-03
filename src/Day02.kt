fun main() {
    val route = "roygbv"
    fun part1(input: List<String>): Int {


        return (listOf(0) + input.first().map { route.indexOf(it) })
            .zipWithNext { lastIndex, nextIndex ->
                val jump = nextIndex <= lastIndex
                (nextIndex - lastIndex) + if (jump) route.length else 0
            }
            .sum()
    }


    fun part2(input: List<String>): Int {

        val sorted = input.first().toCharArray().sortedByDescending { color ->
            val index = route.indexOf(color)
            if (index == 0) {
                route.length
            } else {
                index
            }
        }.joinToString(separator = "")
            .also { println(it) }

        return part1(listOf(sorted))
    }


    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
