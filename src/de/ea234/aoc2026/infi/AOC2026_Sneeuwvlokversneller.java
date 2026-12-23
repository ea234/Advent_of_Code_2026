package de.ea234.aoc2026.infi;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

/**
 * <pre>
 * 
 * ---- Sneeuwvlokversneller ----
 * https://aoc.infi.nl/2026
 * 
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/infi/AOC2026_Sneeuwvlokversneller.java
 *
 * Introduction
 * Last year, Santa Claus invested a lot of money in developing robot elves to manufacture
 * toys faster and more efficiently.
 * 
 * Some elves like this: they can now leave the painting of toys, which they never
 * enjoyed doing, to the robot elves.
 * 
 * Others are less enthusiastic: "They do paint the toys, but sometimes they skip
 * things! They don't really understand what they're doing!"
 * 
 * There were even a few robot elves who, in their attempt to make toys faster, skipped
 * the manufacturing process altogether and stole the toys directly from stores! What
 * chaos ... Fortunately, the elves studying Christmas physics are not affected by this.
 * 
 * They focus on fundamental questions such as "When was the first Christmas?" or
 * "Where does Santa Claus get all that money?"
 * 
 * Some questions may never be answered, but perhaps they can still learn something
 * about snowflakes.
 * 
 * The scientists have set up an experiment involving a particle (a snow atom) and
 * a special box through which the particle will move.
 *
 * 
 * Part 1
 * Your input is a 2D representation of the contents of a special box, and your task
 * is to simulate the path of a particle moving through the box.
 * 
 * The box is partially empty (.) and otherwise filled with mirrors (/ and \) and spinners (+).
 * 
 * A particle will always enter the box from the left and can only leave the box on
 * the right. Below is an example of a 10×10 box:
 * 
 * /.\\\\\+/\
 * \+++\.+.\.
 * /+\\\////\
 * /+/\+\+\\\
 * ++\+/.\.\+
 * \.\/++//++
 * //.\..+/..
 * +\+++/\+/+
 * /++++/.\+/
 * //+\\.\+..
 * 
 * The scientists have already discovered that snow atoms have several unique properties:
 * 
 *    - They can only move in four directions: left, right, up, or down.
 *    - They also have what are called an L-spin and an R-spin.
 *    
 * The spins are always between 1 and 23, inclusive. They follow a modulo-23 cycle.
 * Every time a particle turns left, its L-spin increases by 1:
 * 
 * l = l % 23 + 1
 * 
 * The same applies to the R-spin whenever a particle turns right.
 * 
 * A particle turns whenever it hits a mirror, a spinner, or the side of the box.
 * 
 * A turn is always described from the particle's perspective.
 * 
 * For example, a particle is moving downward and turns left. As a result of this
 * turn, the particle now moves to the right.
 * 
 * Mirrors
 * How a particle turns when hitting a mirror depends on the mirror's orientation
 * and the direction in which the particle is moving.
 * 
 * For example:
 *     - If a particle is moving to the right and hits a / mirror, it turns left 
 *       and continues moving upward.
 *       
 *     - If a particle hits the same mirror from below, it turns right and continues 
 *       moving to the right.
 *       
 * Spinners
 * When colliding with a spinner, the particle's subsequent movement depends on its
 * current L-spin l and R-spin r:
 * 
 *     - If l < r, the particle turns left.
 *     - If l > r, the particle turns right.
 *     - If l == r, the particle does not turn.
 *     
 * After colliding with a mirror or spinner, that mirror or spinner is destroyed,
 * preventing the particle from colliding with it again.
 * 
 * However, when a particle leaves the box, all mirrors and spinners are restored.
 * 
 * The sides of the box
 * The following rules apply when a particle collides with a side of the box:
 * 
 *     - When hitting the top side, the particle turns right.
 *     
 *     - When hitting the bottom side, the particle turns left.
 *     
 *     - When hitting the left side, the particle turns right if it is in the upper half
 *       of the box; otherwise, it turns left.
 *       
 *     - There is no collision at the right side. 
 *       The particle simply leaves the box.
 * 
 *       
 * Particle energy
 * Additionally, each particle has an energy level that the scientists are interested in.
 * 
 * The energy level of a particle changes only when the particle leaves the box.
 * 
 * Given the current
 * 
 *     energy level e, 
 *     L-spin       l, 
 *     R-spin       r, 
 * 
 * the new energy level is calculated as follows:
 * 
 * (e + l * r) % 94905947
 * 
 * The L-spin, R-spin, and energy are properties that are remembered by the particle.
 * 
 * 
 * The experiment
 * The scientists have now devised an experiment: 
 *
 * They have connected the right side of the box to the left side.
 *      
 * Every time a particle leaves the box on the right in row y, it re-enters the box
 * on the left in the same row y.
 * 
 * The scientists place a single particle inside the box, moving to the right, with
 * the following initial properties:
 * 
 * - L-spin: 1
 * - R-spin: 1
 * - Energy level: 0
 * - Starting position: the top row of the box
 * 
 * For the example input, the values for the first few times the particle passes through
 * the box are shown below:
 * 
 * i | y | l   | r  | e
 * 0 | 0 | 1   | 1  | 0
 * 1 | 4 | 10  | 10 | 100
 * 2 | 4 | 2   | 2  | 104
 * 3 | 4 | 17  | 17 | 393
 * 4 | 9 | 15  | 11 | 558
 * 
 * Where:
 * - i is the number of times the particle has left the box.
 * - y is the index of the row in which the particle will enter the box again.
 * 
 * The energy level of the particle after leaving the box for the 10th time is 1686.
 * 
 * What is the energy level of the particle after it has left the box for the 10th time?
 * 
 * 
 * Part 2 - The experiment
 * The experiment remains the same as in Part 1, except that the scientists now let 
 * the particle pass through the box many more times.
 * 
 * Below is the energy of the particle after it has left the example box a certain number of times.
 * 
 * After 1,000 exits, the particle has an energy level of 187716.
 * 
 * After 1,000,000,000 (1e9) exits, the particle has an energy level of 91318609.
 * 
 * After 1,000,000,000,000,000 (1e15) exits, the particle has an energy level of 16266481.
 *                                                                               
 * What is the energy level of the particle after it has left the box for the 1,000,000,000,000,000th (1e15) time?
 * 
 * 
 * Calculate Part 1 ---------------------------------------------------------------
 * 
 * /.\\\\\+/\
 * \+++\.+.\.
 * /+\\\////\
 * /+/\+\+\\\
 * ++\+/.\.\+
 * \.\/++//++
 * //.\..+/..
 * +\+++/\+/+
 * /++++/.\+/
 * //+\\.\+..
 * 
 * 
 * Step     25  Leave Count     1  | Enter Row   0  L  1  R  1 | Leave Row   4  L 10  R 10 | Energy     0 +   100 =   100 
 * Step     72  Leave Count     2  | Enter Row   4  L 10  R 10 | Leave Row   4  L  2  R  2 | Energy   100 +     4 =   104 
 * Step    119  Leave Count     3  | Enter Row   4  L  2  R  2 | Leave Row   4  L 17  R 17 | Energy   104 +   289 =   393 
 * Step    178  Leave Count     4  | Enter Row   4  L 17  R 17 | Leave Row   9  L 15  R 11 | Energy   393 +   165 =   558 
 * Step    200  Leave Count     5  | Enter Row   9  L 15  R 11 | Leave Row   9  L 23  R 19 | Energy   558 +   437 =   995 
 * Step    254  Leave Count     6  | Enter Row   9  L 23  R 19 | Leave Row   9  L 17  R  9 | Energy   995 +   153 =  1148 
 * Step    282  Leave Count     7  | Enter Row   9  L 17  R  9 | Leave Row   9  L  5  R 16 | Energy  1148 +    80 =  1228 
 * Step    342  Leave Count     8  | Enter Row   9  L  5  R 16 | Leave Row   9  L  3  R  2 | Energy  1228 +     6 =  1234 
 * Step    364  Leave Count     9  | Enter Row   9  L  3  R  2 | Leave Row   9  L 11  R 10 | Energy  1234 +   110 =  1344 
 * Step    386  Leave Count    10  | Enter Row   9  L 11  R 10 | Leave Row   9  L 19  R 18 | Energy  1344 +   342 =  1686 
 * 
 * 
 * step_count 385
 * 
 * Move 0         Move 1         Move 2         Move 3         Move 4         Move 5         Move 6         Move 7         Move 8         Move 9         Move 10 
 * >>v.>>v...     ....>>v...     ....>>v...     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........
 * ..>>v^>>v.     .>>>v^>>v.     .>>>v^>>v.     ..........     ..........     ...>v.....     ..........     ..........     ..........     ..........     ..........
 * ....>^.v<.     .^<.>^.v<.     .^<.>^.v<.     .v<.......     ..........     ...^v.....     ..........     ..........     ..........     ..........     ..........
 * .......>v.     >>^.>v.>v.     >>^.>v.>v.     >v^.>v....     ..........     ....v<....     ..........     ....v<....     ..........     ..........     ..........
 * ........>>     ^<<<<<<.>>     ^<<<<<<.>>     ^v<<<<<...     ..........     ....v^v...     ..........     ....v^v...     ..........     ..........     ..........
 * ..........     ..>^.>^...     ..>^.>^...     .v>^.>^...     ..........     ...vv^<...     ..........     ...vv^<...     ..........     ..........     ..........
 * ..........     ..........     ..........     v<........     ..........     .>>vv.....     ..........     .>>vv^....     ..........     ..........     ..........
 * ..........     ..........     ..........     v.........     ..........     v^.vv.....     ..........     v^v<v^....     ..........     ..........     ..........
 * ..........     ..........     ..........     v>v.......     >v........     v^.>v.....     >v...v<<..     v^>>v^....     >v........     >v........     ..........
 * ..........     ..........     ..........     >>>>>>>>>>     >>>>>>>>>>     >^..>>>>>>     >>>>>>>>>>     >^..>>>>>>     >>>>>>>>>>     >>>>>>>>>>     ..........
 * 
 * Energy Level 1686
 * 
 * 
 * 
 * Step    0  Row   0 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin  1   rspin  1  enery     0
 * Step    1  Row   0 Col   0  Direction UP     Input char /  MoveMapChar _  lspin  2   rspin  1  enery     0
 * Step    2  Row   0 Col   0  Direction RIGHT  Input char /  MoveMapChar ^  lspin  2   rspin  2  enery     0
 * Step    3  Row   0 Col   1  Direction RIGHT  Input char .  MoveMapChar _  lspin  2   rspin  2  enery     0
 * Step    4  Row   0 Col   2  Direction DOWN   Input char \  MoveMapChar _  lspin  2   rspin  3  enery     0
 * Step    5  Row   1 Col   2  Direction RIGHT  Input char +  MoveMapChar _  lspin  3   rspin  3  enery     0
 * Step    6  Row   1 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin  3   rspin  3  enery     0
 * Step    7  Row   1 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin  3   rspin  4  enery     0
 * Step    8  Row   2 Col   4  Direction RIGHT  Input char \  MoveMapChar _  lspin  4   rspin  4  enery     0
 * Step    9  Row   2 Col   5  Direction UP     Input char /  MoveMapChar _  lspin  5   rspin  4  enery     0
 * Step   10  Row   1 Col   5  Direction UP     Input char .  MoveMapChar _  lspin  5   rspin  4  enery     0
 * Step   11  Row   0 Col   5  Direction LEFT   Input char \  MoveMapChar _  lspin  6   rspin  4  enery     0
 * Step   12  Row   0 Col   4  Direction UP     Input char \  MoveMapChar _  lspin  6   rspin  5  enery     0
 * Step   13  Row   0 Col   4  Direction RIGHT  Input char \  MoveMapChar ^  lspin  6   rspin  6  enery     0
 * Step   14  Row   0 Col   5  Direction RIGHT  Input char \  MoveMapChar <  lspin  6   rspin  6  enery     0
 * Step   15  Row   0 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin  6   rspin  7  enery     0
 * Step   16  Row   1 Col   6  Direction RIGHT  Input char +  MoveMapChar _  lspin  7   rspin  7  enery     0
 * Step   17  Row   1 Col   7  Direction RIGHT  Input char .  MoveMapChar _  lspin  7   rspin  7  enery     0
 * Step   18  Row   1 Col   8  Direction DOWN   Input char \  MoveMapChar _  lspin  7   rspin  8  enery     0
 * Step   19  Row   2 Col   8  Direction LEFT   Input char /  MoveMapChar _  lspin  7   rspin  9  enery     0
 * Step   20  Row   2 Col   7  Direction DOWN   Input char /  MoveMapChar _  lspin  8   rspin  9  enery     0
 * Step   21  Row   3 Col   7  Direction RIGHT  Input char \  MoveMapChar _  lspin  9   rspin  9  enery     0
 * Step   22  Row   3 Col   8  Direction DOWN   Input char \  MoveMapChar _  lspin  9   rspin 10  enery     0
 * Step   23  Row   4 Col   8  Direction RIGHT  Input char \  MoveMapChar _  lspin 10   rspin 10  enery     0
 * Step   24  Row   4 Col   9  Direction RIGHT  Input char +  MoveMapChar _  lspin 10   rspin 10  enery     0
 * 
 * Step   25  Row   4 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin 10   rspin 10  enery   100
 * Step   26  Row   4 Col   0  Direction RIGHT  Input char +  MoveMapChar _  lspin 10   rspin 10  enery   100
 * Step   27  Row   4 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin 10   rspin 10  enery   100
 * Step   28  Row   4 Col   2  Direction DOWN   Input char \  MoveMapChar _  lspin 10   rspin 11  enery   100
 * Step   29  Row   5 Col   2  Direction RIGHT  Input char \  MoveMapChar _  lspin 11   rspin 11  enery   100
 * Step   30  Row   5 Col   3  Direction UP     Input char /  MoveMapChar _  lspin 12   rspin 11  enery   100
 * Step   31  Row   4 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin 12   rspin 12  enery   100
 * Step   32  Row   4 Col   4  Direction UP     Input char /  MoveMapChar _  lspin 13   rspin 12  enery   100
 * Step   33  Row   3 Col   4  Direction RIGHT  Input char +  MoveMapChar _  lspin 13   rspin 13  enery   100
 * Step   34  Row   3 Col   5  Direction DOWN   Input char \  MoveMapChar _  lspin 13   rspin 14  enery   100
 * Step   35  Row   4 Col   5  Direction DOWN   Input char .  MoveMapChar _  lspin 13   rspin 14  enery   100
 * Step   36  Row   5 Col   5  Direction RIGHT  Input char +  MoveMapChar _  lspin 14   rspin 14  enery   100
 * Step   37  Row   5 Col   6  Direction UP     Input char /  MoveMapChar _  lspin 15   rspin 14  enery   100
 * Step   38  Row   4 Col   6  Direction LEFT   Input char \  MoveMapChar _  lspin 16   rspin 14  enery   100
 * Step   39  Row   4 Col   5  Direction LEFT   Input char .  MoveMapChar v  lspin 16   rspin 14  enery   100
 * Step   40  Row   4 Col   4  Direction LEFT   Input char /  MoveMapChar ^  lspin 16   rspin 14  enery   100
 * Step   41  Row   4 Col   3  Direction LEFT   Input char +  MoveMapChar >  lspin 16   rspin 14  enery   100
 * Step   42  Row   4 Col   2  Direction LEFT   Input char \  MoveMapChar v  lspin 16   rspin 14  enery   100
 * Step   43  Row   4 Col   1  Direction LEFT   Input char +  MoveMapChar >  lspin 16   rspin 14  enery   100
 * Step   44  Row   4 Col   0  Direction LEFT   Input char +  MoveMapChar >  lspin 16   rspin 14  enery   100
 * Step   45  Row   4 Col   0  Direction UP     Input char +  MoveMapChar <  lspin 16   rspin 15  enery   100
 * Step   46  Row   3 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin 16   rspin 16  enery   100
 * Step   47  Row   3 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin 16   rspin 16  enery   100
 * Step   48  Row   3 Col   2  Direction UP     Input char /  MoveMapChar _  lspin 17   rspin 16  enery   100
 * Step   49  Row   2 Col   2  Direction LEFT   Input char \  MoveMapChar _  lspin 18   rspin 16  enery   100
 * Step   50  Row   2 Col   1  Direction UP     Input char +  MoveMapChar _  lspin 18   rspin 17  enery   100
 * Step   51  Row   1 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin 18   rspin 18  enery   100
 * Step   52  Row   1 Col   2  Direction RIGHT  Input char +  MoveMapChar _  lspin 18   rspin 18  enery   100
 * Step   53  Row   1 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin 18   rspin 18  enery   100
 * Step   54  Row   1 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin 18   rspin 19  enery   100
 * Step   55  Row   2 Col   4  Direction RIGHT  Input char \  MoveMapChar _  lspin 19   rspin 19  enery   100
 * Step   56  Row   2 Col   5  Direction UP     Input char /  MoveMapChar _  lspin 20   rspin 19  enery   100
 * Step   57  Row   1 Col   5  Direction UP     Input char .  MoveMapChar _  lspin 20   rspin 19  enery   100
 * Step   58  Row   0 Col   5  Direction LEFT   Input char \  MoveMapChar _  lspin 21   rspin 19  enery   100
 * Step   59  Row   0 Col   4  Direction UP     Input char \  MoveMapChar _  lspin 21   rspin 20  enery   100
 * Step   60  Row   0 Col   4  Direction RIGHT  Input char \  MoveMapChar ^  lspin 21   rspin 21  enery   100
 * Step   61  Row   0 Col   5  Direction RIGHT  Input char \  MoveMapChar <  lspin 21   rspin 21  enery   100
 * Step   62  Row   0 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 21   rspin 22  enery   100
 * Step   63  Row   1 Col   6  Direction RIGHT  Input char +  MoveMapChar _  lspin 22   rspin 22  enery   100
 * Step   64  Row   1 Col   7  Direction RIGHT  Input char .  MoveMapChar _  lspin 22   rspin 22  enery   100
 * Step   65  Row   1 Col   8  Direction DOWN   Input char \  MoveMapChar _  lspin 22   rspin 23  enery   100
 * Step   66  Row   2 Col   8  Direction LEFT   Input char /  MoveMapChar _  lspin 22   rspin  1  enery   100
 * Step   67  Row   2 Col   7  Direction DOWN   Input char /  MoveMapChar _  lspin 23   rspin  1  enery   100
 * Step   68  Row   3 Col   7  Direction RIGHT  Input char \  MoveMapChar _  lspin  1   rspin  1  enery   100
 * Step   69  Row   3 Col   8  Direction DOWN   Input char \  MoveMapChar _  lspin  1   rspin  2  enery   100
 * Step   70  Row   4 Col   8  Direction RIGHT  Input char \  MoveMapChar _  lspin  2   rspin  2  enery   100
 * Step   71  Row   4 Col   9  Direction RIGHT  Input char +  MoveMapChar _  lspin  2   rspin  2  enery   100
 * 
 * ----------------------------------------------------------------------------------------------------------------------------
 * 
 * step_count 1446
 * 
 * Move 0         Move 1         Move 2         Move 3         Move 4         Move 5         Move 6         Move 7         Move 8         Move 9 
 * >>v.>>v...     ....>>v...     ....>>v...     ..........     ..........     ..........     ..........     ..........     ..........     ..........
 * ..>>v^>>v.     .>>>v^>>v.     .>>>v^>>v.     ..........     ..........     ...>v.....     ..........     ..........     ..........     ..........
 * ....>^.v<.     .^<.>^.v<.     .^<.>^.v<.     .v<.......     ..........     ...^v.....     ..........     ..........     ..........     ..........
 * .......>v.     >>^.>v.>v.     >>^.>v.>v.     >v^.>v....     ..........     ....v<....     ..........     ....v<....     ..........     ..........
 * ........>>     ^<<<<<<.>>     ^<<<<<<.>>     ^v<<<<<...     ..........     ....v^v...     ..........     ....v^v...     ..........     ..........
 * ..........     ..>^.>^...     ..>^.>^...     .v>^.>^...     ..........     ...vv^<...     ..........     ...vv^<...     ..........     ..........
 * ..........     ..........     ..........     v<........     ..........     .>>vv.....     ..........     .>>vv^....     ..........     ..........
 * ..........     ..........     ..........     v.........     ..........     v^.vv.....     ..........     v^v<v^....     ..........     ..........
 * ..........     ..........     ..........     v>v.......     >v........     v^.>v.....     >v...v<<..     v^>>v^....     >v........     >v........
 * ..........     ..........     ..........     >>>>>>>>>>     >>>>>>>>>>     >^..>>>>>>     >>>>>>>>>>     >^..>>>>>>     >>>>>>>>>>     >>>>>>>>>>
 * 
 * 
 * Move 10        Move 11        Move 12        Move 13        Move 14        Move 15        Move 16        Move 17        Move 18        Move 19 
 * ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........
 * ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ...>v.....
 * ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ...^v.....
 * ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ....v<....
 * ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ....v^v...
 * ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ...vv^<...
 * ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     .>>vv.....
 * ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     ..........     v^.vv.....
 * >v........     >v........     >v........     >v........     >v........     >v........     v<<.......     >v........     >v...v<<..     v^.>v.....
 * >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >^..>>>>>>
 * 
 * 
 * Move 20        Move 21        Move 22        Move 23        Move 24        Move 25        Move 26        Move 27        Move 28        Move 29 
 * ..........     ..........     ..........     ..........     ..........     ..........     .......>>v     >>>>v>>>>v     >>>>v>>>>v     >>>>v>>>>v
 * ..........     ..........     ..........     ..........     ..........     ..........     .......^.v     ^.>^>>^..v     ^.>^>>^..v     ^.>^>>^..v
 * ..........     ..........     ..........     ..........     ..........     ..........     ......>^.>     ^........>     ^........>     ^........>
 * ..........     ..........     ..........     ..........     ..........     ..........     ......^<..     ..........     ..........     ..........
 * ..........     ..........     ..........     ..........     ..........     >v........     ....>>v^..     ..........     ..........     ..........
 * ..........     ..........     ..........     ..........     ..........     ^v<.......     ...>>>>^..     ..........     ..........     ..........
 * ..........     .>>v......     ..........     ..........     ..........     .v^v......     .>>^^v....     ..........     ..........     ..........
 * ..........     v<<<......     ..........     ..........     ..........     vv^<......     v^v^<<....     ..........     ..........     ..........
 * v<<..v<<..     v^...v<<..     >v........     >v........     v<<..v<<..     vv...v<<..     v^>^......     ..........     ..........     ..........
 * >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     >^........     ..........     ..........     ..........
 * 
 * 
 * Move 30        Move 31        Move 32        Move 33        Move 34        Move 35        Move 36        Move 37        Move 38        Move 39 
 * >>>>v>>>>v     >>>>v>>>>v     >>>>v>>>>v     >>>>v.....     ..........     ..........     >>>>>>>>>v     >>>>v>>>>v     >>>>v>>>>v     >>>>v>>>>v
 * ^.>^>>^..v     ^<<<>>^..v     ^.>^>>^..v     ^<<<>>v...     ..........     ..........     ^<<<<<<..v     ^.>^>>^..v     ^.>^>>^..v     ^.>^>>^..v
 * ^........>     ^........>     ^........>     ^....v<...     ..........     ..........     .^..>^...>     ^........>     ^........>     ^........>
 * ..........     ..........     ..........     ....v<<<..     ..........     ..........     .^........     ..........     ..........     ..........
 * ..........     ..........     ..........     .v<v<.>^v.     ..........     >v..>>v...     .^........     ..........     ..........     ..........
 * ..........     ..........     ..........     .v^<...^<.     ..........     ^v<.^v<...     .^........     ..........     ..........     ..........
 * ..........     ..........     ..........     v<....v^..     ..........     .v^v^v....     >^........     ..........     ..........     ..........
 * ..........     ..........     ..........     v.....>^..     ..........     vv^<<<....     ^<........     ..........     ..........     ..........
 * ..........     ..........     ..........     v>v.......     v<<..v<<..     vv...v<<..     >^........     ..........     ..........     ..........
 * ..........     ..........     ..........     >>>>>>>>>>     >>>>>>>>>>     >>>>>>>>>>     ^.........     ..........     ..........     ..........
 * 
 * 
 * 
 * --------------------------------------------------------------------------------
 * 
 * 
 * Calculate Part 2 ---------------------------------------------------------------
 * 
 * /.\\\\\+/\
 * \+++\.+.\.
 * /+\\\////\
 * /+/\+\+\\\
 * ++\+/.\.\+
 * \.\/++//++
 * //.\..+/..
 * +\+++/\+/+
 * /++++/.\+/
 * //+\\.\+..
 * 
 * BB + Iteration    1   Energy Level      0   Datapoint Step     25  Leave Count    26  | Enter Row   0  L  1  R  1 | Leave Row   4  L 10  R 10 | Energy     0 +   100 =   100 
 * BB + Iteration    2   Energy Level    100   Datapoint Step     47  Leave Count  2555  | Enter Row   4  L 10  R 10 | Leave Row   4  L  2  R  2 | Energy     0 +     4 =     4 
 * BB + Iteration    3   Energy Level    104   Datapoint Step     47  Leave Count  2355  | Enter Row   4  L  2  R  2 | Leave Row   4  L 17  R 17 | Energy     0 +   289 =   289 
 * BB + Iteration    4   Energy Level    393   Datapoint Step     59  Leave Count  2730  | Enter Row   4  L 17  R 17 | Leave Row   9  L 15  R 11 | Energy     0 +   165 =   165 
 * BB + Iteration    5   Energy Level    558   Datapoint Step     22  Leave Count  5556  | Enter Row   9  L 15  R 11 | Leave Row   9  L 23  R 19 | Energy     0 +   437 =   437 
 * BB + Iteration    6   Energy Level    995   Datapoint Step     54  Leave Count  5756  | Enter Row   9  L 23  R 19 | Leave Row   9  L 17  R  9 | Energy     0 +   153 =   153 
 * BB + Iteration    7   Energy Level   1148   Datapoint Step     28  Leave Count  5602  | Enter Row   9  L 17  R  9 | Leave Row   9  L  5  R 16 | Energy     0 +    80 =    80 
 * BB + Iteration    8   Energy Level   1228   Datapoint Step     60  Leave Count  5321  | Enter Row   9  L  5  R 16 | Leave Row   9  L  3  R  2 | Energy     0 +     6 =     6 
 * BB + Iteration    9   Energy Level   1234   Datapoint Step     22  Leave Count  5259  | Enter Row   9  L  3  R  2 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
 * BB + Iteration   10   Energy Level   1344   Datapoint Step     22  Leave Count  5459  | Enter Row   9  L 11  R 10 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
 * BB + Iteration   11   Energy Level   1686   Datapoint Step     22  Leave Count  5659  | Enter Row   9  L 19  R 18 | Leave Row   9  L  4  R  3 | Energy     0 +    12 =    12 
 * BB + Iteration   12   Energy Level   1698   Datapoint Step     22  Leave Count  5284  | Enter Row   9  L  4  R  3 | Leave Row   9  L 12  R 11 | Energy     0 +   132 =   132 
 * BB + Iteration   13   Energy Level   1830   Datapoint Step     22  Leave Count  5484  | Enter Row   9  L 12  R 11 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
 * BB + Iteration   14   Energy Level   2210   Datapoint Step     22  Leave Count  5684  | Enter Row   9  L 20  R 19 | Leave Row   9  L  5  R  4 | Energy     0 +    20 =    20 
 * BB + Iteration   15   Energy Level   2230   Datapoint Step     22  Leave Count  5309  | Enter Row   9  L  5  R  4 | Leave Row   9  L 13  R 12 | Energy     0 +   156 =   156 
 * BB + Iteration   16   Energy Level   2386   Datapoint Step     22  Leave Count  5509  | Enter Row   9  L 13  R 12 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
 * BB + Iteration   17   Energy Level   2806   Datapoint Step     29  Leave Count  5709  | Enter Row   9  L 21  R 20 | Leave Row   9  L  9  R  4 | Energy     0 +    36 =    36 
 * BB + Iteration   18   Energy Level   2842   Datapoint Step     22  Leave Count  5405  | Enter Row   9  L  9  R  4 | Leave Row   9  L 17  R 12 | Energy     0 +   204 =   204 
 * BB + Iteration   19   Energy Level   3046   Datapoint Step     28  Leave Count  5605  | Enter Row   9  L 17  R 12 | Leave Row   9  L  5  R 19 | Energy     0 +    95 =    95 
 * BB + Iteration   20   Energy Level   3141   Datapoint Step     54  Leave Count  5324  | Enter Row   9  L  5  R 19 | Leave Row   9  L 22  R  9 | Energy     0 +   198 =   198 
 * BB + Iteration   21   Energy Level   3339   Datapoint Step     35  Leave Count  5722  | Enter Row   9  L 22  R  9 | Leave Row   9  L 13  R 15 | Energy     0 +   195 =   195 
 * BB + Iteration   22   Energy Level   3534   Datapoint Step     44  Leave Count  5512  | Enter Row   9  L 13  R 15 | Leave Row   9  L  6  R 23 | Energy     0 +   138 =   138 
 * BB + Iteration   23   Energy Level   3672   Datapoint Step     22  Leave Count  5352  | Enter Row   9  L  6  R 23 | Leave Row   9  L 14  R  8 | Energy     0 +   112 =   112 
 * BB + Iteration   24   Energy Level   3784   Datapoint Step     22  Leave Count  5529  | Enter Row   9  L 14  R  8 | Leave Row   9  L 22  R 16 | Energy     0 +   352 =   352 
 * BB + Iteration   25   Energy Level   4136   Datapoint Step     35  Leave Count  5729  | Enter Row   9  L 22  R 16 | Leave Row   9  L 13  R 22 | Energy     0 +   286 =   286 
 * BB + Iteration   26   Energy Level   4422   Datapoint Step     48  Leave Count  5519  | Enter Row   9  L 13  R 22 | Leave Row   9  L  6  R 11 | Energy     0 +    66 =    66 
 * BB + Iteration   27   Energy Level   4488   Datapoint Step     51  Leave Count  5340  | Enter Row   9  L  6  R 11 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * BB + Iteration   28   Energy Level   4511   Datapoint Step     33  Leave Count  1706  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * BB + Iteration   29   Energy Level   4643   Datapoint Step     33  Leave Count  1429  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * BB + Iteration   30   Energy Level   5149   Datapoint Step     33  Leave Count  1704  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * BB + Iteration   31   Energy Level   5259   Datapoint Step     33  Leave Count  1404  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * BB + Iteration   32   Energy Level   5721   Datapoint Step     38  Leave Count  1679  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * BB + Iteration   33   Energy Level   5811   Datapoint Step     33  Leave Count  1312  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * BB + Iteration   34   Energy Level   5862   Datapoint Step     84  Leave Count  1564  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * BB + Iteration   35   Energy Level   6093   Datapoint Step     35  Leave Count  5700  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * BB + Iteration   36   Energy Level   6297   Datapoint Step     60  Leave Count  5490  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * BB + Iteration   37   Energy Level   6369   Datapoint Step     58  Leave Count  5386  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * 
 * 
 * datapoint before Step     33  Leave Count  1706  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * 
 * v_energy_level_up_to_periodic_cycle                             4511                   4511                   4511
 * v_periodic_cycle_energy_gain                                    1881                   1881                   1881
 * v_periodic_cycle_leave_count_start                                27                     27                     27
 * v_periodic_cycle_leave_count_end                                  37                     37                     37
 * v_periodic_cycle_length                                           10                     10                     10
 * 
 * v_target_leave_count_number                                     1000             1000000000       1000000000000000
 * v_target_leave_count_left                                        973              999999973        999999999999973
 * v_target_leave_count_periodic_cycles_rest                          3                      3                      3
 * v_target_leave_count_periodic_cycles_full                         97               99999997         99999999999997
 * 
 * v_energy_gain_periodic_cycles_full                            182457           188099994357     188099999999994357
 * 
 * v_energy_level_up_to_periodic_cycle_end                       186968           188099998868     188099999999998868
 * v_periodic_cycle_rest_iteration_nr                                30                     30                     30
 * v_fraction_energy_level_periodic_cycle                          5259                   5259                   5259
 * v_fraction_energy_level_gain                                     748                    748                    748
 * v_energy_level_target_leave_count                             187716           188099999616     188099999999999616
 * v_energy_level_modulo                                         187716               91318609               16266481
 * 
 * 
 * 
 * energy_level_2  9
 * 
 * 
 * Calculate Part 1 ---------------------------------------------------------------
 * 
 * Energy Level 820
 * 
 * 
 * Calculate Part 2 ---------------------------------------------------------------
 * BB + Iteration    1   Energy Level      0   Datapoint Step    444  Leave Count    26  | Enter Row   0  L  1  R  1 | Leave Row   1  L 13  R 10 | Energy     0 +   130 =   130 
 * BB + Iteration    2   Energy Level    130   Datapoint Step   1746  Leave Count   899  | Enter Row   1  L 13  R 10 | Leave Row  99  L 22  R 21 | Energy     0 +   462 =   462 
 * BB + Iteration    3   Energy Level    592   Datapoint Step   4328  Leave Count 57574  | Enter Row  99  L 22  R 21 | Leave Row  99  L  2  R  1 | Energy     0 +     2 =     2 
 * BB + Iteration    4   Energy Level    594   Datapoint Step   1509  Leave Count 57074  | Enter Row  99  L  2  R  1 | Leave Row   0  L  5  R 11 | Energy     0 +    55 =    55 
 * BB + Iteration    5   Energy Level    649   Datapoint Step   1321  Leave Count   132  | Enter Row   0  L  5  R 11 | Leave Row  99  L  2  R  1 | Energy     0 +     2 =     2 
 * 
 * 
 * datapoint before Step   1509  Leave Count 57074  | Enter Row  99  L  2  R  1 | Leave Row   0  L  5  R 11 | Energy     0 +    55 =    55 
 * 
 * v_energy_level_up_to_periodic_cycle                              594                    594                    594
 * v_periodic_cycle_energy_gain                                      57                     57                     57
 * v_periodic_cycle_leave_count_start                                 3                      3                      3
 * v_periodic_cycle_leave_count_end                                   5                      5                      5
 * v_periodic_cycle_length                                            2                      2                      2
 * 
 * v_target_leave_count_number                                     1000             1000000000       1000000000000000
 * v_target_leave_count_left                                        997              999999997        999999999999997
 * v_target_leave_count_periodic_cycles_rest                          1                      1                      1
 * v_target_leave_count_periodic_cycles_full                        498              499999998        499999999999998
 * 
 * v_energy_gain_periodic_cycles_full                             28386            28499999886      28499999999999886
 * 
 * v_energy_level_up_to_periodic_cycle_end                        28980            28500000480      28500000000000480
 * v_periodic_cycle_rest_iteration_nr                                 4                      4                      4
 * v_fraction_energy_level_periodic_cycle                           649                    649                    649
 * v_fraction_energy_level_gain                                      55                     55                     55
 * v_energy_level_target_leave_count                              29035            28500000535      28500000000000535
 * v_energy_level_modulo                                          29035               28216435               77239594
 * 
 * 
 * 
 * energy_level_2  9
 * 
 * 
 * </pre>
 */
