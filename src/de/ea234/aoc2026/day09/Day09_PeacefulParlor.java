package de.ea234.aoc2026.day09;

import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;

/**
 * <pre>
 * --- Day 9: Peaceful Parlor ---
 * https://adventofcode.com/2026/day/9
 *
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day09/Day09_PeacefulParlor.java
 * 
 * Challenge 2023 Day 10 - Pipe Maze
 * https://adventofcode.com/2023/day/10
 * https://github.com/ea234/Advent_of_Code_2023/blob/main/src/day_10__Pipe_Maze.ts
 * 
 * 
 * </pre>
 */
public class Day09_PeacefulParlor
{
  private static final char                          CHAR_TRACE_VERTICAL                = '|';

  private static final char                          CHAR_TRACE_HORIZONTAL              = '-';

  private static final char                          CHAR_TRACE_ABOVE_AND_RIGHT         = 'L';

  private static final char                          CHAR_TRACE_ABOVE_AND_LEFT          = 'J';

  private static final char                          CHAR_TRACE_BELOW_AND_RIGHT         = 'F';

  private static final char                          CHAR_TRACE_BELOW_AND_LEFT          = '7';

  private static final char                          CHAR_NO_TRACE                      = '.';

  private static final char                          CHAR_NO_MAP                        = 'X';

  private static final char                          CHAR_ANY                           = 'C';

  private static final int                           MICROSECONDS_TRACE_VERTICAL        = 2;

  private static final int                           MICROSECONDS_TRACE_HORIZONTAL      = 3;

  private static final int                           MICROSECONDS_TRACE_ABOVE_AND_RIGHT = 11;

  private static final int                           MICROSECONDS_TRACE_ABOVE_AND_LEFT  = 13;

  private static final int                           MICROSECONDS_TRACE_BELOW_AND_RIGHT = 5;

  private static final int                           MICROSECONDS_TRACE_BELOW_AND_LEFT  = 7;

  private static final String                        STRING_NO_TRACE                    = ".";

  private static final String                        STRING_NO_MAP                      = "X";

  private static final char                          CHAR_OBSTRUCTION                   = '#';

  private static final String                        STR_COMBINE_SPACER                 = "   ";

  private static final char[]                        VALID_CHARS                        = { CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_OBSTRUCTION, CHAR_TRACE_VERTICAL, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_ABOVE_AND_RIGHT, CHAR_TRACE_ABOVE_AND_LEFT, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_BELOW_AND_LEFT };

  private static final Integer                       ZERO_COST                          = Integer.valueOf( 0 );

  private static final HashMap< Character, Integer > hash_map_print_time                = new HashMap< Character, Integer >();

  private static final HashMap< String, Character >  deduce_map                         = new HashMap< String, Character >();

  private static Properties                          pcb_map                            = null;

  public static void main( String[] args )
  {
    calculate01( "...#..,......,F...F.,L..7..,......,...#..", true );

    System.exit( 0 );
  }

