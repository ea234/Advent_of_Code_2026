package de.ea234.evorgang.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * <pre>
 * 
 * --- Day 3: Foggy Forest ---
 * https://adventofcode.com/2026/day/3
 * 
 * https://www.reddit.com/r/adventofcode/comments/1yblapv/2026_day_3_solutions
 * 
 * YSAP-Video: https://www.youtube.com/watch?v=uMiU5eHjYdA
 * 
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day03/Day03_FoggyForest.java
 *
 *
 * ----------------------------------------
 * #...#
 * .....
 * .....
 * .....
 * #...#
 * 
 * 
 * Part 1 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  4  - Distance Col     4  - square count     1 - corner_bottom_left       R4C0 - corner_bottom_right       R4C4  
 * Part 1 - Tree A  Row  4 Col  0  - Tree B  Row  4 Col  4  - Distance Col     4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * 
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  4  - Distance Row     0  Col     4  - square count     1 - corner_bottom_left       R4C0 - corner_bottom_right       R4C4  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  4 Col  0  - Distance Row     4  Col     0  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  4 Col  4  - Distance Row     4  Col     4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  4 Col  0  - Distance Row     4  Col    -4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  4 Col  4  - Distance Row     4  Col     0  - square count     2 - corner_bottom_left       R0C0 - corner_bottom_right       R4C0  
 * 
 * Part 2 - Tree A  Row  4 Col  0  - Tree B  Row  4 Col  4  - Distance Row     0  Col     4  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * 
 * Result Part 1:  1
 * Result Part 2:  2 / 2 = 1
 * 
 * ----------------------------------------
 * #...#
 * .....
 * ..#.#
 * .....
 * #.#.#
 * 
 * 
 * Part 1 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  4  - Distance Col     4  - square count     1 - corner_bottom_left       R4C0 - corner_bottom_right       R4C4  
 * Part 1 - Tree A  Row  2 Col  2  - Tree B  Row  2 Col  4  - Distance Col     2  - square count     2 - corner_bottom_left       R4C2 - corner_bottom_right       R4C4  
 * Part 1 - Tree A  Row  4 Col  0  - Tree B  Row  4 Col  2  - Distance Col     2  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 1 - Tree A  Row  4 Col  0  - Tree B  Row  4 Col  4  - Distance Col     4  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 1 - Tree A  Row  4 Col  2  - Tree B  Row  4 Col  4  - Distance Col     2  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * 
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  4  - Distance Row     0  Col     4  - square count     1 - corner_bottom_left       R4C0 - corner_bottom_right       R4C4  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  2 Col  2  - Distance Row     2  Col     2  - square count     1 - corner_bottom_left       null - corner_bottom_right       R4C0  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  2 Col  4  - Distance Row     2  Col     4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  4 Col  0  - Distance Row     4  Col     0  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  4 Col  2  - Distance Row     4  Col     2  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  4 Col  4  - Distance Row     4  Col     4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  2 Col  2  - Distance Row     2  Col    -2  - square count     1 - corner_bottom_left       null - corner_bottom_right       R0C0  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  2 Col  4  - Distance Row     2  Col     0  - square count     1 - corner_bottom_left       null - corner_bottom_right       R2C2  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  4 Col  0  - Distance Row     4  Col    -4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  4 Col  2  - Distance Row     4  Col    -2  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  4 Col  4  - Distance Row     4  Col     0  - square count     2 - corner_bottom_left       R0C0 - corner_bottom_right       R4C0  
 * 
 * Part 2 - Tree A  Row  2 Col  2  - Tree B  Row  2 Col  4  - Distance Row     0  Col     2  - square count     3 - corner_bottom_left       R4C2 - corner_bottom_right       R4C4  
 * Part 2 - Tree A  Row  2 Col  2  - Tree B  Row  4 Col  0  - Distance Row     2  Col    -2  - square count     3 - corner_bottom_left       R0C0 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  2  - Tree B  Row  4 Col  2  - Distance Row     2  Col     0  - square count     3 - corner_bottom_left       null - corner_bottom_right       R4C0  
 * Part 2 - Tree A  Row  2 Col  2  - Tree B  Row  4 Col  4  - Distance Row     2  Col     2  - square count     3 - corner_bottom_left       R4C0 - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  4 Col  0  - Distance Row     2  Col    -4  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  4 Col  2  - Distance Row     2  Col    -2  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  4 Col  4  - Distance Row     2  Col     0  - square count     4 - corner_bottom_left       R2C2 - corner_bottom_right       R4C2  
 * 
 * Part 2 - Tree A  Row  4 Col  0  - Tree B  Row  4 Col  2  - Distance Row     0  Col     2  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  4 Col  0  - Tree B  Row  4 Col  4  - Distance Row     0  Col     4  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  4 Col  2  - Tree B  Row  4 Col  4  - Distance Row     0  Col     2  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * 
 * Result Part 1:  2
 * Result Part 2:  4 / 2 = 2
 * 
 * 
 * 
 * ..#..
 * .....
 * #...#
 * .....
 * ..#..
 * 
 * Part 1 - Tree A  Row  2 Col  0  - Tree B  Row  2 Col  4  - Distance Col     4  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  2 Col  0  - Distance Row     2  Col    -2  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  2 Col  4  - Distance Row     2  Col     2  - square count     1 - corner_bottom_left       R2C0 - corner_bottom_right       R4C2  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  4 Col  2  - Distance Row     4  Col     0  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  2 Col  4  - Distance Row     0  Col     4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  4 Col  2  - Distance Row     2  Col     2  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  4 Col  2  - Distance Row     2  Col    -2  - square count     2 - corner_bottom_left       R0C2 - corner_bottom_right       R2C0  
 * 
 * 
 * Result Part 1:  0
 * Result Part 2:  2 / 2 = 1
 * 
 * ----------------------------------------
 * .#...
 * ....#
 * .....
 * #....
 * ...#.
 * 
 * Part 2 - Tree A  Row  0 Col  1  - Tree B  Row  1 Col  4  - Distance Row     1  Col     3  - square count     1 - corner_bottom_left       R3C0 - corner_bottom_right       R4C3  
 * Part 2 - Tree A  Row  0 Col  1  - Tree B  Row  3 Col  0  - Distance Row     3  Col    -1  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  1  - Tree B  Row  4 Col  3  - Distance Row     4  Col     2  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  3 Col  0  - Distance Row     2  Col    -4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  4 Col  3  - Distance Row     3  Col    -1  - square count     2 - corner_bottom_left       R0C1 - corner_bottom_right       R3C0  
 * 
 * Part 2 - Tree A  Row  3 Col  0  - Tree B  Row  4 Col  3  - Distance Row     1  Col     3  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * 
 * Result Part 1:  0
 * Result Part 2:  2 / 2 = 1
 * 
 * ----------------------------------------
 * #.###
 * .##.#
 * ##.##
 * .#.#.
 * .##.#
 * 
 * 
 * Part 1 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  2  - Distance Col     2  - square count     0 - corner_bottom_left       R2C0 - corner_bottom_right       null  
 * Part 1 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  3  - Distance Col     3  - square count     0 - corner_bottom_left       null - corner_bottom_right       R3C3  
 * Part 1 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  4  - Distance Col     4  - square count     0 - corner_bottom_left       null - corner_bottom_right       R4C4  
 * 
 * Part 1 - Tree A  Row  0 Col  2  - Tree B  Row  0 Col  3  - Distance Col     1  - square count     0 - corner_bottom_left       R1C2 - corner_bottom_right       null  
 * Part 1 - Tree A  Row  0 Col  2  - Tree B  Row  0 Col  4  - Distance Col     2  - square count     0 - corner_bottom_left       null - corner_bottom_right       R2C4  
 * 
 * Part 1 - Tree A  Row  0 Col  3  - Tree B  Row  0 Col  4  - Distance Col     1  - square count     0 - corner_bottom_left       null - corner_bottom_right       R1C4  
 * 
 * Part 1 - Tree A  Row  1 Col  1  - Tree B  Row  1 Col  2  - Distance Col     1  - square count     0 - corner_bottom_left       R2C1 - corner_bottom_right       null  
 * Part 1 - Tree A  Row  1 Col  1  - Tree B  Row  1 Col  4  - Distance Col     3  - square count     1 - corner_bottom_left       R4C1 - corner_bottom_right       R4C4  
 * 
 * Part 1 - Tree A  Row  1 Col  2  - Tree B  Row  1 Col  4  - Distance Col     2  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 1 - Tree A  Row  2 Col  0  - Tree B  Row  2 Col  1  - Distance Col     1  - square count     1 - corner_bottom_left       null - corner_bottom_right       R3C1  
 * Part 1 - Tree A  Row  2 Col  0  - Tree B  Row  2 Col  3  - Distance Col     3  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 1 - Tree A  Row  2 Col  0  - Tree B  Row  2 Col  4  - Distance Col     4  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 1 - Tree A  Row  2 Col  1  - Tree B  Row  2 Col  3  - Distance Col     2  - square count     1 - corner_bottom_left       R4C1 - corner_bottom_right       null  
 * Part 1 - Tree A  Row  2 Col  1  - Tree B  Row  2 Col  4  - Distance Col     3  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 1 - Tree A  Row  2 Col  3  - Tree B  Row  2 Col  4  - Distance Col     1  - square count     1 - corner_bottom_left       R3C3 - corner_bottom_right       null  
 * 
 * Part 1 - Tree A  Row  3 Col  1  - Tree B  Row  3 Col  3  - Distance Col     2  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 1 - Tree A  Row  4 Col  1  - Tree B  Row  4 Col  2  - Distance Col     1  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 1 - Tree A  Row  4 Col  1  - Tree B  Row  4 Col  4  - Distance Col     3  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 1 - Tree A  Row  4 Col  2  - Tree B  Row  4 Col  4  - Distance Col     2  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * 
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  2  - Distance Row     0  Col     2  - square count     0 - corner_bottom_left       R2C0 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  3  - Distance Row     0  Col     3  - square count     0 - corner_bottom_left       null - corner_bottom_right       R3C3  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  0 Col  4  - Distance Row     0  Col     4  - square count     0 - corner_bottom_left       null - corner_bottom_right       R4C4  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  1 Col  1  - Distance Row     1  Col     1  - square count     0 - corner_bottom_left       null - corner_bottom_right       R2C0  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  1 Col  2  - Distance Row     1  Col     2  - square count     0 - corner_bottom_left       null - corner_bottom_right       R3C1  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  1 Col  4  - Distance Row     1  Col     4  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  2 Col  0  - Distance Row     2  Col     0  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  2 Col  1  - Distance Row     2  Col     1  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  2 Col  3  - Distance Row     2  Col     3  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  2 Col  4  - Distance Row     2  Col     4  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  3 Col  1  - Distance Row     3  Col     1  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  3 Col  3  - Distance Row     3  Col     3  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  4 Col  1  - Distance Row     4  Col     1  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  4 Col  2  - Distance Row     4  Col     2  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  0  - Tree B  Row  4 Col  4  - Distance Row     4  Col     4  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  0 Col  3  - Distance Row     0  Col     1  - square count     0 - corner_bottom_left       R1C2 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  0 Col  4  - Distance Row     0  Col     2  - square count     0 - corner_bottom_left       null - corner_bottom_right       R2C4  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  1 Col  1  - Distance Row     1  Col    -1  - square count     0 - corner_bottom_left       null - corner_bottom_right       R0C0  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  1 Col  2  - Distance Row     1  Col     0  - square count     0 - corner_bottom_left       null - corner_bottom_right       R1C1  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  1 Col  4  - Distance Row     1  Col     2  - square count     1 - corner_bottom_left       R2C1 - corner_bottom_right       R3C3  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  2 Col  0  - Distance Row     2  Col    -2  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  2 Col  1  - Distance Row     2  Col    -1  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  2 Col  3  - Distance Row     2  Col     1  - square count     1 - corner_bottom_left       null - corner_bottom_right       R3C1  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  2 Col  4  - Distance Row     2  Col     2  - square count     2 - corner_bottom_left       R2C0 - corner_bottom_right       R4C2  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  3 Col  1  - Distance Row     3  Col    -1  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  3 Col  3  - Distance Row     3  Col     1  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  4 Col  1  - Distance Row     4  Col    -1  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  4 Col  2  - Distance Row     4  Col     0  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  4 Col  4  - Distance Row     4  Col     2  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  0 Col  4  - Distance Row     0  Col     1  - square count     2 - corner_bottom_left       null - corner_bottom_right       R1C4  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  1 Col  1  - Distance Row     1  Col    -2  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  1 Col  2  - Distance Row     1  Col    -1  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  1 Col  4  - Distance Row     1  Col     1  - square count     3 - corner_bottom_left       R1C2 - corner_bottom_right       R2C3  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  2 Col  0  - Distance Row     2  Col    -3  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  2 Col  1  - Distance Row     2  Col    -2  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  2 Col  3  - Distance Row     2  Col     0  - square count     3 - corner_bottom_left       null - corner_bottom_right       R2C1  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  2 Col  4  - Distance Row     2  Col     1  - square count     3 - corner_bottom_left       R1C1 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  3 Col  1  - Distance Row     3  Col    -2  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  3 Col  3  - Distance Row     3  Col     0  - square count     3 - corner_bottom_left       R0C0 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  4 Col  1  - Distance Row     4  Col    -2  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  4 Col  2  - Distance Row     4  Col    -1  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  3  - Tree B  Row  4 Col  4  - Distance Row     4  Col     1  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  1 Col  1  - Distance Row     1  Col    -3  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  1 Col  2  - Distance Row     1  Col    -2  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  1 Col  4  - Distance Row     1  Col     0  - square count     3 - corner_bottom_left       R0C3 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  2 Col  0  - Distance Row     2  Col    -4  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  2 Col  1  - Distance Row     2  Col    -3  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  2 Col  3  - Distance Row     2  Col    -1  - square count     3 - corner_bottom_left       null - corner_bottom_right       R1C1  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  2 Col  4  - Distance Row     2  Col     0  - square count     3 - corner_bottom_left       R0C2 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  3 Col  1  - Distance Row     3  Col    -3  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  3 Col  3  - Distance Row     3  Col    -1  - square count     3 - corner_bottom_left       null - corner_bottom_right       R2C0  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  4 Col  1  - Distance Row     4  Col    -3  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  4 Col  2  - Distance Row     4  Col    -2  - square count     3 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  4  - Tree B  Row  4 Col  4  - Distance Row     4  Col     0  - square count     3 - corner_bottom_left       R0C0 - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  1 Col  2  - Distance Row     0  Col     1  - square count     3 - corner_bottom_left       R2C1 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  1 Col  4  - Distance Row     0  Col     3  - square count     4 - corner_bottom_left       R4C1 - corner_bottom_right       R4C4  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  2 Col  0  - Distance Row     1  Col    -1  - square count     4 - corner_bottom_left       R0C0 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  2 Col  1  - Distance Row     1  Col     0  - square count     4 - corner_bottom_left       null - corner_bottom_right       R2C0  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  2 Col  3  - Distance Row     1  Col     2  - square count     4 - corner_bottom_left       null - corner_bottom_right       R4C2  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  2 Col  4  - Distance Row     1  Col     3  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  3 Col  1  - Distance Row     2  Col     0  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  3 Col  3  - Distance Row     2  Col     2  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  4 Col  1  - Distance Row     3  Col     0  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  4 Col  2  - Distance Row     3  Col     1  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  1  - Tree B  Row  4 Col  4  - Distance Row     3  Col     3  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  1 Col  4  - Distance Row     0  Col     2  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  2 Col  0  - Distance Row     1  Col    -2  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  2 Col  1  - Distance Row     1  Col    -1  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  2 Col  3  - Distance Row     1  Col     1  - square count     4 - corner_bottom_left       R2C1 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  2 Col  4  - Distance Row     1  Col     2  - square count     4 - corner_bottom_left       R3C1 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  3 Col  1  - Distance Row     2  Col    -1  - square count     4 - corner_bottom_left       R0C0 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  3 Col  3  - Distance Row     2  Col     1  - square count     5 - corner_bottom_left       R2C0 - corner_bottom_right       R4C1  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  4 Col  1  - Distance Row     3  Col    -1  - square count     5 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  4 Col  2  - Distance Row     3  Col     0  - square count     5 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  2  - Tree B  Row  4 Col  4  - Distance Row     3  Col     2  - square count     5 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  2 Col  0  - Distance Row     1  Col    -4  - square count     5 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  2 Col  1  - Distance Row     1  Col    -3  - square count     5 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  2 Col  3  - Distance Row     1  Col    -1  - square count     6 - corner_bottom_left       R0C3 - corner_bottom_right       R1C2  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  2 Col  4  - Distance Row     1  Col     0  - square count     6 - corner_bottom_left       null - corner_bottom_right       R2C3  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  3 Col  1  - Distance Row     2  Col    -3  - square count     6 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  3 Col  3  - Distance Row     2  Col    -1  - square count     7 - corner_bottom_left       R0C2 - corner_bottom_right       R2C1  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  4 Col  1  - Distance Row     3  Col    -3  - square count     7 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  4 Col  2  - Distance Row     3  Col    -2  - square count     7 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  4 Col  4  - Distance Row     3  Col     0  - square count     8 - corner_bottom_left       R1C1 - corner_bottom_right       R4C1  
 * 
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  2 Col  1  - Distance Row     0  Col     1  - square count     8 - corner_bottom_left       null - corner_bottom_right       R3C1  
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  2 Col  3  - Distance Row     0  Col     3  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  2 Col  4  - Distance Row     0  Col     4  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  3 Col  1  - Distance Row     1  Col     1  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  3 Col  3  - Distance Row     1  Col     3  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  4 Col  1  - Distance Row     2  Col     1  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  4 Col  2  - Distance Row     2  Col     2  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  0  - Tree B  Row  4 Col  4  - Distance Row     2  Col     4  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  2 Col  3  - Distance Row     0  Col     2  - square count     8 - corner_bottom_left       R4C1 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  2 Col  4  - Distance Row     0  Col     3  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  3 Col  1  - Distance Row     1  Col     0  - square count     8 - corner_bottom_left       R2C0 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  3 Col  3  - Distance Row     1  Col     2  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  4 Col  1  - Distance Row     2  Col     0  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  4 Col  2  - Distance Row     2  Col     1  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  4 Col  4  - Distance Row     2  Col     3  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  2 Col  3  - Tree B  Row  2 Col  4  - Distance Row     0  Col     1  - square count     8 - corner_bottom_left       R3C3 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  3  - Tree B  Row  3 Col  1  - Distance Row     1  Col    -2  - square count     8 - corner_bottom_left       R0C2 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  3  - Tree B  Row  3 Col  3  - Distance Row     1  Col     0  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  3  - Tree B  Row  4 Col  1  - Distance Row     2  Col    -2  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  3  - Tree B  Row  4 Col  2  - Distance Row     2  Col    -1  - square count     8 - corner_bottom_left       R1C1 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  3  - Tree B  Row  4 Col  4  - Distance Row     2  Col     1  - square count     8 - corner_bottom_left       R3C1 - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  3 Col  1  - Distance Row     1  Col    -3  - square count     8 - corner_bottom_left       null - corner_bottom_right       R0C0  
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  3 Col  3  - Distance Row     1  Col    -1  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  4 Col  1  - Distance Row     2  Col    -3  - square count     8 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  4 Col  2  - Distance Row     2  Col    -2  - square count     9 - corner_bottom_left       R0C2 - corner_bottom_right       R2C0  
 * Part 2 - Tree A  Row  2 Col  4  - Tree B  Row  4 Col  4  - Distance Row     2  Col     0  - square count     9 - corner_bottom_left       null - corner_bottom_right       R4C2  
 * 
 * Part 2 - Tree A  Row  3 Col  1  - Tree B  Row  3 Col  3  - Distance Row     0  Col     2  - square count     9 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  3 Col  1  - Tree B  Row  4 Col  1  - Distance Row     1  Col     0  - square count     9 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  3 Col  1  - Tree B  Row  4 Col  2  - Distance Row     1  Col     1  - square count     9 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  3 Col  1  - Tree B  Row  4 Col  4  - Distance Row     1  Col     3  - square count     9 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  3 Col  3  - Tree B  Row  4 Col  1  - Distance Row     1  Col    -2  - square count    10 - corner_bottom_left       R1C2 - corner_bottom_right       R2C0  
 * Part 2 - Tree A  Row  3 Col  3  - Tree B  Row  4 Col  2  - Distance Row     1  Col    -1  - square count    10 - corner_bottom_left       null - corner_bottom_right       R3C1  
 * Part 2 - Tree A  Row  3 Col  3  - Tree B  Row  4 Col  4  - Distance Row     1  Col     1  - square count    10 - corner_bottom_left       R4C2 - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  4 Col  1  - Tree B  Row  4 Col  2  - Distance Row     0  Col     1  - square count    10 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  4 Col  1  - Tree B  Row  4 Col  4  - Distance Row     0  Col     3  - square count    10 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  4 Col  2  - Tree B  Row  4 Col  4  - Distance Row     0  Col     2  - square count    10 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * 
 * Result Part 1:  1
 * Result Part 2: 10 / 2 = 5
 * 
 * ----------------------------------------
 * ..#....
 * ....#..
 * .#....#
 * ...#...
 * #....#.
 * ..#....
 * ....#..
 * 
 * Part 1 - Tree A  Row  2 Col  1  - Tree B  Row  2 Col  6  - Distance Col     5  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 1 - Tree A  Row  4 Col  0  - Tree B  Row  4 Col  5  - Distance Col     5  - square count     0 - corner_bottom_left       null - corner_bottom_right       null  
 *
 * 
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  1 Col  4  - Distance Row     1  Col     2  - square count     1 - corner_bottom_left       R2C1 - corner_bottom_right       R3C3  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  2 Col  1  - Distance Row     2  Col    -1  - square count     1 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  2 Col  6  - Distance Row     2  Col     4  - square count     2 - corner_bottom_left       R4C0 - corner_bottom_right       R6C4  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  3 Col  3  - Distance Row     3  Col     1  - square count     2 - corner_bottom_left       null - corner_bottom_right       R4C0  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  4 Col  0  - Distance Row     4  Col    -2  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  4 Col  5  - Distance Row     4  Col     3  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  5 Col  2  - Distance Row     5  Col     0  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  0 Col  2  - Tree B  Row  6 Col  4  - Distance Row     6  Col     2  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  2 Col  1  - Distance Row     1  Col    -3  - square count     2 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  2 Col  6  - Distance Row     1  Col     2  - square count     3 - corner_bottom_left       R3C3 - corner_bottom_right       R4C5  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  3 Col  3  - Distance Row     2  Col    -1  - square count     4 - corner_bottom_left       R0C2 - corner_bottom_right       R2C1  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  4 Col  0  - Distance Row     3  Col    -4  - square count     4 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  4 Col  5  - Distance Row     3  Col     1  - square count     5 - corner_bottom_left       R2C1 - corner_bottom_right       R5C2  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  5 Col  2  - Distance Row     4  Col    -2  - square count     5 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  1 Col  4  - Tree B  Row  6 Col  4  - Distance Row     5  Col     0  - square count     5 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  2 Col  6  - Distance Row     0  Col     5  - square count     5 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  3 Col  3  - Distance Row     1  Col     2  - square count     6 - corner_bottom_left       R4C0 - corner_bottom_right       R5C2  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  4 Col  0  - Distance Row     2  Col    -1  - square count     6 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  4 Col  5  - Distance Row     2  Col     4  - square count     6 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  5 Col  2  - Distance Row     3  Col     1  - square count     6 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  1  - Tree B  Row  6 Col  4  - Distance Row     4  Col     3  - square count     6 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  2 Col  6  - Tree B  Row  3 Col  3  - Distance Row     1  Col    -3  - square count     6 - corner_bottom_left       null - corner_bottom_right       R0C2  
 * Part 2 - Tree A  Row  2 Col  6  - Tree B  Row  4 Col  0  - Distance Row     2  Col    -6  - square count     6 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  6  - Tree B  Row  4 Col  5  - Distance Row     2  Col    -1  - square count     7 - corner_bottom_left       R1C4 - corner_bottom_right       R3C3  
 * Part 2 - Tree A  Row  2 Col  6  - Tree B  Row  5 Col  2  - Distance Row     3  Col    -4  - square count     7 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  2 Col  6  - Tree B  Row  6 Col  4  - Distance Row     4  Col    -2  - square count     8 - corner_bottom_left       R0C2 - corner_bottom_right       R4C0  
 * 
 * Part 2 - Tree A  Row  3 Col  3  - Tree B  Row  4 Col  0  - Distance Row     1  Col    -3  - square count     8 - corner_bottom_left       R0C2 - corner_bottom_right       null  
 * Part 2 - Tree A  Row  3 Col  3  - Tree B  Row  4 Col  5  - Distance Row     1  Col     2  - square count     9 - corner_bottom_left       R5C2 - corner_bottom_right       R6C4  
 * Part 2 - Tree A  Row  3 Col  3  - Tree B  Row  5 Col  2  - Distance Row     2  Col    -1  - square count    10 - corner_bottom_left       R2C1 - corner_bottom_right       R4C0  
 * Part 2 - Tree A  Row  3 Col  3  - Tree B  Row  6 Col  4  - Distance Row     3  Col     1  - square count    10 - corner_bottom_left       R4C0 - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  4 Col  0  - Tree B  Row  4 Col  5  - Distance Row     0  Col     5  - square count    10 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  4 Col  0  - Tree B  Row  5 Col  2  - Distance Row     1  Col     2  - square count    10 - corner_bottom_left       null - corner_bottom_right       null  
 * Part 2 - Tree A  Row  4 Col  0  - Tree B  Row  6 Col  4  - Distance Row     2  Col     4  - square count    10 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * Part 2 - Tree A  Row  4 Col  5  - Tree B  Row  5 Col  2  - Distance Row     1  Col    -3  - square count    11 - corner_bottom_left       R1C4 - corner_bottom_right       R2C1  
 * Part 2 - Tree A  Row  4 Col  5  - Tree B  Row  6 Col  4  - Distance Row     2  Col    -1  - square count    12 - corner_bottom_left       R3C3 - corner_bottom_right       R5C2  
 * 
 * Part 2 - Tree A  Row  5 Col  2  - Tree B  Row  6 Col  4  - Distance Row     1  Col     2  - square count    12 - corner_bottom_left       null - corner_bottom_right       null  
 * 
 * 
 * Result Part 1:  0
 * Result Part 2: 12 / 2 = 6
 * 
 * </pre>
 */
