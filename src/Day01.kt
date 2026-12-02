fun main() {
    fun part1(input: List<String>): Int = input.asSequence()
        .map { it.toInt() }
        .sortedByDescending { value -> input.count { it.toInt() == value } }
        .distinct()
        .take(3)
        .reduce { acc, i -> acc * i }

    fun part2(input: List<String>): Int {
        return input.asSequence()
            .map { it.toInt() }
            .sortedBy { value -> input.count { it.toInt() == value } }
            .also { println(it.toList()) }
            .distinct()
            .take(3)
            .reduce { acc, i -> acc * i }
    }


    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    part2(testInput)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