public class AOC2026_Sneeuwvlokversneller
{
  private static final char   CHAR_MIRROR_DOWN_TURN_LEFT   = '\\';

  private static final char   CHAR_MIRROR_DOWN_TURN_RIGHT  = '/';

  private static final char   CHAR_MIRROR_UP_TURN_LEFT     = '\\';

  private static final char   CHAR_MIRROR_UP_TURN_RIGHT    = '/';

  private static final char   CHAR_MIRROR_LEFT_TURN_LEFT   = '/';

  private static final char   CHAR_MIRROR_LEFT_TURN_RIGHT  = '\\';

  private static final char   CHAR_MIRROR_RIGHT_TURN_LEFT  = '/';

  private static final char   CHAR_MIRROR_RIGHT_TURN_RIGHT = '\\';

  private static final char   CHAR_SPINNER                 = '+';

  private static final char   CHAR_FREE_SPACE              = '.';

  private static final char   CHAR_NO_MAP                  = '_';

  private static final String STR_COMBINE_SPACER           = "     ";

  private static final int    MAP_INDEX_INPUT              = 0;

  private static final long   TARGET_EXIT_COUNT            = 1_000_000_000_000_000L;

  private static Properties   input_map_grid               = null;

  private static int          input_grid_height            = -1;

  private static int          input_grid_width             = -1;