public class Day03_FoggyForest
{
  private static final char CHAR_TREE = '#';

  public static void main( String[] args )
  {
    calculate01( "#...#,.....,.....,.....,#...#", true );
    //calculate01( ".#..#,.....,.....,.#..#,.....", true );
    //calculate01( ".....,.....,.##..,.##..,.....", true );
    //calculate01( "#.###,.##.#,##.##,.#.#.,.##.#", true );
    //
    //calculate01( "#..#,.##.,.##.,#..#",           true );
    calculate01( "#...#,.....,..#.#,.....,#.#.#", true );
    //
    //calculate01( "#...#..,.......,..#...#,.......,#...#..,.......,..#...#", 2, true );
    //
    //calculate01( ".##..,.##.#,.....,#.##.,..##.", 2, true );
    //
    //calculate01( "#.#.#,.....,#.#.#,.....,#.#.#", true );
    //calculate01( "#####,#####,#####,#####,#####", true );

    //calculate01( "..#..,.....,#...#,.....,..#..", true );
    //calculate01( ".#...,....#,.....,#....,...#.", true );
    //calculate01( "#.###,.##.#,##.##,.#.#.,.##.#", true );
    //calculate01( "....#..,.......,#......,.......,......#,.......,..#....", true );

    //calculate01( "..#....,....#..,.#....#,...#...,#....#.,..#....,....#..", true );

    //calculate01( getListProd(), false );

    System.exit( 0 );
  }

