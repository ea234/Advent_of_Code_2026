package de.ea234.aoc2026.infi;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * <pre>
 * 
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
 * Step   25   Box Leave   1  Row   4   L 10   R 10   E   100 
 * Step   72   Box Leave   2  Row   4   L  2   R  2   E   104 
 * Step  119   Box Leave   3  Row   4   L 17   R 17   E   393 
 * Step  178   Box Leave   4  Row   9   L 15   R 11   E   558 
 * Step  200   Box Leave   5  Row   9   L 23   R 19   E   995 
 * Step  254   Box Leave   6  Row   9   L 17   R  9   E  1148 
 * Step  282   Box Leave   7  Row   9   L  5   R 16   E  1228 
 * Step  342   Box Leave   8  Row   9   L  3   R  2   E  1234 
 * Step  364   Box Leave   9  Row   9   L 11   R 10   E  1344 
 * Step  386   Box Leave  10  Row   9   L 19   R 18   E  1686 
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
 * --------------------------------------------------------------------------------
 * 
 * step_count 17619
 * 
 * Energy Level 2052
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
    //test_input.add( ".+......" );
    test_input.add( "...../." );

    //calculate01( test_input, 50, true );

    test_input.clear();

    
    test_input.add( "/.\\\\\\\\\\+/\\" );
    test_input.add( "\\+++\\.+.\\."    );
    test_input.add( "/+\\\\\\////\\"   );
    test_input.add( "/+/\\+\\+\\\\\\"  );
    test_input.add( "++\\+/.\\.\\+"    );
    test_input.add( "\\.\\/++//++"     );
    test_input.add( "//.\\..+/.."      );
    test_input.add( "+\\+++/\\+/+"     );
    test_input.add( "/++++/.\\+/"      );
    test_input.add( "//+\\\\.\\+.."    );

    calculate01( test_input, -1, true );

    test_input.clear();

    //calculate01( getListProd(), 10_000_000, false );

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

    var snow_flake = new SnowFlake( grid_height, grid_width );

    int max_step_count = pDefaultMaxSteps > 10 ? pDefaultMaxSteps : 30_000;

    int count_exit_box = 0;

    int step_count     = 0;

    for ( step_count = 0; step_count < max_step_count; step_count++ )
    {
      count_exit_box += snow_flake.doMove( pKnzDebug );

      if ( count_exit_box == 10 ) break;
    }

    /*
     * *******************************************************************************************************
     * Part 2  
     * *******************************************************************************************************
     */

    
    /*
     * Check each entrance row for the result for the increase in energy gain.
     * 
     * Input for hash map: row l-spin r-spin result row output and enery gain
     */
    
    
    /*
     * *******************************************************************************************************
     * Debug output  
     * *******************************************************************************************************
     */

    if ( pKnzDebug )
    {
      wl( "" );
      wl( snow_flake.getStringDataPoints() );
      wl( "" );
      wl( snow_flake.getStringMoveMaps( 0, 5 ) );
  
      if ( count_exit_box > 5 )
      {
        wl( "" );
        wl( snow_flake.getStringMoveMaps( 6, 11 ) );
      }
    }
    
    wl( "" );
    wl( "step_count " + step_count );
    wl( "" );
    wl( "Energy Level " + snow_flake.getEnergyLevel() );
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
      this.delta_row    = pDeltaRow;

      this.delta_column = pDeltaColumn;

      this.move_char    = pMoveChar;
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

  private record DataPoint( int step, int boxLeaveCount, int rspin, int lspin, int energyLevel, int row )
  {
    public String toString()
    {
      return String.format( "Step %4d   Box Leave %3d  Row %3d   L %2d   R %2d   E %5d ", step, boxLeaveCount, row, lspin, rspin, energyLevel );
    }
  }

  private static class SnowFlake
  {
    private List< DataPoint > data_points          = null;

    private Direction         move_direction       = Direction.RIGHT;

    private Properties        move_maps            = null;

    private int               move_map_nr          = 0;

    private int               move_step_count      = 0;
    
    private int               box_leave_count      = 0;

    private int               r_spin               = 1;

    private int               l_spin               = 1;

    private int               energy_level         = 0;

    private int               row_pos              = 0;

    private int               col_pos              = 0;

    private int               index_top_wall       = -1;

    private int               index_bottom_wall    = -1;

    private int               index_left_wall      = -1;

    private int               index_right_wall     = -1;

    private int               index_upper_half_end = 0;

    public SnowFlake( int pGridHeight, int pGridWidth )
    {
      index_bottom_wall    = pGridHeight;

      index_right_wall     = pGridWidth;

      index_upper_half_end = ( grid_height - 1 ) / 2;
      
      reset( 0 );
    }

    public void reset( int pStartRow )
    {
      /*
       * Create a new list for storing the data points
       */
      data_points = new ArrayList< DataPoint >();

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
      r_spin = 1;
      l_spin = 1;

      energy_level = 0;

      /*
       * Set the row to the given row 
       */
      row_pos = pStartRow;

      /*
       * Initially the snow flake is not in the box
       * The first move will be right, to enter the box.
       * The right move will change the col_pos plus 1.
       * To get to position of row 0 and col 0, the
       * init value for col_pos has to be -1. 
       */
      col_pos = -1;

      /*
       * Set the initial move direction to RIGHT
       */
      move_direction = Direction.RIGHT;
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
      l_spin = ( l_spin % 23 ) + 1;
    }

    private void turnRight()
    {
      r_spin = ( r_spin % 23 ) + 1;
    }

    private void updateEnergyLevel()
    {
      /*
       * the new energy level is calculated as follows:
       * 
       * (e + l * r) % 94905947
       */

      energy_level = ( energy_level + ( l_spin * r_spin ) ) % 94905947;
    }

    private void changeSpinnerDirection()
    {
      if ( l_spin < r_spin )
      {
        /*
         * If l < r, the particle turns left.
         */
             if ( move_direction == Direction.LEFT  ) { move_direction = Direction.DOWN;  }
        else if ( move_direction == Direction.RIGHT ) { move_direction = Direction.UP;    }
        else if ( move_direction == Direction.DOWN  ) { move_direction = Direction.RIGHT; }
        else if ( move_direction == Direction.UP    ) { move_direction = Direction.LEFT;  }

        turnLeft();
      }
      else if ( l_spin > r_spin )
      {
        /*
         * If l > r, the particle turns right.
         */
             if ( move_direction == Direction.LEFT  ) { move_direction = Direction.UP;    }
        else if ( move_direction == Direction.RIGHT ) { move_direction = Direction.DOWN;  }
        else if ( move_direction == Direction.DOWN  ) { move_direction = Direction.LEFT;  }
        else if ( move_direction == Direction.UP    ) { move_direction = Direction.RIGHT; }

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
      if ( col_pos == -1 ) wl( "" );
      
      wl( String.format( "Step %4d  Row %3d Col %3d  Direction %-5s  Input char %s  MoveMapChar %s  lspin %2d   rspin %2d  enery %5d", move_step_count, row_pos, col_pos, move_direction, getInputMapChar( 0, row_pos, col_pos ), getMoveMapChar( move_map_nr, row_pos, col_pos ), l_spin, r_spin, energy_level ) );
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
      setMoveMapChar( move_map_nr, row_pos, col_pos, move_direction.getChar() );

      /*
       * Calculate the new position
       */
      int new_row = row_pos + move_direction.getDeltaRow();
      int new_col = col_pos + move_direction.getDeltaColumn();

      /*
       * ********************************************************************************
       * Changes in move direction for the current step, by hitting a side of the box 
       * ********************************************************************************
       */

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
        move_direction = Direction.RIGHT;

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
        move_direction = Direction.RIGHT;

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
        if ( row_pos <= index_upper_half_end )
        {
          /*
           * Upper half: turn right
           */
          turnRight();
          
          move_direction = Direction.UP;
        }
        else
        {
          /*
           * Lower half: turn left
           */
          turnLeft();         
          
          move_direction = Direction.DOWN;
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
        updateEnergyLevel();
        
        box_leave_count++;

        /*
         * Collect data points
         */
        data_points.add( new DataPoint( move_step_count, box_leave_count, r_spin, l_spin, energy_level, row_pos ) );

        /*
         * Set the column position to -1 (=reentering the room)
         * The move direction is right, so the next iteration will 
         * result in col_pos = 0.
         */
        col_pos = -1;

        /*
         * Increase the move map counter.
         * In doing so, all mirrors and spinners will be taken from the input map.
         */
        move_map_nr++;

        /*
         * Set the result value to 1 
         */
        did_leave_the_box_to_the_right = 1;
      }
      else
      {
        /*
         * If the snow flake did not leave the box or hit a side
         */

        /*
         * Check the path map, wether the current location was already visited.
         * If the spot was visited, there is no mirror or spinner at that location. 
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
               if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_LEFT  ) { move_direction = Direction.UP;   turnLeft();  }
          else if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_RIGHT ) { move_direction = Direction.DOWN; turnRight(); }
        }
        else if ( move_direction == Direction.LEFT ) 
        {
               if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_LEFT   ) { move_direction = Direction.DOWN; turnLeft();  }
          else if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_RIGHT  ) { move_direction = Direction.UP;   turnRight(); }
        }
        else if ( move_direction == Direction.UP ) 
        {
               if ( cur_map_char == CHAR_MIRROR_UP_TURN_LEFT     ) { move_direction = Direction.LEFT;  turnLeft();  }
          else if ( cur_map_char == CHAR_MIRROR_UP_TURN_RIGHT    ) { move_direction = Direction.RIGHT; turnRight(); }
        }        
        else if ( move_direction == Direction.DOWN ) 
        {
               if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_LEFT   ) { move_direction = Direction.RIGHT; turnLeft();  }
          else if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_RIGHT  ) { move_direction = Direction.LEFT;  turnRight(); }
        }        

        /*
         * Update position variables
         */
        row_pos = new_row;
        col_pos = new_col;
      }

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
    
    private int getEnergyLevel()
    {
      return energy_level;
    }

    private int getLSpin()
    {
      return l_spin;
    }
    
    private int getRSpin()
    {
      return r_spin;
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

