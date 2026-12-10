package de.ea234.aoc2026.day10;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * <pre>
 * --- Day 10: Icy Expanse ---
 * https://adventofcode.com/2026/day/10
 *
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day10/Day10_IcyExpanse.java
 *
 * Maze Solving:
 * --- AOC 2024 - Day 16: Reindeer Maze ---
 * https://adventofcode.com/2024/day/16
 * 
 * --- AOC 2024 - Day 20: Race Condition ---
 * https://adventofcode.com/2024/day/20
 * https://github.com/ea234/Advent_of_Code_2024/blob/main/src/de/ea234/aoc2024/day20/Day20RaceCondition.java
 * 
 * 
 * ----------------------------------------------------------------------
 * Direction start - Row   1 - Col   1 - Step     0 - Cur Char @ - up # - down . - left # - right #
 * Direction Down  - Row   2 - Col   1 - Step     1 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   3 - Col   1 - Step     2 - Cur Char . - up P - down . - left # - right .
 * Direction Down  - Row   4 - Col   1 - Step     3 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   5 - Col   1 - Step     4 - Cur Char . - up P - down # - left # - right .
 * Direction Right - Row   5 - Col   2 - Step     5 - Cur Char . - up # - down # - left P - right .
 * Direction Right - Row   5 - Col   3 - Step     6 - Cur Char . - up # - down # - left P - right .
 * Direction Right - Row   5 - Col   4 - Step     7 - Cur Char . - up # - down # - left P - right S - ### SHELTER ###
 * 
 * #######   #######
 * #@#...#   #+#...#
 * #.#.#.#   #+#.#.#
 * #...#.#   #+..#.#
 * #.#####   #+#####
 * #....S#   #++++S#
 * #######   #######
 * 
 * 
 * Path instructions DDDDRRR
 * 
 * step_count = 8
 * 
 * 
 * ----------------------------------------------------------------------
 * Direction start - Row   1 - Col   1 - Step     0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col   1 - Step     1 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   3 - Col   1 - Step     2 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   4 - Col   1 - Step     3 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   5 - Col   1 - Step     4 - Cur Char . - up P - down # - left # - right .
 * Direction Right - Row   5 - Col   2 - Step     5 - Cur Char . - up # - down # - left P - right .
 * Direction Right - Row   5 - Col   3 - Step     6 - Cur Char . - up . - down # - left P - right #
 * Direction Up    - Row   4 - Col   3 - Step     7 - Cur Char . - up . - down P - left # - right #
 * Direction Up    - Row   3 - Col   3 - Step     8 - Cur Char . - up # - down P - left # - right #
 * Direction Right - Row   1 - Col   2 - Step     1 - Cur Char . - up # - down # - left P - right .
 * Direction Right - Row   1 - Col   3 - Step     2 - Cur Char . - up # - down # - left P - right .
 * Direction Right - Row   1 - Col   4 - Step     3 - Cur Char . - up # - down # - left P - right .
 * Direction Right - Row   1 - Col   5 - Step     4 - Cur Char . - up # - down . - left P - right #
 * Direction Down  - Row   2 - Col   5 - Step     5 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   3 - Col   5 - Step     6 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   4 - Col   5 - Step     7 - Cur Char . - up P - down S - left # - right # - ### SHELTER ###
 * 
 * #######   #######
 * #@....#   #+++++#
 * #.###.#   #P###+#
 * #.#.#.#   #P#P#+#
 * #.#.#.#   #P#P#+#
 * #...#S#   #PPP#S#
 * #######   #######
 * 
 * 
 * Path instructions RRRRDDD
 * 
 * step_count = 8
 * 
 * 
 * ----------------------------------------------------------------------
 * Direction start - Row   1 - Col   1 - Step     0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col   1 - Step     1 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   3 - Col   1 - Step     2 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   4 - Col   1 - Step     3 - Cur Char . - up P - down . - left # - right #
 * Direction Down  - Row   5 - Col   1 - Step     4 - Cur Char . - up P - down # - left # - right .
 * Direction Right - Row   5 - Col   2 - Step     5 - Cur Char . - up # - down # - left P - right .
 * Direction Right - Row   5 - Col   3 - Step     6 - Cur Char . - up . - down # - left P - right #
 * Direction Up    - Row   4 - Col   3 - Step     7 - Cur Char . - up . - down P - left # - right #
 * Direction Up    - Row   3 - Col   3 - Step     8 - Cur Char . - up # - down P - left # - right .
 * Direction Right - Row   3 - Col   4 - Step     9 - Cur Char . - up # - down # - left P - right .
 * Direction Right - Row   3 - Col   5 - Step    10 - Cur Char . - up # - down . - left P - right #
 * Direction Down  - Row   4 - Col   5 - Step    11 - Cur Char . - up P - down S - left # - right # - ### SHELTER ###
 * 
 * #######   #######
 * #@....#   #+....#
 * #.#####   #+#####
 * #.#...#   #+#+++#
 * #.#.#.#   #+#+#+#
 * #...#S#   #+++#S#
 * #######   #######
 * 
 * 
 * Path instructions DDDDRRUURRD
 * 
 * step_count = 12
 * 
 * 
 * *************************************************************************************************
 * Test Input
 * *************************************************************************************************
 * 
 * doMap 1
 * 
 * Direction Start - Row   1 - Col   1 - Step   0 - Cur Char @ - up # - down . - left # - right #
 * Direction Down  - Row   2 - Col   1 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col   1 - Step   2 - Cur Char . - up o - down . - left # - right .
 * Direction Down  - Row   4 - Col   1 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col   1 - Step   4 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   5 - Col   2 - Step   5 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   5 - Col   3 - Step   6 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   5 - Col   4 - Step   7 - Cur Char . - up # - down # - left o - right S - ### SHELTER ###
 * Robot Nr   1 - Step Count     8 - Path instructions DDDDRRR 
 * 
 * Direction Start - Row   1 - Col   7 - Step   0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col   7 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col   7 - Step   2 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   4 - Col   7 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col   7 - Step   4 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   5 - Col   8 - Step   5 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   5 - Col   9 - Step   6 - Cur Char . - up . - down # - left o - right #
 * Direction Up    - Row   4 - Col   9 - Step   7 - Cur Char . - up . - down o - left # - right #
 * Direction Up    - Row   3 - Col   9 - Step   8 - Cur Char . - up # - down o - left # - right #
 * Direction Right - Row   1 - Col   8 - Step   1 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   1 - Col   9 - Step   2 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   1 - Col  10 - Step   3 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   1 - Col  11 - Step   4 - Cur Char . - up # - down . - left o - right #
 * Direction Down  - Row   2 - Col  11 - Step   5 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col  11 - Step   6 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   4 - Col  11 - Step   7 - Cur Char . - up o - down S - left # - right # - ### SHELTER ###
 * Robot Nr   2 - Step Count     8 - Path instructions RRRRDDD 
 * 
 * Direction Start - Row   1 - Col  13 - Step   0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col  13 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col  13 - Step   2 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   4 - Col  13 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col  13 - Step   4 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   5 - Col  14 - Step   5 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   5 - Col  15 - Step   6 - Cur Char . - up . - down # - left o - right #
 * Direction Up    - Row   4 - Col  15 - Step   7 - Cur Char . - up . - down o - left # - right #
 * Direction Up    - Row   3 - Col  15 - Step   8 - Cur Char . - up # - down o - left # - right .
 * Direction Right - Row   3 - Col  16 - Step   9 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col  17 - Step  10 - Cur Char . - up # - down . - left o - right #
 * Direction Down  - Row   4 - Col  17 - Step  11 - Cur Char . - up o - down S - left # - right # - ### SHELTER ###
 * Robot Nr   3 - Step Count    12 - Path instructions DDDDRRUURRD 
 * 
 * 
 * ###################     ###################     ___________________
 * #@#...#@....#@....#     #+#...#+++++#+....#     _+_____+++++_+_____
 * #.#.#.#.###.#.#####     #+#.#.#o###+#+#####     _+_________+_+_____
 * #...#.#.#.#.#.#...#     #+..#.#o#o#+#+#+++#     _+_________+_+_+++_
 * #.#####.#.#.#.#.#.#     #+#####o#o#+#+#+#+#     _+_________+_+_+_+_
 * #....S#...#S#...#S#     #++++S#ooo#S#+++#S#     _++++________+++___
 * ###################     ###################     ___________________
 * 
 * Map Nr  1 - Robot Count  3 - Total steps    28 
 * 
 * 
 * doMap 2
 * 
 * Direction Start - Row   1 - Col   1 - Step   0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col   1 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col   1 - Step   2 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   3 - Col   2 - Step   3 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col   3 - Step   4 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col   4 - Step   5 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col   5 - Step   6 - Cur Char . - up . - down . - left o - right #
 * Direction Down  - Row   4 - Col   5 - Step   7 - Cur Char . - up o - down S - left # - right # - ### SHELTER ###
 * Robot Nr   1 - Step Count     8 - Path instructions DDRRRRD 
 * 
 * Direction Start - Row   1 - Col   7 - Step   0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col   7 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col   7 - Step   2 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   4 - Col   7 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col   7 - Step   4 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   5 - Col   8 - Step   5 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   5 - Col   9 - Step   6 - Cur Char . - up . - down # - left o - right .
 * Direction Right - Row   5 - Col  10 - Step   7 - Cur Char . - up # - down # - left o - right S - ### SHELTER ###
 * Robot Nr   2 - Step Count     8 - Path instructions DDDDRRR 
 * 
 * Direction Start - Row   1 - Col  13 - Step   0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col  13 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col  13 - Step   2 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   4 - Col  13 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col  13 - Step   4 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   5 - Col  14 - Step   5 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   5 - Col  15 - Step   6 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   5 - Col  16 - Step   7 - Cur Char . - up # - down # - left o - right S - ### SHELTER ###
 * Robot Nr   3 - Step Count     8 - Path instructions DDDDRRR 
 * 
 * Direction Start - Row   1 - Col  19 - Step   0 - Cur Char @ - up # - down # - left # - right .
 * Direction Right - Row   1 - Col  20 - Step   1 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   1 - Col  21 - Step   2 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   1 - Col  22 - Step   3 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   1 - Col  23 - Step   4 - Cur Char . - up # - down . - left o - right #
 * Direction Down  - Row   2 - Col  23 - Step   5 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col  23 - Step   6 - Cur Char . - up o - down # - left . - right #
 * Direction Left  - Row   3 - Col  22 - Step   7 - Cur Char . - up # - down # - left . - right o
 * Direction Left  - Row   3 - Col  21 - Step   8 - Cur Char . - up # - down . - left # - right o
 * Direction Down  - Row   4 - Col  21 - Step   9 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col  21 - Step  10 - Cur Char . - up o - down # - left . - right .
 * Direction Right - Row   5 - Col  22 - Step  11 - Cur Char . - up # - down # - left o - right S - ### SHELTER ###
 * Robot Nr   4 - Step Count    12 - Path instructions RRRRDDLLDDR 
 * 
 * 
 * #########################     #########################     _________________________
 * #@..#.#@....#@..#.#@....#     #+..#.#+....#+..#.#+++++#     _+_____+_____+_____+++++_
 * #.###.#.#####.#.#.#####.#     #+###.#+#####+#.#.#####+#     _+_____+_____+_________+_
 * #.....#.#...#.#.#.#.#...#     #+++++#+#...#+#.#.#.#+++#     _+++++_+_____+_______+++_
 * #####.#.#.###.###.#.#.###     #####+#+#.###+###.#.#+###     _____+_+_____+_______+___
 * #....S#....S#....S#....S#     #....S#++++S#++++S#..++S#     _______++++__++++____++__
 * #########################     #########################     _________________________
 * 
 * Map Nr  2 - Robot Count  4 - Total steps    36 
 * 
 * 
 * doMap 3
 * 
 * Direction Start - Row   1 - Col   1 - Step   0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col   1 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col   1 - Step   2 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   4 - Col   1 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col   1 - Step   4 - Cur Char . - up o - down . - left # - right .
 * Direction Down  - Row   6 - Col   1 - Step   5 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   7 - Col   1 - Step   6 - Cur Char . - up o - down # - left # - right #
 * Direction Right - Row   5 - Col   2 - Step   5 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   5 - Col   3 - Step   6 - Cur Char . - up # - down . - left o - right #
 * Direction Down  - Row   6 - Col   3 - Step   7 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   7 - Col   3 - Step   8 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   7 - Col   4 - Step   9 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   7 - Col   5 - Step  10 - Cur Char . - up . - down # - left o - right .
 * Direction Right - Row   7 - Col   6 - Step  11 - Cur Char . - up # - down # - left o - right S - ### SHELTER ###
 * Robot Nr   1 - Step Count    12 - Path instructions DDDDRRDDRRR 
 * 
 * Direction Start - Row   1 - Col   9 - Step   0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col   9 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col   9 - Step   2 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   4 - Col   9 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col   9 - Step   4 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   6 - Col   9 - Step   5 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   7 - Col   9 - Step   6 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   7 - Col  10 - Step   7 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   7 - Col  11 - Step   8 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   7 - Col  12 - Step   9 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   7 - Col  13 - Step  10 - Cur Char . - up . - down # - left o - right #
 * Direction Up    - Row   6 - Col  13 - Step  11 - Cur Char . - up . - down o - left # - right #
 * Direction Up    - Row   5 - Col  13 - Step  12 - Cur Char . - up # - down o - left . - right #
 * Direction Left  - Row   5 - Col  12 - Step  13 - Cur Char . - up # - down # - left . - right o
 * Direction Left  - Row   5 - Col  11 - Step  14 - Cur Char . - up . - down # - left # - right o
 * Direction Up    - Row   4 - Col  11 - Step  15 - Cur Char . - up . - down o - left # - right #
 * Direction Up    - Row   3 - Col  11 - Step  16 - Cur Char . - up # - down o - left # - right .
 * Direction Right - Row   3 - Col  12 - Step  17 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col  13 - Step  18 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col  14 - Step  19 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col  15 - Step  20 - Cur Char . - up . - down . - left o - right #
 * Direction Down  - Row   4 - Col  15 - Step  21 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col  15 - Step  22 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   6 - Col  15 - Step  23 - Cur Char . - up o - down S - left # - right # - ### SHELTER ###
 * Robot Nr   2 - Step Count    24 - Path instructions DDDDDDRRRRUULLUURRRRDDD 
 * 
 * Direction Start - Row   1 - Col  17 - Step   0 - Cur Char @ - up # - down . - left # - right .
 * Direction Down  - Row   2 - Col  17 - Step   1 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col  17 - Step   2 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   4 - Col  17 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col  17 - Step   4 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   6 - Col  17 - Step   5 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   7 - Col  17 - Step   6 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   7 - Col  18 - Step   7 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   7 - Col  19 - Step   8 - Cur Char . - up # - down # - left o - right #
 * Direction Right - Row   1 - Col  18 - Step   1 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   1 - Col  19 - Step   2 - Cur Char . - up # - down . - left o - right .
 * Direction Down  - Row   2 - Col  19 - Step   3 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   3 - Col  19 - Step   4 - Cur Char . - up o - down # - left # - right .
 * Direction Right - Row   3 - Col  20 - Step   5 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col  21 - Step   6 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col  22 - Step   7 - Cur Char . - up # - down # - left o - right .
 * Direction Right - Row   3 - Col  23 - Step   8 - Cur Char . - up # - down . - left o - right #
 * Direction Down  - Row   4 - Col  23 - Step   9 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   5 - Col  23 - Step  10 - Cur Char . - up o - down . - left # - right #
 * Direction Down  - Row   6 - Col  23 - Step  11 - Cur Char . - up o - down S - left # - right # - ### SHELTER ###
 * Robot Nr   3 - Step Count    12 - Path instructions RRDDRRRRDDD 
 * 
 * 
 * #########################     #########################     _________________________
 * #@..#...#@....#.#@......#     #+..#...#+....#.#+++....#     _+_______+_______+++_____
 * #.#.#.#.#.#####.#.#.#####     #+#.#.#.#+#####.#o#+#####     _+_______+_________+_____
 * #.#...#.#.#.....#.#.....#     #+#...#.#+#+++++#o#+++++#     _+_______+_+++++___+++++_
 * #.#######.#.###.#.#####.#     #+#######+#+###+#o#####+#     _+_______+_+___+_______+_
 * #...#...#.#...#.#.#...#.#     #+++#...#+#+++#+#o#...#+#     _+++_____+_+++_+_______+_
 * #.#.#.###.###.#.#.###.#.#     #o#+#.###+###+#+#o###.#+#     ___+_____+___+_+_______+_
 * #.#....S#.....#S#...#..S#     #o#++++S#+++++#S#ooo#..S#     ___++++__+++++___________
 * #########################     #########################     _________________________
 * 
 * Map Nr  3 - Robot Count  3 - Total steps    48 
 * 
 * Map results   [28, 36, 48]
 * 
 * result_part_1 48384
 * 
 * 
 * *************************************************************************************************
 * Real Input
 * *************************************************************************************************
 * 
 * Map results   [64, 104, 64, 124, 764]
 * 
 * result_part_1 40356020224
 * 
 * </pre>
 */