  private static void calculate01( List< String > string_list, boolean pKnzDebug )
  {
    calculate01( String.join( ",", string_list ), pKnzDebug );
  }

  private static void calculate01( String pString, boolean pKnzDebug )
  {
    wl( "----------------------------------------" );

    String[] rows = pString.split( "," );

    int map_height = rows.length;

    int map_width = rows[ 0 ].length();

    char[] map_data = pString.replace( ",", "" ).toCharArray();

    /*
     * *******************************************************************************************************
     * Get all tree positions and save them to a list 
     * *******************************************************************************************************
     */

    StringBuilder map_debug_string = new StringBuilder();

    Properties tree_propertie_map = new Properties();

    List< TreeCoordinate > tree_list_coordinates = new ArrayList< TreeCoordinate >();

    for ( int cur_row = 0; cur_row < map_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < map_width; cur_col++ )
      {

        map_debug_string.append( map_data[ ( cur_row * map_width ) + cur_col ] );

        if ( map_data[ ( cur_row * map_width ) + cur_col ] == CHAR_TREE )
        {
          /*
           * Add a new Tree-Coordinate to the List
           */
          tree_list_coordinates.add( new TreeCoordinate( cur_row, cur_col ) );

          /*
           * Add a marker position to the properties
           */
          tree_propertie_map.setProperty( "R" + cur_row + "C" + cur_col, "R" + cur_row + "C" + cur_col );
        }
      }

      map_debug_string.append( "\n" );
    }