  public static void main( String[] args )
  {
    var test_input = new ArrayList< String >();

    test_input.add( "\\./..\\." );
    test_input.add( "......." );
    test_input.add( "..\\...." );
    test_input.add( "......." );
    test_input.add( "\\..../." );
    //test_input.add( ".+......"  );
    test_input.add( "...../." );

    //calculate01( test_input, 50, true );

    test_input.clear();

    test_input.add( "/.\\\\\\\\\\+/\\" );
    test_input.add( "\\+++\\.+.\\." );
    test_input.add( "/+\\\\\\////\\" );
    test_input.add( "/+/\\+\\+\\\\\\" );
    test_input.add( "++\\+/.\\.\\+" );
    test_input.add( "\\.\\/++//++" );
    test_input.add( "//.\\..+/.." );
    test_input.add( "+\\+++/\\+/+" );
    test_input.add( "/++++/.\\+/" );
    test_input.add( "//+\\\\.\\+.." );

    calculate02( test_input, -1, true );

    test_input.clear();

    calculate01( getListProd(), 100_000, false );
    calculate02( getListProd(), 100_000, false );

    System.exit( 0 );
  }

  private static void calculate01( List< String > pListInput, int pDefaultMaxSteps, boolean pKnzDebug )
  {
    wl( "" );
    wl( "Calculate Part 1 ---------------------------------------------------------------" );

    /*
     * *******************************************************************************************************
     * Create the map from input  
     * *******************************************************************************************************
     */

    input_map_grid = new Properties();

    /*
     * Set the map height to the size of the stored map lines
     */
    input_grid_height = pListInput.size();

    /*
     * Set the map width to the length of the first map line
     */
    input_grid_width = pListInput.get( 0 ).length();

    int cur_row = 0;

    /*
     * Loop over all input map lines 
     */
    for ( String cur_line : pListInput )
    {
      /*
       * Loop over all characters for the current map line
       */
      for ( int cur_col = 0; cur_col < input_grid_width; cur_col++ )
      {
        /*
         * Get the current character from the input line
         */
        var cur_char = cur_line.charAt( cur_col );

        /*
         * Set the current character to the input map
         */
        setInputMapChar( MAP_INDEX_INPUT, cur_row, cur_col, cur_char );
      }

      cur_row++;
    }

    if ( pKnzDebug )
    {
      wl( "" );
      wl( getStringInputMap( MAP_INDEX_INPUT ) );
    }

    /*
     * *******************************************************************************************************
     * Create a snow flake and do the moves until 10 exits are count, or the max step count is reached  
     * *******************************************************************************************************
     */

    var snow_flake_1 = new SnowFlake( input_grid_height, input_grid_width );

    int max_step_count = pDefaultMaxSteps > 10 ? pDefaultMaxSteps : 30_000;

    int count_exit_box = 0;
    int step_count = 0;

    for ( step_count = 0; step_count < max_step_count; step_count++ )
    {
      count_exit_box += snow_flake_1.doMove( false );

      if ( count_exit_box == 10 ) break;
    }

    if ( pKnzDebug )
    {
    	wl( "" );   
	    wl( snow_flake_1.getStringDataPoints() );
	    wl( "" );
	    wl( "step_count " + step_count );
	    wl( "" );    
	    wl( snow_flake_1.getStringMoveMaps( 0, 10 ) );
    }
    
    wl( "" );
    wl( "Energy Level " + snow_flake_1.getEnergyLevel() );
    wl( "" );
  }

