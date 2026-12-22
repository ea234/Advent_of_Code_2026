package de.ea234.aoc2026.infi;

import java.io.IOException;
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
 * Step   72  Row   4 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin  2   rspin  2  enery   104
 * Step   73  Row   4 Col   0  Direction RIGHT  Input char +  MoveMapChar _  lspin  2   rspin  2  enery   104
 * Step   74  Row   4 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin  2   rspin  2  enery   104
 * Step   75  Row   4 Col   2  Direction DOWN   Input char \  MoveMapChar _  lspin  2   rspin  3  enery   104
 * Step   76  Row   5 Col   2  Direction RIGHT  Input char \  MoveMapChar _  lspin  3   rspin  3  enery   104
 * Step   77  Row   5 Col   3  Direction UP     Input char /  MoveMapChar _  lspin  4   rspin  3  enery   104
 * Step   78  Row   4 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin  4   rspin  4  enery   104
 * Step   79  Row   4 Col   4  Direction UP     Input char /  MoveMapChar _  lspin  5   rspin  4  enery   104
 * Step   80  Row   3 Col   4  Direction RIGHT  Input char +  MoveMapChar _  lspin  5   rspin  5  enery   104
 * Step   81  Row   3 Col   5  Direction DOWN   Input char \  MoveMapChar _  lspin  5   rspin  6  enery   104
 * Step   82  Row   4 Col   5  Direction DOWN   Input char .  MoveMapChar _  lspin  5   rspin  6  enery   104
 * Step   83  Row   5 Col   5  Direction RIGHT  Input char +  MoveMapChar _  lspin  6   rspin  6  enery   104
 * Step   84  Row   5 Col   6  Direction UP     Input char /  MoveMapChar _  lspin  7   rspin  6  enery   104
 * Step   85  Row   4 Col   6  Direction LEFT   Input char \  MoveMapChar _  lspin  8   rspin  6  enery   104
 * Step   86  Row   4 Col   5  Direction LEFT   Input char .  MoveMapChar v  lspin  8   rspin  6  enery   104
 * Step   87  Row   4 Col   4  Direction LEFT   Input char /  MoveMapChar ^  lspin  8   rspin  6  enery   104
 * Step   88  Row   4 Col   3  Direction LEFT   Input char +  MoveMapChar >  lspin  8   rspin  6  enery   104
 * Step   89  Row   4 Col   2  Direction LEFT   Input char \  MoveMapChar v  lspin  8   rspin  6  enery   104
 * Step   90  Row   4 Col   1  Direction LEFT   Input char +  MoveMapChar >  lspin  8   rspin  6  enery   104
 * Step   91  Row   4 Col   0  Direction LEFT   Input char +  MoveMapChar >  lspin  8   rspin  6  enery   104
 * Step   92  Row   4 Col   0  Direction UP     Input char +  MoveMapChar <  lspin  8   rspin  7  enery   104
 * Step   93  Row   3 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin  8   rspin  8  enery   104
 * Step   94  Row   3 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin  8   rspin  8  enery   104
 * Step   95  Row   3 Col   2  Direction UP     Input char /  MoveMapChar _  lspin  9   rspin  8  enery   104
 * Step   96  Row   2 Col   2  Direction LEFT   Input char \  MoveMapChar _  lspin 10   rspin  8  enery   104
 * Step   97  Row   2 Col   1  Direction UP     Input char +  MoveMapChar _  lspin 10   rspin  9  enery   104
 * Step   98  Row   1 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin 10   rspin 10  enery   104
 * Step   99  Row   1 Col   2  Direction RIGHT  Input char +  MoveMapChar _  lspin 10   rspin 10  enery   104
 * Step  100  Row   1 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin 10   rspin 10  enery   104
 * Step  101  Row   1 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin 10   rspin 11  enery   104
 * Step  102  Row   2 Col   4  Direction RIGHT  Input char \  MoveMapChar _  lspin 11   rspin 11  enery   104
 * Step  103  Row   2 Col   5  Direction UP     Input char /  MoveMapChar _  lspin 12   rspin 11  enery   104
 * Step  104  Row   1 Col   5  Direction UP     Input char .  MoveMapChar _  lspin 12   rspin 11  enery   104
 * Step  105  Row   0 Col   5  Direction LEFT   Input char \  MoveMapChar _  lspin 13   rspin 11  enery   104
 * Step  106  Row   0 Col   4  Direction UP     Input char \  MoveMapChar _  lspin 13   rspin 12  enery   104
 * Step  107  Row   0 Col   4  Direction RIGHT  Input char \  MoveMapChar ^  lspin 13   rspin 13  enery   104
 * Step  108  Row   0 Col   5  Direction RIGHT  Input char \  MoveMapChar <  lspin 13   rspin 13  enery   104
 * Step  109  Row   0 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 13   rspin 14  enery   104
 * Step  110  Row   1 Col   6  Direction RIGHT  Input char +  MoveMapChar _  lspin 14   rspin 14  enery   104
 * Step  111  Row   1 Col   7  Direction RIGHT  Input char .  MoveMapChar _  lspin 14   rspin 14  enery   104
 * Step  112  Row   1 Col   8  Direction DOWN   Input char \  MoveMapChar _  lspin 14   rspin 15  enery   104
 * Step  113  Row   2 Col   8  Direction LEFT   Input char /  MoveMapChar _  lspin 14   rspin 16  enery   104
 * Step  114  Row   2 Col   7  Direction DOWN   Input char /  MoveMapChar _  lspin 15   rspin 16  enery   104
 * Step  115  Row   3 Col   7  Direction RIGHT  Input char \  MoveMapChar _  lspin 16   rspin 16  enery   104
 * Step  116  Row   3 Col   8  Direction DOWN   Input char \  MoveMapChar _  lspin 16   rspin 17  enery   104
 * Step  117  Row   4 Col   8  Direction RIGHT  Input char \  MoveMapChar _  lspin 17   rspin 17  enery   104
 * Step  118  Row   4 Col   9  Direction RIGHT  Input char +  MoveMapChar _  lspin 17   rspin 17  enery   104
 * 
 * Step  119  Row   4 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin 17   rspin 17  enery   393
 * Step  120  Row   4 Col   0  Direction RIGHT  Input char +  MoveMapChar _  lspin 17   rspin 17  enery   393
 * Step  121  Row   4 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin 17   rspin 17  enery   393
 * Step  122  Row   4 Col   2  Direction DOWN   Input char \  MoveMapChar _  lspin 17   rspin 18  enery   393
 * Step  123  Row   5 Col   2  Direction RIGHT  Input char \  MoveMapChar _  lspin 18   rspin 18  enery   393
 * Step  124  Row   5 Col   3  Direction UP     Input char /  MoveMapChar _  lspin 19   rspin 18  enery   393
 * Step  125  Row   4 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin 19   rspin 19  enery   393
 * Step  126  Row   4 Col   4  Direction UP     Input char /  MoveMapChar _  lspin 20   rspin 19  enery   393
 * Step  127  Row   3 Col   4  Direction RIGHT  Input char +  MoveMapChar _  lspin 20   rspin 20  enery   393
 * Step  128  Row   3 Col   5  Direction DOWN   Input char \  MoveMapChar _  lspin 20   rspin 21  enery   393
 * Step  129  Row   4 Col   5  Direction DOWN   Input char .  MoveMapChar _  lspin 20   rspin 21  enery   393
 * Step  130  Row   5 Col   5  Direction RIGHT  Input char +  MoveMapChar _  lspin 21   rspin 21  enery   393
 * Step  131  Row   5 Col   6  Direction UP     Input char /  MoveMapChar _  lspin 22   rspin 21  enery   393
 * Step  132  Row   4 Col   6  Direction LEFT   Input char \  MoveMapChar _  lspin 23   rspin 21  enery   393
 * Step  133  Row   4 Col   5  Direction LEFT   Input char .  MoveMapChar v  lspin 23   rspin 21  enery   393
 * Step  134  Row   4 Col   4  Direction LEFT   Input char /  MoveMapChar ^  lspin 23   rspin 21  enery   393
 * Step  135  Row   4 Col   3  Direction LEFT   Input char +  MoveMapChar >  lspin 23   rspin 21  enery   393
 * Step  136  Row   4 Col   2  Direction LEFT   Input char \  MoveMapChar v  lspin 23   rspin 21  enery   393
 * Step  137  Row   4 Col   1  Direction LEFT   Input char +  MoveMapChar >  lspin 23   rspin 21  enery   393
 * Step  138  Row   4 Col   0  Direction LEFT   Input char +  MoveMapChar >  lspin 23   rspin 21  enery   393
 * Step  139  Row   4 Col   0  Direction UP     Input char +  MoveMapChar <  lspin 23   rspin 22  enery   393
 * Step  140  Row   3 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin 23   rspin 23  enery   393
 * Step  141  Row   3 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin 23   rspin 23  enery   393
 * Step  142  Row   3 Col   2  Direction UP     Input char /  MoveMapChar _  lspin  1   rspin 23  enery   393
 * Step  143  Row   2 Col   2  Direction LEFT   Input char \  MoveMapChar _  lspin  2   rspin 23  enery   393
 * Step  144  Row   2 Col   1  Direction DOWN   Input char +  MoveMapChar _  lspin  3   rspin 23  enery   393
 * Step  145  Row   3 Col   1  Direction DOWN   Input char +  MoveMapChar >  lspin  3   rspin 23  enery   393
 * Step  146  Row   4 Col   1  Direction DOWN   Input char +  MoveMapChar <  lspin  3   rspin 23  enery   393
 * Step  147  Row   5 Col   1  Direction DOWN   Input char .  MoveMapChar _  lspin  3   rspin 23  enery   393
 * Step  148  Row   6 Col   1  Direction LEFT   Input char /  MoveMapChar _  lspin  3   rspin  1  enery   393
 * Step  149  Row   6 Col   0  Direction DOWN   Input char /  MoveMapChar _  lspin  4   rspin  1  enery   393
 * Step  150  Row   7 Col   0  Direction LEFT   Input char +  MoveMapChar _  lspin  4   rspin  2  enery   393
 * Step  151  Row   7 Col   0  Direction DOWN   Input char +  MoveMapChar <  lspin  5   rspin  2  enery   393
 * Step  152  Row   8 Col   0  Direction LEFT   Input char /  MoveMapChar _  lspin  5   rspin  3  enery   393
 * Step  153  Row   8 Col   0  Direction DOWN   Input char /  MoveMapChar <  lspin  6   rspin  3  enery   393
 * Step  154  Row   9 Col   0  Direction LEFT   Input char /  MoveMapChar _  lspin  6   rspin  4  enery   393
 * Step  155  Row   9 Col   0  Direction DOWN   Input char /  MoveMapChar <  lspin  7   rspin  4  enery   393
 * Step  156  Row   9 Col   0  Direction RIGHT  Input char /  MoveMapChar v  lspin  8   rspin  4  enery   393
 * Step  157  Row   9 Col   1  Direction UP     Input char /  MoveMapChar _  lspin  9   rspin  4  enery   393
 * Step  158  Row   8 Col   1  Direction RIGHT  Input char +  MoveMapChar _  lspin  9   rspin  5  enery   393
 * Step  159  Row   8 Col   2  Direction DOWN   Input char +  MoveMapChar _  lspin  9   rspin  6  enery   393
 * Step  160  Row   9 Col   2  Direction LEFT   Input char +  MoveMapChar _  lspin  9   rspin  7  enery   393
 * Step  161  Row   9 Col   1  Direction LEFT   Input char /  MoveMapChar ^  lspin  9   rspin  7  enery   393
 * Step  162  Row   9 Col   0  Direction LEFT   Input char /  MoveMapChar >  lspin  9   rspin  7  enery   393
 * Step  163  Row   9 Col   0  Direction DOWN   Input char /  MoveMapChar <  lspin 10   rspin  7  enery   393
 * Step  164  Row   9 Col   0  Direction RIGHT  Input char /  MoveMapChar v  lspin 11   rspin  7  enery   393
 * Step  165  Row   9 Col   1  Direction RIGHT  Input char /  MoveMapChar <  lspin 11   rspin  7  enery   393
 * Step  166  Row   9 Col   2  Direction RIGHT  Input char +  MoveMapChar <  lspin 11   rspin  7  enery   393
 * Step  167  Row   9 Col   3  Direction DOWN   Input char \  MoveMapChar _  lspin 11   rspin  8  enery   393
 * Step  168  Row   9 Col   3  Direction RIGHT  Input char \  MoveMapChar v  lspin 12   rspin  8  enery   393
 * Step  169  Row   9 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin 12   rspin  9  enery   393
 * Step  170  Row   9 Col   4  Direction RIGHT  Input char \  MoveMapChar v  lspin 13   rspin  9  enery   393
 * Step  171  Row   9 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin 13   rspin  9  enery   393
 * Step  172  Row   9 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 13   rspin 10  enery   393
 * Step  173  Row   9 Col   6  Direction RIGHT  Input char \  MoveMapChar v  lspin 14   rspin 10  enery   393
 * Step  174  Row   9 Col   7  Direction DOWN   Input char +  MoveMapChar _  lspin 14   rspin 11  enery   393
 * Step  175  Row   9 Col   7  Direction RIGHT  Input char +  MoveMapChar v  lspin 15   rspin 11  enery   393
 * Step  176  Row   9 Col   8  Direction RIGHT  Input char .  MoveMapChar _  lspin 15   rspin 11  enery   393
 * Step  177  Row   9 Col   9  Direction RIGHT  Input char .  MoveMapChar _  lspin 15   rspin 11  enery   393
 * 
 * Step  178  Row   9 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin 15   rspin 11  enery   558
 * Step  179  Row   9 Col   0  Direction UP     Input char /  MoveMapChar _  lspin 16   rspin 11  enery   558
 * Step  180  Row   8 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin 16   rspin 12  enery   558
 * Step  181  Row   8 Col   1  Direction DOWN   Input char +  MoveMapChar _  lspin 16   rspin 13  enery   558
 * Step  182  Row   9 Col   1  Direction LEFT   Input char /  MoveMapChar _  lspin 16   rspin 14  enery   558
 * Step  183  Row   9 Col   0  Direction LEFT   Input char /  MoveMapChar ^  lspin 16   rspin 14  enery   558
 * Step  184  Row   9 Col   0  Direction DOWN   Input char /  MoveMapChar <  lspin 17   rspin 14  enery   558
 * Step  185  Row   9 Col   0  Direction RIGHT  Input char /  MoveMapChar v  lspin 18   rspin 14  enery   558
 * Step  186  Row   9 Col   1  Direction RIGHT  Input char /  MoveMapChar <  lspin 18   rspin 14  enery   558
 * Step  187  Row   9 Col   2  Direction DOWN   Input char +  MoveMapChar _  lspin 18   rspin 15  enery   558
 * Step  188  Row   9 Col   2  Direction RIGHT  Input char +  MoveMapChar v  lspin 19   rspin 15  enery   558
 * Step  189  Row   9 Col   3  Direction DOWN   Input char \  MoveMapChar _  lspin 19   rspin 16  enery   558
 * Step  190  Row   9 Col   3  Direction RIGHT  Input char \  MoveMapChar v  lspin 20   rspin 16  enery   558
 * Step  191  Row   9 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin 20   rspin 17  enery   558
 * Step  192  Row   9 Col   4  Direction RIGHT  Input char \  MoveMapChar v  lspin 21   rspin 17  enery   558
 * Step  193  Row   9 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin 21   rspin 17  enery   558
 * Step  194  Row   9 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 21   rspin 18  enery   558
 * Step  195  Row   9 Col   6  Direction RIGHT  Input char \  MoveMapChar v  lspin 22   rspin 18  enery   558
 * Step  196  Row   9 Col   7  Direction DOWN   Input char +  MoveMapChar _  lspin 22   rspin 19  enery   558
 * Step  197  Row   9 Col   7  Direction RIGHT  Input char +  MoveMapChar v  lspin 23   rspin 19  enery   558
 * Step  198  Row   9 Col   8  Direction RIGHT  Input char .  MoveMapChar _  lspin 23   rspin 19  enery   558
 * Step  199  Row   9 Col   9  Direction RIGHT  Input char .  MoveMapChar _  lspin 23   rspin 19  enery   558
 * 
 * Step  200  Row   9 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin 23   rspin 19  enery   995
 * Step  201  Row   9 Col   0  Direction UP     Input char /  MoveMapChar _  lspin  1   rspin 19  enery   995
 * Step  202  Row   8 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin  1   rspin 20  enery   995
 * Step  203  Row   8 Col   1  Direction UP     Input char +  MoveMapChar _  lspin  2   rspin 20  enery   995
 * Step  204  Row   7 Col   1  Direction LEFT   Input char \  MoveMapChar _  lspin  3   rspin 20  enery   995
 * Step  205  Row   7 Col   0  Direction DOWN   Input char +  MoveMapChar _  lspin  4   rspin 20  enery   995
 * Step  206  Row   8 Col   0  Direction DOWN   Input char /  MoveMapChar >  lspin  4   rspin 20  enery   995
 * Step  207  Row   9 Col   0  Direction DOWN   Input char /  MoveMapChar ^  lspin  4   rspin 20  enery   995
 * Step  208  Row   9 Col   0  Direction RIGHT  Input char /  MoveMapChar v  lspin  5   rspin 20  enery   995
 * Step  209  Row   9 Col   1  Direction UP     Input char /  MoveMapChar _  lspin  6   rspin 20  enery   995
 * Step  210  Row   8 Col   1  Direction UP     Input char +  MoveMapChar ^  lspin  6   rspin 20  enery   995
 * Step  211  Row   7 Col   1  Direction UP     Input char \  MoveMapChar <  lspin  6   rspin 20  enery   995
 * Step  212  Row   6 Col   1  Direction RIGHT  Input char /  MoveMapChar _  lspin  6   rspin 21  enery   995
 * Step  213  Row   6 Col   2  Direction RIGHT  Input char .  MoveMapChar _  lspin  6   rspin 21  enery   995
 * Step  214  Row   6 Col   3  Direction DOWN   Input char \  MoveMapChar _  lspin  6   rspin 22  enery   995
 * Step  215  Row   7 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin  7   rspin 22  enery   995
 * Step  216  Row   7 Col   4  Direction UP     Input char +  MoveMapChar _  lspin  8   rspin 22  enery   995
 * Step  217  Row   6 Col   4  Direction UP     Input char .  MoveMapChar _  lspin  8   rspin 22  enery   995
 * Step  218  Row   5 Col   4  Direction LEFT   Input char +  MoveMapChar _  lspin  9   rspin 22  enery   995
 * Step  219  Row   5 Col   3  Direction DOWN   Input char /  MoveMapChar _  lspin 10   rspin 22  enery   995
 * Step  220  Row   6 Col   3  Direction DOWN   Input char \  MoveMapChar v  lspin 10   rspin 22  enery   995
 * Step  221  Row   7 Col   3  Direction DOWN   Input char +  MoveMapChar >  lspin 10   rspin 22  enery   995
 * Step  222  Row   8 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin 11   rspin 22  enery   995
 * Step  223  Row   8 Col   4  Direction UP     Input char +  MoveMapChar _  lspin 12   rspin 22  enery   995
 * Step  224  Row   7 Col   4  Direction UP     Input char +  MoveMapChar ^  lspin 12   rspin 22  enery   995
 * Step  225  Row   6 Col   4  Direction UP     Input char .  MoveMapChar ^  lspin 12   rspin 22  enery   995
 * Step  226  Row   5 Col   4  Direction UP     Input char +  MoveMapChar <  lspin 12   rspin 22  enery   995
 * Step  227  Row   4 Col   4  Direction RIGHT  Input char /  MoveMapChar _  lspin 12   rspin 23  enery   995
 * Step  228  Row   4 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin 12   rspin 23  enery   995
 * Step  229  Row   4 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 12   rspin  1  enery   995
 * Step  230  Row   5 Col   6  Direction LEFT   Input char /  MoveMapChar _  lspin 12   rspin  2  enery   995
 * Step  231  Row   5 Col   5  Direction UP     Input char +  MoveMapChar _  lspin 12   rspin  3  enery   995
 * Step  232  Row   4 Col   5  Direction UP     Input char .  MoveMapChar >  lspin 12   rspin  3  enery   995
 * Step  233  Row   3 Col   5  Direction LEFT   Input char \  MoveMapChar _  lspin 13   rspin  3  enery   995
 * Step  234  Row   3 Col   4  Direction UP     Input char +  MoveMapChar _  lspin 13   rspin  4  enery   995
 * Step  235  Row   2 Col   4  Direction LEFT   Input char \  MoveMapChar _  lspin 14   rspin  4  enery   995
 * Step  236  Row   2 Col   3  Direction UP     Input char \  MoveMapChar _  lspin 14   rspin  5  enery   995
 * Step  237  Row   1 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin 14   rspin  6  enery   995
 * Step  238  Row   1 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin 14   rspin  7  enery   995
 * Step  239  Row   2 Col   4  Direction DOWN   Input char \  MoveMapChar <  lspin 14   rspin  7  enery   995
 * Step  240  Row   3 Col   4  Direction DOWN   Input char +  MoveMapChar ^  lspin 14   rspin  7  enery   995
 * Step  241  Row   4 Col   4  Direction DOWN   Input char /  MoveMapChar >  lspin 14   rspin  7  enery   995
 * Step  242  Row   5 Col   4  Direction DOWN   Input char +  MoveMapChar ^  lspin 14   rspin  7  enery   995
 * Step  243  Row   6 Col   4  Direction DOWN   Input char .  MoveMapChar ^  lspin 14   rspin  7  enery   995
 * Step  244  Row   7 Col   4  Direction DOWN   Input char +  MoveMapChar ^  lspin 14   rspin  7  enery   995
 * Step  245  Row   8 Col   4  Direction DOWN   Input char +  MoveMapChar ^  lspin 14   rspin  7  enery   995
 * Step  246  Row   9 Col   4  Direction RIGHT  Input char \  MoveMapChar _  lspin 15   rspin  7  enery   995
 * Step  247  Row   9 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin 15   rspin  7  enery   995
 * Step  248  Row   9 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 15   rspin  8  enery   995
 * Step  249  Row   9 Col   6  Direction RIGHT  Input char \  MoveMapChar v  lspin 16   rspin  8  enery   995
 * Step  250  Row   9 Col   7  Direction DOWN   Input char +  MoveMapChar _  lspin 16   rspin  9  enery   995
 * Step  251  Row   9 Col   7  Direction RIGHT  Input char +  MoveMapChar v  lspin 17   rspin  9  enery   995
 * Step  252  Row   9 Col   8  Direction RIGHT  Input char .  MoveMapChar _  lspin 17   rspin  9  enery   995
 * Step  253  Row   9 Col   9  Direction RIGHT  Input char .  MoveMapChar _  lspin 17   rspin  9  enery   995
 * 
 * Step  254  Row   9 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin 17   rspin  9  enery  1148
 * Step  255  Row   9 Col   0  Direction UP     Input char /  MoveMapChar _  lspin 18   rspin  9  enery  1148
 * Step  256  Row   8 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin 18   rspin 10  enery  1148
 * Step  257  Row   8 Col   1  Direction DOWN   Input char +  MoveMapChar _  lspin 18   rspin 11  enery  1148
 * Step  258  Row   9 Col   1  Direction LEFT   Input char /  MoveMapChar _  lspin 18   rspin 12  enery  1148
 * Step  259  Row   9 Col   0  Direction LEFT   Input char /  MoveMapChar ^  lspin 18   rspin 12  enery  1148
 * Step  260  Row   9 Col   0  Direction DOWN   Input char /  MoveMapChar <  lspin 19   rspin 12  enery  1148
 * Step  261  Row   9 Col   0  Direction RIGHT  Input char /  MoveMapChar v  lspin 20   rspin 12  enery  1148
 * Step  262  Row   9 Col   1  Direction RIGHT  Input char /  MoveMapChar <  lspin 20   rspin 12  enery  1148
 * Step  263  Row   9 Col   2  Direction DOWN   Input char +  MoveMapChar _  lspin 20   rspin 13  enery  1148
 * Step  264  Row   9 Col   2  Direction RIGHT  Input char +  MoveMapChar v  lspin 21   rspin 13  enery  1148
 * Step  265  Row   9 Col   3  Direction DOWN   Input char \  MoveMapChar _  lspin 21   rspin 14  enery  1148
 * Step  266  Row   9 Col   3  Direction RIGHT  Input char \  MoveMapChar v  lspin 22   rspin 14  enery  1148
 * Step  267  Row   9 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin 22   rspin 15  enery  1148
 * Step  268  Row   9 Col   4  Direction RIGHT  Input char \  MoveMapChar v  lspin 23   rspin 15  enery  1148
 * Step  269  Row   9 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin 23   rspin 15  enery  1148
 * Step  270  Row   9 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 23   rspin 16  enery  1148
 * Step  271  Row   9 Col   6  Direction RIGHT  Input char \  MoveMapChar v  lspin  1   rspin 16  enery  1148
 * Step  272  Row   9 Col   7  Direction UP     Input char +  MoveMapChar _  lspin  2   rspin 16  enery  1148
 * Step  273  Row   8 Col   7  Direction LEFT   Input char \  MoveMapChar _  lspin  3   rspin 16  enery  1148
 * Step  274  Row   8 Col   6  Direction LEFT   Input char .  MoveMapChar _  lspin  3   rspin 16  enery  1148
 * Step  275  Row   8 Col   5  Direction DOWN   Input char /  MoveMapChar _  lspin  4   rspin 16  enery  1148
 * Step  276  Row   9 Col   5  Direction DOWN   Input char .  MoveMapChar >  lspin  4   rspin 16  enery  1148
 * Step  277  Row   9 Col   5  Direction RIGHT  Input char .  MoveMapChar v  lspin  5   rspin 16  enery  1148
 * Step  278  Row   9 Col   6  Direction RIGHT  Input char \  MoveMapChar >  lspin  5   rspin 16  enery  1148
 * Step  279  Row   9 Col   7  Direction RIGHT  Input char +  MoveMapChar ^  lspin  5   rspin 16  enery  1148
 * Step  280  Row   9 Col   8  Direction RIGHT  Input char .  MoveMapChar _  lspin  5   rspin 16  enery  1148
 * Step  281  Row   9 Col   9  Direction RIGHT  Input char .  MoveMapChar _  lspin  5   rspin 16  enery  1148
 * 
 * Step  282  Row   9 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin  5   rspin 16  enery  1228
 * Step  283  Row   9 Col   0  Direction UP     Input char /  MoveMapChar _  lspin  6   rspin 16  enery  1228
 * Step  284  Row   8 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin  6   rspin 17  enery  1228
 * Step  285  Row   8 Col   1  Direction UP     Input char +  MoveMapChar _  lspin  7   rspin 17  enery  1228
 * Step  286  Row   7 Col   1  Direction LEFT   Input char \  MoveMapChar _  lspin  8   rspin 17  enery  1228
 * Step  287  Row   7 Col   0  Direction DOWN   Input char +  MoveMapChar _  lspin  9   rspin 17  enery  1228
 * Step  288  Row   8 Col   0  Direction DOWN   Input char /  MoveMapChar >  lspin  9   rspin 17  enery  1228
 * Step  289  Row   9 Col   0  Direction DOWN   Input char /  MoveMapChar ^  lspin  9   rspin 17  enery  1228
 * Step  290  Row   9 Col   0  Direction RIGHT  Input char /  MoveMapChar v  lspin 10   rspin 17  enery  1228
 * Step  291  Row   9 Col   1  Direction UP     Input char /  MoveMapChar _  lspin 11   rspin 17  enery  1228
 * Step  292  Row   8 Col   1  Direction UP     Input char +  MoveMapChar ^  lspin 11   rspin 17  enery  1228
 * Step  293  Row   7 Col   1  Direction UP     Input char \  MoveMapChar <  lspin 11   rspin 17  enery  1228
 * Step  294  Row   6 Col   1  Direction RIGHT  Input char /  MoveMapChar _  lspin 11   rspin 18  enery  1228
 * Step  295  Row   6 Col   2  Direction RIGHT  Input char .  MoveMapChar _  lspin 11   rspin 18  enery  1228
 * Step  296  Row   6 Col   3  Direction DOWN   Input char \  MoveMapChar _  lspin 11   rspin 19  enery  1228
 * Step  297  Row   7 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin 12   rspin 19  enery  1228
 * Step  298  Row   7 Col   4  Direction UP     Input char +  MoveMapChar _  lspin 13   rspin 19  enery  1228
 * Step  299  Row   6 Col   4  Direction UP     Input char .  MoveMapChar _  lspin 13   rspin 19  enery  1228
 * Step  300  Row   5 Col   4  Direction LEFT   Input char +  MoveMapChar _  lspin 14   rspin 19  enery  1228
 * Step  301  Row   5 Col   3  Direction DOWN   Input char /  MoveMapChar _  lspin 15   rspin 19  enery  1228
 * Step  302  Row   6 Col   3  Direction DOWN   Input char \  MoveMapChar v  lspin 15   rspin 19  enery  1228
 * Step  303  Row   7 Col   3  Direction DOWN   Input char +  MoveMapChar >  lspin 15   rspin 19  enery  1228
 * Step  304  Row   8 Col   3  Direction RIGHT  Input char +  MoveMapChar _  lspin 16   rspin 19  enery  1228
 * Step  305  Row   8 Col   4  Direction UP     Input char +  MoveMapChar _  lspin 17   rspin 19  enery  1228
 * Step  306  Row   7 Col   4  Direction UP     Input char +  MoveMapChar ^  lspin 17   rspin 19  enery  1228
 * Step  307  Row   6 Col   4  Direction UP     Input char .  MoveMapChar ^  lspin 17   rspin 19  enery  1228
 * Step  308  Row   5 Col   4  Direction UP     Input char +  MoveMapChar <  lspin 17   rspin 19  enery  1228
 * Step  309  Row   4 Col   4  Direction RIGHT  Input char /  MoveMapChar _  lspin 17   rspin 20  enery  1228
 * Step  310  Row   4 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin 17   rspin 20  enery  1228
 * Step  311  Row   4 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 17   rspin 21  enery  1228
 * Step  312  Row   5 Col   6  Direction LEFT   Input char /  MoveMapChar _  lspin 17   rspin 22  enery  1228
 * Step  313  Row   5 Col   5  Direction DOWN   Input char +  MoveMapChar _  lspin 18   rspin 22  enery  1228
 * Step  314  Row   6 Col   5  Direction DOWN   Input char .  MoveMapChar _  lspin 18   rspin 22  enery  1228
 * Step  315  Row   7 Col   5  Direction LEFT   Input char /  MoveMapChar _  lspin 18   rspin 23  enery  1228
 * Step  316  Row   7 Col   4  Direction LEFT   Input char +  MoveMapChar ^  lspin 18   rspin 23  enery  1228
 * Step  317  Row   7 Col   3  Direction LEFT   Input char +  MoveMapChar v  lspin 18   rspin 23  enery  1228
 * Step  318  Row   7 Col   2  Direction DOWN   Input char +  MoveMapChar _  lspin 19   rspin 23  enery  1228
 * Step  319  Row   8 Col   2  Direction RIGHT  Input char +  MoveMapChar _  lspin 20   rspin 23  enery  1228
 * Step  320  Row   8 Col   3  Direction RIGHT  Input char +  MoveMapChar >  lspin 20   rspin 23  enery  1228
 * Step  321  Row   8 Col   4  Direction RIGHT  Input char +  MoveMapChar ^  lspin 20   rspin 23  enery  1228
 * Step  322  Row   8 Col   5  Direction UP     Input char /  MoveMapChar _  lspin 21   rspin 23  enery  1228
 * Step  323  Row   7 Col   5  Direction UP     Input char /  MoveMapChar <  lspin 21   rspin 23  enery  1228
 * Step  324  Row   6 Col   5  Direction UP     Input char .  MoveMapChar v  lspin 21   rspin 23  enery  1228
 * Step  325  Row   5 Col   5  Direction UP     Input char +  MoveMapChar v  lspin 21   rspin 23  enery  1228
 * Step  326  Row   4 Col   5  Direction UP     Input char .  MoveMapChar >  lspin 21   rspin 23  enery  1228
 * Step  327  Row   3 Col   5  Direction LEFT   Input char \  MoveMapChar _  lspin 22   rspin 23  enery  1228
 * Step  328  Row   3 Col   4  Direction DOWN   Input char +  MoveMapChar _  lspin 23   rspin 23  enery  1228
 * Step  329  Row   4 Col   4  Direction DOWN   Input char /  MoveMapChar >  lspin 23   rspin 23  enery  1228
 * Step  330  Row   5 Col   4  Direction DOWN   Input char +  MoveMapChar ^  lspin 23   rspin 23  enery  1228
 * Step  331  Row   6 Col   4  Direction DOWN   Input char .  MoveMapChar ^  lspin 23   rspin 23  enery  1228
 * Step  332  Row   7 Col   4  Direction DOWN   Input char +  MoveMapChar <  lspin 23   rspin 23  enery  1228
 * Step  333  Row   8 Col   4  Direction DOWN   Input char +  MoveMapChar >  lspin 23   rspin 23  enery  1228
 * Step  334  Row   9 Col   4  Direction RIGHT  Input char \  MoveMapChar _  lspin  1   rspin 23  enery  1228
 * Step  335  Row   9 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin  1   rspin 23  enery  1228
 * Step  336  Row   9 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin  1   rspin  1  enery  1228
 * Step  337  Row   9 Col   6  Direction RIGHT  Input char \  MoveMapChar v  lspin  2   rspin  1  enery  1228
 * Step  338  Row   9 Col   7  Direction DOWN   Input char +  MoveMapChar _  lspin  2   rspin  2  enery  1228
 * Step  339  Row   9 Col   7  Direction RIGHT  Input char +  MoveMapChar v  lspin  3   rspin  2  enery  1228
 * Step  340  Row   9 Col   8  Direction RIGHT  Input char .  MoveMapChar _  lspin  3   rspin  2  enery  1228
 * Step  341  Row   9 Col   9  Direction RIGHT  Input char .  MoveMapChar _  lspin  3   rspin  2  enery  1228
 * 
 * Step  342  Row   9 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin  3   rspin  2  enery  1234
 * Step  343  Row   9 Col   0  Direction UP     Input char /  MoveMapChar _  lspin  4   rspin  2  enery  1234
 * Step  344  Row   8 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin  4   rspin  3  enery  1234
 * Step  345  Row   8 Col   1  Direction DOWN   Input char +  MoveMapChar _  lspin  4   rspin  4  enery  1234
 * Step  346  Row   9 Col   1  Direction LEFT   Input char /  MoveMapChar _  lspin  4   rspin  5  enery  1234
 * Step  347  Row   9 Col   0  Direction LEFT   Input char /  MoveMapChar ^  lspin  4   rspin  5  enery  1234
 * Step  348  Row   9 Col   0  Direction DOWN   Input char /  MoveMapChar <  lspin  5   rspin  5  enery  1234
 * Step  349  Row   9 Col   0  Direction RIGHT  Input char /  MoveMapChar v  lspin  6   rspin  5  enery  1234
 * Step  350  Row   9 Col   1  Direction RIGHT  Input char /  MoveMapChar <  lspin  6   rspin  5  enery  1234
 * Step  351  Row   9 Col   2  Direction DOWN   Input char +  MoveMapChar _  lspin  6   rspin  6  enery  1234
 * Step  352  Row   9 Col   2  Direction RIGHT  Input char +  MoveMapChar v  lspin  7   rspin  6  enery  1234
 * Step  353  Row   9 Col   3  Direction DOWN   Input char \  MoveMapChar _  lspin  7   rspin  7  enery  1234
 * Step  354  Row   9 Col   3  Direction RIGHT  Input char \  MoveMapChar v  lspin  8   rspin  7  enery  1234
 * Step  355  Row   9 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin  8   rspin  8  enery  1234
 * Step  356  Row   9 Col   4  Direction RIGHT  Input char \  MoveMapChar v  lspin  9   rspin  8  enery  1234
 * Step  357  Row   9 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin  9   rspin  8  enery  1234
 * Step  358  Row   9 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin  9   rspin  9  enery  1234
 * Step  359  Row   9 Col   6  Direction RIGHT  Input char \  MoveMapChar v  lspin 10   rspin  9  enery  1234
 * Step  360  Row   9 Col   7  Direction DOWN   Input char +  MoveMapChar _  lspin 10   rspin 10  enery  1234
 * Step  361  Row   9 Col   7  Direction RIGHT  Input char +  MoveMapChar v  lspin 11   rspin 10  enery  1234
 * Step  362  Row   9 Col   8  Direction RIGHT  Input char .  MoveMapChar _  lspin 11   rspin 10  enery  1234
 * Step  363  Row   9 Col   9  Direction RIGHT  Input char .  MoveMapChar _  lspin 11   rspin 10  enery  1234
 * 
 * Step  364  Row   9 Col  -1  Direction RIGHT  Input char _  MoveMapChar _  lspin 11   rspin 10  enery  1344
 * Step  365  Row   9 Col   0  Direction UP     Input char /  MoveMapChar _  lspin 12   rspin 10  enery  1344
 * Step  366  Row   8 Col   0  Direction RIGHT  Input char /  MoveMapChar _  lspin 12   rspin 11  enery  1344
 * Step  367  Row   8 Col   1  Direction DOWN   Input char +  MoveMapChar _  lspin 12   rspin 12  enery  1344
 * Step  368  Row   9 Col   1  Direction LEFT   Input char /  MoveMapChar _  lspin 12   rspin 13  enery  1344
 * Step  369  Row   9 Col   0  Direction LEFT   Input char /  MoveMapChar ^  lspin 12   rspin 13  enery  1344
 * Step  370  Row   9 Col   0  Direction DOWN   Input char /  MoveMapChar <  lspin 13   rspin 13  enery  1344
 * Step  371  Row   9 Col   0  Direction RIGHT  Input char /  MoveMapChar v  lspin 14   rspin 13  enery  1344
 * Step  372  Row   9 Col   1  Direction RIGHT  Input char /  MoveMapChar <  lspin 14   rspin 13  enery  1344
 * Step  373  Row   9 Col   2  Direction DOWN   Input char +  MoveMapChar _  lspin 14   rspin 14  enery  1344
 * Step  374  Row   9 Col   2  Direction RIGHT  Input char +  MoveMapChar v  lspin 15   rspin 14  enery  1344
 * Step  375  Row   9 Col   3  Direction DOWN   Input char \  MoveMapChar _  lspin 15   rspin 15  enery  1344
 * Step  376  Row   9 Col   3  Direction RIGHT  Input char \  MoveMapChar v  lspin 16   rspin 15  enery  1344
 * Step  377  Row   9 Col   4  Direction DOWN   Input char \  MoveMapChar _  lspin 16   rspin 16  enery  1344
 * Step  378  Row   9 Col   4  Direction RIGHT  Input char \  MoveMapChar v  lspin 17   rspin 16  enery  1344
 * Step  379  Row   9 Col   5  Direction RIGHT  Input char .  MoveMapChar _  lspin 17   rspin 16  enery  1344
 * Step  380  Row   9 Col   6  Direction DOWN   Input char \  MoveMapChar _  lspin 17   rspin 17  enery  1344
 * Step  381  Row   9 Col   6  Direction RIGHT  Input char \  MoveMapChar v  lspin 18   rspin 17  enery  1344
 * Step  382  Row   9 Col   7  Direction DOWN   Input char +  MoveMapChar _  lspin 18   rspin 18  enery  1344
 * Step  383  Row   9 Col   7  Direction RIGHT  Input char +  MoveMapChar v  lspin 19   rspin 18  enery  1344
 * Step  384  Row   9 Col   8  Direction RIGHT  Input char .  MoveMapChar _  lspin 19   rspin 18  enery  1344
 * Step  385  Row   9 Col   9  Direction RIGHT  Input char .  MoveMapChar _  lspin 19   rspin 18  enery  1344
 * 
 * --------------------------------------------------------------------------------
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
 * >>v.>>v...     ....>>v...     ....>>v...     ..........     ..........     ..........
 * ..>>v^>>v.     .>>>v^>>v.     .>>>v^>>v.     ..........     ..........     ...>v.....
 * ....>^.v<.     .^<.>^.v<.     .^<.>^.v<.     .v<.......     ..........     ...^v.....
 * .......>v.     >>^.>v.>v.     >>^.>v.>v.     >v^.>v....     ..........     ....v<....
 * ........>>     ^<<<<<<.>>     ^<<<<<<.>>     ^v<<<<<...     ..........     ....v^v...
 * ..........     ..>^.>^...     ..>^.>^...     .v>^.>^...     ..........     ...vv^<...
 * ..........     ..........     ..........     v<........     ..........     .>>vv.....
 * ..........     ..........     ..........     v.........     ..........     v^.vv.....
 * ..........     ..........     ..........     v>v.......     >v........     v^.>v.....
 * ..........     ..........     ..........     >>>>>>>>>>     >>>>>>>>>>     >^..>>>>>>
 * 
 * ..........     ..........     ..........     ..........     ..........     ..........
 * ..........     ..........     ..........     ..........     ..........     ..........
 * ..........     ..........     ..........     ..........     ..........     ..........
 * ..........     ....v<....     ..........     ..........     ..........     ..........
 * ..........     ....v^v...     ..........     ..........     ..........     ..........
 * ..........     ...vv^<...     ..........     ..........     ..........     ..........
 * ..........     .>>vv^....     ..........     ..........     ..........     ..........
 * ..........     v^v<v^....     ..........     ..........     ..........     ..........
 * >v...v<<..     v^>>v^....     >v........     >v........     ..........     ..........
 * >>>>>>>>>>     >^..>>>>>>     >>>>>>>>>>     >>>>>>>>>>     ..........     ..........
 * 
 * step_count 385
 * 
 * Energy Level 1686
 * 
 * 
 * 
 * --------------------------------------------------------------------------------
 * 
 * step_count 17619
 * 
 * Energy Level 2052
 * 
 * 
 * 
 * 10^{15} \bmod 94905947 = \boxed{47665591}
 * Ergebnis: 47.665.591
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

  private static Properties   map_grid                     = null;

  private static int          grid_height                  = -1;

  private static int          grid_width                   = -1;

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

    calculate01( test_input, -1, true );

    test_input.clear();

    //calculate01( getListProd(), 100_000, false );

    System.exit( 0 );
  }

  private static void calculate01( List< String > pListInput, int pDefaultMaxSteps, boolean pKnzDebug )
  {
    wl( "" );
    wl( "--------------------------------------------------------------------------------" );

    /*
     * *******************************************************************************************************
     * Create the map from input  
     * *******************************************************************************************************
     */

    map_grid = new Properties();

    /*
     * Set the map height to the size of the stored map lines
     */
    grid_height = pListInput.size();

    /*
     * Set the map width to the length of the first map line
     */
    grid_width = pListInput.get( 0 ).length();

    int cur_row = 0;

    /*
     * Loop over all input map lines 
     */
    for ( String cur_line : pListInput )
    {
      /*
       * Loop over all characters for the current map line
       */
      for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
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

    var snow_flake_1 = new SnowFlake( grid_height, grid_width );

    int max_step_count = pDefaultMaxSteps > 10 ? pDefaultMaxSteps : 30_000;

    int count_exit_box = 0;
    int step_count = 0;

    for ( step_count = 0; step_count < max_step_count; step_count++ )
    {
      count_exit_box += snow_flake_1.doMove( false );

      if ( count_exit_box == 10 ) break;
    }

    /*
     * *******************************************************************************************************
     * Part 2  
     * *******************************************************************************************************
     */

    boolean knz_do_part_2 = true;

    if ( knz_do_part_2 )
    {
      /*
       * Create a second snow flake
       */
      var snow_flake_2 = new SnowFlake( grid_height, grid_width );

      /*
       * Do all moves for all input rows, all 23 lspin's and all 23 rspin's.
       * The result is a list for every combination of input values, with 
       * the according result values.
       * 
       * Calculate all Entry-Rows.
       */
      snow_flake_2.doMoveAllRowsAndSpins();

      /*
       * Just for debug-purposes, create a sortet list
       */
      var list_data_points = snow_flake_2.getListDataPoints();

      list_data_points.sort( Comparator.comparing( DataPoint::getEnterHashMapKey ) );

      for ( DataPoint cur_dp : list_data_points )
      {
        wl( cur_dp.toString() );
      }

      /*
       * Traverse the Map only with the information from the DataPoint-Hashmap
       */
      var energy_level_2 = snow_flake_2.doMoveFromDataPointHashMapc( ( 37 * 10 ) + 3, 0, 1, 1, false );

      wl( "" );
      wl( "count x         " + list_data_points.size() );
      wl( "energy_level_2  " + energy_level_2 );
      wl( "" );
      wl( snow_flake_1.getStringDataPoints() );
      wl( "" );

      
      
      /*
       * 
       * 
BB + Iteration    1   Energy Level      0   Datapoint Step     25  Leave Count    26  | Enter Row   0  L  1  R  1 | Leave Row   4  L 10  R 10 | Energy     0 +   100 =   100 
BB + Iteration    2   Energy Level    100   Datapoint Step     47  Leave Count  2555  | Enter Row   4  L 10  R 10 | Leave Row   4  L  2  R  2 | Energy     0 +     4 =     4 
BB + Iteration    3   Energy Level    104   Datapoint Step     47  Leave Count  2355  | Enter Row   4  L  2  R  2 | Leave Row   4  L 17  R 17 | Energy     0 +   289 =   289 
BB + Iteration    4   Energy Level    393   Datapoint Step     59  Leave Count  2730  | Enter Row   4  L 17  R 17 | Leave Row   9  L 15  R 11 | Energy     0 +   165 =   165 
BB + Iteration    5   Energy Level    558   Datapoint Step     22  Leave Count  5556  | Enter Row   9  L 15  R 11 | Leave Row   9  L 23  R 19 | Energy     0 +   437 =   437 
BB + Iteration    6   Energy Level    995   Datapoint Step     54  Leave Count  5756  | Enter Row   9  L 23  R 19 | Leave Row   9  L 17  R  9 | Energy     0 +   153 =   153 
BB + Iteration    7   Energy Level   1148   Datapoint Step     28  Leave Count  5602  | Enter Row   9  L 17  R  9 | Leave Row   9  L  5  R 16 | Energy     0 +    80 =    80 
BB + Iteration    8   Energy Level   1228   Datapoint Step     60  Leave Count  5321  | Enter Row   9  L  5  R 16 | Leave Row   9  L  3  R  2 | Energy     0 +     6 =     6 
BB + Iteration    9   Energy Level   1234   Datapoint Step     22  Leave Count  5259  | Enter Row   9  L  3  R  2 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
BB + Iteration   10   Energy Level   1344   Datapoint Step     22  Leave Count  5459  | Enter Row   9  L 11  R 10 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
BB + Iteration   11   Energy Level   1686   Datapoint Step     22  Leave Count  5659  | Enter Row   9  L 19  R 18 | Leave Row   9  L  4  R  3 | Energy     0 +    12 =    12 
BB + Iteration   12   Energy Level   1698   Datapoint Step     22  Leave Count  5284  | Enter Row   9  L  4  R  3 | Leave Row   9  L 12  R 11 | Energy     0 +   132 =   132 
BB + Iteration   13   Energy Level   1830   Datapoint Step     22  Leave Count  5484  | Enter Row   9  L 12  R 11 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
BB + Iteration   14   Energy Level   2210   Datapoint Step     22  Leave Count  5684  | Enter Row   9  L 20  R 19 | Leave Row   9  L  5  R  4 | Energy     0 +    20 =    20 
BB + Iteration   15   Energy Level   2230   Datapoint Step     22  Leave Count  5309  | Enter Row   9  L  5  R  4 | Leave Row   9  L 13  R 12 | Energy     0 +   156 =   156 
BB + Iteration   16   Energy Level   2386   Datapoint Step     22  Leave Count  5509  | Enter Row   9  L 13  R 12 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
BB + Iteration   17   Energy Level   2806   Datapoint Step     29  Leave Count  5709  | Enter Row   9  L 21  R 20 | Leave Row   9  L  9  R  4 | Energy     0 +    36 =    36 
BB + Iteration   18   Energy Level   2842   Datapoint Step     22  Leave Count  5405  | Enter Row   9  L  9  R  4 | Leave Row   9  L 17  R 12 | Energy     0 +   204 =   204 
BB + Iteration   19   Energy Level   3046   Datapoint Step     28  Leave Count  5605  | Enter Row   9  L 17  R 12 | Leave Row   9  L  5  R 19 | Energy     0 +    95 =    95 
BB + Iteration   20   Energy Level   3141   Datapoint Step     54  Leave Count  5324  | Enter Row   9  L  5  R 19 | Leave Row   9  L 22  R  9 | Energy     0 +   198 =   198 
BB + Iteration   21   Energy Level   3339   Datapoint Step     35  Leave Count  5722  | Enter Row   9  L 22  R  9 | Leave Row   9  L 13  R 15 | Energy     0 +   195 =   195 
BB + Iteration   22   Energy Level   3534   Datapoint Step     44  Leave Count  5512  | Enter Row   9  L 13  R 15 | Leave Row   9  L  6  R 23 | Energy     0 +   138 =   138 
BB + Iteration   23   Energy Level   3672   Datapoint Step     22  Leave Count  5352  | Enter Row   9  L  6  R 23 | Leave Row   9  L 14  R  8 | Energy     0 +   112 =   112 
BB + Iteration   24   Energy Level   3784   Datapoint Step     22  Leave Count  5529  | Enter Row   9  L 14  R  8 | Leave Row   9  L 22  R 16 | Energy     0 +   352 =   352 
BB + Iteration   25   Energy Level   4136   Datapoint Step     35  Leave Count  5729  | Enter Row   9  L 22  R 16 | Leave Row   9  L 13  R 22 | Energy     0 +   286 =   286 
BB + Iteration   26   Energy Level   4422   Datapoint Step     48  Leave Count  5519  | Enter Row   9  L 13  R 22 | Leave Row   9  L  6  R 11 | Energy     0 +    66 =    66 
BB + Iteration   27   Energy Level   4488   Datapoint Step     51  Leave Count  5340  | Enter Row   9  L  6  R 11 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
BB + Iteration   28   Energy Level   4511   Datapoint Step     33  Leave Count  1706  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
BB + Iteration   29   Energy Level   4643   Datapoint Step     33  Leave Count  1429  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
BB + Iteration   30   Energy Level   5149   Datapoint Step     33  Leave Count  1704  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
BB + Iteration   31   Energy Level   5259   Datapoint Step     33  Leave Count  1404  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
BB + Iteration   32   Energy Level   5721   Datapoint Step     38  Leave Count  1679  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
BB + Iteration   33   Energy Level   5811   Datapoint Step     33  Leave Count  1312  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
BB + Iteration   34   Energy Level   5862   Datapoint Step     84  Leave Count  1564  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
BB + Iteration   35   Energy Level   6093   Datapoint Step     35  Leave Count  5700  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
BB + Iteration   36   Energy Level   6297   Datapoint Step     60  Leave Count  5490  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
BB + Iteration   37   Energy Level   6369   Datapoint Step     58  Leave Count  5386  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 

datapoint before Step     33  Leave Count  1706  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 

Stop Breakpoint "Row    2 L 23 R  1"  Iteration from 4511 to 37  Energy Level 6392 0 energy_gain 1881

count x         5760
energy_level_2  1881

Step     25  Leave Count     1  | Enter Row   0  L  1  R  1 | Leave Row   4  L 10  R 10 | Energy     0 +   100 =   100 
Step     72  Leave Count     2  | Enter Row   4  L 10  R 10 | Leave Row   4  L  2  R  2 | Energy   100 +     4 =   104 
Step    119  Leave Count     3  | Enter Row   4  L  2  R  2 | Leave Row   4  L 17  R 17 | Energy   104 +   289 =   393 
Step    178  Leave Count     4  | Enter Row   4  L 17  R 17 | Leave Row   9  L 15  R 11 | Energy   393 +   165 =   558 
Step    200  Leave Count     5  | Enter Row   9  L 15  R 11 | Leave Row   9  L 23  R 19 | Energy   558 +   437 =   995 
Step    254  Leave Count     6  | Enter Row   9  L 23  R 19 | Leave Row   9  L 17  R  9 | Energy   995 +   153 =  1148 
Step    282  Leave Count     7  | Enter Row   9  L 17  R  9 | Leave Row   9  L  5  R 16 | Energy  1148 +    80 =  1228 
Step    342  Leave Count     8  | Enter Row   9  L  5  R 16 | Leave Row   9  L  3  R  2 | Energy  1228 +     6 =  1234 
Step    364  Leave Count     9  | Enter Row   9  L  3  R  2 | Leave Row   9  L 11  R 10 | Energy  1234 +   110 =  1344 
Step    386  Leave Count    10  | Enter Row   9  L 11  R 10 | Leave Row   9  L 19  R 18 | Energy  1344 +   342 =  1686 
       * 
       * 
       * 
       * 
       * 
       * 
       * 
       * 
t 57588  | Enter Row  99  L 23  R 11 | Leave Row  99  L  4  R 21 | Energy     0 +    84 =    84 
Step    785  Leave Count 57589  | Enter Row  99  L 23  R 12 | Leave Row  99  L 14  R  1 | Energy     0 +    14 =    14 
Step    949  Leave Count 57590  | Enter Row  99  L 23  R 13 | Leave Row   0  L 15  R 20 | Energy     0 +   300 =   300 
Step   1962  Leave Count 57591  | Enter Row  99  L 23  R 14 | Leave Row  29  L  2  R 11 | Energy     0 +    22 =    22 
Step   1089  Leave Count 57592  | Enter Row  99  L 23  R 15 | Leave Row  99  L  6  R 15 | Energy     0 +    90 =    90 
Step   1028  Leave Count 57593  | Enter Row  99  L 23  R 16 | Leave Row   0  L 21  R 15 | Energy     0 +   315 =   315 
Step    684  Leave Count 57594  | Enter Row  99  L 23  R 17 | Leave Row  96  L  2  R  2 | Energy     0 +     4 =     4 
Step   1115  Leave Count 57595  | Enter Row  99  L 23  R 18 | Leave Row  99  L  9  R 18 | Energy     0 +   162 =   162 
Step   1049  Leave Count 57596  | Enter Row  99  L 23  R 19 | Leave Row  99  L  9  R 14 | Energy     0 +   126 =   126 
Step    546  Leave Count 57597  | Enter Row  99  L 23  R 20 | Leave Row  96  L  3  R  3 | Energy     0 +     9 =     9 
Step    764  Leave Count 57598  | Enter Row  99  L 23  R 21 | Leave Row  99  L 23  R 15 | Energy     0 +   345 =   345 
Step   1953  Leave Count 57599  | Enter Row  99  L 23  R 22 | Leave Row   0  L 19  R  1 | Energy     0 +    19 =    19 
Step    934  Leave Count 57600  | Enter Row  99  L 23  R 23 | Leave Row  99  L 12  R 21 | Energy     0 +   252 =   252 
BB + Iteration    1   Energy Level      0   Datapoint Step    676  Leave Count    26  | Enter Row   0  L  1  R  1 | Leave Row  44  L 15  R 15 | Energy     0 +   225 =   225 
BB + Iteration    2   Energy Level    225   Datapoint Step   1241  Leave Count 25720  | Enter Row  44  L 15  R 15 | Leave Row  34  L  7  R  7 | Energy     0 +    49 =    49 
BB + Iteration    3   Energy Level    274   Datapoint Step   1154  Leave Count 19760  | Enter Row  34  L  7  R  7 | Leave Row   0  L 11  R 16 | Energy     0 +   176 =   176 
BB + Iteration    4   Energy Level    450   Datapoint Step    818  Leave Count   281  | Enter Row   0  L 11  R 16 | Leave Row   0  L 17  R 15 | Energy     0 +   255 =   255 
BB + Iteration    5   Energy Level    705   Datapoint Step   1189  Leave Count   424  | Enter Row   0  L 17  R 15 | Leave Row  12  L 11  R  9 | Energy     0 +    99 =    99 
BB + Iteration    6   Energy Level    804   Datapoint Step   1607  Leave Count  7186  | Enter Row  12  L 11  R  9 | Leave Row   0  L 18  R  5 | Energy     0 +    90 =    90 
BB + Iteration    7   Energy Level    894   Datapoint Step    959  Leave Count   438  | Enter Row   0  L 18  R  5 | Leave Row   0  L 10  R 16 | Energy     0 +   160 =   160 
BB + Iteration    8   Energy Level   1054   Datapoint Step   2929  Leave Count   257  | Enter Row   0  L 10  R 16 | Leave Row  78  L 23  R 22 | Energy     0 +   506 =   506 
BB + Iteration    9   Energy Level   1560   Datapoint Step    899  Leave Count 45503  | Enter Row  78  L 23  R 22 | Leave Row  99  L 16  R  3 | Energy     0 +    48 =    48 
BB + Iteration   10   Energy Level   1608   Datapoint Step    858  Leave Count 57412  | Enter Row  99  L 16  R  3 | Leave Row  85  L 23  R 23 | Energy     0 +   529 =   529 
BB + Iteration   11   Energy Level   2137   Datapoint Step    950  Leave Count 49536  | Enter Row  85  L 23  R 23 | Leave Row  99  L  6  R 16 | Energy     0 +    96 =    96 
BB + Iteration   12   Energy Level   2233   Datapoint Step   2206  Leave Count 57185  | Enter Row  99  L  6  R 16 | Leave Row   0  L 19  R  5 | Energy     0 +    95 =    95 
BB + Iteration   13   Energy Level   2328   Datapoint Step    846  Leave Count   462  | Enter Row   0  L 19  R  5 | Leave Row   0  L  7  R 13 | Energy     0 +    91 =    91 
BB + Iteration   14   Energy Level   2419   Datapoint Step   2425  Leave Count   182  | Enter Row   0  L  7  R 13 | Leave Row  99  L 17  R  3 | Energy     0 +    51 =    51 
BB + Iteration   15   Energy Level   2470   Datapoint Step   2873  Leave Count 57436  | Enter Row  99  L 17  R  3 | Leave Row  99  L 20  R  7 | Energy     0 +   140 =   140 
BB + Iteration   16   Energy Level   2610   Datapoint Step   1172  Leave Count 57512  | Enter Row  99  L 20  R  7 | Leave Row  99  L  4  R 13 | Energy     0 +    52 =    52 
BB + Iteration   17   Energy Level   2662   Datapoint Step   2564  Leave Count 57134  | Enter Row  99  L  4  R 13 | Leave Row  99  L 20  R  7 | Energy     0 +   140 =   140 

datapoint before Step   1172  Leave Count 57512  | Enter Row  99  L 20  R  7 | Leave Row  99  L  4  R 13 | Energy     0 +    52 =    52 

Stop Breakpoint "Row   99 L 20 R  7"  Iteration from 2610 to 17  Energy Level 2802 0 energy_gain 192

count x         57600
energy_level_2  192

Step    676  Leave Count     1  | Enter Row   0  L  1  R  1 | Leave Row  44  L 15  R 15 | Energy     0 +   225 =   225 
Step   1917  Leave Count     2  | Enter Row  44  L 15  R 15 | Leave Row  34  L  7  R  7 | Energy   225 +    49 =   274 
Step   3071  Leave Count     3  | Enter Row  34  L  7  R  7 | Leave Row   0  L 11  R 16 | Energy   274 +   176 =   450 
Step   3889  Leave Count     4  | Enter Row   0  L 11  R 16 | Leave Row   0  L 17  R 15 | Energy   450 +   255 =   705 
Step   5078  Leave Count     5  | Enter Row   0  L 17  R 15 | Leave Row  12  L 11  R  9 | Energy   705 +    99 =   804 
Step   6685  Leave Count     6  | Enter Row  12  L 11  R  9 | Leave Row   0  L 18  R  5 | Energy   804 +    90 =   894 
Step   7644  Leave Count     7  | Enter Row   0  L 18  R  5 | Leave Row   0  L 10  R 16 | Energy   894 +   160 =  1054 
Step  10573  Leave Count     8  | Enter Row   0  L 10  R 16 | Leave Row  78  L 23  R 22 | Energy  1054 +   506 =  1560 
Step  11472  Leave Count     9  | Enter Row  78  L 23  R 22 | Leave Row  99  L 16  R  3 | Energy  1560 +    48 =  1608 
Step  12330  Leave Count    10  | Enter Row  99  L 16  R  3 | Leave Row  85  L 23  R 23 | Energy  1608 +   529 =  2137 



step_count 12329
       * 
       * 
       * 
       * 
       * 
       */
    }

    /*
     * *******************************************************************************************************
     * Debug output for part 1  
     * *******************************************************************************************************
     */

    if ( ( knz_do_part_2 == false ) && ( pKnzDebug ) )
    {
      wl( "" );
      wl( snow_flake_1.getStringDataPoints() );
      wl( "" );
      wl( "step_count " + step_count );
      wl( "" );
      wl( snow_flake_1.getStringMoveMaps( 0, 5 ) );

      if ( count_exit_box > 5 )
      {
        wl( "" );
        wl( snow_flake_1.getStringMoveMaps( 6, 11 ) );
      }
    }

    wl( "" );
    wl( "step_count " + step_count );
    wl( "" );
    wl( "Energy Level " + snow_flake_1.getEnergyLevel() );
    wl( "" );
  }

  private static void setInputMapChar( int pMap, int pRow, int pCol, char pChar )
  {
    map_grid.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getInputMapChar( int pMap, int pRow, int pCol )
  {
    return map_grid.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
  }

  private static String getStringInputMap( int pMapNr )
  {
    if ( grid_height == -1 ) return "Map not generated";

    var debug_map = new StringBuilder();

    for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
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

      index_upper_half_end = ( grid_height - 1 ) / 2;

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
      if ( move_direction == Direction.LEFT )
      {
        move_direction = Direction.DOWN;
      }
      else if ( move_direction == Direction.RIGHT )
      {
        move_direction = Direction.UP;
      }
      else if ( move_direction == Direction.DOWN )
      {
        move_direction = Direction.RIGHT;
      }
      else if ( move_direction == Direction.UP )
      {
        move_direction = Direction.LEFT;
      }

      cur_l_spin = ( cur_l_spin % 23 ) + 1;
    }

    private void turnRight()
    {
      if ( move_direction == Direction.LEFT )
      {
        move_direction = Direction.UP;
      }
      else if ( move_direction == Direction.RIGHT )
      {
        move_direction = Direction.DOWN;
      }
      else if ( move_direction == Direction.DOWN )
      {
        move_direction = Direction.LEFT;
      }
      else if ( move_direction == Direction.UP )
      {
        move_direction = Direction.RIGHT;
      }

      cur_r_spin = ( cur_r_spin % 23 ) + 1;
    }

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

      for ( int cur_start_row = 0; cur_start_row < grid_height; cur_start_row++ )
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

    public int doMoveFromDataPointHashMapc( int pIterationCount, int pStartRow, int pStartLSpin, int pStartRSpin, boolean pKnzResetDataPoints )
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

      String data_point_start_key_hashmap = data_point_key_hashmap;

      var hash_map_prop = new Properties();

      hash_map_prop.setProperty( data_point_key_hashmap, "0" );

      String key_iteration = null;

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
           * Get the next hashmap key from the datapoint.
           * The next key consist of the leave values from the current data point.
           */
          data_point_key_hashmap = data_point_inst.getLeaveHashMapKey();

          if ( key_iteration != null )
          {
            if ( data_point_key_hashmap.equals( key_iteration ) )
            {
              wl( "Stop Breakpoint \"" + data_point_key_hashmap + "\"  " + iteration_nr + "  Energy Level " + my_energy_level );
            }
          }
          else
          {
            /*
             * Get the periodic infromation
             * 
             * The leave hashmap key is the input for the next line input.
             * If there is a datapoint, which leaves with a previous input configuration, the periode is found
             * 
             * The variable "data_point_key_hashmap" is the LEAVE key from the current datapoint.
             */
            var periodic_key_stored_energy_level = hash_map_prop.get( data_point_key_hashmap );

            if ( periodic_key_stored_energy_level != null )
            {
              int energy_level_old = Integer.parseInt( "" + periodic_key_stored_energy_level );
              
              var data_point_inst_before = getFromKeyHashMap( data_point_key_hashmap );
              
              var energy_gain = my_energy_level - energy_level_old;


              wl( "" );
              wl( "datapoint before " + data_point_inst_before.toString() );
              wl( "" );
              wl( "Stop Breakpoint \"" + data_point_key_hashmap + "\"  Iteration from " + periodic_key_stored_energy_level + " to " + iteration_nr + "  Energy Level " + my_energy_level + " " + data_point_inst_before.energyLevelOld + " energy_gain " + energy_gain );

              key_iteration = data_point_key_hashmap;

              /*
               * Restore the only prop for the periodic key.
               * (otherwise, every datapoint would be found, 
               *  we are only interested in the periodic one)
               */
              hash_map_prop.setProperty( data_point_key_hashmap, "" + periodic_key_stored_energy_level );
              
              return energy_gain;
              
              
              
            }
            else
            {
              hash_map_prop.setProperty( data_point_key_hashmap, "" + my_energy_level );
            }

          }

        }
      }

      return my_energy_level;
    }

    public int doMoveFromDataPointHashMap( int pIterationCount, int pStartRow, int pStartLSpin, int pStartRSpin, boolean pKnzResetDataPoints )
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
          wl( String.format( "- Iteration %4d   Energy Level %6d   Datapoint %s missing", iteration_nr, my_energy_level, data_point_key_hashmap ) );

          doMoveRowX( my_row, my_lspin, my_rspin );
        }
        else
        {
          wl( String.format( "+ Iteration %4d   Energy Level %6d   Datapoint %s", iteration_nr, my_energy_level, data_point_inst.toString() ) );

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
           * Get the next hashmap key from the datapoint.
           * The next key consist of the leave values from the current data point.
           */
          data_point_key_hashmap = data_point_inst.getLeaveHashMapKey();
        }
      }

      return my_energy_level;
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
          if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_LEFT )
          {
            turnLeft();
          }
          else if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_RIGHT )
          {
            turnRight();
          }
        }
        else if ( move_direction == Direction.LEFT )
        {
          if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_LEFT )
          {
            turnLeft();
          }
          else if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_RIGHT )
          {
            turnRight();
          }
        }
        else if ( move_direction == Direction.UP )
        {
          if ( cur_map_char == CHAR_MIRROR_UP_TURN_LEFT )
          {
            turnLeft();
          }
          else if ( cur_map_char == CHAR_MIRROR_UP_TURN_RIGHT )
          {
            turnRight();
          }
        }
        else if ( move_direction == Direction.DOWN )
        {
          if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_LEFT )
          {
            turnLeft();
          }
          else if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_RIGHT )
          {
            turnRight();
          }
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
      if ( grid_height == -1 ) return "Map not generated";

      var debug_map = new StringBuilder();

      for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
      {
        for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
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
        String cur_map_str = getStringMoveMap( cur_map_nr );

        if ( cur_map_nr == pMapNrFrom )
        {
          str_result = cur_map_str;
        }
        else
        {
          str_result = combineStrings( str_result, cur_map_str );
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

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__infi_challenge_input.txt";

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
/*
 * 
 * + Iteration    1   Energy Level      0   Datapoint Step     25  Leave Count   251  | Enter Row   0  L  1  R  1 | Leave Row   4  L 10  R 10 | Energy     0 +   100 =   100 
 * + Iteration    2   Energy Level    100   Datapoint Step     47  Leave Count  2505  | Enter Row   4  L 10  R 10 | Leave Row   4  L  2  R  2 | Energy     0 +     4 =     4 
 * + Iteration    3   Energy Level    104   Datapoint Step     47  Leave Count   505  | Enter Row   4  L  2  R  2 | Leave Row   4  L 17  R 17 | Energy     0 +   289 =   289 
 * + Iteration    4   Energy Level    393   Datapoint Step     59  Leave Count  4255  | Enter Row   4  L 17  R 17 | Leave Row   9  L 15  R 11 | Energy     0 +   165 =   165 
 * + Iteration    5   Energy Level    558   Datapoint Step     22  Leave Count  3720  | Enter Row   9  L 15  R 11 | Leave Row   9  L 23  R 19 | Energy     0 +   437 =   437 
 * + Iteration    6   Energy Level    995   Datapoint Step     54  Leave Count  5720  | Enter Row   9  L 23  R 19 | Leave Row   9  L 17  R  9 | Energy     0 +   153 =   153 
 * + Iteration    7   Energy Level   1148   Datapoint Step     28  Leave Count  4180  | Enter Row   9  L 17  R  9 | Leave Row   9  L  5  R 16 | Energy     0 +    80 =    80 
 * + Iteration    8   Energy Level   1228   Datapoint Step     60  Leave Count  1370  | Enter Row   9  L  5  R 16 | Leave Row   9  L  3  R  2 | Energy     0 +     6 =     6 
 * + Iteration    9   Energy Level   1234   Datapoint Step     22  Leave Count   750  | Enter Row   9  L  3  R  2 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
 * + Iteration   10   Energy Level   1344   Datapoint Step     22  Leave Count  2750  | Enter Row   9  L 11  R 10 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
 * + Iteration   11   Energy Level   1686   Datapoint Step     22  Leave Count  4750  | Enter Row   9  L 19  R 18 | Leave Row   9  L  4  R  3 | Energy     0 +    12 =    12
 *  
 * + Iteration   12   Energy Level   1698   Datapoint Step     22  Leave Count  1000  | Enter Row   9  L  4  R  3 | Leave Row   9  L 12  R 11 | Energy     0 +   132 =   132 
 * + Iteration   13   Energy Level   1830   Datapoint Step     22  Leave Count  3000  | Enter Row   9  L 12  R 11 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
 * + Iteration   14   Energy Level   2210   Datapoint Step     22  Leave Count  5000  | Enter Row   9  L 20  R 19 | Leave Row   9  L  5  R  4 | Energy     0 +    20 =    20 
 * + Iteration   15   Energy Level   2230   Datapoint Step     22  Leave Count  1250  | Enter Row   9  L  5  R  4 | Leave Row   9  L 13  R 12 | Energy     0 +   156 =   156 
 * + Iteration   16   Energy Level   2386   Datapoint Step     22  Leave Count  3250  | Enter Row   9  L 13  R 12 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
 * + Iteration   17   Energy Level   2806   Datapoint Step     29  Leave Count  5250  | Enter Row   9  L 21  R 20 | Leave Row   9  L  9  R  4 | Energy     0 +    36 =    36 
 * + Iteration   18   Energy Level   2842   Datapoint Step     22  Leave Count  2210  | Enter Row   9  L  9  R  4 | Leave Row   9  L 17  R 12 | Energy     0 +   204 =   204 
 * + Iteration   19   Energy Level   3046   Datapoint Step     28  Leave Count  4210  | Enter Row   9  L 17  R 12 | Leave Row   9  L  5  R 19 | Energy     0 +    95 =    95 
 * + Iteration   20   Energy Level   3141   Datapoint Step     54  Leave Count  1400  | Enter Row   9  L  5  R 19 | Leave Row   9  L 22  R  9 | Energy     0 +   198 =   198 
 * + Iteration   21   Energy Level   3339   Datapoint Step     35  Leave Count  5380  | Enter Row   9  L 22  R  9 | Leave Row   9  L 13  R 15 | Energy     0 +   195 =   195 
 * + Iteration   22   Energy Level   3534   Datapoint Step     44  Leave Count  3280  | Enter Row   9  L 13  R 15 | Leave Row   9  L  6  R 23 | Energy     0 +   138 =   138 
 * + Iteration   23   Energy Level   3672   Datapoint Step     22  Leave Count  1680  | Enter Row   9  L  6  R 23 | Leave Row   9  L 14  R  8 | Energy     0 +   112 =   112 
 * + Iteration   24   Energy Level   3784   Datapoint Step     22  Leave Count  3450  | Enter Row   9  L 14  R  8 | Leave Row   9  L 22  R 16 | Energy     0 +   352 =   352 
 * + Iteration   25   Energy Level   4136   Datapoint Step     35  Leave Count  5450  | Enter Row   9  L 22  R 16 | Leave Row   9  L 13  R 22 | Energy     0 +   286 =   286 
 * + Iteration   26   Energy Level   4422   Datapoint Step     48  Leave Count  3350  | Enter Row   9  L 13  R 22 | Leave Row   9  L  6  R 11 | Energy     0 +    66 =    66 
 * + Iteration   27   Energy Level   4488   Datapoint Step     51  Leave Count  1560  | Enter Row   9  L  6  R 11 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * + Iteration   28   Energy Level   4511   Datapoint Step     33  Leave Count  5533  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * + Iteration   29   Energy Level   4643   Datapoint Step     33  Leave Count  2763  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * + Iteration   30   Energy Level   5149   Datapoint Step     33  Leave Count  5513  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * + Iteration   31   Energy Level   5259   Datapoint Step     33  Leave Count  2513  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * + Iteration   32   Energy Level   5721   Datapoint Step     38  Leave Count  5263  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * + Iteration   33   Energy Level   5811   Datapoint Step     33  Leave Count  1593  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * + Iteration   34   Energy Level   5862   Datapoint Step     84  Leave Count  4113  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * + Iteration   35   Energy Level   6093   Datapoint Step     35  Leave Count  5160  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * + Iteration   36   Energy Level   6297   Datapoint Step     60  Leave Count  3060  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * + Iteration   37   Energy Level   6369   Datapoint Step     58  Leave Count  2020  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * + Iteration   38   Energy Level   6392   Datapoint Step     33  Leave Count  5533  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * + Iteration   39   Energy Level   6524   Datapoint Step     33  Leave Count  2763  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * + Iteration   40   Energy Level   7030   Datapoint Step     33  Leave Count  5513  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * + Iteration   41   Energy Level   7140   Datapoint Step     33  Leave Count  2513  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * + Iteration   42   Energy Level   7602   Datapoint Step     38  Leave Count  5263  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * + Iteration   43   Energy Level   7692   Datapoint Step     33  Leave Count  1593  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * + Iteration   44   Energy Level   7743   Datapoint Step     84  Leave Count  4113  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * + Iteration   45   Energy Level   7974   Datapoint Step     35  Leave Count  5160  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * + Iteration   46   Energy Level   8178   Datapoint Step     60  Leave Count  3060  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * + Iteration   47   Energy Level   8250   Datapoint Step     58  Leave Count  2020  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * + Iteration   48   Energy Level   8273   Datapoint Step     33  Leave Count  5533  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * + Iteration   49   Energy Level   8405   Datapoint Step     33  Leave Count  2763  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * + Iteration   50   Energy Level   8911   Datapoint Step     33  Leave Count  5513  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * + Iteration   51   Energy Level   9021   Datapoint Step     33  Leave Count  2513  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * + Iteration   52   Energy Level   9483   Datapoint Step     38  Leave Count  5263  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * + Iteration   53   Energy Level   9573   Datapoint Step     33  Leave Count  1593  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * + Iteration   54   Energy Level   9624   Datapoint Step     84  Leave Count  4113  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * + Iteration   55   Energy Level   9855   Datapoint Step     35  Leave Count  5160  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * + Iteration   56   Energy Level  10059   Datapoint Step     60  Leave Count  3060  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * + Iteration   57   Energy Level  10131   Datapoint Step     58  Leave Count  2020  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * + Iteration   58   Energy Level  10154   Datapoint Step     33  Leave Count  5533  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * + Iteration   59   Energy Level  10286   Datapoint Step     33  Leave Count  2763  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * + Iteration   60   Energy Level  10792   Datapoint Step     33  Leave Count  5513  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * + Iteration   61   Energy Level  10902   Datapoint Step     33  Leave Count  2513  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * + Iteration   62   Energy Level  11364   Datapoint Step     38  Leave Count  5263  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * + Iteration   63   Energy Level  11454   Datapoint Step     33  Leave Count  1593  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * + Iteration   64   Energy Level  11505   Datapoint Step     84  Leave Count  4113  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * + Iteration   65   Energy Level  11736   Datapoint Step     35  Leave Count  5160  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * + Iteration   66   Energy Level  11940   Datapoint Step     60  Leave Count  3060  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * + Iteration   67   Energy Level  12012   Datapoint Step     58  Leave Count  2020  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * + Iteration   68   Energy Level  12035   Datapoint Step     33  Leave Count  5533  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * + Iteration   69   Energy Level  12167   Datapoint Step     33  Leave Count  2763  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * + Iteration   70   Energy Level  12673   Datapoint Step     33  Leave Count  5513  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * + Iteration   71   Energy Level  12783   Datapoint Step     33  Leave Count  2513  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * + Iteration   72   Energy Level  13245   Datapoint Step     38  Leave Count  5263  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * + Iteration   73   Energy Level  13335   Datapoint Step     33  Leave Count  1593  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * + Iteration   74   Energy Level  13386   Datapoint Step     84  Leave Count  4113  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * + Iteration   75   Energy Level  13617   Datapoint Step     35  Leave Count  5160  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * + Iteration   76   Energy Level  13821   Datapoint Step     60  Leave Count  3060  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * + Iteration   77   Energy Level  13893   Datapoint Step     58  Leave Count  2020  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * + Iteration   78   Energy Level  13916   Datapoint Step     33  Leave Count  5533  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * + Iteration   79   Energy Level  14048   Datapoint Step     33  Leave Count  2763  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * + Iteration   80   Energy Level  14554   Datapoint Step     33  Leave Count  5513  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * + Iteration   81   Energy Level  14664   Datapoint Step     33  Leave Count  2513  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * + Iteration   82   Energy Level  15126   Datapoint Step     38  Leave Count  5263  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * + Iteration   83   Energy Level  15216   Datapoint Step     33  Leave Count  1593  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * + Iteration   84   Energy Level  15267   Datapoint Step     84  Leave Count  4113  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * + Iteration   85   Energy Level  15498   Datapoint Step     35  Leave Count  5160  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * + Iteration   86   Energy Level  15702   Datapoint Step     60  Leave Count  3060  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * + Iteration   87   Energy Level  15774   Datapoint Step     58  Leave Count  2020  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * + Iteration   88   Energy Level  15797   Datapoint Step     33  Leave Count  5533  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * + Iteration   89   Energy Level  15929   Datapoint Step     33  Leave Count  2763  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * + Iteration   90   Energy Level  16435   Datapoint Step     33  Leave Count  5513  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * + Iteration   91   Energy Level  16545   Datapoint Step     33  Leave Count  2513  | Enter Row   2  L 10  R 11 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * + Iteration   92   Energy Level  17007   Datapoint Step     38  Leave Count  5263  | Enter Row   2  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * + Iteration   93   Energy Level  17097   Datapoint Step     33  Leave Count  1593  | Enter Row   2  L  6  R 15 | Leave Row   2  L 17  R  3 | Energy     0 +    51 =    51 
 * + Iteration   94   Energy Level  17148   Datapoint Step     84  Leave Count  4113  | Enter Row   2  L 17  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * + Iteration   95   Energy Level  17379   Datapoint Step     35  Leave Count  5160  | Enter Row   9  L 21  R 11 | Leave Row   9  L 12  R 17 | Energy     0 +   204 =   204 
 * + Iteration   96   Energy Level  17583   Datapoint Step     60  Leave Count  3060  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * + Iteration   97   Energy Level  17655   Datapoint Step     58  Leave Count  2020  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * + Iteration   98   Energy Level  17678   Datapoint Step     33  Leave Count  5533  | Enter Row   2  L 23  R  1 | Leave Row   2  L 11  R 12 | Energy     0 +   132 =   132 
 * + Iteration   99   Energy Level  17810   Datapoint Step     33  Leave Count  2763  | Enter Row   2  L 11  R 12 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * + Iteration  100   Energy Level  18316   Datapoint Step     33  Leave Count  5513  | Enter Row   2  L 22  R 23 | Leave Row   2  L 10  R 11 | Energy     0 +   110 =   110 
 * 
 * energy_level_2  18426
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
 * Step    408  Leave Count    11  | Enter Row   9  L 19  R 18 | Leave Row   9  L  4  R  3 | Energy  1686 +    12 =  1698 
 * Step    430  Leave Count    12  | Enter Row   9  L  4  R  3 | Leave Row   9  L 12  R 11 | Energy  1698 +   132 =  1830 
 * Step    452  Leave Count    13  | Enter Row   9  L 12  R 11 | Leave Row   9  L 20  R 19 | Energy  1830 +   380 =  2210 
 * Step    474  Leave Count    14  | Enter Row   9  L 20  R 19 | Leave Row   9  L  5  R  4 | Energy  2210 +    20 =  2230 
 * Step    496  Leave Count    15  | Enter Row   9  L  5  R  4 | Leave Row   9  L 13  R 12 | Energy  2230 +   156 =  2386 
 * Step    518  Leave Count    16  | Enter Row   9  L 13  R 12 | Leave Row   9  L 21  R 20 | Energy  2386 +   420 =  2806 
 * Step    547  Leave Count    17  | Enter Row   9  L 21  R 20 | Leave Row   9  L  9  R  4 | Energy  2806 +    36 =  2842 
 * Step    569  Leave Count    18  | Enter Row   9  L  9  R  4 | Leave Row   9  L 17  R 12 | Energy  2842 +   204 =  3046 
 * Step    597  Leave Count    19  | Enter Row   9  L 17  R 12 | Leave Row   9  L  5  R 19 | Energy  3046 +    95 =  3141 
 * Step    651  Leave Count    20  | Enter Row   9  L  5  R 19 | Leave Row   9  L 22  R  9 | Energy  3141 +   198 =  3339 
 * Step    686  Leave Count    21  | Enter Row   9  L 22  R  9 | Leave Row   9  L 13  R 15 | Energy  3339 +   195 =  3534 
 * Step    730  Leave Count    22  | Enter Row   9  L 13  R 15 | Leave Row   9  L  6  R 23 | Energy  3534 +   138 =  3672 
 *
 * Step     60  Leave Count  5159  | Enter Row   8  L 20  R  5 | Leave Row   9  L 16  R 16 | Energy     0 +   256 =   256 
 * Step     80  Leave Count  5169  | Enter Row   8  L 20  R  6 | Leave Row   9  L 22  R 19 | Energy     0 +   418 =   418 
 * Step     80  Leave Count  5179  | Enter Row   8  L 20  R  7 | Leave Row   9  L 22  R 20 | Energy     0 +   440 =   440 
 * Step     80  Leave Count  5189  | Enter Row   8  L 20  R  8 | Leave Row   9  L 22  R 21 | Energy     0 +   462 =   462 
 * Step     79  Leave Count  5199  | Enter Row   8  L 20  R  9 | Leave Row   9  L 21  R 21 | Energy     0 +   441 =   441 
 * Step    117  Leave Count  5209  | Enter Row   8  L 20  R 10 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * Step    104  Leave Count  5219  | Enter Row   8  L 20  R 11 | Leave Row   9  L  2  R  8 | Energy     0 +    16 =    16 
 * Step     94  Leave Count  5229  | Enter Row   8  L 20  R 12 | Leave Row   9  L  1  R  4 | Energy     0 +     4 =     4 
 * Step     61  Leave Count  5239  | Enter Row   8  L 20  R 13 | Leave Row   9  L 17  R  2 | Energy     0 +    34 =    34 
 * Step     63  Leave Count  5249  | Enter Row   8  L 20  R 14 | Leave Row   9  L 16  R 10 | Energy     0 +   160 =   160 
 * Step     55  Leave Count  5259  | Enter Row   8  L 20  R 15 | Leave Row   9  L 13  R  8 | Energy     0 +   104 =   104 
 * Step     55  Leave Count  5269  | Enter Row   8  L 20  R 16 | Leave Row   9  L 13  R  9 | Energy     0 +   117 =   117 
 * Step     55  Leave Count  5279  | Enter Row   8  L 20  R 17 | Leave Row   9  L 13  R 10 | Energy     0 +   130 =   130 
 * Step     38  Leave Count  5289  | Enter Row   8  L 20  R 18 | Leave Row   9  L  9  R  7 | Energy     0 +    63 =    63 
 * Step     22  Leave Count  5299  | Enter Row   8  L 20  R 19 | Leave Row   9  L  5  R  4 | Energy     0 +    20 =    20 
 * Step     16  Leave Count  5309  | Enter Row   8  L 20  R 20 | Leave Row   9  L  1  R  1 | Energy     0 +     1 =     1 
 * Step     51  Leave Count  5319  | Enter Row   8  L 20  R 21 | Leave Row   2  L  7  R 16 | Energy     0 +   112 =   112 
 * Step     35  Leave Count  5329  | Enter Row   8  L 20  R 22 | Leave Row   9  L 14  R  4 | Energy     0 +    56 =    56 
 * Step     24  Leave Count  5339  | Enter Row   8  L 20  R 23 | Leave Row   9  L  8  R  7 | Energy     0 +    56 =    56 
 * Step     44  Leave Count  5349  | Enter Row   8  L 21  R  0 | Leave Row   9  L 14  R 12 | Energy     0 +   168 =   168 
 * Step     34  Leave Count  5359  | Enter Row   8  L 21  R  1 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
 * Step     33  Leave Count  5369  | Enter Row   8  L 21  R  2 | Leave Row   9  L 10  R 10 | Energy     0 +   100 =   100 
 * Step     70  Leave Count  5379  | Enter Row   8  L 21  R  3 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * Step    121  Leave Count  5389  | Enter Row   8  L 21  R  4 | Leave Row   9  L  8  R  6 | Energy     0 +    48 =    48 
 * Step     61  Leave Count  5399  | Enter Row   8  L 21  R  5 | Leave Row   9  L 18  R 17 | Energy     0 +   306 =   306 
 * Step     60  Leave Count  5409  | Enter Row   8  L 21  R  6 | Leave Row   9  L 17  R 17 | Energy     0 +   289 =   289 
 * Step     80  Leave Count  5419  | Enter Row   8  L 21  R  7 | Leave Row   9  L 23  R 20 | Energy     0 +   460 =   460 
 * Step     80  Leave Count  5429  | Enter Row   8  L 21  R  8 | Leave Row   9  L 23  R 21 | Energy     0 +   483 =   483 
 * Step     80  Leave Count  5439  | Enter Row   8  L 21  R  9 | Leave Row   9  L 23  R 22 | Energy     0 +   506 =   506 
 * Step     79  Leave Count  5449  | Enter Row   8  L 21  R 10 | Leave Row   9  L 22  R 22 | Energy     0 +   484 =   484 
 * Step    103  Leave Count  5459  | Enter Row   8  L 21  R 11 | Leave Row   9  L  2  R  7 | Energy     0 +    14 =    14 
 * Step     94  Leave Count  5469  | Enter Row   8  L 21  R 12 | Leave Row   9  L  2  R  4 | Energy     0 +     8 =     8 
 * Step     61  Leave Count  5479  | Enter Row   8  L 21  R 13 | Leave Row   9  L 18  R  2 | Energy     0 +    36 =    36 
 * Step     63  Leave Count  5489  | Enter Row   8  L 21  R 14 | Leave Row   9  L 17  R 10 | Energy     0 +   170 =   170 
 * Step     55  Leave Count  5499  | Enter Row   8  L 21  R 15 | Leave Row   9  L 14  R  8 | Energy     0 +   112 =   112 
 * Step     55  Leave Count  5509  | Enter Row   8  L 21  R 16 | Leave Row   9  L 14  R  9 | Energy     0 +   126 =   126 
 * Step     55  Leave Count  5519  | Enter Row   8  L 21  R 17 | Leave Row   9  L 14  R 10 | Energy     0 +   140 =   140 
 * Step     72  Leave Count  5529  | Enter Row   8  L 21  R 18 | Leave Row   2  L 16  R 17 | Energy     0 +   272 =   272 
 * Step     38  Leave Count  5539  | Enter Row   8  L 21  R 19 | Leave Row   9  L 10  R  8 | Energy     0 +    80 =    80 
 * Step     29  Leave Count  5549  | Enter Row   8  L 21  R 20 | Leave Row   9  L  9  R  4 | Energy     0 +    36 =    36 
 * Step     16  Leave Count  5559  | Enter Row   8  L 21  R 21 | Leave Row   9  L  2  R  2 | Energy     0 +     4 =     4 
 * Step     45  Leave Count  5569  | Enter Row   8  L 21  R 22 | Leave Row   2  L  6  R 15 | Energy     0 +    90 =    90 
 * Step     29  Leave Count  5579  | Enter Row   8  L 21  R 23 | Leave Row   9  L 10  R  8 | Energy     0 +    80 =    80 
 * Step     52  Leave Count  5589  | Enter Row   8  L 22  R  0 | Leave Row   2  L 15  R 16 | Energy     0 +   240 =   240 
 * Step     44  Leave Count  5599  | Enter Row   8  L 22  R  1 | Leave Row   9  L 15  R 13 | Energy     0 +   195 =   195 
 * Step     34  Leave Count  5609  | Enter Row   8  L 22  R  2 | Leave Row   9  L 12  R 11 | Energy     0 +   132 =   132 
 * Step     33  Leave Count  5619  | Enter Row   8  L 22  R  3 | Leave Row   9  L 11  R 11 | Energy     0 +   121 =   121 
 * Step     70  Leave Count  5629  | Enter Row   8  L 22  R  4 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * Step    153  Leave Count  5639  | Enter Row   8  L 22  R  5 | Leave Row   2  L 14  R 16 | Energy     0 +   224 =   224 
 * Step     61  Leave Count  5649  | Enter Row   8  L 22  R  6 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
 * Step     60  Leave Count  5659  | Enter Row   8  L 22  R  7 | Leave Row   9  L 18  R 18 | Energy     0 +   324 =   324 
 * Step     80  Leave Count  5669  | Enter Row   8  L 22  R  8 | Leave Row   9  L  1  R 21 | Energy     0 +    21 =    21 
 * Step     80  Leave Count  5679  | Enter Row   8  L 22  R  9 | Leave Row   9  L  1  R 22 | Energy     0 +    22 =    22 
 * Step     80  Leave Count  5689  | Enter Row   8  L 22  R 10 | Leave Row   9  L  1  R 23 | Energy     0 +    23 =    23 
 * Step     79  Leave Count  5699  | Enter Row   8  L 22  R 11 | Leave Row   9  L 23  R 23 | Energy     0 +   529 =   529 
 * Step    127  Leave Count  5709  | Enter Row   8  L 22  R 12 | Leave Row   2  L 13  R 14 | Energy     0 +   182 =   182 
 * Step     61  Leave Count  5719  | Enter Row   8  L 22  R 13 | Leave Row   9  L 19  R  2 | Energy     0 +    38 =    38 
 * Step     63  Leave Count  5729  | Enter Row   8  L 22  R 14 | Leave Row   9  L 18  R 10 | Energy     0 +   180 =   180 
 * Step     55  Leave Count  5739  | Enter Row   8  L 22  R 15 | Leave Row   9  L 15  R  8 | Energy     0 +   120 =   120 
 * Step     55  Leave Count  5749  | Enter Row   8  L 22  R 16 | Leave Row   9  L 15  R  9 | Energy     0 +   135 =   135 
 * Step     55  Leave Count  5759  | Enter Row   8  L 22  R 17 | Leave Row   9  L 15  R 10 | Energy     0 +   150 =   150 
 * Step     39  Leave Count  5769  | Enter Row   8  L 22  R 18 | Leave Row   9  L  8  R  8 | Energy     0 +    64 =    64 
 * Step     72  Leave Count  5779  | Enter Row   8  L 22  R 19 | Leave Row   2  L 17  R 18 | Energy     0 +   306 =   306 
 * Step     38  Leave Count  5789  | Enter Row   8  L 22  R 20 | Leave Row   9  L 11  R  9 | Energy     0 +    99 =    99 
 * Step     22  Leave Count  5799  | Enter Row   8  L 22  R 21 | Leave Row   9  L  7  R  6 | Energy     0 +    42 =    42 
 * Step     41  Leave Count  5809  | Enter Row   8  L 22  R 22 | Leave Row   9  L 11  R 11 | Energy     0 +   121 =   121 
 * Step     55  Leave Count  5819  | Enter Row   8  L 22  R 23 | Leave Row   2  L 12  R 13 | Energy     0 +   156 =   156 
 * Step     16  Leave Count  5829  | Enter Row   8  L 23  R  0 | Leave Row   9  L  4  R  4 | Energy     0 +    16 =    16 
 * Step     55  Leave Count  5839  | Enter Row   8  L 23  R  1 | Leave Row   2  L 13  R 14 | Energy     0 +   182 =   182 
 * Step     29  Leave Count  5849  | Enter Row   8  L 23  R  2 | Leave Row   9  L 12  R 10 | Energy     0 +   120 =   120 
 * Step     24  Leave Count  5859  | Enter Row   8  L 23  R  3 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
 * Step     21  Leave Count  5869  | Enter Row   8  L 23  R  4 | Leave Row   9  L  8  R  8 | Energy     0 +    64 =    64 
 * Step     30  Leave Count  5879  | Enter Row   8  L 23  R  5 | Leave Row   9  L 14  R 11 | Energy     0 +   154 =   154 
 * Step     28  Leave Count  5889  | Enter Row   8  L 23  R  6 | Leave Row   9  L 14  R 12 | Energy     0 +   168 =   168 
 * Step     28  Leave Count  5899  | Enter Row   8  L 23  R  7 | Leave Row   9  L 14  R 13 | Energy     0 +   182 =   182 
 * Step     26  Leave Count  5909  | Enter Row   8  L 23  R  8 | Leave Row   9  L 12  R 12 | Energy     0 +   144 =   144 
 * Step     72  Leave Count  5919  | Enter Row   8  L 23  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * Step     35  Leave Count  5929  | Enter Row   8  L 23  R 10 | Leave Row   9  L 17  R 15 | Energy     0 +   255 =   255 
 * Step     35  Leave Count  5939  | Enter Row   8  L 23  R 11 | Leave Row   9  L 17  R 16 | Energy     0 +   272 =   272 
 * Step     34  Leave Count  5949  | Enter Row   8  L 23  R 12 | Leave Row   9  L 16  R 16 | Energy     0 +   256 =   256 
 * Step     41  Leave Count  5959  | Enter Row   8  L 23  R 13 | Leave Row   9  L 20  R 17 | Energy     0 +   340 =   340 
 * Step     41  Leave Count  5969  | Enter Row   8  L 23  R 14 | Leave Row   9  L 20  R 18 | Energy     0 +   360 =   360 
 * Step     41  Leave Count  5979  | Enter Row   8  L 23  R 15 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
 * Step     41  Leave Count  5989  | Enter Row   8  L 23  R 16 | Leave Row   9  L 20  R 20 | Energy     0 +   400 =   400 
 * Step     41  Leave Count  5999  | Enter Row   8  L 23  R 17 | Leave Row   9  L 20  R 21 | Energy     0 +   420 =   420 
 * Step     41  Leave Count  6009  | Enter Row   8  L 23  R 18 | Leave Row   9  L 20  R 22 | Energy     0 +   440 =   440 
 * Step     41  Leave Count  6019  | Enter Row   8  L 23  R 19 | Leave Row   9  L 20  R 23 | Energy     0 +   460 =   460 
 * Step     35  Leave Count  6029  | Enter Row   8  L 23  R 20 | Leave Row   9  L 17  R  2 | Energy     0 +    34 =    34 
 * Step     35  Leave Count  6039  | Enter Row   8  L 23  R 21 | Leave Row   9  L 17  R  3 | Energy     0 +    51 =    51 
 * Step     35  Leave Count  6049  | Enter Row   8  L 23  R 22 | Leave Row   9  L 17  R  4 | Energy     0 +    68 =    68 
 * Step     29  Leave Count  6059  | Enter Row   8  L 23  R 23 | Leave Row   9  L 12  R  8 | Energy     0 +    96 =    96 
 * Step     15  Leave Count   310  | Enter Row   9  L  0  R  0 | Leave Row   9  L  3  R  3 | Energy     0 +     9 =     9 
 * Step     58  Leave Count   320  | Enter Row   9  L  0  R  1 | Leave Row   2  L 15  R 16 | Energy     0 +   240 =   240 
 * Step     38  Leave Count   330  | Enter Row   9  L  0  R  2 | Leave Row   9  L 13  R 11 | Energy     0 +   143 =   143 
 * Step     27  Leave Count   340  | Enter Row   9  L  0  R  3 | Leave Row   9  L 10  R  9 | Energy     0 +    90 =    90 
 * Step     40  Leave Count   350  | Enter Row   9  L  0  R  4 | Leave Row   9  L 13  R 13 | Energy     0 +   169 =   169 
 * Step     51  Leave Count   360  | Enter Row   9  L  0  R  5 | Leave Row   2  L 17  R 18 | Energy     0 +   306 =   306 
 * Step     43  Leave Count   370  | Enter Row   9  L  0  R  6 | Leave Row   9  L 17  R 15 | Energy     0 +   255 =   255 
 * Step     33  Leave Count   380  | Enter Row   9  L  0  R  7 | Leave Row   9  L 14  R 13 | Energy     0 +   182 =   182 
 * Step     32  Leave Count   390  | Enter Row   9  L  0  R  8 | Leave Row   9  L 13  R 13 | Energy     0 +   169 =   169 
 * Step     69  Leave Count   400  | Enter Row   9  L  0  R  9 | Leave Row   2  L  2  R  3 | Energy     0 +     6 =     6 
 * Step    137  Leave Count   410  | Enter Row   9  L  0  R 10 | Leave Row   2  L 15  R 17 | Energy     0 +   255 =   255 
 * Step     60  Leave Count   420  | Enter Row   9  L  0  R 11 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
 * Step     59  Leave Count   430  | Enter Row   9  L  0  R 12 | Leave Row   9  L 20  R 20 | Energy     0 +   400 =   400 
 * Step    132  Leave Count   440  | Enter Row   9  L  0  R 13 | Leave Row   2  L 16  R 17 | Energy     0 +   272 =   272 
 * Step    117  Leave Count   450  | Enter Row   9  L  0  R 14 | Leave Row   2  L 15  R 17 | Energy     0 +   255 =   255 
 * Step     93  Leave Count   460  | Enter Row   9  L  0  R 15 | Leave Row   9  L  5  R  4 | Energy     0 +    20 =    20 
 * Step     60  Leave Count   470  | Enter Row   9  L  0  R 16 | Leave Row   9  L 21  R  2 | Energy     0 +    42 =    42 
 * Step     62  Leave Count   480  | Enter Row   9  L  0  R 17 | Leave Row   9  L 20  R 10 | Energy     0 +   200 =   200 
 * Step     54  Leave Count   490  | Enter Row   9  L  0  R 18 | Leave Row   9  L 17  R  8 | Energy     0 +   136 =   136 
 * Step     54  Leave Count   500  | Enter Row   9  L  0  R 19 | Leave Row   9  L 17  R  9 | Energy     0 +   153 =   153 
 * Step     54  Leave Count   510  | Enter Row   9  L  0  R 20 | Leave Row   9  L 17  R 10 | Energy     0 +   170 =   170 
 * Step     42  Leave Count   520  | Enter Row   9  L  0  R 21 | Leave Row   9  L 13  R 11 | Energy     0 +   143 =   143 
 * Step     42  Leave Count   530  | Enter Row   9  L  0  R 22 | Leave Row   9  L 13  R 12 | Energy     0 +   156 =   156 
 * Step     15  Leave Count   540  | Enter Row   9  L  0  R 23 | Leave Row   9  L  3  R  3 | Energy     0 +     9 =     9 
 * Step     22  Leave Count   550  | Enter Row   9  L  1  R  0 | Leave Row   9  L  9  R  8 | Energy     0 +    72 =    72 
 * Step     15  Leave Count   560  | Enter Row   9  L  1  R  1 | Leave Row   9  L  4  R  4 | Energy     0 +    16 =    16 
 * Step     58  Leave Count   570  | Enter Row   9  L  1  R  2 | Leave Row   2  L 16  R 17 | Energy     0 +   272 =   272 
 * Step     38  Leave Count   580  | Enter Row   9  L  1  R  3 | Leave Row   9  L 14  R 12 | Energy     0 +   168 =   168 
 * Step     27  Leave Count   590  | Enter Row   9  L  1  R  4 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
 * Step     40  Leave Count   600  | Enter Row   9  L  1  R  5 | Leave Row   9  L 14  R 14 | Energy     0 +   196 =   196 
 * Step     51  Leave Count   610  | Enter Row   9  L  1  R  6 | Leave Row   2  L 18  R 19 | Energy     0 +   342 =   342 
 * Step     43  Leave Count   620  | Enter Row   9  L  1  R  7 | Leave Row   9  L 18  R 16 | Energy     0 +   288 =   288 
 * Step     33  Leave Count   630  | Enter Row   9  L  1  R  8 | Leave Row   9  L 15  R 14 | Energy     0 +   210 =   210 
 * Step     32  Leave Count   640  | Enter Row   9  L  1  R  9 | Leave Row   9  L 14  R 14 | Energy     0 +   196 =   196 
 * Step    109  Leave Count   650  | Enter Row   9  L  1  R 10 | Leave Row   7  L 11  R 12 | Energy     0 +   132 =   132 
 * Step     78  Leave Count   660  | Enter Row   9  L  1  R 11 | Leave Row   9  L 23  R  6 | Energy     0 +   138 =   138 
 * Step     60  Leave Count   670  | Enter Row   9  L  1  R 12 | Leave Row   9  L 22  R 21 | Energy     0 +   462 =   462 
 * Step     59  Leave Count   680  | Enter Row   9  L  1  R 13 | Leave Row   9  L 21  R 21 | Energy     0 +   441 =   441 
 * Step    132  Leave Count   690  | Enter Row   9  L  1  R 14 | Leave Row   2  L 17  R 18 | Energy     0 +   306 =   306 
 * Step     93  Leave Count   700  | Enter Row   9  L  1  R 15 | Leave Row   9  L  6  R  4 | Energy     0 +    24 =    24 
 * Step     60  Leave Count   710  | Enter Row   9  L  1  R 16 | Leave Row   9  L 22  R  2 | Energy     0 +    44 =    44 
 * Step     62  Leave Count   720  | Enter Row   9  L  1  R 17 | Leave Row   9  L 21  R 10 | Energy     0 +   210 =   210 
 * Step     54  Leave Count   730  | Enter Row   9  L  1  R 18 | Leave Row   9  L 18  R  8 | Energy     0 +   144 =   144 
 * Step     54  Leave Count   740  | Enter Row   9  L  1  R 19 | Leave Row   9  L 18  R  9 | Energy     0 +   162 =   162 
 * Step     54  Leave Count   750  | Enter Row   9  L  1  R 20 | Leave Row   9  L 18  R 10 | Energy     0 +   180 =   180 
 * Step     42  Leave Count   760  | Enter Row   9  L  1  R 21 | Leave Row   9  L 14  R 11 | Energy     0 +   154 =   154 
 * Step     42  Leave Count   770  | Enter Row   9  L  1  R 22 | Leave Row   9  L 14  R 12 | Energy     0 +   168 =   168 
 * Step     22  Leave Count   780  | Enter Row   9  L  1  R 23 | Leave Row   9  L  9  R  8 | Energy     0 +    72 =    72 
 * Step     22  Leave Count   790  | Enter Row   9  L  2  R  0 | Leave Row   9  L 10  R  8 | Energy     0 +    80 =    80 
 * Step     22  Leave Count   800  | Enter Row   9  L  2  R  1 | Leave Row   9  L 10  R  9 | Energy     0 +    90 =    90 
 * Step     15  Leave Count   810  | Enter Row   9  L  2  R  2 | Leave Row   9  L  5  R  5 | Energy     0 +    25 =    25 
 * Step     58  Leave Count   820  | Enter Row   9  L  2  R  3 | Leave Row   2  L 17  R 18 | Energy     0 +   306 =   306 
 * Step     38  Leave Count   830  | Enter Row   9  L  2  R  4 | Leave Row   9  L 15  R 13 | Energy     0 +   195 =   195 
 * Step     27  Leave Count   840  | Enter Row   9  L  2  R  5 | Leave Row   9  L 12  R 11 | Energy     0 +   132 =   132 
 * Step     40  Leave Count   850  | Enter Row   9  L  2  R  6 | Leave Row   9  L 15  R 15 | Energy     0 +   225 =   225 
 * Step     51  Leave Count   860  | Enter Row   9  L  2  R  7 | Leave Row   2  L 19  R 20 | Energy     0 +   380 =   380 
 * Step     43  Leave Count   870  | Enter Row   9  L  2  R  8 | Leave Row   9  L 19  R 17 | Energy     0 +   323 =   323 
 * Step     33  Leave Count   880  | Enter Row   9  L  2  R  9 | Leave Row   9  L 16  R 15 | Energy     0 +   240 =   240 
 * Step     32  Leave Count   890  | Enter Row   9  L  2  R 10 | Leave Row   9  L 15  R 15 | Energy     0 +   225 =   225 
 * Step     69  Leave Count   900  | Enter Row   9  L  2  R 11 | Leave Row   2  L  4  R  5 | Energy     0 +    20 =    20 
 * Step     78  Leave Count   910  | Enter Row   9  L  2  R 12 | Leave Row   9  L  1  R  7 | Energy     0 +     7 =     7 
 * Step     60  Leave Count   920  | Enter Row   9  L  2  R 13 | Leave Row   9  L 23  R 22 | Energy     0 +   506 =   506 
 * Step     59  Leave Count   930  | Enter Row   9  L  2  R 14 | Leave Row   9  L 22  R 22 | Energy     0 +   484 =   484 
 * Step     93  Leave Count   940  | Enter Row   9  L  2  R 15 | Leave Row   9  L  7  R  4 | Energy     0 +    28 =    28 
 * Step     60  Leave Count   950  | Enter Row   9  L  2  R 16 | Leave Row   9  L 23  R  2 | Energy     0 +    46 =    46 
 * Step     62  Leave Count   960  | Enter Row   9  L  2  R 17 | Leave Row   9  L 22  R 10 | Energy     0 +   220 =   220 
 * Step     54  Leave Count   970  | Enter Row   9  L  2  R 18 | Leave Row   9  L 19  R  8 | Energy     0 +   152 =   152 
 * Step     54  Leave Count   980  | Enter Row   9  L  2  R 19 | Leave Row   9  L 19  R  9 | Energy     0 +   171 =   171 
 * Step     54  Leave Count   990  | Enter Row   9  L  2  R 20 | Leave Row   9  L 19  R 10 | Energy     0 +   190 =   190 
 * Step     42  Leave Count  1000  | Enter Row   9  L  2  R 21 | Leave Row   9  L 15  R 11 | Energy     0 +   165 =   165 
 * Step     42  Leave Count  1010  | Enter Row   9  L  2  R 22 | Leave Row   9  L 15  R 12 | Energy     0 +   180 =   180 
 * Step     22  Leave Count  1020  | Enter Row   9  L  2  R 23 | Leave Row   9  L 10  R  8 | Energy     0 +    80 =    80 
 * Step     22  Leave Count  1030  | Enter Row   9  L  3  R  0 | Leave Row   9  L 11  R  8 | Energy     0 +    88 =    88 
 * Step     22  Leave Count  1040  | Enter Row   9  L  3  R  1 | Leave Row   9  L 11  R  9 | Energy     0 +    99 =    99 
 * Step     22  Leave Count  1050  | Enter Row   9  L  3  R  2 | Leave Row   9  L 11  R 10 | Energy     0 +   110 =   110 
 * Step     15  Leave Count  1060  | Enter Row   9  L  3  R  3 | Leave Row   9  L  6  R  6 | Energy     0 +    36 =    36 
 * Step     58  Leave Count  1070  | Enter Row   9  L  3  R  4 | Leave Row   2  L 18  R 19 | Energy     0 +   342 =   342 
 * Step     38  Leave Count  1080  | Enter Row   9  L  3  R  5 | Leave Row   9  L 16  R 14 | Energy     0 +   224 =   224 
 * Step     27  Leave Count  1090  | Enter Row   9  L  3  R  6 | Leave Row   9  L 13  R 12 | Energy     0 +   156 =   156 
 * Step     40  Leave Count  1100  | Enter Row   9  L  3  R  7 | Leave Row   9  L 16  R 16 | Energy     0 +   256 =   256 
 * Step     51  Leave Count  1110  | Enter Row   9  L  3  R  8 | Leave Row   2  L 20  R 21 | Energy     0 +   420 =   420 
 * Step     43  Leave Count  1120  | Enter Row   9  L  3  R  9 | Leave Row   9  L 20  R 18 | Energy     0 +   360 =   360 
 * Step     33  Leave Count  1130  | Enter Row   9  L  3  R 10 | Leave Row   9  L 17  R 16 | Energy     0 +   272 =   272 
 * Step     32  Leave Count  1140  | Enter Row   9  L  3  R 11 | Leave Row   9  L 16  R 16 | Energy     0 +   256 =   256 
 * Step     94  Leave Count  1150  | Enter Row   9  L  3  R 12 | Leave Row   9  L 10  R  7 | Energy     0 +    70 =    70 
 * Step    115  Leave Count  1160  | Enter Row   9  L  3  R 13 | Leave Row   2  L 13  R 15 | Energy     0 +   195 =   195 
 * Step     60  Leave Count  1170  | Enter Row   9  L  3  R 14 | Leave Row   9  L  1  R 23 | Energy     0 +    23 =    23 
 * Step     59  Leave Count  1180  | Enter Row   9  L  3  R 15 | Leave Row   9  L 23  R 23 | Energy     0 +   529 =   529 
 * Step     60  Leave Count  1190  | Enter Row   9  L  3  R 16 | Leave Row   9  L  1  R  2 | Energy     0 +     2 =     2 
 * Step     62  Leave Count  1200  | Enter Row   9  L  3  R 17 | Leave Row   9  L 23  R 10 | Energy     0 +   230 =   230 
 * Step     54  Leave Count  1210  | Enter Row   9  L  3  R 18 | Leave Row   9  L 20  R  8 | Energy     0 +   160 =   160 
 * Step     54  Leave Count  1220  | Enter Row   9  L  3  R 19 | Leave Row   9  L 20  R  9 | Energy     0 +   180 =   180 
 * Step     54  Leave Count  1230  | Enter Row   9  L  3  R 20 | Leave Row   9  L 20  R 10 | Energy     0 +   200 =   200 
 * Step     42  Leave Count  1240  | Enter Row   9  L  3  R 21 | Leave Row   9  L 16  R 11 | Energy     0 +   176 =   176 
 * Step     42  Leave Count  1250  | Enter Row   9  L  3  R 22 | Leave Row   9  L 16  R 12 | Energy     0 +   192 =   192 
 * Step     22  Leave Count  1260  | Enter Row   9  L  3  R 23 | Leave Row   9  L 11  R  8 | Energy     0 +    88 =    88 
 * Step     22  Leave Count  1270  | Enter Row   9  L  4  R  0 | Leave Row   9  L 12  R  8 | Energy     0 +    96 =    96 
 * Step     22  Leave Count  1280  | Enter Row   9  L  4  R  1 | Leave Row   9  L 12  R  9 | Energy     0 +   108 =   108 
 * Step     22  Leave Count  1290  | Enter Row   9  L  4  R  2 | Leave Row   9  L 12  R 10 | Energy     0 +   120 =   120 
 * Step     22  Leave Count  1300  | Enter Row   9  L  4  R  3 | Leave Row   9  L 12  R 11 | Energy     0 +   132 =   132 
 * Step     15  Leave Count  1310  | Enter Row   9  L  4  R  4 | Leave Row   9  L  7  R  7 | Energy     0 +    49 =    49 
 * Step     58  Leave Count  1320  | Enter Row   9  L  4  R  5 | Leave Row   2  L 19  R 20 | Energy     0 +   380 =   380 
 * Step     38  Leave Count  1330  | Enter Row   9  L  4  R  6 | Leave Row   9  L 17  R 15 | Energy     0 +   255 =   255 
 * Step     27  Leave Count  1340  | Enter Row   9  L  4  R  7 | Leave Row   9  L 14  R 13 | Energy     0 +   182 =   182 
 * Step     40  Leave Count  1350  | Enter Row   9  L  4  R  8 | Leave Row   9  L 17  R 17 | Energy     0 +   289 =   289 
 * Step     51  Leave Count  1360  | Enter Row   9  L  4  R  9 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * Step     43  Leave Count  1370  | Enter Row   9  L  4  R 10 | Leave Row   9  L 21  R 19 | Energy     0 +   399 =   399 
 * Step     33  Leave Count  1380  | Enter Row   9  L  4  R 11 | Leave Row   9  L 18  R 17 | Energy     0 +   306 =   306 
 * Step     32  Leave Count  1390  | Enter Row   9  L  4  R 12 | Leave Row   9  L 17  R 17 | Energy     0 +   289 =   289 
 * Step     69  Leave Count  1400  | Enter Row   9  L  4  R 13 | Leave Row   2  L  6  R  7 | Energy     0 +    42 =    42 
 * Step    115  Leave Count  1410  | Enter Row   9  L  4  R 14 | Leave Row   2  L 14  R 16 | Energy     0 +   224 =   224 
 * Step     93  Leave Count  1420  | Enter Row   9  L  4  R 15 | Leave Row   9  L  9  R  4 | Energy     0 +    36 =    36 
 * Step     59  Leave Count  1430  | Enter Row   9  L  4  R 16 | Leave Row   9  L  1  R  1 | Energy     0 +     1 =     1 
 * Step     62  Leave Count  1440  | Enter Row   9  L  4  R 17 | Leave Row   9  L  1  R 10 | Energy     0 +    10 =    10 
 * Step     54  Leave Count  1450  | Enter Row   9  L  4  R 18 | Leave Row   9  L 21  R  8 | Energy     0 +   168 =   168 
 * Step     54  Leave Count  1460  | Enter Row   9  L  4  R 19 | Leave Row   9  L 21  R  9 | Energy     0 +   189 =   189 
 * Step     54  Leave Count  1470  | Enter Row   9  L  4  R 20 | Leave Row   9  L 21  R 10 | Energy     0 +   210 =   210 
 * Step     42  Leave Count  1480  | Enter Row   9  L  4  R 21 | Leave Row   9  L 17  R 11 | Energy     0 +   187 =   187 
 * Step     42  Leave Count  1490  | Enter Row   9  L  4  R 22 | Leave Row   9  L 17  R 12 | Energy     0 +   204 =   204 
 * Step     22  Leave Count  1500  | Enter Row   9  L  4  R 23 | Leave Row   9  L 12  R  8 | Energy     0 +    96 =    96 
 * Step     22  Leave Count  1510  | Enter Row   9  L  5  R  0 | Leave Row   9  L 13  R  8 | Energy     0 +   104 =   104 
 * Step     22  Leave Count  1520  | Enter Row   9  L  5  R  1 | Leave Row   9  L 13  R  9 | Energy     0 +   117 =   117 
 * Step     22  Leave Count  1530  | Enter Row   9  L  5  R  2 | Leave Row   9  L 13  R 10 | Energy     0 +   130 =   130 
 * Step     22  Leave Count  1540  | Enter Row   9  L  5  R  3 | Leave Row   9  L 13  R 11 | Energy     0 +   143 =   143 
 * Step     22  Leave Count  1550  | Enter Row   9  L  5  R  4 | Leave Row   9  L 13  R 12 | Energy     0 +   156 =   156 
 * Step     15  Leave Count  1560  | Enter Row   9  L  5  R  5 | Leave Row   9  L  8  R  8 | Energy     0 +    64 =    64 
 * Step     58  Leave Count  1570  | Enter Row   9  L  5  R  6 | Leave Row   2  L 20  R 21 | Energy     0 +   420 =   420 
 * Step     38  Leave Count  1580  | Enter Row   9  L  5  R  7 | Leave Row   9  L 18  R 16 | Energy     0 +   288 =   288 
 * Step     27  Leave Count  1590  | Enter Row   9  L  5  R  8 | Leave Row   9  L 15  R 14 | Energy     0 +   210 =   210 
 * Step     40  Leave Count  1600  | Enter Row   9  L  5  R  9 | Leave Row   9  L 18  R 18 | Energy     0 +   324 =   324 
 * Step     51  Leave Count  1610  | Enter Row   9  L  5  R 10 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * Step     43  Leave Count  1620  | Enter Row   9  L  5  R 11 | Leave Row   9  L 22  R 20 | Energy     0 +   440 =   440 
 * Step     33  Leave Count  1630  | Enter Row   9  L  5  R 12 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
 * Step     32  Leave Count  1640  | Enter Row   9  L  5  R 13 | Leave Row   9  L 18  R 18 | Energy     0 +   324 =   324 
 * Step     69  Leave Count  1650  | Enter Row   9  L  5  R 14 | Leave Row   2  L  7  R  8 | Energy     0 +    56 =    56 
 * Step    126  Leave Count  1660  | Enter Row   9  L  5  R 15 | Leave Row   9  L 16  R 14 | Energy     0 +   224 =   224 
 * Step     60  Leave Count  1670  | Enter Row   9  L  5  R 16 | Leave Row   9  L  3  R  2 | Energy     0 +     6 =     6 
 * Step     68  Leave Count  1680  | Enter Row   9  L  5  R 17 | Leave Row   9  L  5  R  9 | Energy     0 +    45 =    45 
 * Step     54  Leave Count  1690  | Enter Row   9  L  5  R 18 | Leave Row   9  L 22  R  8 | Energy     0 +   176 =   176 
 * Step     54  Leave Count  1700  | Enter Row   9  L  5  R 19 | Leave Row   9  L 22  R  9 | Energy     0 +   198 =   198 
 * Step     54  Leave Count  1710  | Enter Row   9  L  5  R 20 | Leave Row   9  L 22  R 10 | Energy     0 +   220 =   220 
 * Step     42  Leave Count  1720  | Enter Row   9  L  5  R 21 | Leave Row   9  L 18  R 11 | Energy     0 +   198 =   198 
 * Step     42  Leave Count  1730  | Enter Row   9  L  5  R 22 | Leave Row   9  L 18  R 12 | Energy     0 +   216 =   216 
 * Step     22  Leave Count  1740  | Enter Row   9  L  5  R 23 | Leave Row   9  L 13  R  8 | Energy     0 +   104 =   104 
 * Step     22  Leave Count  1750  | Enter Row   9  L  6  R  0 | Leave Row   9  L 14  R  8 | Energy     0 +   112 =   112 
 * Step     22  Leave Count  1760  | Enter Row   9  L  6  R  1 | Leave Row   9  L 14  R  9 | Energy     0 +   126 =   126 
 * Step     22  Leave Count  1770  | Enter Row   9  L  6  R  2 | Leave Row   9  L 14  R 10 | Energy     0 +   140 =   140 
 * Step     22  Leave Count  1780  | Enter Row   9  L  6  R  3 | Leave Row   9  L 14  R 11 | Energy     0 +   154 =   154 
 * Step     22  Leave Count  1790  | Enter Row   9  L  6  R  4 | Leave Row   9  L 14  R 12 | Energy     0 +   168 =   168 
 * Step     22  Leave Count  1800  | Enter Row   9  L  6  R  5 | Leave Row   9  L 14  R 13 | Energy     0 +   182 =   182 
 * Step     15  Leave Count  1810  | Enter Row   9  L  6  R  6 | Leave Row   9  L  9  R  9 | Energy     0 +    81 =    81 
 * Step     58  Leave Count  1820  | Enter Row   9  L  6  R  7 | Leave Row   2  L 21  R 22 | Energy     0 +   462 =   462 
 * Step     38  Leave Count  1830  | Enter Row   9  L  6  R  8 | Leave Row   9  L 19  R 17 | Energy     0 +   323 =   323 
 * Step     27  Leave Count  1840  | Enter Row   9  L  6  R  9 | Leave Row   9  L 16  R 15 | Energy     0 +   240 =   240 
 * Step     40  Leave Count  1850  | Enter Row   9  L  6  R 10 | Leave Row   9  L 19  R 19 | Energy     0 +   361 =   361 
 * Step     51  Leave Count  1860  | Enter Row   9  L  6  R 11 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * Step     43  Leave Count  1870  | Enter Row   9  L  6  R 12 | Leave Row   9  L 23  R 21 | Energy     0 +   483 =   483 
 * Step     33  Leave Count  1880  | Enter Row   9  L  6  R 13 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
 * Step     32  Leave Count  1890  | Enter Row   9  L  6  R 14 | Leave Row   9  L 19  R 19 | Energy     0 +   361 =   361 
 * Step     69  Leave Count  1900  | Enter Row   9  L  6  R 15 | Leave Row   2  L  8  R  9 | Energy     0 +    72 =    72 
 * Step    137  Leave Count  1910  | Enter Row   9  L  6  R 16 | Leave Row   2  L 21  R 23 | Energy     0 +   483 =   483 
 * Step     68  Leave Count  1920  | Enter Row   9  L  6  R 17 | Leave Row   9  L  6  R  9 | Energy     0 +    54 =    54 
 * Step     54  Leave Count  1930  | Enter Row   9  L  6  R 18 | Leave Row   9  L 23  R  8 | Energy     0 +   184 =   184 
 * Step     54  Leave Count  1940  | Enter Row   9  L  6  R 19 | Leave Row   9  L 23  R  9 | Energy     0 +   207 =   207 
 * Step     54  Leave Count  1950  | Enter Row   9  L  6  R 20 | Leave Row   9  L 23  R 10 | Energy     0 +   230 =   230 
 * Step     42  Leave Count  1960  | Enter Row   9  L  6  R 21 | Leave Row   9  L 19  R 11 | Energy     0 +   209 =   209 
 * Step     42  Leave Count  1970  | Enter Row   9  L  6  R 22 | Leave Row   9  L 19  R 12 | Energy     0 +   228 =   228 
 * Step     22  Leave Count  1980  | Enter Row   9  L  6  R 23 | Leave Row   9  L 14  R  8 | Energy     0 +   112 =   112 
 * Step     22  Leave Count  1990  | Enter Row   9  L  7  R  0 | Leave Row   9  L 15  R  8 | Energy     0 +   120 =   120 
 * Step     22  Leave Count  2000  | Enter Row   9  L  7  R  1 | Leave Row   9  L 15  R  9 | Energy     0 +   135 =   135 
 * Step     22  Leave Count  2010  | Enter Row   9  L  7  R  2 | Leave Row   9  L 15  R 10 | Energy     0 +   150 =   150 
 * Step     22  Leave Count  2020  | Enter Row   9  L  7  R  3 | Leave Row   9  L 15  R 11 | Energy     0 +   165 =   165 
 * Step     22  Leave Count  2030  | Enter Row   9  L  7  R  4 | Leave Row   9  L 15  R 12 | Energy     0 +   180 =   180 
 * Step     22  Leave Count  2040  | Enter Row   9  L  7  R  5 | Leave Row   9  L 15  R 13 | Energy     0 +   195 =   195 
 * Step     22  Leave Count  2050  | Enter Row   9  L  7  R  6 | Leave Row   9  L 15  R 14 | Energy     0 +   210 =   210 
 * Step     15  Leave Count  2060  | Enter Row   9  L  7  R  7 | Leave Row   9  L 10  R 10 | Energy     0 +   100 =   100 
 * Step     58  Leave Count  2070  | Enter Row   9  L  7  R  8 | Leave Row   2  L 22  R 23 | Energy     0 +   506 =   506 
 * Step     38  Leave Count  2080  | Enter Row   9  L  7  R  9 | Leave Row   9  L 20  R 18 | Energy     0 +   360 =   360 
 * Step     27  Leave Count  2090  | Enter Row   9  L  7  R 10 | Leave Row   9  L 17  R 16 | Energy     0 +   272 =   272 
 * Step     40  Leave Count  2100  | Enter Row   9  L  7  R 11 | Leave Row   9  L 20  R 20 | Energy     0 +   400 =   400 
 * Step     51  Leave Count  2110  | Enter Row   9  L  7  R 12 | Leave Row   2  L  1  R  2 | Energy     0 +     2 =     2 
 * Step     43  Leave Count  2120  | Enter Row   9  L  7  R 13 | Leave Row   9  L  1  R 22 | Energy     0 +    22 =    22 
 * Step     33  Leave Count  2130  | Enter Row   9  L  7  R 14 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
 * Step     32  Leave Count  2140  | Enter Row   9  L  7  R 15 | Leave Row   9  L 20  R 20 | Energy     0 +   400 =   400 
 * Step     60  Leave Count  2150  | Enter Row   9  L  7  R 16 | Leave Row   9  L  5  R  2 | Energy     0 +    10 =    10 
 * Step     68  Leave Count  2160  | Enter Row   9  L  7  R 17 | Leave Row   9  L  7  R  9 | Energy     0 +    63 =    63 
 * Step     54  Leave Count  2170  | Enter Row   9  L  7  R 18 | Leave Row   9  L  1  R  8 | Energy     0 +     8 =     8 
 * Step     54  Leave Count  2180  | Enter Row   9  L  7  R 19 | Leave Row   9  L  1  R  9 | Energy     0 +     9 =     9 
 * Step     54  Leave Count  2190  | Enter Row   9  L  7  R 20 | Leave Row   9  L  1  R 10 | Energy     0 +    10 =    10 
 * Step     42  Leave Count  2200  | Enter Row   9  L  7  R 21 | Leave Row   9  L 20  R 11 | Energy     0 +   220 =   220 
 * Step     42  Leave Count  2210  | Enter Row   9  L  7  R 22 | Leave Row   9  L 20  R 12 | Energy     0 +   240 =   240 
 * Step     22  Leave Count  2220  | Enter Row   9  L  7  R 23 | Leave Row   9  L 15  R  8 | Energy     0 +   120 =   120 
 * Step     22  Leave Count  2230  | Enter Row   9  L  8  R  0 | Leave Row   9  L 16  R  8 | Energy     0 +   128 =   128 
 * Step     22  Leave Count  2240  | Enter Row   9  L  8  R  1 | Leave Row   9  L 16  R  9 | Energy     0 +   144 =   144 
 * Step     22  Leave Count  2250  | Enter Row   9  L  8  R  2 | Leave Row   9  L 16  R 10 | Energy     0 +   160 =   160 
 * Step     22  Leave Count  2260  | Enter Row   9  L  8  R  3 | Leave Row   9  L 16  R 11 | Energy     0 +   176 =   176 
 * Step     22  Leave Count  2270  | Enter Row   9  L  8  R  4 | Leave Row   9  L 16  R 12 | Energy     0 +   192 =   192 
 * Step     22  Leave Count  2280  | Enter Row   9  L  8  R  5 | Leave Row   9  L 16  R 13 | Energy     0 +   208 =   208 
 * Step     22  Leave Count  2290  | Enter Row   9  L  8  R  6 | Leave Row   9  L 16  R 14 | Energy     0 +   224 =   224 
 * Step     22  Leave Count  2300  | Enter Row   9  L  8  R  7 | Leave Row   9  L 16  R 15 | Energy     0 +   240 =   240 
 * Step     15  Leave Count  2310  | Enter Row   9  L  8  R  8 | Leave Row   9  L 11  R 11 | Energy     0 +   121 =   121 
 * Step     58  Leave Count  2320  | Enter Row   9  L  8  R  9 | Leave Row   2  L 23  R  1 | Energy     0 +    23 =    23 
 * Step     38  Leave Count  2330  | Enter Row   9  L  8  R 10 | Leave Row   9  L 21  R 19 | Energy     0 +   399 =   399 
 * Step     27  Leave Count  2340  | Enter Row   9  L  8  R 11 | Leave Row   9  L 18  R 17 | Energy     0 +   306 =   306 
 * Step     40  Leave Count  2350  | Enter Row   9  L  8  R 12 | Leave Row   9  L 21  R 21 | Energy     0 +   441 =   441 
 * Step     51  Leave Count  2360  | Enter Row   9  L  8  R 13 | Leave Row   2  L  2  R  3 | Energy     0 +     6 =     6 
 * Step     49  Leave Count  2370  | Enter Row   9  L  8  R 14 | Leave Row   9  L  5  R 22 | Energy     0 +   110 =   110 
 * Step     33  Leave Count  2380  | Enter Row   9  L  8  R 15 | Leave Row   9  L 22  R 21 | Energy     0 +   462 =   462 
 * Step     32  Leave Count  2390  | Enter Row   9  L  8  R 16 | Leave Row   9  L 21  R 21 | Energy     0 +   441 =   441 
 * Step     68  Leave Count  2400  | Enter Row   9  L  8  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * Step     60  Leave Count  2410  | Enter Row   9  L  8  R 18 | Leave Row   9  L  5  R  7 | Energy     0 +    35 =    35 
 * Step     60  Leave Count  2420  | Enter Row   9  L  8  R 19 | Leave Row   9  L  5  R  8 | Energy     0 +    40 =    40 
 * Step     60  Leave Count  2430  | Enter Row   9  L  8  R 20 | Leave Row   9  L  5  R  9 | Energy     0 +    45 =    45 
 * Step     42  Leave Count  2440  | Enter Row   9  L  8  R 21 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * Step     42  Leave Count  2450  | Enter Row   9  L  8  R 22 | Leave Row   9  L 21  R 12 | Energy     0 +   252 =   252 
 * Step     22  Leave Count  2460  | Enter Row   9  L  8  R 23 | Leave Row   9  L 16  R  8 | Energy     0 +   128 =   128 
 * Step     22  Leave Count  2470  | Enter Row   9  L  9  R  0 | Leave Row   9  L 17  R  8 | Energy     0 +   136 =   136 
 * Step     22  Leave Count  2480  | Enter Row   9  L  9  R  1 | Leave Row   9  L 17  R  9 | Energy     0 +   153 =   153 
 * Step     22  Leave Count  2490  | Enter Row   9  L  9  R  2 | Leave Row   9  L 17  R 10 | Energy     0 +   170 =   170 
 * Step     22  Leave Count  2500  | Enter Row   9  L  9  R  3 | Leave Row   9  L 17  R 11 | Energy     0 +   187 =   187 
 * Step     22  Leave Count  2510  | Enter Row   9  L  9  R  4 | Leave Row   9  L 17  R 12 | Energy     0 +   204 =   204 
 * Step     22  Leave Count  2520  | Enter Row   9  L  9  R  5 | Leave Row   9  L 17  R 13 | Energy     0 +   221 =   221 
 * Step     22  Leave Count  2530  | Enter Row   9  L  9  R  6 | Leave Row   9  L 17  R 14 | Energy     0 +   238 =   238 
 * Step     22  Leave Count  2540  | Enter Row   9  L  9  R  7 | Leave Row   9  L 17  R 15 | Energy     0 +   255 =   255 
 * Step     22  Leave Count  2550  | Enter Row   9  L  9  R  8 | Leave Row   9  L 17  R 16 | Energy     0 +   272 =   272 
 * Step     15  Leave Count  2560  | Enter Row   9  L  9  R  9 | Leave Row   9  L 12  R 12 | Energy     0 +   144 =   144 
 * Step     58  Leave Count  2570  | Enter Row   9  L  9  R 10 | Leave Row   2  L  1  R  2 | Energy     0 +     2 =     2 
 * Step     38  Leave Count  2580  | Enter Row   9  L  9  R 11 | Leave Row   9  L 22  R 20 | Energy     0 +   440 =   440 
 * Step     27  Leave Count  2590  | Enter Row   9  L  9  R 12 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
 * Step     40  Leave Count  2600  | Enter Row   9  L  9  R 13 | Leave Row   9  L 22  R 22 | Energy     0 +   484 =   484 
 * Step     51  Leave Count  2610  | Enter Row   9  L  9  R 14 | Leave Row   2  L  3  R  4 | Energy     0 +    12 =    12 
 * Step     49  Leave Count  2620  | Enter Row   9  L  9  R 15 | Leave Row   9  L  6  R 23 | Energy     0 +   138 =   138 
 * Step     33  Leave Count  2630  | Enter Row   9  L  9  R 16 | Leave Row   9  L 23  R 22 | Energy     0 +   506 =   506 
 * Step     32  Leave Count  2640  | Enter Row   9  L  9  R 17 | Leave Row   9  L 22  R 22 | Energy     0 +   484 =   484 
 * Step     60  Leave Count  2650  | Enter Row   9  L  9  R 18 | Leave Row   9  L  6  R  7 | Energy     0 +    42 =    42 
 * Step     60  Leave Count  2660  | Enter Row   9  L  9  R 19 | Leave Row   9  L  6  R  8 | Energy     0 +    48 =    48 
 * Step     60  Leave Count  2670  | Enter Row   9  L  9  R 20 | Leave Row   9  L  6  R  9 | Energy     0 +    54 =    54 
 * Step     42  Leave Count  2680  | Enter Row   9  L  9  R 21 | Leave Row   9  L 22  R 11 | Energy     0 +   242 =   242 
 * Step     42  Leave Count  2690  | Enter Row   9  L  9  R 22 | Leave Row   9  L 22  R 12 | Energy     0 +   264 =   264 
 * Step     22  Leave Count  2700  | Enter Row   9  L  9  R 23 | Leave Row   9  L 17  R  8 | Energy     0 +   136 =   136 
 * Step     22  Leave Count  2710  | Enter Row   9  L 10  R  0 | Leave Row   9  L 18  R  8 | Energy     0 +   144 =   144 
 * Step     22  Leave Count  2720  | Enter Row   9  L 10  R  1 | Leave Row   9  L 18  R  9 | Energy     0 +   162 =   162 
 * Step     22  Leave Count  2730  | Enter Row   9  L 10  R  2 | Leave Row   9  L 18  R 10 | Energy     0 +   180 =   180 
 * Step     22  Leave Count  2740  | Enter Row   9  L 10  R  3 | Leave Row   9  L 18  R 11 | Energy     0 +   198 =   198 
 * Step     22  Leave Count  2750  | Enter Row   9  L 10  R  4 | Leave Row   9  L 18  R 12 | Energy     0 +   216 =   216 
 * Step     22  Leave Count  2760  | Enter Row   9  L 10  R  5 | Leave Row   9  L 18  R 13 | Energy     0 +   234 =   234 
 * Step     22  Leave Count  2770  | Enter Row   9  L 10  R  6 | Leave Row   9  L 18  R 14 | Energy     0 +   252 =   252 
 * Step     22  Leave Count  2780  | Enter Row   9  L 10  R  7 | Leave Row   9  L 18  R 15 | Energy     0 +   270 =   270 
 * Step     22  Leave Count  2790  | Enter Row   9  L 10  R  8 | Leave Row   9  L 18  R 16 | Energy     0 +   288 =   288 
 * Step     22  Leave Count  2800  | Enter Row   9  L 10  R  9 | Leave Row   9  L 18  R 17 | Energy     0 +   306 =   306 
 * Step     15  Leave Count  2810  | Enter Row   9  L 10  R 10 | Leave Row   9  L 13  R 13 | Energy     0 +   169 =   169 
 * Step     58  Leave Count  2820  | Enter Row   9  L 10  R 11 | Leave Row   2  L  2  R  3 | Energy     0 +     6 =     6 
 * Step     38  Leave Count  2830  | Enter Row   9  L 10  R 12 | Leave Row   9  L 23  R 21 | Energy     0 +   483 =   483 
 * Step     27  Leave Count  2840  | Enter Row   9  L 10  R 13 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
 * Step     40  Leave Count  2850  | Enter Row   9  L 10  R 14 | Leave Row   9  L 23  R 23 | Energy     0 +   529 =   529 
 * Step     75  Leave Count  2860  | Enter Row   9  L 10  R 15 | Leave Row   3  L  8  R  9 | Energy     0 +    72 =    72 
 * Step     43  Leave Count  2870  | Enter Row   9  L 10  R 16 | Leave Row   9  L  4  R  2 | Energy     0 +     8 =     8 
 * Step     33  Leave Count  2880  | Enter Row   9  L 10  R 17 | Leave Row   9  L  1  R 23 | Energy     0 +    23 =    23 
 * Step     32  Leave Count  2890  | Enter Row   9  L 10  R 18 | Leave Row   9  L 23  R 23 | Energy     0 +   529 =   529 
 * Step     69  Leave Count  2900  | Enter Row   9  L 10  R 19 | Leave Row   5  L 13  R 14 | Energy     0 +   182 =   182 
 * Step     81  Leave Count  2910  | Enter Row   9  L 10  R 20 | Leave Row   2  L 16  R 18 | Energy     0 +   288 =   288 
 * Step     42  Leave Count  2920  | Enter Row   9  L 10  R 21 | Leave Row   9  L 23  R 11 | Energy     0 +   253 =   253 
 * Step     42  Leave Count  2930  | Enter Row   9  L 10  R 22 | Leave Row   9  L 23  R 12 | Energy     0 +   276 =   276 
 * Step     22  Leave Count  2940  | Enter Row   9  L 10  R 23 | Leave Row   9  L 18  R  8 | Energy     0 +   144 =   144 
 * Step     22  Leave Count  2950  | Enter Row   9  L 11  R  0 | Leave Row   9  L 19  R  8 | Energy     0 +   152 =   152 
 * Step     22  Leave Count  2960  | Enter Row   9  L 11  R  1 | Leave Row   9  L 19  R  9 | Energy     0 +   171 =   171 
 * Step     22  Leave Count  2970  | Enter Row   9  L 11  R  2 | Leave Row   9  L 19  R 10 | Energy     0 +   190 =   190 
 * Step     22  Leave Count  2980  | Enter Row   9  L 11  R  3 | Leave Row   9  L 19  R 11 | Energy     0 +   209 =   209 
 * Step     22  Leave Count  2990  | Enter Row   9  L 11  R  4 | Leave Row   9  L 19  R 12 | Energy     0 +   228 =   228 
 * Step     22  Leave Count  3000  | Enter Row   9  L 11  R  5 | Leave Row   9  L 19  R 13 | Energy     0 +   247 =   247 
 * Step     22  Leave Count  3010  | Enter Row   9  L 11  R  6 | Leave Row   9  L 19  R 14 | Energy     0 +   266 =   266 
 * Step     22  Leave Count  3020  | Enter Row   9  L 11  R  7 | Leave Row   9  L 19  R 15 | Energy     0 +   285 =   285 
 * Step     22  Leave Count  3030  | Enter Row   9  L 11  R  8 | Leave Row   9  L 19  R 16 | Energy     0 +   304 =   304 
 * Step     22  Leave Count  3040  | Enter Row   9  L 11  R  9 | Leave Row   9  L 19  R 17 | Energy     0 +   323 =   323 
 * Step     22  Leave Count  3050  | Enter Row   9  L 11  R 10 | Leave Row   9  L 19  R 18 | Energy     0 +   342 =   342 
 * Step     15  Leave Count  3060  | Enter Row   9  L 11  R 11 | Leave Row   9  L 14  R 14 | Energy     0 +   196 =   196 
 * Step     74  Leave Count  3070  | Enter Row   9  L 11  R 12 | Leave Row   2  L  7  R  8 | Energy     0 +    56 =    56 
 * Step     38  Leave Count  3080  | Enter Row   9  L 11  R 13 | Leave Row   9  L  1  R 22 | Energy     0 +    22 =    22 
 * Step     27  Leave Count  3090  | Enter Row   9  L 11  R 14 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
 * Step     40  Leave Count  3100  | Enter Row   9  L 11  R 15 | Leave Row   9  L  1  R  1 | Energy     0 +     1 =     1 
 * Step     51  Leave Count  3110  | Enter Row   9  L 11  R 16 | Leave Row   2  L  5  R  6 | Energy     0 +    30 =    30 
 * Step     43  Leave Count  3120  | Enter Row   9  L 11  R 17 | Leave Row   9  L  5  R  3 | Energy     0 +    15 =    15 
 * Step     39  Leave Count  3130  | Enter Row   9  L 11  R 18 | Leave Row   9  L  5  R 23 | Energy     0 +   115 =   115 
 * Step     32  Leave Count  3140  | Enter Row   9  L 11  R 19 | Leave Row   9  L  1  R  1 | Energy     0 +     1 =     1 
 * Step     54  Leave Count  3150  | Enter Row   9  L 11  R 20 | Leave Row   9  L  8  R  5 | Energy     0 +    40 =    40 
 * Step     42  Leave Count  3160  | Enter Row   9  L 11  R 21 | Leave Row   9  L  1  R 11 | Energy     0 +    11 =    11 
 * Step     42  Leave Count  3170  | Enter Row   9  L 11  R 22 | Leave Row   9  L  1  R 12 | Energy     0 +    12 =    12 
 * Step     22  Leave Count  3180  | Enter Row   9  L 11  R 23 | Leave Row   9  L 19  R  8 | Energy     0 +   152 =   152 
 * Step     22  Leave Count  3190  | Enter Row   9  L 12  R  0 | Leave Row   9  L 20  R  8 | Energy     0 +   160 =   160 
 * Step     22  Leave Count  3200  | Enter Row   9  L 12  R  1 | Leave Row   9  L 20  R  9 | Energy     0 +   180 =   180 
 * Step     22  Leave Count  3210  | Enter Row   9  L 12  R  2 | Leave Row   9  L 20  R 10 | Energy     0 +   200 =   200 
 * Step     22  Leave Count  3220  | Enter Row   9  L 12  R  3 | Leave Row   9  L 20  R 11 | Energy     0 +   220 =   220 
 * Step     22  Leave Count  3230  | Enter Row   9  L 12  R  4 | Leave Row   9  L 20  R 12 | Energy     0 +   240 =   240 
 * Step     22  Leave Count  3240  | Enter Row   9  L 12  R  5 | Leave Row   9  L 20  R 13 | Energy     0 +   260 =   260 
 * Step     22  Leave Count  3250  | Enter Row   9  L 12  R  6 | Leave Row   9  L 20  R 14 | Energy     0 +   280 =   280 
 * Step     22  Leave Count  3260  | Enter Row   9  L 12  R  7 | Leave Row   9  L 20  R 15 | Energy     0 +   300 =   300 
 * Step     22  Leave Count  3270  | Enter Row   9  L 12  R  8 | Leave Row   9  L 20  R 16 | Energy     0 +   320 =   320 
 * Step     22  Leave Count  3280  | Enter Row   9  L 12  R  9 | Leave Row   9  L 20  R 17 | Energy     0 +   340 =   340 
 * Step     22  Leave Count  3290  | Enter Row   9  L 12  R 10 | Leave Row   9  L 20  R 18 | Energy     0 +   360 =   360 
 * Step     22  Leave Count  3300  | Enter Row   9  L 12  R 11 | Leave Row   9  L 20  R 19 | Energy     0 +   380 =   380 
 * Step     15  Leave Count  3310  | Enter Row   9  L 12  R 12 | Leave Row   9  L 15  R 15 | Energy     0 +   225 =   225 
 * Step     54  Leave Count  3320  | Enter Row   9  L 12  R 13 | Leave Row   2  L  6  R  7 | Energy     0 +    42 =    42 
 * Step     44  Leave Count  3330  | Enter Row   9  L 12  R 14 | Leave Row   9  L  5  R 22 | Energy     0 +   110 =   110 
 * Step     27  Leave Count  3340  | Enter Row   9  L 12  R 15 | Leave Row   9  L 22  R 21 | Energy     0 +   462 =   462 
 * Step     58  Leave Count  3350  | Enter Row   9  L 12  R 16 | Leave Row   9  L 11  R  3 | Energy     0 +    33 =    33 
 * Step     60  Leave Count  3360  | Enter Row   9  L 12  R 17 | Leave Row   9  L  8  R  9 | Energy     0 +    72 =    72 
 * Step     52  Leave Count  3370  | Enter Row   9  L 12  R 18 | Leave Row   9  L  9  R  3 | Energy     0 +    27 =    27 
 * Step     33  Leave Count  3380  | Enter Row   9  L 12  R 19 | Leave Row   9  L  3  R  2 | Energy     0 +     6 =     6 
 * Step     32  Leave Count  3390  | Enter Row   9  L 12  R 20 | Leave Row   9  L  2  R  2 | Energy     0 +     4 =     4 
 * Step     48  Leave Count  3400  | Enter Row   9  L 12  R 21 | Leave Row   9  L  5  R 10 | Energy     0 +    50 =    50 
 * Step     48  Leave Count  3410  | Enter Row   9  L 12  R 22 | Leave Row   9  L  5  R 11 | Energy     0 +    55 =    55 
 * Step     22  Leave Count  3420  | Enter Row   9  L 12  R 23 | Leave Row   9  L 20  R  8 | Energy     0 +   160 =   160 
 * Step     22  Leave Count  3430  | Enter Row   9  L 13  R  0 | Leave Row   9  L 21  R  8 | Energy     0 +   168 =   168 
 * Step     22  Leave Count  3440  | Enter Row   9  L 13  R  1 | Leave Row   9  L 21  R  9 | Energy     0 +   189 =   189 
 * Step     22  Leave Count  3450  | Enter Row   9  L 13  R  2 | Leave Row   9  L 21  R 10 | Energy     0 +   210 =   210 
 * Step     22  Leave Count  3460  | Enter Row   9  L 13  R  3 | Leave Row   9  L 21  R 11 | Energy     0 +   231 =   231 
 * Step     22  Leave Count  3470  | Enter Row   9  L 13  R  4 | Leave Row   9  L 21  R 12 | Energy     0 +   252 =   252 
 * Step     22  Leave Count  3480  | Enter Row   9  L 13  R  5 | Leave Row   9  L 21  R 13 | Energy     0 +   273 =   273 
 * Step     22  Leave Count  3490  | Enter Row   9  L 13  R  6 | Leave Row   9  L 21  R 14 | Energy     0 +   294 =   294 
 * Step     22  Leave Count  3500  | Enter Row   9  L 13  R  7 | Leave Row   9  L 21  R 15 | Energy     0 +   315 =   315 
 * Step     22  Leave Count  3510  | Enter Row   9  L 13  R  8 | Leave Row   9  L 21  R 16 | Energy     0 +   336 =   336 
 * Step     22  Leave Count  3520  | Enter Row   9  L 13  R  9 | Leave Row   9  L 21  R 17 | Energy     0 +   357 =   357 
 * Step     22  Leave Count  3530  | Enter Row   9  L 13  R 10 | Leave Row   9  L 21  R 18 | Energy     0 +   378 =   378 
 * Step     22  Leave Count  3540  | Enter Row   9  L 13  R 11 | Leave Row   9  L 21  R 19 | Energy     0 +   399 =   399 
 * Step     22  Leave Count  3550  | Enter Row   9  L 13  R 12 | Leave Row   9  L 21  R 20 | Energy     0 +   420 =   420 
 * Step     15  Leave Count  3560  | Enter Row   9  L 13  R 13 | Leave Row   9  L 16  R 16 | Energy     0 +   256 =   256 
 * Step     54  Leave Count  3570  | Enter Row   9  L 13  R 14 | Leave Row   2  L  7  R  8 | Energy     0 +    56 =    56 
 * Step     44  Leave Count  3580  | Enter Row   9  L 13  R 15 | Leave Row   9  L  6  R 23 | Energy     0 +   138 =   138 
 * Step     27  Leave Count  3590  | Enter Row   9  L 13  R 16 | Leave Row   9  L 23  R 22 | Energy     0 +   506 =   506 
 * Step     61  Leave Count  3600  | Enter Row   9  L 13  R 17 | Leave Row   2  L 14  R  6 | Energy     0 +    84 =    84 
 * Step    108  Leave Count  3610  | Enter Row   9  L 13  R 18 | Leave Row   2  L 17  R 18 | Energy     0 +   306 =   306 
 * Step     52  Leave Count  3620  | Enter Row   9  L 13  R 19 | Leave Row   9  L 10  R  4 | Energy     0 +    40 =    40 
 * Step     33  Leave Count  3630  | Enter Row   9  L 13  R 20 | Leave Row   9  L  4  R  3 | Energy     0 +    12 =    12 
 * Step     48  Leave Count  3640  | Enter Row   9  L 13  R 21 | Leave Row   9  L  6  R 10 | Energy     0 +    60 =    60 
 * Step     48  Leave Count  3650  | Enter Row   9  L 13  R 22 | Leave Row   9  L  6  R 11 | Energy     0 +    66 =    66 
 * Step     22  Leave Count  3660  | Enter Row   9  L 13  R 23 | Leave Row   9  L 21  R  8 | Energy     0 +   168 =   168 
 * Step     22  Leave Count  3670  | Enter Row   9  L 14  R  0 | Leave Row   9  L 22  R  8 | Energy     0 +   176 =   176 
 * Step     22  Leave Count  3680  | Enter Row   9  L 14  R  1 | Leave Row   9  L 22  R  9 | Energy     0 +   198 =   198 
 * Step     22  Leave Count  3690  | Enter Row   9  L 14  R  2 | Leave Row   9  L 22  R 10 | Energy     0 +   220 =   220 
 * Step     22  Leave Count  3700  | Enter Row   9  L 14  R  3 | Leave Row   9  L 22  R 11 | Energy     0 +   242 =   242 
 * Step     22  Leave Count  3710  | Enter Row   9  L 14  R  4 | Leave Row   9  L 22  R 12 | Energy     0 +   264 =   264 
 * Step     22  Leave Count  3720  | Enter Row   9  L 14  R  5 | Leave Row   9  L 22  R 13 | Energy     0 +   286 =   286 
 * Step     22  Leave Count  3730  | Enter Row   9  L 14  R  6 | Leave Row   9  L 22  R 14 | Energy     0 +   308 =   308 
 * Step     22  Leave Count  3740  | Enter Row   9  L 14  R  7 | Leave Row   9  L 22  R 15 | Energy     0 +   330 =   330 
 * Step     22  Leave Count  3750  | Enter Row   9  L 14  R  8 | Leave Row   9  L 22  R 16 | Energy     0 +   352 =   352 
 * Step     22  Leave Count  3760  | Enter Row   9  L 14  R  9 | Leave Row   9  L 22  R 17 | Energy     0 +   374 =   374 
 * Step     22  Leave Count  3770  | Enter Row   9  L 14  R 10 | Leave Row   9  L 22  R 18 | Energy     0 +   396 =   396 
 * Step     22  Leave Count  3780  | Enter Row   9  L 14  R 11 | Leave Row   9  L 22  R 19 | Energy     0 +   418 =   418 
 * Step     22  Leave Count  3790  | Enter Row   9  L 14  R 12 | Leave Row   9  L 22  R 20 | Energy     0 +   440 =   440 
 * Step     22  Leave Count  3800  | Enter Row   9  L 14  R 13 | Leave Row   9  L 22  R 21 | Energy     0 +   462 =   462 
 * Step     15  Leave Count  3810  | Enter Row   9  L 14  R 14 | Leave Row   9  L 17  R 17 | Energy     0 +   289 =   289 
 * Step     58  Leave Count  3820  | Enter Row   9  L 14  R 15 | Leave Row   2  L  6  R  7 | Energy     0 +    42 =    42 
 * Step     38  Leave Count  3830  | Enter Row   9  L 14  R 16 | Leave Row   9  L  4  R  2 | Energy     0 +     8 =     8 
 * Step     27  Leave Count  3840  | Enter Row   9  L 14  R 17 | Leave Row   9  L  1  R 23 | Energy     0 +    23 =    23 
 * Step     61  Leave Count  3850  | Enter Row   9  L 14  R 18 | Leave Row   2  L 15  R  7 | Energy     0 +   105 =   105 
 * Step     61  Leave Count  3860  | Enter Row   9  L 14  R 19 | Leave Row   5  L 13  R 14 | Energy     0 +   182 =   182 
 * Step     65  Leave Count  3870  | Enter Row   9  L 14  R 20 | Leave Row   2  L 13  R 11 | Energy     0 +   143 =   143 
 * Step     48  Leave Count  3880  | Enter Row   9  L 14  R 21 | Leave Row   9  L  7  R 10 | Energy     0 +    70 =    70 
 * Step     48  Leave Count  3890  | Enter Row   9  L 14  R 22 | Leave Row   9  L  7  R 11 | Energy     0 +    77 =    77 
 * Step     22  Leave Count  3900  | Enter Row   9  L 14  R 23 | Leave Row   9  L 22  R  8 | Energy     0 +   176 =   176 
 * Step     22  Leave Count  3910  | Enter Row   9  L 15  R  0 | Leave Row   9  L 23  R  8 | Energy     0 +   184 =   184 
 * Step     22  Leave Count  3920  | Enter Row   9  L 15  R  1 | Leave Row   9  L 23  R  9 | Energy     0 +   207 =   207 
 * Step     22  Leave Count  3930  | Enter Row   9  L 15  R  2 | Leave Row   9  L 23  R 10 | Energy     0 +   230 =   230 
 * Step     22  Leave Count  3940  | Enter Row   9  L 15  R  3 | Leave Row   9  L 23  R 11 | Energy     0 +   253 =   253 
 * Step     22  Leave Count  3950  | Enter Row   9  L 15  R  4 | Leave Row   9  L 23  R 12 | Energy     0 +   276 =   276 
 * Step     22  Leave Count  3960  | Enter Row   9  L 15  R  5 | Leave Row   9  L 23  R 13 | Energy     0 +   299 =   299 
 * Step     22  Leave Count  3970  | Enter Row   9  L 15  R  6 | Leave Row   9  L 23  R 14 | Energy     0 +   322 =   322 
 * Step     22  Leave Count  3980  | Enter Row   9  L 15  R  7 | Leave Row   9  L 23  R 15 | Energy     0 +   345 =   345 
 * Step     22  Leave Count  3990  | Enter Row   9  L 15  R  8 | Leave Row   9  L 23  R 16 | Energy     0 +   368 =   368 
 * Step     22  Leave Count  4000  | Enter Row   9  L 15  R  9 | Leave Row   9  L 23  R 17 | Energy     0 +   391 =   391 
 * Step     22  Leave Count  4010  | Enter Row   9  L 15  R 10 | Leave Row   9  L 23  R 18 | Energy     0 +   414 =   414 
 * Step     22  Leave Count  4020  | Enter Row   9  L 15  R 11 | Leave Row   9  L 23  R 19 | Energy     0 +   437 =   437 
 * Step     22  Leave Count  4030  | Enter Row   9  L 15  R 12 | Leave Row   9  L 23  R 20 | Energy     0 +   460 =   460 
 * Step     22  Leave Count  4040  | Enter Row   9  L 15  R 13 | Leave Row   9  L 23  R 21 | Energy     0 +   483 =   483 
 * Step     22  Leave Count  4050  | Enter Row   9  L 15  R 14 | Leave Row   9  L 23  R 22 | Energy     0 +   506 =   506 
 * Step     15  Leave Count  4060  | Enter Row   9  L 15  R 15 | Leave Row   9  L 18  R 18 | Energy     0 +   324 =   324 
 * Step     58  Leave Count  4070  | Enter Row   9  L 15  R 16 | Leave Row   2  L  7  R  8 | Energy     0 +    56 =    56 
 * Step     38  Leave Count  4080  | Enter Row   9  L 15  R 17 | Leave Row   9  L  5  R  3 | Energy     0 +    15 =    15 
 * Step     33  Leave Count  4090  | Enter Row   9  L 15  R 18 | Leave Row   9  L  5  R 23 | Energy     0 +   115 =   115 
 * Step     65  Leave Count  4100  | Enter Row   9  L 15  R 19 | Leave Row   3  L 13  R  9 | Energy     0 +   117 =   117 
 * Step     63  Leave Count  4110  | Enter Row   9  L 15  R 20 | Leave Row   2  L 12  R 13 | Energy     0 +   156 =   156 
 * Step     48  Leave Count  4120  | Enter Row   9  L 15  R 21 | Leave Row   9  L  8  R 10 | Energy     0 +    80 =    80 
 * Step     48  Leave Count  4130  | Enter Row   9  L 15  R 22 | Leave Row   9  L  8  R 11 | Energy     0 +    88 =    88 
 * Step     22  Leave Count  4140  | Enter Row   9  L 15  R 23 | Leave Row   9  L 23  R  8 | Energy     0 +   184 =   184 
 * Step     22  Leave Count  4150  | Enter Row   9  L 16  R  0 | Leave Row   9  L  1  R  8 | Energy     0 +     8 =     8 
 * Step     22  Leave Count  4160  | Enter Row   9  L 16  R  1 | Leave Row   9  L  1  R  9 | Energy     0 +     9 =     9 
 * Step     22  Leave Count  4170  | Enter Row   9  L 16  R  2 | Leave Row   9  L  1  R 10 | Energy     0 +    10 =    10 
 * Step     22  Leave Count  4180  | Enter Row   9  L 16  R  3 | Leave Row   9  L  1  R 11 | Energy     0 +    11 =    11 
 * Step     22  Leave Count  4190  | Enter Row   9  L 16  R  4 | Leave Row   9  L  1  R 12 | Energy     0 +    12 =    12 
 * Step     22  Leave Count  4200  | Enter Row   9  L 16  R  5 | Leave Row   9  L  1  R 13 | Energy     0 +    13 =    13 
 * Step     22  Leave Count  4210  | Enter Row   9  L 16  R  6 | Leave Row   9  L  1  R 14 | Energy     0 +    14 =    14 
 * Step     22  Leave Count  4220  | Enter Row   9  L 16  R  7 | Leave Row   9  L  1  R 15 | Energy     0 +    15 =    15 
 * Step     22  Leave Count  4230  | Enter Row   9  L 16  R  8 | Leave Row   9  L  1  R 16 | Energy     0 +    16 =    16 
 * Step     22  Leave Count  4240  | Enter Row   9  L 16  R  9 | Leave Row   9  L  1  R 17 | Energy     0 +    17 =    17 
 * Step     22  Leave Count  4250  | Enter Row   9  L 16  R 10 | Leave Row   9  L  1  R 18 | Energy     0 +    18 =    18 
 * Step     22  Leave Count  4260  | Enter Row   9  L 16  R 11 | Leave Row   9  L  1  R 19 | Energy     0 +    19 =    19 
 * Step     22  Leave Count  4270  | Enter Row   9  L 16  R 12 | Leave Row   9  L  1  R 20 | Energy     0 +    20 =    20 
 * Step     22  Leave Count  4280  | Enter Row   9  L 16  R 13 | Leave Row   9  L  1  R 21 | Energy     0 +    21 =    21 
 * Step     22  Leave Count  4290  | Enter Row   9  L 16  R 14 | Leave Row   9  L  1  R 22 | Energy     0 +    22 =    22 
 * Step     22  Leave Count  4300  | Enter Row   9  L 16  R 15 | Leave Row   9  L  1  R 23 | Energy     0 +    23 =    23 
 * Step     15  Leave Count  4310  | Enter Row   9  L 16  R 16 | Leave Row   9  L 19  R 19 | Energy     0 +   361 =   361 
 * Step     58  Leave Count  4320  | Enter Row   9  L 16  R 17 | Leave Row   2  L  8  R  9 | Energy     0 +    72 =    72 
 * Step     45  Leave Count  4330  | Enter Row   9  L 16  R 18 | Leave Row   9  L  9  R  3 | Energy     0 +    27 =    27 
 * Step     27  Leave Count  4340  | Enter Row   9  L 16  R 19 | Leave Row   9  L  3  R  2 | Energy     0 +     6 =     6 
 * Step     59  Leave Count  4350  | Enter Row   9  L 16  R 20 | Leave Row   9  L 13  R  9 | Energy     0 +   117 =   117 
 * Step     55  Leave Count  4360  | Enter Row   9  L 16  R 21 | Leave Row   9  L 12  R  9 | Energy     0 +   108 =   108 
 * Step     55  Leave Count  4370  | Enter Row   9  L 16  R 22 | Leave Row   9  L 12  R 10 | Energy     0 +   120 =   120 
 * Step     22  Leave Count  4380  | Enter Row   9  L 16  R 23 | Leave Row   9  L  1  R  8 | Energy     0 +     8 =     8 
 * Step     28  Leave Count  4390  | Enter Row   9  L 17  R  0 | Leave Row   9  L  5  R  7 | Energy     0 +    35 =    35 
 * Step     28  Leave Count  4400  | Enter Row   9  L 17  R  1 | Leave Row   9  L  5  R  8 | Energy     0 +    40 =    40 
 * Step     28  Leave Count  4410  | Enter Row   9  L 17  R  2 | Leave Row   9  L  5  R  9 | Energy     0 +    45 =    45 
 * Step     28  Leave Count  4420  | Enter Row   9  L 17  R  3 | Leave Row   9  L  5  R 10 | Energy     0 +    50 =    50 
 * Step     28  Leave Count  4430  | Enter Row   9  L 17  R  4 | Leave Row   9  L  5  R 11 | Energy     0 +    55 =    55 
 * Step     28  Leave Count  4440  | Enter Row   9  L 17  R  5 | Leave Row   9  L  5  R 12 | Energy     0 +    60 =    60 
 * Step     28  Leave Count  4450  | Enter Row   9  L 17  R  6 | Leave Row   9  L  5  R 13 | Energy     0 +    65 =    65 
 * Step     28  Leave Count  4460  | Enter Row   9  L 17  R  7 | Leave Row   9  L  5  R 14 | Energy     0 +    70 =    70 
 * Step     28  Leave Count  4470  | Enter Row   9  L 17  R  8 | Leave Row   9  L  5  R 15 | Energy     0 +    75 =    75 
 * Step     28  Leave Count  4480  | Enter Row   9  L 17  R  9 | Leave Row   9  L  5  R 16 | Energy     0 +    80 =    80 
 * Step     28  Leave Count  4490  | Enter Row   9  L 17  R 10 | Leave Row   9  L  5  R 17 | Energy     0 +    85 =    85 
 * Step     28  Leave Count  4500  | Enter Row   9  L 17  R 11 | Leave Row   9  L  5  R 18 | Energy     0 +    90 =    90 
 * Step     28  Leave Count  4510  | Enter Row   9  L 17  R 12 | Leave Row   9  L  5  R 19 | Energy     0 +    95 =    95 
 * Step     28  Leave Count  4520  | Enter Row   9  L 17  R 13 | Leave Row   9  L  5  R 20 | Energy     0 +   100 =   100 
 * Step     28  Leave Count  4530  | Enter Row   9  L 17  R 14 | Leave Row   9  L  5  R 21 | Energy     0 +   105 =   105 
 * Step     28  Leave Count  4540  | Enter Row   9  L 17  R 15 | Leave Row   9  L  5  R 22 | Energy     0 +   110 =   110 
 * Step     28  Leave Count  4550  | Enter Row   9  L 17  R 16 | Leave Row   9  L  5  R 23 | Energy     0 +   115 =   115 
 * Step     15  Leave Count  4560  | Enter Row   9  L 17  R 17 | Leave Row   9  L 20  R 20 | Energy     0 +   400 =   400 
 * Step     58  Leave Count  4570  | Enter Row   9  L 17  R 18 | Leave Row   2  L  9  R 10 | Energy     0 +    90 =    90 
 * Step     45  Leave Count  4580  | Enter Row   9  L 17  R 19 | Leave Row   9  L 10  R  4 | Energy     0 +    40 =    40 
 * Step     27  Leave Count  4590  | Enter Row   9  L 17  R 20 | Leave Row   9  L  4  R  3 | Energy     0 +    12 =    12 
 * Step     48  Leave Count  4600  | Enter Row   9  L 17  R 21 | Leave Row   9  L 10  R 10 | Energy     0 +   100 =   100 
 * Step     92  Leave Count  4610  | Enter Row   9  L 17  R 22 | Leave Row   2  L 20  R 21 | Energy     0 +   420 =   420 
 * Step     28  Leave Count  4620  | Enter Row   9  L 17  R 23 | Leave Row   9  L  5  R  7 | Energy     0 +    35 =    35 
 * Step     28  Leave Count  4630  | Enter Row   9  L 18  R  0 | Leave Row   9  L  6  R  7 | Energy     0 +    42 =    42 
 * Step     28  Leave Count  4640  | Enter Row   9  L 18  R  1 | Leave Row   9  L  6  R  8 | Energy     0 +    48 =    48 
 * Step     28  Leave Count  4650  | Enter Row   9  L 18  R  2 | Leave Row   9  L  6  R  9 | Energy     0 +    54 =    54 
 * Step     28  Leave Count  4660  | Enter Row   9  L 18  R  3 | Leave Row   9  L  6  R 10 | Energy     0 +    60 =    60 
 * Step     28  Leave Count  4670  | Enter Row   9  L 18  R  4 | Leave Row   9  L  6  R 11 | Energy     0 +    66 =    66 
 * Step     28  Leave Count  4680  | Enter Row   9  L 18  R  5  * 
 */