  private static void calculate01( String pString, boolean pKnzDebug )
  {
    hash_map_print_time.put( CHAR_TRACE_VERTICAL, MICROSECONDS_TRACE_VERTICAL );
    hash_map_print_time.put( CHAR_TRACE_HORIZONTAL, MICROSECONDS_TRACE_HORIZONTAL );
    hash_map_print_time.put( CHAR_TRACE_ABOVE_AND_RIGHT, MICROSECONDS_TRACE_ABOVE_AND_RIGHT );
    hash_map_print_time.put( CHAR_TRACE_ABOVE_AND_LEFT, MICROSECONDS_TRACE_ABOVE_AND_LEFT );
    hash_map_print_time.put( CHAR_TRACE_BELOW_AND_RIGHT, MICROSECONDS_TRACE_BELOW_AND_RIGHT );
    hash_map_print_time.put( CHAR_TRACE_BELOW_AND_LEFT, MICROSECONDS_TRACE_BELOW_AND_LEFT );

    /*
     * *******************************************************************************************************
     * Converting the input string into an array of int
     * *******************************************************************************************************
     */
    List< String > string_list = Arrays.stream( pString.trim().split( "," ) ).map( String::trim ).collect( Collectors.toList() );

    calculate01( string_list, pKnzDebug );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {
    int map_height = pListInput.size();

    int map_width = pListInput.get( 0 ).length();

    int cur_iteration = 0;

    /*
     * *******************************************************************************************************
     * Create a pcb map from the input at iteration nr 0 
     * *******************************************************************************************************
     */

    pcb_map = new Properties();

    for ( int cur_row = 0; cur_row < map_height; cur_row++ )
    {
      var cur_line = pListInput.get( cur_row );

      for ( int cur_col = 0; cur_col < map_width; cur_col++ )
      {
        var cur_char = cur_line.charAt( cur_col );

        if ( cur_char != CHAR_NO_TRACE )
        {
          setPcbChar( cur_iteration, cur_row, cur_col, cur_char );
        }
      }
    }

    /*
     * *******************************************************************************************************
     * Deduce Row by Row 
     * *******************************************************************************************************
     */
    setUpDeduceList();

    for ( int cur_row = 0; cur_row < map_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < map_width; cur_col++ )
      {
        deduceTrace( cur_iteration, cur_iteration + 1, cur_row, cur_col );
      }

      cur_iteration++;

      break;
    }

    if ( pKnzDebug )
    {
      String debug_map_1 = getDebugMap( map_height, map_width, 0 );

      String debug_map_2 = getDebugMap( map_height, map_width, 1 );

      wl( combineStrings( debug_map_1, debug_map_2 ) );

      wl( "" );
      wl( "" );
    }

    int result_part_1 = calcCostToPrint( map_height, map_width, 0 );

    wl( "Result Part 1 = " + result_part_1 );
    wl( "" );
  }

  private static void setPcbChar( int pIteration, int pRow, int pCol, char pChar )
  {
    pcb_map.setProperty( "I" + pIteration + "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getPcbChar( int pIteration, int pRow, int pCol )
  {
    return pcb_map.getProperty( "I" + pIteration + "R" + pRow + "C" + pCol, STRING_NO_TRACE ).charAt( 0 );
  }

  private static String getDebugMap( int grid_height, int grid_width, int pMapNr )
  {
    var debug_map = new StringBuilder();

    for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
      {
        debug_map.append( getPcbChar( pMapNr, cur_row, cur_col ) );
      }

      debug_map.append( "\n" );
    }

    return debug_map.toString();
  }

  private static int calcCostToPrint( int grid_height, int grid_width, int pMapNr )
  {
    int amount_cost_to_print = 0;

    for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
      {
        amount_cost_to_print += hash_map_print_time.getOrDefault( getPcbChar( pMapNr, cur_row, cur_col ), ZERO_COST ).intValue();
      }
    }

    return amount_cost_to_print;
  }

  private static int deduceTrace( int pIterationFrom, int pIterationTo, int pRow, int pCol )
  {
    var char_cur_position = getPcbChar( pIterationFrom, pRow, pCol );

    if ( char_cur_position != CHAR_NO_MAP )
    {
      if ( char_cur_position == CHAR_NO_TRACE )
      {
        var char_above = getPcbChar( pIterationFrom, pRow - 1, pCol );
        var char_below = getPcbChar( pIterationFrom, pRow + 1, pCol );
        var char_left = getPcbChar( pIterationFrom, pRow, pCol - 1 );
        var char_right = getPcbChar( pIterationFrom, pRow, pCol + 1 );

        char_cur_position = getDeduceItem( char_above, char_below, char_left, char_right );

        if ( ( char_cur_position != CHAR_NO_TRACE ) && ( char_cur_position != CHAR_NO_MAP ) )
        {
          /*
           * Set a new character to the map, where before was no character
           */
          setPcbChar( pIterationTo, pRow, pCol, char_cur_position );

          return 1;
        }
        else
        {
          /*
           * Prohibit the transfer of the character "NO_TRACE" to the new map.
           * Reduce the amount of memory allocation.
           * 
           * The deduced character is "NO_TRACE"
           */
          return 0;
        }
      }

      /*
       * Transfer the already known character to the new map
       */

      setPcbChar( pIterationTo, pRow, pCol, char_cur_position );
    }

    return 0;
  }

  private static void setDeduceItem( char pCharAbove, char pCharBelow, char pCharLeft, char pCharRight, char pCharResult )
  {
    deduce_map.put( "" + pCharAbove + pCharBelow + pCharLeft + pCharRight, pCharResult );
  }