  private static void calculate02( List< String > pListInput, int pDefaultMaxSteps, boolean pKnzDebug )
  {
    wl( "" );
    wl( "Calculate Part 2 ---------------------------------------------------------------" );

    /*
     * *******************************************************************************************************
     * Create the map from input  
     * *******************************************************************************************************
     */

    input_map_grid = new Properties();

    /*
     * Set the map height to the size of the stored map lines
     */
    input_grid_height = pListInput.size();

    /*
     * Set the map width to the length of the first map line
     */
    input_grid_width = pListInput.get( 0 ).length();

    int cur_row = 0;

    /*
     * Loop over all input map lines 
     */
    for ( String cur_line : pListInput )
    {
      /*
       * Loop over all characters for the current map line
       */
      for ( int cur_col = 0; cur_col < input_grid_width; cur_col++ )
      {
        /*
         * Get the current character from the input line
         */
        var cur_char = cur_line.charAt( cur_col );

        /*
         * Set the current character to the input map
         */
        setInputMapChar( MAP_INDEX_INPUT, cur_row, cur_col, cur_char );
      }

      cur_row++;
    }

    if ( pKnzDebug )
    {
      wl( "" );
      wl( getStringInputMap( MAP_INDEX_INPUT ) );
    }

    /*
     * Create a second snow flake
     */
    var snow_flake_2 = new SnowFlake( input_grid_height, input_grid_width );

    /*
     * Do all moves for all input rows, all 23 lspin's and all 23 rspin's.
     * The result is a list for every combination of input values, with 
     * the according result values.
     * 
     * Calculate all Entry-Rows.
     */
    snow_flake_2.doMoveAllRowsAndSpins();

    boolean knz_debug_data_points = false;

    if ( knz_debug_data_points )
    {
      /*
       * Just for debug-purposes, create a sortet list
       */
      var list_data_points = snow_flake_2.getListDataPoints();

      list_data_points.sort( Comparator.comparing( DataPoint::getEnterHashMapKey ) );

      for ( DataPoint cur_dp : list_data_points )
      {
        wl( cur_dp.toString() );
      }
    }

    /*
     * Traverse the Map only with the information from the DataPoint-Hashmap
     */
    long energy_level_2 = snow_flake_2.doMoveSearchPeriode( 5_000, 0, 1, 1, false );

    wl( "" );
    wl( "energy_level_2  " + energy_level_2 );
    wl( "" );
  }

  private static void setInputMapChar( int pMap, int pRow, int pCol, char pChar )
  {
    input_map_grid.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getInputMapChar( int pMap, int pRow, int pCol )
  {
    return input_map_grid.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
  }

  private static String getStringInputMap( int pMapNr )
  {
    if ( input_grid_height == -1 ) return "Map not generated";

    var debug_map = new StringBuilder();

    for ( int cur_row = 0; cur_row < input_grid_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < input_grid_width; cur_col++ )
      {
        debug_map.append( getInputMapChar( pMapNr, cur_row, cur_col ) );
      }

      debug_map.append( "\n" );
    }

    return debug_map.toString();
  }

  private enum Direction
  {
    RIGHT ( 0, 1, '>' ), LEFT ( 0, -1, '<' ), UP ( -1, 0, '^' ), DOWN ( 1, 0, 'v' );

    private final int  delta_row;

    private final int  delta_column;

    private final char move_char;

    Direction( int pDeltaRow, int pDeltaColumn, char pMoveChar )
    {
      this.delta_row = pDeltaRow;

      this.delta_column = pDeltaColumn;

      this.move_char = pMoveChar;
    }

    public int getDeltaRow()
    {
      return delta_row;
    }

    public int getDeltaColumn()
    {
      return delta_column;
    }

    public char getChar()
    {
      return move_char;
    }
  }

  private record DataPoint( int step, int boxLeaveCount, int enterRowNr, int enterRSpin, int enterLSpin, int leaveRowNr, int leaveRSpin, int leaveLSpin, int leaveEnergyLevel, int energyLevelOld )
  {
    public String toString()
    {
      return String.format( "Step %6d  Leave Count %5d  | Enter Row %3d  L %2d  R %2d | Leave Row %3d  L %2d  R %2d | Energy %5d + %5d = %5d ", step, boxLeaveCount, enterRowNr, enterLSpin, enterRSpin, leaveRowNr, leaveLSpin, leaveRSpin, energyLevelOld, ( leaveEnergyLevel - energyLevelOld ), leaveEnergyLevel );
    }

    public int getEnergyGain()
    {
      /*
       * Returns the gain in energy level for the grid entry values.
       */
      return leaveEnergyLevel - energyLevelOld;
    }

    public String getEnterHashMapKey()
    {
      /*
       * Returns the hashmap key with the values for entering the map-
       */
      return getHashMapKey( enterRowNr, enterLSpin, enterRSpin );
    }

    public String getLeaveHashMapKey()
    {
      /*
       * Returns the hashmap key with the values for leaving the map
       */
      return getHashMapKey( leaveRowNr, leaveLSpin, leaveRSpin );
    }
  }

  private static String getHashMapKey( int pStartRow, int pStartLSpin, int pStartRSpin )
  {
    return String.format( "Row %4d L %2d R %2d", pStartRow, pStartLSpin, pStartRSpin );
  }

  private static class SnowFlake
  {
    private HashMap< String, DataPoint > move_key_hash_map    = null;

    private List< DataPoint >            data_points          = null;

    private Direction                    move_direction       = Direction.RIGHT;

    /*
     * For each box/map entry there is a new move map generated.
     * The information is stored with a key.
     * The key is "M<map nr>R<cur row>C<cur col>"
     */
    private Properties                   move_maps            = null;

    /*
     * Stores the current move map number.
     */
    private int                          move_map_nr          = 0;

    private int                          move_step_count      = 0;

    private int                          box_leave_count      = 0;

    private int                          enter_row_r_spin     = 0;

    private int                          enter_row_l_spin     = 0;

    private int                          enter_row_nr         = 0;

    private int                          cur_r_spin           = 1;

    private int                          cur_l_spin           = 1;

    private int                          cur_energy_level     = 0;

    private int                          cur_row_pos          = 0;

    private int                          cur_col_pos          = 0;

    private int                          index_top_wall       = -1;

    private int                          index_bottom_wall    = -1;

    private int                          index_left_wall      = -1;

    private int                          index_right_wall     = -1;

    private int                          index_upper_half_end = 0;

    public SnowFlake( int pGridHeight, int pGridWidth )
    {
      index_bottom_wall = pGridHeight;

      index_right_wall = pGridWidth;

      index_upper_half_end = ( input_grid_height - 1 ) / 2;

      reset( 0, 1, 1, true );
    }

    public void reset( int pStartRow, int pStartLSpin, int pStartRSpin, boolean pKnzResetDataPoints )
    {
      /*
       * Create a new list for storing the data points.
       * Only if the parameter is set to true, or the variable data_points is null.
       */
      if ( ( pKnzResetDataPoints ) || ( data_points == null ) )
      {
        data_points = new ArrayList< DataPoint >();
      }

      /*
       * Create a new move map
       */
      move_maps = new Properties();

      /*
       * Set the start move map number to 0
       */
      move_map_nr = 0;

      /*
       * Set the step counter to 0
       */
      move_step_count = 0;

      /*
       * Set r_spin and l_spin to 1
       */
      cur_r_spin = pStartRSpin;
      cur_l_spin = pStartLSpin;

      enter_row_l_spin = pStartLSpin;
      enter_row_r_spin = pStartRSpin;

      cur_energy_level = 0;

      /*
       * Set the row to the given row 
       */
      cur_row_pos = pStartRow;

      enter_row_nr = pStartRow;

      /*
       * Initially the snow flake is not in the box
       * The first move will be right, to enter the box.
       * The right move will change the col_pos plus 1.
       * To get to position of row 0 and col 0, the
       * init value for col_pos has to be -1. 
       */
      cur_col_pos = -1;

      /*
       * Set the initial move direction to RIGHT
       */
      move_direction = Direction.RIGHT;
    }