public class Day10_IcyExpanse
{
  private static final char   CHAR_PATH           = '.';

  private static final char   CHAR_WALL           = '#';

  private static final char   CHAR_ROBOT          = '@';

  private static final char   CHAR_SHELTER        = 'S';

  private static final char   CHAR_NO_MAP         = '_';

  private static final char   CHAR_PATH_TO_GO     = '+';

  private static final char   CHAR_PATH_DISCARDED = 'o';

  private static final int    MAP_INDEX_INPUT     = 0;

  private static final int    MAP_INDEX_WORK      = 1;

  private static final int    MAP_INDEX_PATH      = 2;

  private static final String STR_COMBINE_SPACER  = "     ";

  private static Properties   propertie_map       = new Properties();

  public static void main( String[] args )
  {
    var test_input = new ArrayList< String >();

    test_input.add( "###################" );
    test_input.add( "#@#...#@....#@....#" );
    test_input.add( "#.#.#.#.###.#.#####" );
    test_input.add( "#...#.#.#.#.#.#...#" );
    test_input.add( "#.#####.#.#.#.#.#.#" );
    test_input.add( "#....S#...#S#...#S#" );
    test_input.add( "###################" );
    test_input.add( "" );
    test_input.add( "#########################" );
    test_input.add( "#@..#.#@....#@..#.#@....#" );
    test_input.add( "#.###.#.#####.#.#.#####.#" );
    test_input.add( "#.....#.#...#.#.#.#.#...#" );
    test_input.add( "#####.#.#.###.###.#.#.###" );
    test_input.add( "#....S#....S#....S#....S#" );
    test_input.add( "#########################" );
    test_input.add( "" );
    test_input.add( "#########################" );
    test_input.add( "#@..#...#@....#.#@......#" );
    test_input.add( "#.#.#.#.#.#####.#.#.#####" );
    test_input.add( "#.#...#.#.#.....#.#.....#" );
    test_input.add( "#.#######.#.###.#.#####.#" );
    test_input.add( "#...#...#.#...#.#.#...#.#" );
    test_input.add( "#.#.#.###.###.#.#.###.#.#" );
    test_input.add( "#.#....S#.....#S#...#..S#" );
    test_input.add( "#########################" );

    calculate01( test_input, true );

    test_input.clear();

    calculate01( getListProd(), false );

    System.exit( 0 );
  }

