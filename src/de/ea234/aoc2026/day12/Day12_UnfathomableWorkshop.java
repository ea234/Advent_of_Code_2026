package de.ea234.aoc2026.day12;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * --- Day 12: Unfathomable Workshop ---
 * https://adventofcode.com/2026/day/12
 * 
 * 
 * ###################################################################################
 * 
 * Room "T":      Room "t":     Room "9":      Room "2":
 *                                             
 * 92tt9          t9tt9         92229          92299
 * 2929t          9t2tt         ttt9t          222t2
 * TTt2T          t9t9t         t2ttt          222t2
 * ttt29          tt22t         t9t29          9t222
 * 99t9t          9tt29         9tt9t          29229
 *                                             
 * ##.##          ##.##         ##.##          ##.##
 * ##..#          ##..#         ###.#          #..##
 * ..#..          ..#..         ..#..          ..#..
 * #...#          #..##         #.###          ##..#
 * ##.##          ##.##         ##.##          ##.##
 *
 * 
 *
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * ###.#  #..##  ##..#  ##..#  ###.#
 * ..#..  ..#..  ..#..  ..#..  ..#..
 * #.###  ##..#  #..##  #..##  #.###
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * 
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * #..##  ###.#  #..##  ###.#  ##..#
 * ..#..  ..#..  ..#..  ..#..  ..#..
 * ##..#  #.###  ##..#  #.###  #..##
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * 
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * ##..#  ##..#  ##..#  #..##  ##..#
 * ..#..  ..#..  ..#..  ..#..  ..#..
 * #...#  #...#  #..##  ##..#  #...#
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * 
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * ##..#  ##..#  ##..#  #..##  ###.#
 * ..#..  ..#..  ..#..  ..#..  ..#..
 * #..##  #..##  #..##  ##..#  #.###
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * 
 * ##.##  ##.##  ##.##  ##.##  ##.##
 * ###.#  ###.#  ##..#  ###.#  ##..#
 * ..#..  ..#..  ..#..  ..#..  ..#..
 * #.###  #.###  #..##  #.###  #..##
 * ##.##  ##.##  ##.##  ##.##  ##.##
 *
 * General:
 * FIRST: To get the main functionality, forgett the recursive expansion.
 *        That makes things a little bit easyer to start with. 
 * 
 * Use the room name from the recursive map as keys to more Information.
 * 
 * Is there a way up, from the current room.
 * 
 * If there is a way up, then go up.
 * The way up:
 * Entry to the tile from Entry B (Bottom), exit at entry marked with T (Top).
 * If there is a route from B to T, the stored length will be greater than 0.
 * If there isn't  a way from B to T, the stored length will be 0.
 * 
 * If the length is 0, this acts like a wall. 
 * 
 * If there is a length greater than 0, the algorithm can move upwards.
 * 
 * 
 *
 * 1. Read all Rooms from input
 * 
 * 2. In the Map (=mundane map), mark all entries with T, B, R, L
 * 
 * 3. Find all shortes routes for the Points from 2.
 * 
 * 4. Store the length and route info of a route in a Hashmap
 *     
 *      var route_info = new HashMap< String, Integer >();
 *      
 *      route_info.add( entry_a + "-" + entry_b, cur_route_length );
 *      
 *      route_info.add( "info_up", 1 for yes, 0 for no )
 *      
 *      
 *      
 *      
 * 
 * </pre>
 */