    private void addToKeyHashMap( String pKeyEnter, DataPoint pDataPoint )
    {
      if ( move_key_hash_map == null )
      {
        move_key_hash_map = new HashMap< String, DataPoint >();
      }

      move_key_hash_map.put( pKeyEnter, pDataPoint );
    }

    private DataPoint getFromKeyHashMap( String pKeyEnter )
    {
      if ( move_key_hash_map == null )
      {
        move_key_hash_map = new HashMap< String, DataPoint >();
      }

      return move_key_hash_map.getOrDefault( pKeyEnter, null );
    }

    private void setMoveMapChar( int pMap, int pRow, int pCol, char pChar )
    {
      move_maps.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
    }

    private char getMoveMapChar( int pMap, int pRow, int pCol )
    {
      return move_maps.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
    }

    private char getMoveMapChar( int pMap, int pRow, int pCol, String pDefault )
    {
      return move_maps.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, pDefault ).charAt( 0 );
    }

    private void turnLeft()
    {
           if ( move_direction == Direction.LEFT  ) { move_direction = Direction.DOWN;  }
      else if ( move_direction == Direction.RIGHT ) { move_direction = Direction.UP;    }
      else if ( move_direction == Direction.DOWN  ) { move_direction = Direction.RIGHT; }
      else if ( move_direction == Direction.UP    ) { move_direction = Direction.LEFT;  }

      cur_l_spin = ( cur_l_spin % 23 ) + 1;
    }

    private void turnRight()
    {
           if ( move_direction == Direction.LEFT  ) { move_direction = Direction.UP;    }
      else if ( move_direction == Direction.RIGHT ) { move_direction = Direction.DOWN;  }
      else if ( move_direction == Direction.DOWN  ) { move_direction = Direction.LEFT;  }
      else if ( move_direction == Direction.UP    ) { move_direction = Direction.RIGHT; }

      cur_r_spin = ( cur_r_spin % 23 ) + 1;
    }

//    private void turnLeft()
//    {
//           if ( move_direction == Direction.LEFT  ) { move_direction = Direction.DOWN;  }
//      else if ( move_direction == Direction.RIGHT ) { move_direction = Direction.UP;    }
//      else if ( move_direction == Direction.DOWN  ) { move_direction = Direction.RIGHT; }
//      else if ( move_direction == Direction.UP    ) { move_direction = Direction.LEFT;  }
//
//      cur_l_spin = ( cur_l_spin % 23 ) + 1;
//    }
//
//    private void turnRight()
//    {
//           if ( move_direction == Direction.LEFT  ) { move_direction = Direction.UP;    }
//      else if ( move_direction == Direction.RIGHT ) { move_direction = Direction.DOWN;  }
//      else if ( move_direction == Direction.DOWN  ) { move_direction = Direction.LEFT;  }
//      else if ( move_direction == Direction.UP    ) { move_direction = Direction.RIGHT; }
//
//      cur_r_spin = ( cur_r_spin % 23 ) + 1;
//    }

    private void updateEnergyLevel()
    {
      /*
       * the new energy level is calculated as follows:
       * 
       * (e + l * r) % 94905947
       */

      cur_energy_level = ( cur_energy_level + ( cur_l_spin * cur_r_spin ) ) % 94_905_947;
    }

    private void changeSpinnerDirection()
    {
      if ( cur_l_spin < cur_r_spin )
      {
        /*
         * If l < r, the particle turns left.
         */
        turnLeft();
      }
      else if ( cur_l_spin > cur_r_spin )
      {
        /*
         * If l > r, the particle turns right.
         */
        turnRight();
      }
      //else
      //{
      //  /*
      //   * If l == r, the particle does not turn.
      //   */
      //}
    }

    private void debugCurStatus()
    {
      if ( cur_col_pos == -1 ) wl( "" );

      wl( String.format( "Step %4d  Row %3d Col %3d  Direction %-5s  Input char %s  MoveMapChar %s  lspin %2d   rspin %2d  enery %5d", move_step_count, cur_row_pos, cur_col_pos, move_direction, getInputMapChar( 0, cur_row_pos, cur_col_pos ), getMoveMapChar( move_map_nr, cur_row_pos, cur_col_pos ), cur_l_spin, cur_r_spin, cur_energy_level ) );
    }

    public int doMoveAllRowsAndSpins()
    {
      /*
       * Creating the DataPoint HashMap.
       * Check all input rows, with all spins.
       */

      for ( int cur_start_row = 0; cur_start_row < input_grid_height; cur_start_row++ )
      {
        for ( int cur_start_l_spin = 0; cur_start_l_spin < 24; cur_start_l_spin++ )
        {
          for ( int cur_start_r_spin = 0; cur_start_r_spin < 24; cur_start_r_spin++ )
          {
            reset( cur_start_row, cur_start_l_spin, cur_start_r_spin, false );

            if ( doMoveUntilExit() == 0 )
            {
              return 0;
            }
          }
        }
      }

      return 1;
    }

    public int doMoveRowX( int pStartRow, int pStartLSpin, int pStartRSpin )
    {
      reset( pStartRow, pStartLSpin, pStartRSpin, false );

      wl( String.format( "doMoveRowX  %4d  l %2d  r %2d", pStartRow, pStartLSpin, pStartRSpin ) );

      if ( doMoveUntilExit() == 0 )
      {
        return 0;
      }

      return 1;
    }

    public int doMoveUntilExit()
    {
      int knz_prevent_something = 0;

      while ( doMove( false ) == 0 )
      {
        knz_prevent_something++;

        if ( knz_prevent_something == 200_000 )
        {
          return 0;
        }
      }

      return 1;
    }

