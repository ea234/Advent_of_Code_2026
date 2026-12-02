package de.ea234.aoc2026.day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * <pre>
 * --- Day 1: Dusty Shed ---
 * https://adventofcode.com/2026/day/1
 * 
 * https://www.reddit.com/r/adventofcode/comments/1y9uelt/2026_day_1_solutions
 * 
 * YSAP-Video https://www.youtube.com/watch?v=TZFB-sEw5ZI
 * 
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day01/Day1_Dusty_Shed.java
 *
 * Part 2 - The least common 3 id's
 * Descending Count   1 id  55
 * Descending Count   2 id  45
 * Descending Count   3 id  78
 * 
 * Part 1 - The most common 3 id's
 * Ascending  Map Key Count   6 id  57
 * Ascending  Map Key Count   5 id  43
 * Ascending  Map Key Count   4 id  76
 * 
 * 
 * Result Part 1 186276
 * Result Part 2 193050
 * 
 * ---------------------------------------------------------- 
 * 
 * Part 2 - The least common 3 id's
 * Descending Count   1 id 128
 * Descending Count   1 id 591
 * Descending Count   2 id 658
 * 
 * Part 1 - The most common 3 id's
 * Ascending  Map Key Count   7 id 297
 * Ascending  Map Key Count   6 id 812
 * Ascending  Map Key Count   6 id 273
 * 
 * 
 * Result Part 1 65837772
 * Result Part 2 49776384
 * 
 * 
 * </pre>
 */
public class Day1_Dusty_Shed
{
  public static void main( String[] args )
  {
    calculate01( "57,57,55,57,76,78,57,45,43,78,43,76,43,78,57,45,57,76,43,43,76", true );

    calculate01( getListProd(), true );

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

  private static void calculate01( List< String > string_list, boolean pKnzDebug )
  {
    /*
     * *******************************************************************************************************
     * All IDs are less than 1000, so create an integer vector with 1000 elements
     * *******************************************************************************************************
     */
    int[] id_count = new int[ 1000 ];

    /*
     * *******************************************************************************************************
     * Calculate the frequency of each ID
     * *******************************************************************************************************
     */
    string_list.stream().mapToInt( Integer::parseInt ).forEach( id -> id_count[ id ]++ );

    /*
     * *******************************************************************************************************
     * Creating a TreeMap
     * *******************************************************************************************************
     */
    int result_part_01 = 1;
    int result_part_02 = 1;

    TreeMap< String, Integer > hash_map = new TreeMap< String, Integer >();

    wl( "" );

    for ( int cur_index_id = 0; cur_index_id < id_count.length; cur_index_id++ )
    {
      if ( id_count[ cur_index_id ] > 0 )
      {
        String key_string = String.format( "Count %3d id %3d", id_count[ cur_index_id ], cur_index_id );

        hash_map.put( key_string, Integer.valueOf( cur_index_id ) );
      }
    }

    /*
     * *******************************************************************************************************
     * Calculate Part 2 
     * *******************************************************************************************************
     */

    wl( "" );
    wl( "Part 2 - The least common 3 id's" );

    int count = 0;

    for ( Map.Entry< String, Integer > entry : hash_map.entrySet() )
    {
      if ( count >= 3 ) break;

      result_part_02 *= entry.getValue().intValue();

      wl( "Descending " + entry.getKey() );

      count++;
    }

    /*
     * *******************************************************************************************************
     * Calculate Part 1 (Reverse the Treemap with descendingMap())
     * *******************************************************************************************************
     */
    wl( "" );
    wl( "Part 1 - The most common 3 id's" );

    count = 0;

    for ( Map.Entry< String, Integer > entry : hash_map.descendingMap().entrySet() )
    {
      if ( count >= 3 ) break;

      result_part_01 *=  entry.getValue().intValue();

      wl( "Ascending  Map Key " + entry.getKey() );

      count++;
    }

    wl( "" );
    wl( "Result Part 1 " + result_part_01 );
    wl( "Result Part 2 " + result_part_02 );
    wl( "" );
  }

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day01_input.txt";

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