  private static void testSimpleMaze()
  {
    var test_input = new ArrayList< String >();

    test_input.add( "#######" );
    test_input.add( "#@#...#" );
    test_input.add( "#.#.#.#" );
    test_input.add( "#...#.#" );
    test_input.add( "#.#####" );
    test_input.add( "#....S#" );
    test_input.add( "#######" );

    calculate01( test_input, true );

    test_input.clear();

    test_input.add( "#######" );
    test_input.add( "#@....#" );
    test_input.add( "#.###.#" );
    test_input.add( "#.#.#.#" );
    test_input.add( "#.#.#.#" );
    test_input.add( "#...#S#" );
    test_input.add( "#######" );

    calculate01( test_input, true );

    test_input.clear();

    test_input.add( "#######" );
    test_input.add( "#@....#" );
    test_input.add( "#.#####" );
    test_input.add( "#.#...#" );
    test_input.add( "#.#.#.#" );
    test_input.add( "#...#S#" );
    test_input.add( "#######" );

    calculate01( test_input, true );

    test_input.clear();

    test_input.add( "###################" );
    test_input.add( "#@#...#@....#@....#" );
    test_input.add( "#.#.#.#.###.#.#####" );
    test_input.add( "#...#.#.#.#.#.#...#" );
    test_input.add( "#.#####.#.#.#.#.#.#" );
    test_input.add( "#....S#...#S#...#S#" );
    test_input.add( "###################" );

    calculate01( test_input, true );

    test_input.clear();
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {
    wl( "" );
    wl( "" );
    wl( "----------------------------------------------------------------------" );

    int map_height = 0;
    int map_width  = 0;
    int map_count  = 0;

    long result_part_1 = 1;

    /*
     * *******************************************************************************************************
     * Create map 
     * *******************************************************************************************************
     */
    List< Long > list_map_results = new ArrayList<>();

    /*
     * Loop over all input lines and find the maps
     */
    for ( String cur_line : pListInput )
    {
      if ( cur_line.isBlank() )
      {
        /*
         * If the current line is blank, a new map was found.
         */

        map_count++;

        long map_result = doMap( map_count, map_height, map_width, pKnzDebug );

        list_map_results.add( map_result );

        result_part_1 *= map_result;

        /*
         * Clear the properties for the next map
         */
        propertie_map.clear();

        /*
         * Set the height for the next map to 0.
         */
        map_height = 0;
      }
      else
      {
        if ( map_height == 0 )
        {
          /*
           * If the map height is 0, determine the map_width
           * from the current line width.
           */
          map_width = cur_line.length();
        }

        for ( int cur_col = 0; cur_col < map_width; cur_col++ )
        {
          var cur_char = cur_line.charAt( cur_col );

          setMapChar( MAP_INDEX_INPUT, map_height, cur_col, cur_char );

          setMapChar( MAP_INDEX_WORK,  map_height, cur_col, cur_char );
        }

        map_height++;
      }
    }

    if ( map_height > 0 )
    {
      map_count++;

      long map_result = doMap( map_count, map_height, map_width, pKnzDebug );

      list_map_results.add( map_result );

      result_part_1 *= map_result;
    }

    wl( "" );
    wl( "Map results   " + list_map_results );
    wl( "" );
    wl( "result_part_1 " + result_part_1 );
  }

  private static long doMap( int pMapNr, int pMapHeight, int pMapWidth, boolean pKnzDebug )
  {
    if ( pKnzDebug )
    {
      wl( "" );
      wl( "" );
      wl( "doMap " + pMapNr + "" );
      wl( "" );
    }

    int robot_count  = 0;

    long total_steps = 0;

    /*
     * Search for Robots
     * If a robot is found, calculate the steps to the shelter
     */
    for ( int cur_row = 0; cur_row < pMapHeight; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < pMapWidth; cur_col++ )
      {
        var cur_char = getMapChar( MAP_INDEX_INPUT, cur_row, cur_col );

        if ( cur_char == CHAR_ROBOT )
        {
          robot_count++;

          total_steps += doRobot( robot_count, cur_row, cur_col, pMapHeight, pMapWidth, pKnzDebug );
        }
      }
    }

    if ( pKnzDebug )
    {
      String debug_map_1 = getDebugMap( pMapHeight, pMapWidth, MAP_INDEX_INPUT );

      String debug_map_2 = getDebugMap( pMapHeight, pMapWidth, MAP_INDEX_WORK  );

      String debug_map_3 = getDebugMap( pMapHeight, pMapWidth, MAP_INDEX_PATH  );

      wl( "" );
      wl( combineStrings( combineStrings( debug_map_1, debug_map_2 ), debug_map_3 ) );
      wl( "" );
      wl( String.format( "Map Nr %2d - Robot Count %2d - Total steps %5d ", pMapNr, robot_count, total_steps ) );
    }

    return total_steps;
  }