    public long doMoveSearchPeriode( int pIterationCount, int pStartRow, int pStartLSpin, int pStartRSpin, boolean pKnzResetDataPoints )
    {
      /*
       * Reset this instance to the given start parameters.
       * Preserve the data-point list.
       */
      reset( pStartRow, pStartLSpin, pStartRSpin, false );

      /*
       * Create the start hash map key
       */
      String data_point_key_hashmap = getHashMapKey( pStartRow, pStartLSpin, pStartRSpin );

      var hash_map_prop = new Properties();

      hash_map_prop.setProperty( data_point_key_hashmap, "0" );

      int my_row = pStartRow;
      int my_lspin = pStartLSpin;
      int my_rspin = pStartRSpin;

      int my_step_count = 0;
      int my_energy_level = 0;
      int iteration_nr = 0;

      while ( iteration_nr < pIterationCount )
      {
        iteration_nr++;

        /*
         * Try to get the datapoint from the hashmap.
         */
        var data_point_inst = getFromKeyHashMap( data_point_key_hashmap );

        if ( data_point_inst == null )
        {
          /*
           * If the data point was not found, than calculate it. 
           * The current hash map key is not changed.
           */
          wl( String.format( "AA - Iteration %4d   Energy Level %6d   Datapoint %s missing", iteration_nr, my_energy_level, data_point_key_hashmap ) );

          doMoveRowX( my_row, my_lspin, my_rspin );
        }
        else
        {
          wl( String.format( "BB + Iteration %4d   Energy Level %6d   Datapoint %s", iteration_nr, my_energy_level, data_point_inst.toString() ) );

          /*
           * Take the values from the stored DataPoint instance.
           * 
           * The step counter is increased by the number of steps.
           * 
           * The energy level is increased by the save energy gain.
           */
          my_step_count += data_point_inst.step;

          my_energy_level += data_point_inst.getEnergyGain();

          my_row = data_point_inst.leaveRowNr;
          my_lspin = data_point_inst.leaveLSpin;
          my_rspin = data_point_inst.leaveRSpin;

          /*
 * 
 * Calculate Part 2 ---------------------------------------------------------------
 * 
 * /.\\\\\+/\
 * \+++\.+.\.
 * /+\\\////\
 * /+/\+\+\\\
 * ++\+/.\.\+
 * \.\/++//++
 * //.\..+/..
 * +\+++/\+/+
 * /++++/.\+/
 * //+\\.\+..
 * 
 * BB + Iteration    1   Energy Level      0   Datapoint Step     25  Leave Count    26  | Enter Row   0  L  1  R  1 | Leave Row   4  L 10  R 10 | Energy     0 +   100 =   100 
 * BB + Iteration    2   Energy Level    100   Datapoint Step     47  Leave Count  2555  | Enter Row   4  L 10  R 10 | Leave Row   4  L  2  R  2 | Energy     0 +     4 =     4 
 * BB + Iteration    3   Energy Level    104   Datapoint Step     47  Leave Count  2355  | Enter Row   4  L  2  R  2 | Leave Row   4  L 17  R 17 | Energy     0 +   289 =   289 
 * BB + Iteration    4   Energy Level    393   Datapoint Step     59  Leave Count  2730  | Enter Row   4  L 17  R 17 | Leave Row   9  L 15  R 11 | Energy     0 +   165 =   165 
 * BB + Iteration    5   Energy Level    558   Datapoint Step     22  Leave Count  5556  | Enter Row   9  L 15  R 11 | Leave Row   9  L 23  R 19 | Energy     0 +   437 =   437 
 * BB + Iteration    6   Energy Level    995   Datapoint Step     54  Leave Count  5756  | Enter Row   9  L 23  R 19 | Leave Row   9  L 17  R  9 | Energy     0 +   153 =   153 
 * BB + Iteration    7   Energy Level   1148   Datapoint Step     28  Leave Count  5602  | Enter Row   9  L 17  R  9 | Leave Row   9  L  5  R 16 | Energy     0 +    80 =    80 
 * BB + Iteration    8   Energy Level   1228   Datapoint Step     60  Leave Count  5321  | Enter Row   9  L  5  R 16 | Leave Row   9  L  3  R  2 | Energy     0 +     6 =     6 
 * BB + Iteration    9   Energy Level   1234   Datapoint Step     22  Leave Count  5259  | Enter Row   9  L  3  R  2 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
 * BB + Iteration   10   Energy Level   1344   Datapoint Step     22  Leave Count  5459  | Enter Row   9  L 11  R 10 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
 * BB + Iteration   11   Energy Level   1686   Datapoint Step     22  Leave Count  5659  | Enter Row   9  L 19  R 18 | Leave Row   9  L  4  R  3 | Energy     0 +    12 =    12 
 * BB + Iteration   12   Energy Level   1698   Datapoint Step     22  Leave Count  5284  | Enter Row   9  L  4  R  3 | Leave Row   9  L 12  R 11 | Energy     0 +   132 =   132 
 * BB + Iteration   13   Energy Level   1830   Datapoint Step     22  Leave Count  5484  | Enter Row   9  L 12  R 11 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
 * BB + Iteration   14   Energy Level   2210   Datapoint Step     22  Leave Count  5684  | Enter Row   9  L 20  R 19 | Leave Row   9  L  5  R  4 | Energy     0 +    20 =    20 
 * BB + Iteration   15   Energy Level   2230   Datapoint Step     22  Leave Count  5309  | Enter Row   9  L  5  R  4 | Leave Row   9  L 13  R 12 | Energy     0 +   156 =   156 
 * BB + Iteration   16   Energy Level   2386   Datapoint Step     22  Leave Count  5509  | Enter Row   9  L 13  R 12 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
 * BB + Iteration   17   Energy Level   2806   Datapoint Step     29  Leave Count  5709  | Enter Row   9  L 21  R 20 | Leave Row   9  L  9  R  4 | Energy     0 +    36 =    36 
 * BB + Iteration   18   Energy Level   2842   Datapoint Step     22  Leave Count  5405  | Enter Row   9  L  9  R  4 | Leave Row   9  L 17  R 12 | Energy     0 +   204 =   204 
 * BB + Iteration   19   Energy Level   3046   Datapoint Step     28  Leave Count  5605  | Enter Row   9  L 17  R 12 | Leave Row   9  L  5  R 19 | Energy     0 +    95 =    95 
 * BB + Iteration   20   Energy Level   3141   Datapoint Step     54  Leave Count  5324  | Enter Row   9  L  5  R 19 | Leave Row   9  L 22  R  9 | Energy     0 +   198 =   198 
 * BB + Iteration   21   Energy Level   3339   Datapoint Step     35  Leave Count  5722  | Enter Row   9  L 22  R  9 | Leave Row   9  L 13  R 15 | Energy     0 +   195 =   195 
 * BB + Iteration   22   Energy Level   3534   Datapoint Step     44  Leave Count  5512  | Enter Row   9  L 13  R 15 | Leave Row   9  L  6  R 23 | Energy     0 +   138 =   138 
 * BB + Iteration   23   Energy Level   3672   Datapoint Step     22  Leave Count  5352  | Enter Row   9  L  6  R 23 | Leave Row   9  L 14  R  8 | Energy     0 +   112 =   112 
 * BB + Iteration   24   Energy Level   3784   Datapoint Step     22  Leave Count  5529  | Enter Row   9  L 14  R  8 | Leave Row   9  L 22  R 16 | Energy     0 +   352 =   352 
 * BB + Iteration   25   Energy Level   4136   Datapoint Step     35  Leave Count  5729  | Enter Row   9  L 22  R 16 | Leave Row   9  L 13  R 22 | Energy     0 +   286 =   286 
 * BB + Iteration   26   Energy Level   4422   Datapoint Step     48  Leave Count  5519  | Enter Row   9  L 13  R 22 | Leave Row   9  L  6  R 11 | Energy     0 +    66 =    66 
 * BB + Iteration   27   Energy Level   4488   Datapoint Step     51  Leave Count  5340  | Enter Row   9  L  6  R 11 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * BB + Iteration   28   Energy Level   4511   Datapoint Step     33  Leave Count  1706  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * BB + Iteration   29   Energy Level   4643   Datapoint Step     33  Leave Count  1429  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * BB + Iteration   30   Energy Level   5149   Datapoint Step     33  Leave Count  1704  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * BB + Iteration   31   Energy Level   5259   Datapoint Step     33  Leave Count  1404  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * BB + Iteration   32   Energy Level   5721   Datapoint Step     38  Leave Count  1679  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * BB + Iteration   33   Energy Level   5811   Datapoint Step     33  Leave Count  1312  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * BB + Iteration   34   Energy Level   5862   Datapoint Step     84  Leave Count  1564  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * BB + Iteration   35   Energy Level   6093   Datapoint Step     35  Leave Count  5700  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * BB + Iteration   36   Energy Level   6297   Datapoint Step     60  Leave Count  5490  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * BB + Iteration   37   Energy Level   6369   Datapoint Step     58  Leave Count  5386  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * 
 * 
 * datapoint before Step     33  Leave Count  1706  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * 
 * v_energy_level_up_to_periodic_cycle                             4511                   4511                   4511
 * v_periodic_cycle_energy_gain                                    1881                   1881                   1881
 * v_periodic_cycle_leave_count_start                                27                     27                     27
 * v_periodic_cycle_leave_count_end                                  37                     37                     37
 * v_periodic_cycle_length                                           10                     10                     10
 * 
 * v_target_leave_count_number                                     1000             1000000000       1000000000000000
 * v_target_leave_count_left                                        973              999999973        999999999999973
 * v_target_leave_count_periodic_cycles_rest                          3                      3                      3
 * v_target_leave_count_periodic_cycles_full                         97               99999997         99999999999997
 * 
 * v_energy_gain_periodic_cycles_full                            182457           188099994357     188099999999994357
 * 
 * v_energy_level_up_to_periodic_cycle_end                       186968           188099998868     188099999999998868
 * v_periodic_cycle_rest_iteration_nr                                30                     30                     30
 * v_fraction_energy_level_periodic_cycle                          5259                   5259                   5259
 * v_fraction_energy_level_gain                                     748                    748                    748
 * v_energy_level_target_leave_count                             187716           188099999616     188099999999999616
 * 
 * 
 * After 1,000 exits, the particle has an energy level of 187716.
 * 
 * After 1,000,000,000 (1e9) exits, the particle has an energy level of 91318609.
 * 
 * After 1,000,000,000,000,000 (1e15) exits, the particle has an energy level of 16266481.
 * 
 * energy_level_2  9
 * 
           */
          /*
           * Get the next hashmap key from the datapoint.
           * The next key consist of the leave values from the current data point.
           */
          data_point_key_hashmap = data_point_inst.getLeaveHashMapKey();

          /*
           * Get the periodic infromation
           * 
           * The leave hashmap key is the input for the next line input.
           * If there is a datapoint, which leaves with a previous input configuration, the periode is found
           * 
           * The variable "data_point_key_hashmap" is the LEAVE key from the current datapoint.
           */
          var periodic_key_stored_energy_level = hash_map_prop.get( data_point_key_hashmap );

          hash_map_prop.setProperty( "iteration_" + iteration_nr + "_energy_level", "" + my_energy_level );

          if ( periodic_key_stored_energy_level == null )
          {
            hash_map_prop.setProperty( data_point_key_hashmap, "" + my_energy_level );
            hash_map_prop.setProperty( data_point_key_hashmap + "iteration", "" + iteration_nr );
          }
          else
          {
            var data_point_inst_before = getFromKeyHashMap( data_point_key_hashmap );

            wl( "" );
            wl( "" );
            wl( "datapoint before " + data_point_inst_before.toString() );
            wl( "" );

            long iteration_count_old = Long.parseLong( hash_map_prop.getProperty( data_point_key_hashmap + "iteration", "0" ) );

            long energy_level_old = Long.parseLong( "" + periodic_key_stored_energy_level );

            long energy_gain = my_energy_level - energy_level_old;


            
            // public long calcVWerte( long pIterationCountOld, long pEnergyLevelOld, long pIterationCountCur, long pEnergyLevelCur, long pTargetExitCount, Properties pValues )

            long[] target_exit_debug = { 1_000, 1_000_000_000, TARGET_EXIT_COUNT };

        	for ( int cur_target_exit = 0; cur_target_exit < target_exit_debug.length; cur_target_exit++)
        	{
        		calcVWerteBD( iteration_count_old, energy_level_old, iteration_nr, my_energy_level, target_exit_debug[ cur_target_exit ], hash_map_prop );
        	}
            
            wl( getDebugValues( hash_map_prop, target_exit_debug ) );


//            for ( int p1 = (int) v_periodic_cycle_leave_count_start; p1 <= v_periodic_cycle_leave_count_end; p1++ )
//            {
//              wl( String.format( ( 20 + p1 ) + ". Energy Level Iteration %3d                %s", p1, hash_map_prop.getProperty( "iteration_" + p1 + "_energy_level", "---" ) ) );
//            }

            /*
             * Restore the only prop for the periodic key.
             * (otherwise, every datapoint would be found, 
             *  we are only interested in the periodic one)
             */
            hash_map_prop.setProperty( data_point_key_hashmap, "" + periodic_key_stored_energy_level );

            /*
             * 
             */


            return 9;
          }
        }
      }

      return my_energy_level;
    }



	public String getDebugValues(Properties pProperties, long[] pTargetValues) 
	{
		var str_result = new StringBuilder();

		str_result.append(getValueString(pProperties, "v_energy_level_up_to_periodic_cycle", pTargetValues));
		str_result.append(getValueString(pProperties, "v_periodic_cycle_energy_gain", pTargetValues));
		str_result.append(getValueString(pProperties, "v_periodic_cycle_leave_count_start", pTargetValues));
		str_result.append(getValueString(pProperties, "v_periodic_cycle_leave_count_end", pTargetValues));
		str_result.append(getValueString(pProperties, "v_periodic_cycle_length", pTargetValues));
		str_result.append( "\n" );
		str_result.append(getValueString(pProperties, "v_target_leave_count_number", pTargetValues));
		str_result.append(getValueString(pProperties, "v_target_leave_count_left", pTargetValues));
		str_result.append(getValueString(pProperties, "v_target_leave_count_periodic_cycles_rest", pTargetValues));
		str_result.append(getValueString(pProperties, "v_target_leave_count_periodic_cycles_full", pTargetValues));
		str_result.append( "\n" );
		str_result.append(getValueString(pProperties, "v_energy_gain_periodic_cycles_full", pTargetValues));
		str_result.append( "\n" );
		str_result.append(getValueString(pProperties, "v_energy_level_up_to_periodic_cycle_end", pTargetValues));
		str_result.append(getValueString(pProperties, "v_periodic_cycle_rest_iteration_nr", pTargetValues));
		str_result.append(getValueString(pProperties, "v_fraction_energy_level_periodic_cycle", pTargetValues));
		str_result.append(getValueString(pProperties, "v_fraction_energy_level_gain", pTargetValues));
		str_result.append(getValueString(pProperties, "v_energy_level_target_leave_count", pTargetValues));
		str_result.append(getValueString(pProperties, "v_energy_level_modulo", pTargetValues));
		
		return str_result.toString() + "\n";
	}
    
    public String getValueString( Properties pProperties, String pVariable, long[] pTargetValues )
    {
    	var str_result = new StringBuilder();
    	
    	str_result.append( String.format("%-45s", pVariable ) );
    	
    	for ( int cur_target_exit = 0; cur_target_exit < pTargetValues.length; cur_target_exit++)
    	{
    		str_result.append( getValue(pProperties, pTargetValues[ cur_target_exit ], pVariable ) );
    	}
    	    	
    	return str_result.toString() + "\n";
    }
    
    public String getValue( Properties pProperties, long pTargetExitCount, String pVariable )
    {
       String prop_str = pProperties.getProperty( pTargetExitCount + pVariable, "0" );
       
       long prop_val = Long.parseLong(prop_str);
       
       return  String.format( " %22s", prop_str );
    }

