package de.ea234.aoc2026.day10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;

/**
 * <pre>
 * --- Day 10: Icy Expanse ---
 * https://adventofcode.com/2026/day/10
 *
 *
 * Maze Solving:
 * --- AOC 2024 - Day 16: Reindeer Maze ---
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
 * </pre>
 */
public class Day10_IcyExpanse
{

  private static final char    CHAR_PATH          = '.';

  private static final char    CHAR_WALL          = '#';

  private static final char    CHAR_ROBOT         = '@';

  private static final char    CHAR_SHELTER       = 'S';

  private static final char    CHAR_NO_MAP        = '_';

  private static final char    CHAR_TEMP_PATH     = 'P';

  private static final int     MAP_INDEX_INPUT    = 0;

  private static final int     MAP_INDEX_WORK     = 1;

  private static final int     MAP_INDEX_PATH     = 2;

  private static final String  STR_COMBINE_SPACER = "   ";

  private static Properties    prop_map           = null;

  public static void main( String[] args )
  {
    var test_input = new ArrayList< String >();

    //test_input.add( "###################" );
    //test_input.add( "#@#...#@....#@....#" );
    //test_input.add( "#.#.#.#.###.#.#####" );
    //test_input.add( "#...#.#.#.#.#.#...#" );
    //test_input.add( "#.#####.#.#.#.#.#.#" );
    //test_input.add( "#....S#...#S#...#S#" );
    //test_input.add( "###################" );
    //test_input.add( "" );
    //test_input.add( "#########################" );
    //test_input.add( "#@..#.#@....#@..#.#@....#" );
    //test_input.add( "#.###.#.#####.#.#.#####.#" );
    //test_input.add( "#.....#.#...#.#.#.#.#...#" );
    //test_input.add( "#####.#.#.###.###.#.#.###" );
    //test_input.add( "#....S#....S#....S#....S#" );
    //test_input.add( "#########################" );
    //test_input.add( "" );
    //test_input.add( "#########################" );
    //test_input.add( "#@..#...#@....#.#@......#" );
    //test_input.add( "#.#.#.#.#.#####.#.#.#####" );
    //test_input.add( "#.#...#.#.#.....#.#.....#" );
    //test_input.add( "#.#######.#.###.#.#####.#" );
    //test_input.add( "#...#...#.#...#.#.#...#.#" );
    //test_input.add( "#.#.#.###.###.#.#.###.#.#" );
    //test_input.add( "#.#....S#.....#S#...#..S#" );
    //test_input.add( "#########################" );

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

    System.exit( 0 );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "----------------------------------------------------------------------" );
    }

    int map_height = pListInput.size();

    int map_width = pListInput.get( 0 ).length();

    int cur_map_index = 0;

    /*
     * *******************************************************************************************************
     * Create a map from the input. 
     * *******************************************************************************************************
     */

    prop_map = new Properties();

    for ( int cur_row = 0; cur_row < map_height; cur_row++ )
    {
      var cur_line = pListInput.get( cur_row );

      for ( int cur_col = 0; cur_col < map_width; cur_col++ )
      {
        var cur_char = cur_line.charAt( cur_col );

        setMapChar( MAP_INDEX_INPUT, cur_row, cur_col, cur_char );

        setMapChar( MAP_INDEX_WORK,  cur_row, cur_col, cur_char );
      }
    }

    /*
     * *******************************************************************************************************
     * Determine start and endposition 
     * *******************************************************************************************************
     */

    int robot_start_row = 0;
    int robot_start_col = 0;

    int shelter_row = 0;
    int shelter_col = 0;

    for ( int cur_row = 0; cur_row < map_height; cur_row++ )
    {
      var cur_line = pListInput.get( cur_row );

      for ( int cur_col = 0; cur_col < map_width; cur_col++ )
      {
        var cur_char = getMapChar( MAP_INDEX_INPUT, cur_row, cur_col );

        if ( cur_char == CHAR_ROBOT )
        {
          robot_start_row = cur_row;
          robot_start_col = cur_col;
        }
        else if ( cur_char == CHAR_SHELTER )
        {
          shelter_row = cur_row;
          shelter_col = cur_col;
        }
      }
    }

    devastating_recursion_prevent_counter = 0;

    var path_string = new StringBuilder();

    int step_count = doPath( "start", cur_map_index, robot_start_row, robot_start_col, 0, path_string );

    if ( pKnzDebug )
    {
      String debug_map_1 = getDebugMap( map_height, map_width, MAP_INDEX_INPUT );

      String debug_map_2 = getDebugMap( map_height, map_width, MAP_INDEX_WORK );

      String debug_map_3 = getDebugMap( map_height, map_width, MAP_INDEX_PATH );

      wl( "" );
      wl( combineStrings( debug_map_1, debug_map_2 ) );
      wl( "" );
    }

    wl( "" );
    wl( "Path instructions " + path_string.reverse().toString().substring( 1 ) );
    wl( "" );
    wl( "step_count = " + step_count );
    wl( "" );
  }

  private static int devastating_recursion_prevent_counter = 0;

  private static int doPath( String pDirection, int pMap, int pRow, int pCol, int pStepCount, StringBuilder pPath )
  {
    devastating_recursion_prevent_counter++;

    if ( devastating_recursion_prevent_counter == 1120 )
    {
      wl( "doPath  Max Iteration - End " );

      return -2;
    }

    /*
     * Get the current char from the map
     */
    char cur_char = getMapChar( MAP_INDEX_WORK, pRow, pCol );

    /*
     * If the current char is a wall (=Crystal), the move ist not possible.
     * return -1
     */
    if ( cur_char == CHAR_WALL )
    {
      wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %5d - Cur Char %s - hit wall", pDirection, pRow, pCol, pStepCount, cur_char ) );

      return -1;
    }

    /*
     * If the current char is an already used coordinates, the 
     * move is possible, but the algorithm was already there.
     * return -1
     */
    if ( cur_char == CHAR_TEMP_PATH )
    {
      wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %5d - Cur Char %s - hit path", pDirection, pRow, pCol, pStepCount, cur_char ) );

      return -1;
    }

    /*
     * If the current coordinates are outside the map, the 
     * current char is "CHAR_NO_MAP". This move is not 
     * possible return -1
     */
    if ( cur_char == CHAR_NO_MAP )
    {
      wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %5d - Cur Char %s - hit no map", pDirection, pRow, pCol, pStepCount, cur_char ) );

      return -1;
    }

    /*
     * If the current char is the shelter, the goal is found.
     * Return the stepcounter.
     * 
     * In the current version of this algorithm, this will never be the case.
     * Thats because the recursion algorithm won't step into recursion when 
     * the shelter is found (see instructions below)
     */
    if ( cur_char == CHAR_SHELTER )
    {
      wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %5d - Cur Char %s - ### SHELTER ###", pDirection, pRow, pCol, pStepCount, cur_char ) );

      return pStepCount;
    }

    /*
     * Place a temp character in the work map, so the algorithm 
     * will not go, where it came from.
     */
    setMapChar( MAP_INDEX_WORK, pRow, pCol, CHAR_TEMP_PATH );

    /*
     * Determine the 4 surrounding coordinates
     */
    char char_up    = getMapChar( MAP_INDEX_WORK, pRow - 1, pCol     );
    char char_down  = getMapChar( MAP_INDEX_WORK, pRow + 1, pCol     );
    char char_left  = getMapChar( MAP_INDEX_WORK, pRow,     pCol - 1 );
    char char_right = getMapChar( MAP_INDEX_WORK, pRow,     pCol + 1 );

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
       * The result step count is one more.
       */
      wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %5d - Cur Char %s - up %s - down %s - left %s - right %s - ### SHELTER ###", pDirection, pRow, pCol, pStepCount, cur_char, char_up, char_down, char_left, char_right ) );

      result_step_count = pStepCount + 1;
    }
    else
    {
      wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %5d - Cur Char %s - up %s - down %s - left %s - right %s", pDirection, pRow, pCol, pStepCount, cur_char, char_up, char_down, char_left, char_right ) );

      /*
       * If in the shelter is not found, than determine the next move.
       * The next move is prohibited, if the according char-variable is 
       * not a path.
       */
      if ( char_down == CHAR_PATH )                                     result_step_count = doPath( "Down",  pMap, pRow + 1, pCol,     pStepCount + 1, pPath );

      if ( ( char_right == CHAR_PATH ) && ( result_step_count == -1 ) ) result_step_count = doPath( "Right", pMap, pRow,     pCol + 1, pStepCount + 1, pPath );

      if ( ( char_up == CHAR_PATH    ) && ( result_step_count == -1 ) ) result_step_count = doPath( "Up",    pMap, pRow - 1, pCol,     pStepCount + 1, pPath );

      if ( ( char_left == CHAR_PATH  ) && ( result_step_count == -1 ) ) result_step_count = doPath( "Left",  pMap, pRow,     pCol - 1, pStepCount + 1, pPath );
    }

    if ( result_step_count != -1 )
    {
      setMapChar( MAP_INDEX_WORK, pRow, pCol, '+' );

      setMapChar( MAP_INDEX_PATH, pRow, pCol, 'P' );

      pPath.append( pDirection.charAt( 0 ) );
    }

    return result_step_count;
  }

  private static void setMapChar( int pMap, int pRow, int pCol, char pChar )
  {
    prop_map.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getMapChar( int pMap, int pRow, int pCol )
  {
    return prop_map.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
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

  private static void wl( String pString ) // wl = short for "write log"
  {
    System.out.println( pString );
  }

}
