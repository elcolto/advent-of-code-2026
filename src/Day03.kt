fun main() {
    fun trees(input: List<String>): Set<Pair<Int, Int>> = input.flatMapIndexed { y, s ->
        s.mapIndexedNotNull { x, ch ->
            (x to y).takeIf { ch == tree }
        }
    }.toSet()

    fun part1(input: List<String>): Int = trees(input).let { trees ->
        trees.groupBy { it.second }
            .map { (y, row) ->
                row.flatMapIndexed { i, left ->
                    row.drop(i + 1).map { right -> left to right }
                }.count { (left, right) ->
                    // check if bottom corners (x1, y + d) and (x2, y + d) are in trees
                    val d = right.first - left.first
                    (left.first to y + d) in trees && (right.first to y + d) in trees
                }
            }.sum()

    }


    fun part2(input: List<String>): Int = trees(input).let { trees ->
        trees.sumOf { a ->
            trees.count { b ->
                val dx = b.first - a.first
                val dy = b.second - a.second

                if (dx > 0 && dy >= 0) {
                    (a.first - dy to a.second + dx) in trees && (b.first - dy to b.second + dx) in trees
                } else {
                    false
                }
            }
        }
    }


    testInputPart1.forEach { (expected, map) ->
        map.forEach { grid ->
            check(part1(grid.lines()) == expected)
        }
    }
    testInputPart2.forEach { (expected, map) ->
        map.forEach { grid ->
            check(part2(grid.lines()) == expected)
        }
    }

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}

private const val ground = '.'
private const val tree = '#'

private val testInputPart1: Map<Int, List<String>> = mapOf(
    1 to listOf(
        """
        #...#
        .....
        .....
        .....
        #...#
        """.trimIndent(),
        """
        .#..#
        .....
        .....
        .#..#
        """.trimIndent(),
        """
        .....
        .....
        .....
        .##..
        .##..
        .....
        """.trimIndent(),
        """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
        """.trimIndent(),
    ),
    2 to listOf(
        """
        #..#
        .##.
        .##.
        #..#
        """.trimIndent(),
        """
        #...#
        .....
        ..#.#
        .....
        #.#.#
        """.trimIndent(),
        """
        #...#..
        .......
        ..#...#
        .......
        #...#..
        .......
        ..#...#
        """.trimIndent(),
        """
        .##..
        .##.#
        .....
        #.##.
        ..##.
        """.trimIndent(),
    ),
    5 to listOf(
        """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
        """.trimIndent(),
    ),
    30 to listOf(
        """
        #####
        #####
        #####
        #####
        #####
        """.trimIndent(),
    ),
)

private val testInputPart2: Map<Int, List<String>> = mapOf(
    5 to listOf(
        """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
        """.trimIndent(),
    ),
    6 to listOf(
        """
        #..#..#
        .......
        .......
        #..#..#
        .......
        .......
        #..#..#
        """.trimIndent(),
        """
        ..#....
        ....#..
        .#....#
        ...#...
        #....#.
        ..#....
        ....#..
        """.trimIndent(),
    ),
    196 to listOf(
        """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
        """.trimIndent(),
    ),
)