    /*
     * 
 * Calculate Part 2 ---------------------------------------------------------------
 * 
 * /.\\\\\+/\
 * \+++\.+.\.
 * /+\\\////\
 * /+/\+\+\\\
 * ++\+/.\.\+
 * \.\/++//++
 * //.\..+/..
 * +\+++/\+/+
 * /++++/.\+/
 * //+\\.\+..
 * 
 * BB + Iteration    1   Energy Level      0   Datapoint Step     25  Leave Count    26  | Enter Row   0  L  1  R  1 | Leave Row   4  L 10  R 10 | Energy     0 +   100 =   100 
 * BB + Iteration    2   Energy Level    100   Datapoint Step     47  Leave Count  2555  | Enter Row   4  L 10  R 10 | Leave Row   4  L  2  R  2 | Energy     0 +     4 =     4 
 * BB + Iteration    3   Energy Level    104   Datapoint Step     47  Leave Count  2355  | Enter Row   4  L  2  R  2 | Leave Row   4  L 17  R 17 | Energy     0 +   289 =   289 
 * BB + Iteration    4   Energy Level    393   Datapoint Step     59  Leave Count  2730  | Enter Row   4  L 17  R 17 | Leave Row   9  L 15  R 11 | Energy     0 +   165 =   165 
 * BB + Iteration    5   Energy Level    558   Datapoint Step     22  Leave Count  5556  | Enter Row   9  L 15  R 11 | Leave Row   9  L 23  R 19 | Energy     0 +   437 =   437 
 * BB + Iteration    6   Energy Level    995   Datapoint Step     54  Leave Count  5756  | Enter Row   9  L 23  R 19 | Leave Row   9  L 17  R  9 | Energy     0 +   153 =   153 
 * BB + Iteration    7   Energy Level   1148   Datapoint Step     28  Leave Count  5602  | Enter Row   9  L 17  R  9 | Leave Row   9  L  5  R 16 | Energy     0 +    80 =    80 
 * BB + Iteration    8   Energy Level   1228   Datapoint Step     60  Leave Count  5321  | Enter Row   9  L  5  R 16 | Leave Row   9  L  3  R  2 | Energy     0 +     6 =     6 
 * BB + Iteration    9   Energy Level   1234   Datapoint Step     22  Leave Count  5259  | Enter Row   9  L  3  R  2 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
 * BB + Iteration   10   Energy Level   1344   Datapoint Step     22  Leave Count  5459  | Enter Row   9  L 11  R 10 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
 * BB + Iteration   11   Energy Level   1686   Datapoint Step     22  Leave Count  5659  | Enter Row   9  L 19  R 18 | Leave Row   9  L  4  R  3 | Energy     0 +    12 =    12 
 * BB + Iteration   12   Energy Level   1698   Datapoint Step     22  Leave Count  5284  | Enter Row   9  L  4  R  3 | Leave Row   9  L 12  R 11 | Energy     0 +   132 =   132 
 * BB + Iteration   13   Energy Level   1830   Datapoint Step     22  Leave Count  5484  | Enter Row   9  L 12  R 11 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
 * BB + Iteration   14   Energy Level   2210   Datapoint Step     22  Leave Count  5684  | Enter Row   9  L 20  R 19 | Leave Row   9  L  5  R  4 | Energy     0 +    20 =    20 
 * BB + Iteration   15   Energy Level   2230   Datapoint Step     22  Leave Count  5309  | Enter Row   9  L  5  R  4 | Leave Row   9  L 13  R 12 | Energy     0 +   156 =   156 
 * BB + Iteration   16   Energy Level   2386   Datapoint Step     22  Leave Count  5509  | Enter Row   9  L 13  R 12 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
 * BB + Iteration   17   Energy Level   2806   Datapoint Step     29  Leave Count  5709  | Enter Row   9  L 21  R 20 | Leave Row   9  L  9  R  4 | Energy     0 +    36 =    36 
 * BB + Iteration   18   Energy Level   2842   Datapoint Step     22  Leave Count  5405  | Enter Row   9  L  9  R  4 | Leave Row   9  L 17  R 12 | Energy     0 +   204 =   204 
 * BB + Iteration   19   Energy Level   3046   Datapoint Step     28  Leave Count  5605  | Enter Row   9  L 17  R 12 | Leave Row   9  L  5  R 19 | Energy     0 +    95 =    95 
 * BB + Iteration   20   Energy Level   3141   Datapoint Step     54  Leave Count  5324  | Enter Row   9  L  5  R 19 | Leave Row   9  L 22  R  9 | Energy     0 +   198 =   198 
 * BB + Iteration   21   Energy Level   3339   Datapoint Step     35  Leave Count  5722  | Enter Row   9  L 22  R  9 | Leave Row   9  L 13  R 15 | Energy     0 +   195 =   195 
 * BB + Iteration   22   Energy Level   3534   Datapoint Step     44  Leave Count  5512  | Enter Row   9  L 13  R 15 | Leave Row   9  L  6  R 23 | Energy     0 +   138 =   138 
 * BB + Iteration   23   Energy Level   3672   Datapoint Step     22  Leave Count  5352  | Enter Row   9  L  6  R 23 | Leave Row   9  L 14  R  8 | Energy     0 +   112 =   112 
 * BB + Iteration   24   Energy Level   3784   Datapoint Step     22  Leave Count  5529  | Enter Row   9  L 14  R  8 | Leave Row   9  L 22  R 16 | Energy     0 +   352 =   352 
 * BB + Iteration   25   Energy Level   4136   Datapoint Step     35  Leave Count  5729  | Enter Row   9  L 22  R 16 | Leave Row   9  L 13  R 22 | Energy     0 +   286 =   286 
 * BB + Iteration   26   Energy Level   4422   Datapoint Step     48  Leave Count  5519  | Enter Row   9  L 13  R 22 | Leave Row   9  L  6  R 11 | Energy     0 +    66 =    66 
 * BB + Iteration   27   Energy Level   4488   Datapoint Step     51  Leave Count  5340  | Enter Row   9  L  6  R 11 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * BB + Iteration   28   Energy Level   4511   Datapoint Step     33  Leave Count  1706  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * BB + Iteration   29   Energy Level   4643   Datapoint Step     33  Leave Count  1429  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * BB + Iteration   30   Energy Level   5149   Datapoint Step     33  Leave Count  1704  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * BB + Iteration   31   Energy Level   5259   Datapoint Step     33  Leave Count  1404  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * BB + Iteration   32   Energy Level   5721   Datapoint Step     38  Leave Count  1679  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * BB + Iteration   33   Energy Level   5811   Datapoint Step     33  Leave Count  1312  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * BB + Iteration   34   Energy Level   5862   Datapoint Step     84  Leave Count  1564  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * BB + Iteration   35   Energy Level   6093   Datapoint Step     35  Leave Count  5700  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * BB + Iteration   36   Energy Level   6297   Datapoint Step     60  Leave Count  5490  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * BB + Iteration   37   Energy Level   6369   Datapoint Step     58  Leave Count  5386  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * 
 * 
 * datapoint before Step     33  Leave Count  1706  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * 
 * v_energy_level_up_to_periodic_cycle                             4511                   4511                   4511
 * v_periodic_cycle_energy_gain                                    1881                   1881                   1881
 * v_periodic_cycle_leave_count_start                                27                     27                     27
 * v_periodic_cycle_leave_count_end                                  37                     37                     37
 * v_periodic_cycle_length                                           10                     10                     10
 * 
 * v_target_leave_count_number                                     1000             1000000000       1000000000000000
 * v_target_leave_count_left                                        973              999999973        999999999999973
 * v_target_leave_count_periodic_cycles_rest                          3                      3                      3
 * v_target_leave_count_periodic_cycles_full                         97               99999997         99999999999997
 * 
 * v_energy_gain_periodic_cycles_full                            182457           188099994357     188099999999994357
 * 
 * v_energy_level_up_to_periodic_cycle_end                       186968           188099998868     188099999999998868
 * v_periodic_cycle_rest_iteration_nr                                30                     30                     30
 * v_fraction_energy_level_periodic_cycle                          5259                   5259                   5259
 * v_fraction_energy_level_gain                                     748                    748                    748
 * v_energy_level_target_leave_count                             187716           188099999616     188099999999999616
 * 
     */

    
    
    
    public long calcVWerteBD( long pIterationCountOld, long pEnergyLevelOld, long pIterationCountCur, long pEnergyLevelCur, long pTargetExitCount, Properties pValues )
    {
        /*
         * Energy level up to the start of the periodic cycle.
         * What energy level is achieved up to that point
         */
        long v_energy_level_up_to_periodic_cycle = pEnergyLevelOld;
        
        long v_energy_level_cur = pEnergyLevelCur;
        
        /*
         * The gain in energy level in one periodic cycle.
         * This value is constant.
         */
        long v_periodic_cycle_energy_gain = v_energy_level_cur - v_energy_level_up_to_periodic_cycle;

        /*
         * At what leave count does the periodic cylcle start
         */
        long v_periodic_cycle_leave_count_start = pIterationCountOld;

        /*
         * At what leave count does the periodic cycle end.
         */
        long v_periodic_cycle_leave_count_end = pIterationCountCur;

        /*
         * Calculate the periodic length.
         * The number of leave counts between cycle start and cycle end
         */
        long v_periodic_cycle_length = v_periodic_cycle_leave_count_end - v_periodic_cycle_leave_count_start;

        /*
         * Save the Target Exit count
         */
        long v_target_leave_count_number = pTargetExitCount;
        
        /*
         * Calculate the numer of remaining exit counts.
         * The number of exit counts up to the periodic start is subtracted from the target number. 
         */
        long v_target_leave_count_left = v_target_leave_count_number - v_periodic_cycle_leave_count_start;

        /*
         * Calculate the full periodic cycles in the remaining exit counts.
         */
        long v_target_leave_count_periodic_cycles_full = v_target_leave_count_left / v_periodic_cycle_length;
                
        /*
         * Calculate the steps int the periodic cycle for the non full periodic cycle 
         */        
        long v_target_leave_count_periodic_cycles_rest = v_target_leave_count_left % v_periodic_cycle_length;

        /*
         * Calculate the energy level gain for all full periodic cycles 
         */
        long v_energy_gain_periodic_cycles_full = v_target_leave_count_periodic_cycles_full * v_periodic_cycle_energy_gain;
                
        /*
         * Calculate the energy level up to the end of all full periodic cycles 
         */
        long v_energy_level_up_to_periodic_cycle_end = v_energy_gain_periodic_cycles_full + v_energy_level_up_to_periodic_cycle;

        /*
         * Calculate the index for the rest periodic cycle energy gain. (... if that makes sense)
         * 
         * To calculate the energy level gain up to the target exit count, the 
         * algorithm has to know the energy level gain in the periodic cycle.
         * 
         * Each iteration stores the current energy_level in the properties.
         * 
         *     "iteration_" + iteration_nr + "_energy_level"
         *     
         * The goal ist not to calculate the gain in energy level in the full 
         * periodic cycle, but in between the cycle.
         */
        long v_periodic_cycle_rest_iteration_nr = v_periodic_cycle_leave_count_start + v_target_leave_count_periodic_cycles_rest;

        /*
         * Get the energy level at the remainder part for the fraction part
         */
        long v_fraction_energy_level_periodic_cycle = Long.parseLong( pValues.getProperty( "iteration_" + v_periodic_cycle_rest_iteration_nr + "_energy_level", "0" ) );

        /*
         * Calculate the energy level gain from the start of the periodic cycle
         * to the fraction part.
         */
        long v_fraction_energy_level_gain = v_fraction_energy_level_periodic_cycle - v_energy_level_up_to_periodic_cycle;

        /*
         * Add the sums together to receive the end result.
         */
        long v_energy_level_target_leave_count = v_energy_level_up_to_periodic_cycle_end + v_fraction_energy_level_gain;
    	
        
        long v_energy_level_modulo  = v_energy_level_target_leave_count % 94905947;
        
        
        pValues.setProperty( pTargetExitCount + "v_energy_level_up_to_periodic_cycle", "" + v_energy_level_up_to_periodic_cycle );
        pValues.setProperty( pTargetExitCount + "v_periodic_cycle_energy_gain", "" + v_periodic_cycle_energy_gain );
        pValues.setProperty( pTargetExitCount + "v_periodic_cycle_leave_count_start", "" + v_periodic_cycle_leave_count_start );
        pValues.setProperty( pTargetExitCount + "v_periodic_cycle_leave_count_end", "" + v_periodic_cycle_leave_count_end );
        pValues.setProperty( pTargetExitCount + "v_periodic_cycle_length", "" + v_periodic_cycle_length );
        pValues.setProperty( pTargetExitCount + "v_target_leave_count_number", "" + v_target_leave_count_number );
        pValues.setProperty( pTargetExitCount + "v_target_leave_count_left", "" + v_target_leave_count_left );
        pValues.setProperty( pTargetExitCount + "v_target_leave_count_periodic_cycles_rest", "" + v_target_leave_count_periodic_cycles_rest );
        pValues.setProperty( pTargetExitCount + "v_target_leave_count_periodic_cycles_full", "" + v_target_leave_count_periodic_cycles_full );
        pValues.setProperty( pTargetExitCount + "v_energy_gain_periodic_cycles_full", "" + v_energy_gain_periodic_cycles_full );
        pValues.setProperty( pTargetExitCount + "v_energy_level_up_to_periodic_cycle_end", "" + v_energy_level_up_to_periodic_cycle_end );
        pValues.setProperty( pTargetExitCount + "v_periodic_cycle_rest_iteration_nr", "" + v_periodic_cycle_rest_iteration_nr );
        pValues.setProperty( pTargetExitCount + "v_fraction_energy_level_periodic_cycle", "" + v_fraction_energy_level_periodic_cycle );
        pValues.setProperty( pTargetExitCount + "v_fraction_energy_level_gain", "" + v_fraction_energy_level_gain );
        pValues.setProperty( pTargetExitCount + "v_energy_level_target_leave_count", "" + v_energy_level_target_leave_count );
        pValues.setProperty( pTargetExitCount + "v_energy_level_modulo", "" + v_energy_level_modulo );

        
        return v_energy_level_modulo;    	
    }
    
