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
  private static final char   CHAR_TRACE_VERTICAL        = '|';

  private static final char   CHAR_TRACE_HORIZONTAL      = '-';

  private static final char   CHAR_TRACE_ABOVE_AND_RIGHT = 'L';

  private static final char   CHAR_TRACE_ABOVE_AND_LEFT  = 'J';

  private static final char   CHAR_TRACE_BELOW_AND_RIGHT = 'F';

  private static final char   CHAR_TRACE_BELOW_AND_LEFT  = '7';

  private static final char   CHAR_NO_TRACE              = '.';

  private static final char   CHAR_NO_MAP                = 'X';
  
  private static final char   CHAR_ANY                   = 'C';

  private static final String STRING_NO_TRACE            = ".";

  private static final String STRING_NO_MAP              = "X";

  private static final char   CHAR_OBSTRUCTION           = '#';

  private static final String STR_COMBINE_SPACER         = "   ";

  private static Properties   pcb_map                    = null;

  public static void main( String[] args )
  {
    calculate01( "...#..,......,F...F.,L..7..,......,...#..", true );

    System.exit( 0 );
  }

  private static void calculate01( String pString, boolean pKnzDebug )
  {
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

    if ( pKnzDebug )
    {
      String debug_map_1 = getDebugMap( map_height, map_width, 0 );

      wl( debug_map_1 );

      wl( "" );
    }

    /*
     * *******************************************************************************************************
     * Deduce Row by Row 
     * *******************************************************************************************************
     */

    wl( "" );
  }

  private static void deduceTrace( int pIterationFrom, int pIterationTo, int pRow, int pCol )
  {
    var char_cur_position = getPcbChar( pIterationFrom, pRow, pCol );
    
    if ( char_cur_position == CHAR_NO_TRACE ) 
    {
      var char_above = getPcbChar( pIterationFrom, pRow - 1, pCol );
      var char_below = getPcbChar( pIterationFrom, pRow + 1, pCol );
      var char_left = getPcbChar( pIterationFrom, pRow, pCol - 1 );
      var char_right = getPcbChar( pIterationFrom, pRow, pCol + 1 );
      
      char_cur_position = getDeduceItem( char_above, char_below, char_left, char_right );
    }
    
    setPcbChar( pIterationTo, pRow, pCol, char_cur_position );
  }

  private static void setDeduceItem( char pCharAbove, char pCharBelow, char pCharLeft, char pCharRight, char pCharResult )
  {
    if ( pCharBelow == CHAR_ANY ) 
    {
      // Iterate over all possible chars for any
    }
    
    pcb_map.setProperty( "" + pCharAbove + pCharBelow + pCharLeft + pCharRight, "" + pCharResult );
  }

  private static char getDeduceItem( char pCharAbove, char pCharBelow, char pCharLeft, char pCharRight )
  {
    return pcb_map.getProperty( "" + pCharAbove + pCharBelow + pCharLeft + pCharRight, "V" ).charAt( 0 );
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

  private static void setPcbChar( int pIteration, int pRow, int pCol, char pChar )
  {
    pcb_map.setProperty( "I" + pIteration + "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getPcbChar( int pIteration, int pRow, int pCol )
  {
    return pcb_map.getProperty( "I" + pIteration + "R" + pRow + "C" + pCol, STRING_NO_MAP ).charAt( 0 );
  }

  private static String getDebugMap( int grid_height, int grid_width, int pMapNr )
  {
    var debug_map = new StringBuilder();

    for ( int cur_x = 0; cur_x < grid_height; cur_x++ )
    {
      for ( int cur_y = 0; cur_y < grid_width; cur_y++ )
      {
        debug_map.append( getPcbChar( pMapNr, cur_x, cur_y ) );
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
