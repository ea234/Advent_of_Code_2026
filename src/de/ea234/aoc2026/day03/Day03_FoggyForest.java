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
 *
 * ----------------------------------------
 * #...#
 * .....
 * .....
 * .....
 * #...#
 * 
 * 
 * Result Part 1:  1
 * 
 * ----------------------------------------
 * .#..#
 * .....
 * .....
 * .#..#
 * .....
 * 
 * 
 * Result Part 1:  1
 * 
 * ----------------------------------------
 * .....
 * .....
 * .##..
 * .##..
 * .....
 * 
 * 
 * Result Part 1:  1
 * 
 * ----------------------------------------
 * #.###
 * .##.#
 * ##.##
 * .#.#.
 * .##.#
 * 
 * 
 * Result Part 1:  1
 * 
 * ----------------------------------------
 * #..#
 * .##.
 * .##.
 * #..#
 * 
 * 
 * Result Part 1:  2
 * 
 * ----------------------------------------
 * #...#
 * .....
 * ..#.#
 * .....
 * #.#.#
 * 
 * 
 * Result Part 1:  2
 * 
 * ----------------------------------------
 * #...#..
 * .......
 * ..#...#
 * .......
 * #...#..
 * .......
 * ..#...#
 * 
 * 
 * Result Part 1:  2
 * 
 * ----------------------------------------
 * .##..
 * .##.#
 * .....
 * #.##.
 * ..##.
 * 
 * 
 * Result Part 1:  2
 * 
 * ----------------------------------------
 * #.#.#
 * .....
 * #.#.#
 * .....
 * #.#.#
 * 
 * 
 * Result Part 1:  5
 * 
 * ----------------------------------------
 * #####
 * #####
 * #####
 * #####
 * #####
 * 
 * 
 * Result Part 1:  30
 * 
 * ----------------------------------------
 * Result Part 1:  279
 * 
 * </pre>
 */
public class Day03_FoggyForest
{
  private static final char CHAR_TREE      = '#';

  private static final char CHAR_SPACE     = '.';

  public static void main( String[] args )
  {
    calculate01( "#...#,.....,.....,.....,#...#", 1, true );
    calculate01( ".#..#,.....,.....,.#..#,.....", 1, true );
    calculate01( ".....,.....,.##..,.##..,.....", 1, true );
    calculate01( "#.###,.##.#,##.##,.#.#.,.##.#", 1, true );

    calculate01( "#..#,.##.,.##.,#..#", 2, true );
    calculate01( "#...#,.....,..#.#,.....,#.#.#", 2, true );
    calculate01( "#...#..,.......,..#...#,.......,#...#..,.......,..#...#", 2, true );
    calculate01( ".##..,.##.#,.....,#.##.,..##.", 2, true );

    calculate01( "#.#.#,.....,#.#.#,.....,#.#.#", 5, true );
    calculate01( "#####,#####,#####,#####,#####", 30, true );

    calculate01( getListProd(), -1, false );
    
    System.exit( 0 );
  }


  private static void calculate01( List< String > string_list, int pExpectedSquareCount, boolean pKnzDebug )
  {
    calculate01( String.join(",", string_list), pExpectedSquareCount, pKnzDebug );
  }

  private static void calculate01( String pString, int pExpectedSquareCount, boolean pKnzDebug )
  {
    wl( "----------------------------------------" );

    /*
     * *******************************************************************************************************
     * Create a forrest map from the input string
     * *******************************************************************************************************
     */
    ForrestMap fmap = new ForrestMap( pString );

    if ( pKnzDebug )
    {
      wl( fmap.getDebugMap() );
      wl( "" );
    }

    /*
     * *******************************************************************************************************
     * Save "width" and "height" in local variables (ForrestMap needed?)  
     * *******************************************************************************************************
     */
    int map_height = fmap.getHeight();
    int map_width = fmap.getWidth();

    /*
     * *******************************************************************************************************
     * Get all tree positions and save them to a list 
     * *******************************************************************************************************
     */

    Properties prop_trees = new Properties();

    List< TreeCoordinate > clist = new ArrayList< TreeCoordinate >();

    for ( int cur_row = 0; cur_row < map_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < map_width; cur_col++ )
      {
        if ( fmap.get( cur_row, cur_col ) == CHAR_TREE )
        {
          /*
           * Add a new Tree-Coordinate to the List
           */
          clist.add( new TreeCoordinate( cur_row, cur_col ) );

          /*
           * Add a marker position to the properties
           */
          prop_trees.setProperty( "R" + cur_row + "C" + cur_col, "#" );
        }
      }
    }

    /*
     * *******************************************************************************************************
     * Get all tree positions and save them to a list 
     * *******************************************************************************************************
     */

    int tree_square_count = 0;
    
    for ( int index_a = 0; index_a < clist.size(); index_a++ )
    {
      TreeCoordinate tree_a = clist.get( index_a );

      for ( int index_b = index_a + 1; index_b < clist.size(); index_b++ )
      {
        TreeCoordinate tree_b = clist.get( index_b );
        
        if ( tree_a.isSameRow( tree_b ) )
        {
          /*
           * Calc the distance in the column
           */
          int distance_col = tree_a.getDistanceCol( tree_b );
          
          /*
           * Check for the matching corners
           */
          String corner_bottom_left = prop_trees.getProperty( "R" + ( tree_a.row() + distance_col ) + "C" + tree_a.column(), null );
          
          String corner_bottom_right = prop_trees.getProperty( "R" + ( tree_b.row() + distance_col ) + "C" + tree_b.column(), null );
          
          /*
           * If both corners are present, a square is found
           */
          if ( ( corner_bottom_left != null ) && ( corner_bottom_right != null ) )
          {
            tree_square_count++;
          }
        }
      }
    }

    wl( "Result Part 1:  " + tree_square_count );
    //wl( "Result Part 2 " + result_part_02 );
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
    public boolean isSameRow( TreeCoordinate pB )
    {
      return this.row == pB.row();
    }
    
    public int getDistanceRow( TreeCoordinate pB ) 
    {
      return pB.row() - this.row;
    }
    
    public int getDistanceCol( TreeCoordinate pB ) 
    {
      return pB.column() - this.column;
    }    
  }

  private static class ForrestMap
  {
    private int    m_width  = -1;

    private int    m_height = -1;

    private char[] m_data   = null;

    public ForrestMap( String input )
    {
      String[] rows = input.split( "," );

      m_height = rows.length;
      
      m_width = rows[ 0 ].length();

      m_data = input.replace( ",", "" ).toCharArray();
    }

    public int getWidth()
    {
      return m_width;
    }

    public int getHeight()
    {
      return m_height;
    }

    public char get( int pRow, int pColumn )
    {
      return m_data[ ( pRow * m_width ) + pColumn ];
    }

    public String getDebugMap()
    {
      StringBuilder result_str = new StringBuilder();

      for ( int cur_row = 0; cur_row < m_height; cur_row++ )
      {

        for ( int cur_col = 0; cur_col < m_width; cur_col++ )
        {
          result_str.append( get( cur_row, cur_col ) );
        }

        result_str.append( "\n" );
      }

      return result_str.toString();
    }
  }

}