  private static int doRobot( int pRobotNr, int pRobotStartRow, int pRobotStartCol, int pMapHeight, int pMapWidth, boolean pKnzDebug )
  {
    var path_string = new StringBuilder();

    int step_count = doPath( "Start", pRobotStartRow, pRobotStartCol, 0, path_string, pKnzDebug );

    if ( pKnzDebug )
    {
      try
      {
        wl( String.format( "Robot Nr %3d - Step Count %5d - Path instructions %s ", pRobotNr, step_count, path_string.reverse().toString().substring( 1 ) ) );
        wl( "" );
      }
      catch ( Exception e )
      {
        wl( "##### error #### " + path_string.toString() );
      }
    }

    return step_count;
  }

  private static int doPath( String pDirection, int pRow, int pCol, int pStepCount, StringBuilder pPath, boolean pKnzDebug )
  {
    /*
     * Get the current char from the map
     */
    char cur_char = getMapChar( MAP_INDEX_WORK, pRow, pCol );

    /*
     * Place a temp character in the work map, so the algorithm 
     * will not go, where it came from.
     */
    setMapChar( MAP_INDEX_WORK, pRow, pCol, CHAR_PATH_DISCARDED );

    /*
     * Determine the 4 surrounding coordinates
     */
    var char_up    = getMapChar( MAP_INDEX_WORK, pRow - 1, pCol     );
    var char_down  = getMapChar( MAP_INDEX_WORK, pRow + 1, pCol     );
    var char_left  = getMapChar( MAP_INDEX_WORK, pRow,     pCol - 1 );
    var char_right = getMapChar( MAP_INDEX_WORK, pRow,     pCol + 1 );

    /*
     * Create a variable for the step-count from this current position in the map.
     * This variable is -1, if there is no path to the shelter from this position.
     * The variable is greater than 0, if there is a path from here to the shelter.
     */

    int result_step_count = -1;

    if ( ( char_down == CHAR_SHELTER ) || ( char_right == CHAR_SHELTER ) || ( char_up == CHAR_SHELTER ) || ( char_left == CHAR_SHELTER ) )
    {
      /*
       * If in the 4 directions there is the shelter, than the path is found.
       * 
       * The result step count is one step more.
       */
      if ( pKnzDebug )
      {
        wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %3d - Cur Char %s - up %s - down %s - left %s - right %s - ### SHELTER ###", pDirection, pRow, pCol, pStepCount, cur_char, char_up, char_down, char_left, char_right ) );
      }

      result_step_count = pStepCount + 1;
    }
    else
    {
      if ( pKnzDebug )
      {
        wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %3d - Cur Char %s - up %s - down %s - left %s - right %s", pDirection, pRow, pCol, pStepCount, cur_char, char_up, char_down, char_left, char_right ) );
      }

      /*
       * If in the shelter is not found, than determine the next move.
       * The next move is prohibited, if the according char-variable is 
       * not a path.
       */
      if ( char_down == CHAR_PATH )                                     result_step_count = doPath( "Down",  pRow + 1, pCol,     pStepCount + 1, pPath, pKnzDebug );

      if ( ( char_right == CHAR_PATH ) && ( result_step_count == -1 ) ) result_step_count = doPath( "Right", pRow,     pCol + 1, pStepCount + 1, pPath, pKnzDebug );

      if ( ( char_up == CHAR_PATH )    && ( result_step_count == -1 ) ) result_step_count = doPath( "Up",    pRow - 1, pCol,     pStepCount + 1, pPath, pKnzDebug );

      if ( ( char_left == CHAR_PATH )  && ( result_step_count == -1 ) ) result_step_count = doPath( "Left",  pRow,     pCol - 1, pStepCount + 1, pPath, pKnzDebug );
    }

    if ( result_step_count != -1 )
    {
      setMapChar( MAP_INDEX_WORK, pRow, pCol, CHAR_PATH_TO_GO );

      setMapChar( MAP_INDEX_PATH, pRow, pCol, CHAR_PATH_TO_GO );

      pPath.append( pDirection.charAt( 0 ) );
    }

    return result_step_count;
  }