    public int doMove( boolean pKnzDebug )
    {
      int did_leave_the_box_to_the_right = 0;

      if ( pKnzDebug )
      {
        debugCurStatus();
      }

      move_step_count++;

      /*
       * Set the snowflake path char to the current position in the 
       * current map. Mark the location as visited.
       */
      setMoveMapChar( move_map_nr, cur_row_pos, cur_col_pos, move_direction.getChar() );

      /*
       * Calculate the new position.
       * The new position is stored in temporary variables.
       * The new positions will be saved, if the step result in a movement.
       */
      int new_row = cur_row_pos + move_direction.getDeltaRow();
      int new_col = cur_col_pos + move_direction.getDeltaColumn();

      if ( new_row == index_top_wall )
      {
        /*
         * When hitting the top side, the particle turns right.
         * 
         * To hit the top side, the move direction has to be UP.
         * When moving UP a right turn will result in the direction RIGHT.
         * 
         * The new direction forces the particle to move to right side.
         */
        turnRight();
      }
      else if ( new_row == index_bottom_wall )
      {
        /*
         * When hitting the bottom side, the particle turns left.
         * 
         * To hit the bottom side, the move direction has to be DOWN.
         * When moving DOWN a left turn will result in the direction RIGHT.
         * 
         * The new direction forces the particle to move to right side.
         */
        turnLeft();
      }
      else if ( new_col == index_left_wall )
      {
        /*
         * Hitting the left side.
         * 
         * To hit the left side, the move direction has to be LEFT.
         * When moving left, a turn will result in UP or DOWN.
         * 
         * The new direction forces the particle to move to top or bottom side.
         * 
         * When hitting the left side, the particle turns right if it is in the upper half
         * of the box; otherwise, it turns left.
         * 
         */
        if ( cur_row_pos <= index_upper_half_end )
        {
          /*
           * Upper half: turn right
           */
          turnRight();
        }
        else
        {
          /*
           * Lower half: turn left
           */
          turnLeft();
        }
      }
      else if ( new_col == index_right_wall )
      {
        /*
         * To hit the right side, the move direction has to be RIGHT.
         * 
         * Leave the box on the right side and reenter the box on the left.
         * The move direction will not change. After reentering the box, 
         * it will still be RIGHT. So a recalculation of the coordinates
         * will not affect the new position.
         */

        /*
         * Leaving the box changes the energy level
         */
        int energy_level_start = cur_energy_level;

        updateEnergyLevel();

        box_leave_count++;

        /*
         * Create a new Datapoint
         */
        var cur_data_point = new DataPoint( move_step_count, box_leave_count, enter_row_nr, enter_row_r_spin, enter_row_l_spin, cur_row_pos, cur_r_spin, cur_l_spin, cur_energy_level, energy_level_start );

        /*
         * Add that data point to the List
         */
        data_points.add( cur_data_point );

        /*
         * Add the data point to the hashmap.
         */
        var hash_map_data_point = getFromKeyHashMap( cur_data_point.getEnterHashMapKey() );

        if ( hash_map_data_point == null )
        {
          addToKeyHashMap( cur_data_point.getEnterHashMapKey(), cur_data_point );
        }

        /*
         * Set the column position to -1 (=reentering the room)
         * The move direction is right, so the next iteration will 
         * result in col_pos = 0.
         */
        cur_col_pos = -1;

        /*
         * Increase the move map counter.
         * In doing so, all mirrors and spinners will be taken from the input map.
         */
        move_map_nr++;

        /*
         * Save the enter values for the next datapoint
         */
        enter_row_r_spin = cur_r_spin;
        enter_row_l_spin = cur_l_spin;
        enter_row_nr = cur_row_pos;

        /*
         * Set the result value to 1 
         */
        did_leave_the_box_to_the_right = 1;
      }
      else
      {
        /*
         * If the snow flake did not leave the box or hit a side, the 
         * map character of the entered location must be checked.
         */

        /*
         * Check the path map, wether the current location was already visited.
         * If the location was visited before, there is no mirror or spinner at that location.
         * If the location was visited before, nothings happen (no change in direction).
         * This is how the mirrors and spinners are 'ereased'.
         */
        char cur_map_char = getMoveMapChar( move_map_nr, new_row, new_col );

        if ( cur_map_char == CHAR_NO_MAP )
        {
          /*
           * If the location was not visited before, get the char from the global map
           */
          cur_map_char = getInputMapChar( MAP_INDEX_INPUT, new_row, new_col );
        }

        /*
         * ********************************************************************************
         * Changes in move direction for the next step, by hitting a mirror or spinner 
         * ********************************************************************************
         */

        if ( cur_map_char == CHAR_SPINNER )
        {
          /*
           * If the current map char is a spinner, than the direction change 
           * is handeled by the function "changeSpinnerDirection" for all
           * current move directions. 
           */
          changeSpinnerDirection();
        }
        else if ( move_direction == Direction.RIGHT ) 
        {
               if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_LEFT  ) { turnLeft();  }
          else if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_RIGHT ) { turnRight(); }
        }
        else if ( move_direction == Direction.LEFT ) 
        {
               if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_LEFT   ) { turnLeft();  }
          else if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_RIGHT  ) { turnRight(); }
        }
        else if ( move_direction == Direction.UP ) 
        {
               if ( cur_map_char == CHAR_MIRROR_UP_TURN_LEFT     ) {  turnLeft();  }
          else if ( cur_map_char == CHAR_MIRROR_UP_TURN_RIGHT    ) {  turnRight(); }
        }        
        else if ( move_direction == Direction.DOWN ) 
        {
               if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_LEFT   ) {  turnLeft();  }
          else if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_RIGHT  ) {  turnRight(); }
        }

        /*
         * Update position variables
         */
        cur_row_pos = new_row;
        cur_col_pos = new_col;
      }

      //if ( cur_map_char == CHAR_SPINNER ) 
      //{ 
      //  /*
      //   * If the current map char is a spinner, than the direction change 
      //   * is handeled by the function "changeSpinnerDirection" for all
      //   * current move directions. 
      //   */
      //  changeSpinnerDirection(); 
      //}
      //else if ( move_direction == Direction.RIGHT ) 
      //{
      //       if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_LEFT  ) { turnLeft();  }
      //  else if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_RIGHT ) { turnRight(); }
      //}
      //else if ( move_direction == Direction.LEFT ) 
      //{
      //       if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_LEFT   ) { turnLeft();  }
      //  else if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_RIGHT  ) { turnRight(); }
      //}
      //else if ( move_direction == Direction.UP ) 
      //{
      //       if ( cur_map_char == CHAR_MIRROR_UP_TURN_LEFT     ) {  turnLeft();  }
      //  else if ( cur_map_char == CHAR_MIRROR_UP_TURN_RIGHT    ) {  turnRight(); }
      //}        
      //else if ( move_direction == Direction.DOWN ) 
      //{
      //       if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_LEFT   ) {  turnLeft();  }
      //  else if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_RIGHT  ) {  turnRight(); }
      //}

      /*
       * Return the information, wether the snowflake has exited the box on the right 
       */
      return did_leave_the_box_to_the_right;
    }

    private String getStringMoveMap( int pMapNr )
    {
      if ( input_grid_height == -1 ) return "Map not generated";

      var debug_map = new StringBuilder();

      for ( int cur_row = 0; cur_row < input_grid_height; cur_row++ )
      {
        for ( int cur_col = 0; cur_col < input_grid_width; cur_col++ )
        {
          debug_map.append( getMoveMapChar( pMapNr, cur_row, cur_col, "." ) );
        }

        debug_map.append( "\n" );
      }

      return debug_map.toString();
    }

    private String getStringMoveMaps( int pMapNrFrom, int pMapNrTo )
    {
      String str_result = "";

      for ( int cur_map_nr = pMapNrFrom; cur_map_nr <= pMapNrTo; cur_map_nr++ )
      {
        String cur_map_str = "Move " + cur_map_nr + " \n" + getStringMoveMap( cur_map_nr );

        if ( cur_map_nr == pMapNrFrom )
        {
          str_result = cur_map_str;
        }
        else
        {
          str_result = combineStringsx( str_result, cur_map_str );
        }
      }

      return str_result;
    }

    private String getStringDataPoints()
    {
      StringBuilder str_result = new StringBuilder();

      for ( DataPoint cur_dp : data_points )
      {
        str_result.append( cur_dp.toString() );
        str_result.append( "\n" );
      }

      return str_result.toString();
    }

    private List< DataPoint > getListDataPoints()
    {
      return data_points;
    }

    private int getEnergyLevel()
    {
      return cur_energy_level;
    }

    private int getLSpin()
    {
      return cur_l_spin;
    }

    private int getRSpin()
    {
      return cur_r_spin;
    }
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

  private static String combineStringsx( String pString1, String pString2 )
  {
    String[] lines1 = pString1 != null ? pString1.split( "\r?\n" ) : new String[ 0 ];

    String[] lines2 = pString2 != null ? pString2.split( "\r?\n" ) : new String[ 0 ];

    int max_lines = Math.max( lines1.length, lines2.length );

    int max_length = 0;

    for ( String line : lines1 )
    {
      max_length = Math.max( max_length, line.length() );
    }

    StringBuilder string_builder = new StringBuilder();

    for ( int line_index = 0; line_index < max_lines; line_index++ )
    {
      String str_a = line_index < lines1.length ? lines1[ line_index ] : "";

      String str_b = line_index < lines2.length ? lines2[ line_index ] : "";

      string_builder.append( String.format( "%-" + max_length + "s", str_a ) ).append( STR_COMBINE_SPACER ).append( str_b );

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

    String datei_input = "/home/ea234/Downloads/aoc_x.txt";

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

//  public int doMoveFromDataPointHashMap( int pIterationCount, int pStartRow, int pStartLSpin, int pStartRSpin, boolean pKnzResetDataPoints )
//  {
//    /*
//     * Reset this instance to the given start parameters.
//     * Preserve the data-point list.
//     */
//    reset( pStartRow, pStartLSpin, pStartRSpin, false );
//
//    /*
//     * Create the start hash map key
//     */
//    String data_point_key_hashmap = getHashMapKey( pStartRow, pStartLSpin, pStartRSpin );
//
//    int my_row = pStartRow;
//    int my_lspin = pStartLSpin;
//    int my_rspin = pStartRSpin;
//
//    int my_step_count = 0;
//    int my_energy_level = 0;
//    int iteration_nr = 0;
//
//    while ( iteration_nr < pIterationCount )
//    {
//      iteration_nr++;
//
//      /*
//       * Try to get the datapoint from the hashmap.
//       */
//      var data_point_inst = getFromKeyHashMap( data_point_key_hashmap );
//
//      if ( data_point_inst == null )
//      {
//        /*
//         * If the data point was not found, than calculate it. 
//         * The current hash map key is not changed.
//         */
//        wl( String.format( "- Iteration %4d   Energy Level %6d   Datapoint %s missing", iteration_nr, my_energy_level, data_point_key_hashmap ) );
//
//        doMoveRowX( my_row, my_lspin, my_rspin );
//      }
//      else
//      {
//        wl( String.format( "+ Iteration %4d   Energy Level %6d   Datapoint %s", iteration_nr, my_energy_level, data_point_inst.toString() ) );
//
//        /*
//         * Take the values from the stored DataPoint instance.
//         * 
//         * The step counter is increased by the number of steps.
//         * 
//         * The energy level is increased by the save energy gain.
//         */
//        my_step_count += data_point_inst.step;
//
//        my_energy_level += data_point_inst.getEnergyGain();
//
//        my_row = data_point_inst.leaveRowNr;
//        my_lspin = data_point_inst.leaveLSpin;
//        my_rspin = data_point_inst.leaveRSpin;
//
//        /*
//         * Get the next hashmap key from the datapoint.
//         * The next key consist of the leave values from the current data point.
//         */
//        data_point_key_hashmap = data_point_inst.getLeaveHashMapKey();
//      }
//    }
//
//    return my_energy_level;
//  }  
}

