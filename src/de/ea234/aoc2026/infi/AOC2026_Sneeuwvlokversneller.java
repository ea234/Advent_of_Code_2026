package de.ea234.aoc2026.infi;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

/**
 * <pre>
 * 
 * https://aoc.infi.nl/2026
 *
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
 * </pre>
 */
public class AOC2026_Sneeuwvlokversneller
{
  private static final char   CHAR_MIRROR_DOWN_TURN_LEFT   = '/';

  private static final char   CHAR_MIRROR_DOWN_TURN_RIGHT  = '\\';

  private static final char   CHAR_MIRROR_UP_TURN_LEFT     = '\\';

  private static final char   CHAR_MIRROR_UP_TURN_RIGHT    = '/';

  private static final char   CHAR_MIRROR_LEFT_TURN_LEFT   = '/';

  private static final char   CHAR_MIRROR_LEFT_TURN_RIGHT  = '\\';

  private static final char   CHAR_MIRROR_RIGHT_TURN_LEFT  = '\\';

  private static final char   CHAR_MIRROR_RIGHT_TURN_RIGHT = '/';

  private static final char   CHAR_SPINNER                 = '+';

  private static final char   CHAR_FREE_SPACE              = '.';

  private static final char   CHAR_NO_MAP                  = '_';

  private static final char   CHAR_SNOWFLAKE_PATH          = '*';

  private static final char   DIRECTION_UP                 = 'U';

  private static final char   DIRECTION_DOWN               = 'D';

  private static final char   DIRECTION_LEFT               = 'L';

  private static final char   DIRECTION_RIGHT              = 'R';

  private static final String STR_COMBINE_SPACER           = "     ";

  private static final int    MAP_INDEX_INPUT              = 0;

  private static Properties   map_grid                     = null;

  private static int          grid_height                  = -1;

  private static int          grid_width                   = -1;

  public static void main( String[] args )
  {
    var test_input = new ArrayList< String >();

    test_input.add( "/.\\\\\\+/" );
    test_input.add( "\\+++\\.+.\\." );
    test_input.add( "/+\\\\\\////\\" );
    test_input.add( "/+/\\+\\+\\\\\\" );
    test_input.add( "++\\+/.\\.\\+" );
    test_input.add( "\\.\\/++//++" );
    test_input.add( "//.\\..+/.." );
    test_input.add( "+\\+++\\/+/+" );
    test_input.add( "/++++/\\.\\+/" );
    test_input.add( "//+\\\\.\\+.." );

    calculate01( test_input, true );

    //calculate01( getListProd(), true );

    System.exit( 0 );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {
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

    wl( getDebugMap( MAP_INDEX_INPUT ) );
  }

  private static void setInputMapChar( int pMap, int pRow, int pCol, char pChar )
  {
    map_grid.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getInputMapChar( int pMap, int pRow, int pCol )
  {
    return map_grid.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
  }

  private static char getInputMapChar( int pMap, int pRow, int pCol, String pDefaultChar )
  {
    return map_grid.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, pDefaultChar ).charAt( 0 );
  }

  private static String getDebugMap( int pMapNr )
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
    RIGHT ( 0, 1 ), LEFT ( 0, -1 ), UP ( -1, 0 ), DOWN ( 1, 0 );

    private final int delta_row;

    private final int delta_column;

    Direction( int pDeltaRow, int pDeltaColumn )
    {
      this.delta_row = pDeltaRow;
      
      this.delta_column = pDeltaColumn;
    }

    public int getDeltaRow()
    {
      return delta_row;
    }

    public int getDeltaColumn()
    {
      return delta_column;
    }
  }

  private static class SnowFlake
  {
    private int        row_pos        = 0;

    private int        col_pos        = 0;

    private Direction  move_direction = Direction.RIGHT;

    private int        move_map_nr    = 0;

    private Properties move_maps      = null;

    public SnowFlake()
    {
      reset();
    }
    
    public void reset()
    {
      row_pos = 0;
      col_pos = 0;
      
      move_map_nr = 0;
      
      move_maps = new Properties();
      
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

    public int doMove()
    {
      int new_row = row_pos + move_direction.getDeltaRow();
      int new_col = col_pos + move_direction.getDeltaColumn();
      
      int did_leave_the_box_to_the_right = 0;
      
      /*
       * Check the path map, wether the current location was already visited.
       * If the spot was visited, there is no mirror or spinner at that location. 
       */
      char cur_map_char = getMoveMapChar( move_map_nr, new_row, new_col );
      
      if ( cur_map_char == CHAR_NO_MAP ) 
      {
        /*
         * If the location was not visited, get the char from the global map
         */
        cur_map_char = getInputMapChar( MAP_INDEX_INPUT, new_row, new_col );
    
      }

      /*
       * 
       */
      
      if ( move_direction == Direction.RIGHT ) 
      {
             if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_LEFT  ) { move_direction = Direction.UP;   }
        else if ( cur_map_char == CHAR_MIRROR_RIGHT_TURN_RIGHT ) { move_direction = Direction.DOWN; }
        else if ( cur_map_char == CHAR_SPINNER                 ) {  }
      }
      else if ( move_direction == Direction.LEFT ) 
      {
             if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_LEFT  ) { move_direction = Direction.DOWN; }
        else if ( cur_map_char == CHAR_MIRROR_LEFT_TURN_RIGHT ) { move_direction = Direction.UP;   }
        else if ( cur_map_char == CHAR_SPINNER                ) {  }
      }
      else if ( move_direction == Direction.UP ) 
      {
             if ( cur_map_char == CHAR_MIRROR_UP_TURN_LEFT  ) { move_direction = Direction.LEFT;  }
        else if ( cur_map_char == CHAR_MIRROR_UP_TURN_RIGHT ) { move_direction = Direction.RIGHT; }
        else if ( cur_map_char == CHAR_SPINNER              ) {  }
      }        
      else if ( move_direction == Direction.DOWN ) 
      {
             if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_LEFT  ) { move_direction = Direction.RIGHT; }
        else if ( cur_map_char == CHAR_MIRROR_DOWN_TURN_RIGHT ) { move_direction = Direction.LEFT;  }
        else if ( cur_map_char == CHAR_SPINNER                ) {  }
      }        
      
      /*
       * Update position variables
       */
      row_pos = new_row;      
      col_pos = new_col;
      
      /*
       * Set the snowflake path char to the current position in the 
       * current map. Mark the location as visited.
       */
      setMoveMapChar( move_map_nr, new_row, new_col, CHAR_SNOWFLAKE_PATH );
      
      /*
       * Return the information, wether the snowflake has exited the box on the right 
       */
      return did_leave_the_box_to_the_right;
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