public class Day12_UnfathomableWorkshop
{
  public static void main( String[] args )
  {
    var test_input = new ArrayList< String >();

    test_input.add( "Room \"T\":" );
    test_input.add( "" );
    test_input.add( "92tt9" );
    test_input.add( "2929t" );
    test_input.add( "TTt2T" );
    test_input.add( "ttt29" );
    test_input.add( "99t9t" );
    test_input.add( "" );
    test_input.add( "##.##" );
    test_input.add( "##..#" );
    test_input.add( "..#.." );
    test_input.add( "#...#" );
    test_input.add( "##.##" );
    test_input.add( "" );
    test_input.add( "Room \"t\":" );
    test_input.add( "" );
    test_input.add( "t9tt9" );
    test_input.add( "9t2tt" );
    test_input.add( "t9t9t" );
    test_input.add( "tt22t" );
    test_input.add( "9tt29" );
    test_input.add( "" );
    test_input.add( "##.##" );
    test_input.add( "##..#" );
    test_input.add( "..#.." );
    test_input.add( "#..##" );
    test_input.add( "##.##" );
    test_input.add( "" );
    test_input.add( "Room \"9\":" );
    test_input.add( "" );
    test_input.add( "92229" );
    test_input.add( "ttt9t" );
    test_input.add( "t2ttt" );
    test_input.add( "t9t29" );
    test_input.add( "9tt9t" );
    test_input.add( "" );
    test_input.add( "##.##" );
    test_input.add( "###.#" );
    test_input.add( "..#.." );
    test_input.add( "#.###" );
    test_input.add( "##.##" );
    test_input.add( "" );
    test_input.add( "Room \"2\":" );
    test_input.add( "" );
    test_input.add( "92299" );
    test_input.add( "222t2" );
    test_input.add( "222t2" );
    test_input.add( "9t222" );
    test_input.add( "29229" );
    test_input.add( "" );
    test_input.add( "##.##" );
    test_input.add( "#..##" );
    test_input.add( "..#.." );
    test_input.add( "##..#" );
    test_input.add( "##.##" );
    test_input.add( "" );

    calculate01( test_input, true );

    //calculate01( getListProd(), true );

    System.exit( 0 );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {
    /*
     * Add an extra blank line to the input.
     * Just for reading the Room-Data.
     */
    pListInput.add( "" );

    /*
     * The room order is important.
     */
    var room_order = new ArrayList< String >();

    /*
     * A hashmap for quick access to room instances.
     */
    var hash_map = new HashMap< String, Room >();

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "Reading the room information ----------------------------------------------------------" );
    }

    for ( int cur_input_index = 0; cur_input_index < pListInput.size(); cur_input_index++ )
    {
      if ( pListInput.get( cur_input_index ).startsWith( "Room \"" ) )
      {
        Room new_room = new Room();

        cur_input_index = new_room.doDigestInput( pListInput, cur_input_index );

        hash_map.put( "" + new_room.getName(), new_room );

        room_order.add( new_room.getName() );
      }
    }

    if ( pKnzDebug )
    {
      wl( "" );

      for ( String cur_room_name : room_order )
      {
        var cur_room = hash_map.getOrDefault( cur_room_name, null );

        if ( cur_room != null )
        {
          wl( cur_room.toString() );

          wl( "Recursion Expansion" );
          wl( cur_room.getRecursionMap() );

          wl( "Map " );
          wl( cur_room.getMap() );
        }
      }
    }

    wl( "" );
  }

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day12_input.txt";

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

  private static class Room
  {
    private String         m_name           = "";

    private List< String > m_recursive_list = null;

    private List< String > m_map_list       = null;

    public Room()
    {
      /*
       * Nothing to initialize
       */
    }

    public int doDigestInput( List< String > pList, int pIndexStart )
    {
      var index_end = pIndexStart;

      /*
       * Room Names are at index 6 in the input String.
       */
      m_name = "" + pList.get( index_end ).charAt( 6 );

      /*
       * Step over blank line (... which should be there)
       */
      index_end += 2;

      /*
       * Read the information for recursive expansion
       */

      m_recursive_list = new ArrayList< String >();

      while ( !pList.get( index_end ).isBlank() )
      {
        m_recursive_list.add( pList.get( index_end ) );

        index_end++;
      }

      /*
       * Step over blank line 
       */
      index_end++;

      /*
       * Read the map information
       */
      m_map_list = new ArrayList< String >();

      while ( !pList.get( index_end ).isBlank() )
      {
        m_map_list.add( pList.get( index_end ) );

        index_end++;
      }

      /*
       * Consume the last blank line and return 
       * the end index.
       */
      return index_end++;
    }

    public String getRecursionMap()
    {
      var result_str = new StringBuilder();

      for ( String cur_string : m_recursive_list )
      {
        result_str.append( cur_string );

        result_str.append( "\n" );
      }

      return result_str.toString();
    }

    public String getMap()
    {
      var result_str = new StringBuilder();

      for ( String cur_string : m_map_list )
      {
        result_str.append( cur_string );

        result_str.append( "\n" );
      }

      return result_str.toString();
    }

    public String getName()
    {
      return m_name;
    }

    public String toString()
    {
      return "Room " + m_name;
    }
  }
}