  private static void setDeduceItem1( char[] pCharAbove, char pCharBelow, char pCharLeft, char pCharRight, char pCharResult )
  {
    for ( char x : pCharAbove )
    {
      deduce_map.put( "" + x + pCharBelow + pCharLeft + pCharRight, pCharResult );
    }
  }

  private static char getDeduceItem( char pCharAbove, char pCharBelow, char pCharLeft, char pCharRight )
  {
    return deduce_map.getOrDefault( "" + pCharAbove + pCharBelow + pCharLeft + pCharRight, 'V' );
  }

  private static void setDeduceItemRecursive( char above, char below, char left, char right, char result )
  {
    char[] input = { above, below, left, right };

    expandDeduceItem( input, 0, new char[ 4 ], result );
  }

  private static void expandDeduceItem( char[] pInput, int pCharPosition, char[] pExpanded, char pCharResult )
  {
    if ( pCharPosition == 4 )
    {
      String key = new String( pExpanded );

      Character previous = deduce_map.putIfAbsent( key, pCharResult );

      if ( previous != null && previous != pCharResult )
      {
        throw new IllegalStateException( "Illegal Rule: " + key );
      }

      return;
    }

    if ( pInput[ pCharPosition ] == CHAR_ANY )
    {
      for ( char cur_valid_char : VALID_CHARS )
      {
        pExpanded[ pCharPosition ] = cur_valid_char;

        expandDeduceItem( pInput, pCharPosition + 1, pExpanded, pCharResult );
      }

    }
    else
    {
      pExpanded[ pCharPosition ] = pInput[ pCharPosition ];

      expandDeduceItem( pInput, pCharPosition + 1, pExpanded, pCharResult );
    }
  }

  private static void setUpDeduceList()
  {
    /*
     * Everything is no map
     */
    setDeduceItem( CHAR_NO_MAP, CHAR_NO_MAP, CHAR_NO_MAP, CHAR_NO_MAP, CHAR_NO_MAP );

    /*
     * Everything sourrounding no trace results in no trace
     */
    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_NO_TRACE );

    /*
     * Horizontal Trace
     */
    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL );

    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_ABOVE_AND_LEFT, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_BELOW_AND_LEFT, CHAR_TRACE_HORIZONTAL );

    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_ABOVE_AND_RIGHT, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL );

    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_ABOVE_AND_RIGHT, CHAR_TRACE_ABOVE_AND_LEFT, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_ABOVE_AND_RIGHT, CHAR_TRACE_BELOW_AND_LEFT, CHAR_TRACE_HORIZONTAL );

    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_ABOVE_AND_LEFT, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_TRACE, CHAR_NO_TRACE, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_BELOW_AND_LEFT, CHAR_TRACE_HORIZONTAL );

    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_BELOW_AND_LEFT, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_BELOW_AND_LEFT, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL );

    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_ABOVE_AND_RIGHT, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_ABOVE_AND_RIGHT, CHAR_TRACE_ABOVE_AND_LEFT, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_ABOVE_AND_RIGHT, CHAR_TRACE_BELOW_AND_LEFT, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_ABOVE_AND_LEFT, CHAR_TRACE_HORIZONTAL );
    setDeduceItem( CHAR_NO_MAP, CHAR_ANY, CHAR_TRACE_BELOW_AND_RIGHT, CHAR_TRACE_BELOW_AND_LEFT, CHAR_TRACE_HORIZONTAL );

    /*
     * Top Left Corner (above and left char is no map ) 
     */
    setDeduceItem( CHAR_NO_MAP, CHAR_TRACE_VERTICAL, CHAR_NO_MAP, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_BELOW_AND_RIGHT );

    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_BELOW_AND_RIGHT ); // might be wrong 
    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_TRACE_BELOW_AND_RIGHT ); // might be wrong 

    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_BELOW_AND_RIGHT );
    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_BELOW_AND_RIGHT );
    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_BELOW_AND_RIGHT );

    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_TRACE ); // Below and right not set
    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_TRACE ); // Below and right not set
    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_TRACE ); // Below and right not set

    /*
     * Top Row
     */
    setDeduceItem( CHAR_NO_MAP, CHAR_NO_TRACE, CHAR_NO_MAP, CHAR_TRACE_HORIZONTAL, CHAR_TRACE_BELOW_AND_RIGHT ); // might be wrong 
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