  private static void setMapChar( int pMap, int pRow, int pCol, char pChar )
  {
    propertie_map.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getMapChar( int pMap, int pRow, int pCol )
  {
    return propertie_map.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
  }

  private static String getDebugMap( int grid_height, int grid_width, int pMapNr )
  {
    var debug_map = new StringBuilder();

    for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
      {
        debug_map.append( getMapChar( pMapNr, cur_row, cur_col ) );
      }

      debug_map.append( "\n" );
    }

    return debug_map.toString();
  }

  private static String combineStrings( String pString1, String pString2 )
  {
    String[] lines1 = pString1 != null ? pString1.split( "\r?\n" ) : new String[ 0 ];

    String[] lines2 = pString2 != null ? pString2.split( "\r?\n" ) : new String[ 0 ];

    int max_lines = Math.max( lines1.length, lines2.length );

    StringBuilder string_builder = new StringBuilder();

    for ( int line_index = 0; line_index < max_lines; line_index++ )
    {
      String str_a = line_index < lines1.length ? lines1[ line_index ] : "";

      String str_b = line_index < lines2.length ? lines2[ line_index ] : "";

      string_builder.append( str_a ).append( STR_COMBINE_SPACER ).append( str_b );

      if ( line_index < max_lines - 1 )
      {
        string_builder.append( "\n" );
      }
    }

    return string_builder.toString();
  }

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day10_input.txt";

    try
    {
      string_array = Files.readAllLines( Path.of( datei_input ) );
    }
    catch ( IOException e )
    {
      e.printStackTrace();
    }

    return string_array;
  }

  private static void wl( String pString ) // wl = short for "write log"
  {
    System.out.println( pString );
  }
}