    if ( pKnzDebug )
    {
      wl( map_debug_string.toString() );
      wl( "" );
    }

    //for ( TreeCoordinate cur_tree : tree_list_coordinates )
    //{
    //  wl( "Tree Row " + cur_tree.row() + " Col " + cur_tree.column() );
    //}

    /*
     * *******************************************************************************************************
     * Part 1: Aligned Squares  
     * *******************************************************************************************************
     */

    int tree_square_count_part_1 = 0;

    for ( int index_a = 0; index_a < tree_list_coordinates.size(); index_a++ )
    {
      TreeCoordinate tree_a = tree_list_coordinates.get( index_a );

      for ( int index_b = index_a + 1; index_b < tree_list_coordinates.size(); index_b++ )
      {
        TreeCoordinate tree_b = tree_list_coordinates.get( index_b );

        if ( tree_a.isSameRow( tree_b ) )
        {
          /*
           * Calc the distance in the column
           */
          int distance_col = tree_a.getDistanceCol( tree_b );

          /*
           * Check for the matching corners
           */
          String corner_bottom_left  = tree_propertie_map.getProperty( "R" + ( tree_a.row() + distance_col ) + "C" + tree_a.column(), null );

          String corner_bottom_right = tree_propertie_map.getProperty( "R" + ( tree_b.row() + distance_col ) + "C" + tree_b.column(), null );

          /*
           * If both corners are present, a square is found
           */
          if ( ( corner_bottom_left != null ) && ( corner_bottom_right != null ) )
          {
            tree_square_count_part_1++;
          }

          if ( pKnzDebug )
          {
            wl( String.format( "Part 1 - Tree A  Row %2d Col %2d  - Tree B  Row %2d Col %2d  - Distance Col %5d  - square count %5d - corner_bottom_left %10s - corner_bottom_right %10s  ", tree_a.row(), tree_a.column(), tree_b.row(), tree_b.column(), distance_col, tree_square_count_part_1, corner_bottom_left, corner_bottom_right ) );
          }
        }
      }
    }

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "" );
    }

    /*
     * *******************************************************************************************************
     * Part 2: Rotated Squares   
     * *******************************************************************************************************
     */

    int tree_square_count_part_2 = 0;

    for ( int index_a = 0; index_a < tree_list_coordinates.size(); index_a++ )
    {
      TreeCoordinate tree_a = tree_list_coordinates.get( index_a );

      for ( int index_b = index_a + 1; index_b < tree_list_coordinates.size(); index_b++ )
      {
        TreeCoordinate tree_b = tree_list_coordinates.get( index_b );

        /*
         * Calc the distance for both column and row
         */
        int distance_col = tree_a.getDistanceCol( tree_b );

        int distance_row = tree_a.getDistanceRow( tree_b );

        /*
         * Check for the matching corners
         * The Column is now part of the check.
         */
        String corner_bottom_left  = tree_propertie_map.getProperty( "R" + ( tree_a.row() + distance_col ) + "C" + ( tree_a.column() - distance_row ), null );

        String corner_bottom_right = tree_propertie_map.getProperty( "R" + ( tree_b.row() + distance_col ) + "C" + ( tree_b.column() - distance_row ), null );

        /*
         * If both corners are present, a square is found
         */
        if ( ( corner_bottom_left != null ) && ( corner_bottom_right != null ) )
        {
          tree_square_count_part_2++;
        }

        if ( pKnzDebug )
        {
          wl( String.format( "Part 2 - Tree A  Row %2d Col %2d  - Tree B  Row %2d Col %2d  - Distance Row %5d  Col %5d  - square count %5d - corner_bottom_left %10s - corner_bottom_right %10s  ", tree_a.row(), tree_a.column(), tree_b.row(), tree_b.column(), distance_row, distance_col, tree_square_count_part_2, corner_bottom_left, corner_bottom_right ) );
        }
      }

      if ( pKnzDebug )
      {
        wl( "" );
      }
    }

    wl( "Result Part 1:  " + tree_square_count_part_1 );

    /*
     * Part 2 will count double, so divide by two does the trick 
     */
    wl( "Result Part 2:  " + tree_square_count_part_2 + " / 2 = " + ( tree_square_count_part_2 / 2 ) );
    wl( "" );
  }

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day03_input.txt";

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

  private record TreeCoordinate( int row, int column )
  {
    public boolean isSameRow( TreeCoordinate pTreeCoordinateB )
    {
      return this.row == pTreeCoordinateB.row();
    }

    public int getDistanceRow( TreeCoordinate pTreeCoordinateB )
    {
      return pTreeCoordinateB.row() - this.row;
    }

    public int getDistanceCol( TreeCoordinate pTreeCoordinateB )
    {
      return pTreeCoordinateB.column() - this.column;
    }
  }
}
