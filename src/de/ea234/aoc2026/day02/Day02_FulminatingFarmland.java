package de.ea234.aoc2026.day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;

/**
 * <pre>
 * --- Day 2: Fulminating Farmland ---
 * https://adventofcode.com/2026/day/2
 *
 * https://www.reddit.com/r/adventofcode/comments/1yapqcy/2026_day_2_solutions/
 * 
 * YSAP-Video https://www.youtube.com/watch?v=VO451Ct4IpQ
 * 
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day02/Day02_FulminatingFarmland.java
 *
 * ---- Calculate Part 01 ----
 * 
 * Programm 'obbvb' expected distance 16
 * 
 * Step     0  Distance Traveled     1    WayPoint Last 'r' Next 'o'    HashMap key 'r -> o' Value   -1      index_a  0  index_b  1  distance  1  
 * Step     1  Distance Traveled     4    WayPoint Last 'o' Next 'b'    HashMap key 'o -> b' Value   -1      index_a  1  index_b  4  distance  3  
 * Step     2  Distance Traveled    10    WayPoint Last 'b' Next 'b'    HashMap key 'b -> b' Value   -1      index_a  4  index_b 10  distance  6  
 * Step     3  Distance Traveled    11    WayPoint Last 'b' Next 'v'    HashMap key 'b -> v' Value   -1      index_a  4  index_b  5  distance  1  
 * Step     4  Distance Traveled    16    WayPoint Last 'v' Next 'b'    HashMap key 'v -> b' Value   -1      index_a  5  index_b 10  distance  5  
 * Step     0  Distance Traveled    16    OK 
 * 
 * 
 * ---- Calculate Part 01 ----
 * 
 * Programm 'roygbv' expected distance 11
 * 
 * Step     0  Distance Traveled     6    WayPoint Last 'r' Next 'r'    HashMap key 'r -> r' Value   -1      index_a  0  index_b  6  distance  6  
 * Step     1  Distance Traveled     7    WayPoint Last 'r' Next 'o'    HashMap key 'r -> o' Value    1      distance from hashmap  1  
 * Step     2  Distance Traveled     8    WayPoint Last 'o' Next 'y'    HashMap key 'o -> y' Value   -1      index_a  1  index_b  2  distance  1  
 * Step     3  Distance Traveled     9    WayPoint Last 'y' Next 'g'    HashMap key 'y -> g' Value   -1      index_a  2  index_b  3  distance  1  
 * Step     4  Distance Traveled    10    WayPoint Last 'g' Next 'b'    HashMap key 'g -> b' Value   -1      index_a  3  index_b  4  distance  1  
 * Step     5  Distance Traveled    11    WayPoint Last 'b' Next 'v'    HashMap key 'b -> v' Value    1      distance from hashmap  1  
 * Step     0  Distance Traveled    11    OK 
 * 
 * 
 * ---- Calculate Part 01 ----
 * 
 * Programm 'vbgyor' expected distance 30
 * 
 * Step     0  Distance Traveled     5    WayPoint Last 'r' Next 'v'    HashMap key 'r -> v' Value   -1      index_a  0  index_b  5  distance  5  
 * Step     1  Distance Traveled    10    WayPoint Last 'v' Next 'b'    HashMap key 'v -> b' Value    5      distance from hashmap  5  
 * Step     2  Distance Traveled    15    WayPoint Last 'b' Next 'g'    HashMap key 'b -> g' Value   -1      index_a  4  index_b  9  distance  5  
 * Step     3  Distance Traveled    20    WayPoint Last 'g' Next 'y'    HashMap key 'g -> y' Value   -1      index_a  3  index_b  8  distance  5  
 * Step     4  Distance Traveled    25    WayPoint Last 'y' Next 'o'    HashMap key 'y -> o' Value   -1      index_a  2  index_b  7  distance  5  
 * Step     5  Distance Traveled    30    WayPoint Last 'o' Next 'r'    HashMap key 'o -> r' Value   -1      index_a  1  index_b  6  distance  5  
 * Step     0  Distance Traveled    30    OK 
 * 
 * 
 * ---- Calculate Part 01 ----
 * 
 * Programm 'vvvvvv' expected distance 35
 * 
 * Step     0  Distance Traveled     5    WayPoint Last 'r' Next 'v'    HashMap key 'r -> v' Value    5      distance from hashmap  5  
 * Step     1  Distance Traveled    11    WayPoint Last 'v' Next 'v'    HashMap key 'v -> v' Value   -1      index_a  5  index_b 11  distance  6  
 * Step     2  Distance Traveled    17    WayPoint Last 'v' Next 'v'    HashMap key 'v -> v' Value    6      distance from hashmap  6  
 * Step     3  Distance Traveled    23    WayPoint Last 'v' Next 'v'    HashMap key 'v -> v' Value    6      distance from hashmap  6  
 * Step     4  Distance Traveled    29    WayPoint Last 'v' Next 'v'    HashMap key 'v -> v' Value    6      distance from hashmap  6  
 * Step     5  Distance Traveled    35    WayPoint Last 'v' Next 'v'    HashMap key 'v -> v' Value    6      distance from hashmap  6  
 * Step     0  Distance Traveled    35    OK 
 * 
 * 
 * ---- Calculate Part 01 ----
 * Result Part 1 3686
 * 
 * 
 * 
 * 
 * ---- Calculate Part 02 ----
 * 
 * Programm 'rybryb' expected distance 32
 * 
 * 
 * rybryb
 * 
 * roygbvroygbvr
 * 
 * Instructions RED      amount    2 
 * Instructions ORANGE   amount    0 
 * Instructions YELLOW   amount    2 
 * Instructions GREEN    amount    0 
 * Instructions BLUE     amount    2 
 * Instructions VILOET   amount    0 
 * 
 * Step     0  Distance Traveled     6    WayPoint Last 'r' Next 'r'   r 6  o 0  y 2  g 0  b 4  v 0
 * Step     1  Distance Traveled    12    WayPoint Last 'r' Next 'r'   r 6  o 0  y 2  g 0  b 4  v 0
 * Step     2  Distance Traveled    16    WayPoint Last 'r' Next 'b'   r 0  o 0  y 2  g 0  b 4  v 0
 * Step     3  Distance Traveled    22    WayPoint Last 'b' Next 'b'   r 0  o 0  y 4  g 0  b 6  v 0
 * Step     4  Distance Traveled    26    WayPoint Last 'b' Next 'y'   r 0  o 0  y 4  g 0  b 0  v 0
 * Step     5  Distance Traveled    32    WayPoint Last 'y' Next 'y'   r 0  o 0  y 6  g 0  b 0  v 0
 * 
 * Programm rearranged rrbbyy
 * 
 * Result Part 2 32
 * 
 * ---- Calculate Part 02 ----
 * Instructions RED      amount  257 
 * Instructions ORANGE   amount  268 
 * Instructions YELLOW   amount  196 
 * Instructions GREEN    amount    0 
 * Instructions BLUE     amount  141 
 * Instructions VILOET   amount  138 
 * 
 * 
 * Result Part 2 5995
 * 
 * </pre>
 */
public class Day02_FulminatingFarmland
{
  private static final int                  HASH_MAP_NO_VALUE = -1;

  private static final int                  INDEX_RED         = 0;

  private static final int                  INDEX_ORANGE      = 1;

  private static final int                  INDEX_YELLOW      = 2;

  private static final int                  INDEX_GREEN       = 3;

  private static final int                  INDEX_BLUE        = 4;

  private static final int                  INDEX_VILOET      = 5;

  private static final String               COLOR_MAP         = "roygbvroygbvr";

  private static HashMap< String, Integer > hash_map_inst     = new HashMap< String, Integer >();

  public static void main( String[] args )
  {
    calculate01( "obbvb",  16, true );

    calculate01( "roygbv", 11, true );

    calculate01( "vbgyor", 30, true );

    calculate01( "vvvvvv", 35, true );

    calculate01( getListProd(), 0, false );

    wl( "" );
    wl( "" );

    calculate02( "rybryb", 32, true );

    calculate02( getListProd(), 0, false );

    System.exit( 0 );
  }

  private static void calculate01( String pProgramm, int pExpectDistance, boolean pKnzDebug )
  {
    wl( "---- Calculate Part 01 ----" );

    if ( pKnzDebug )
    {
      wl( "" );
      wl( String.format( "Programm '%s' expected distance %d", pProgramm, pExpectDistance ) );
      wl( "" );
    }

    /*
     * *******************************************************************************************************
     * Calculate Part 01
     * For clarity and better documentation of the algorithm, this function deliberately 
     * does not call the "calcDistance" function for part 2.
     * *******************************************************************************************************
     */

    int distance_total_part_01 = 0;

    /*
     * The last visited waypoint starts with initial 'r' for Red
     */
    char waypoint_last = 'r';

    /*
     * Loop over the total input string 
     */
    for ( int cur_pgm_index = 0; cur_pgm_index < pProgramm.length(); cur_pgm_index++ )
    {
      /*
       * Get the next waypoint from the input 
       */
      char waypoint_next = pProgramm.charAt( cur_pgm_index );

      /*
       * Create a key for the hash-map.
       * The key is "From waypoint To waypoint" 
       */
      String hash_map_key = waypoint_last + " -> " + waypoint_next;

      /*
       * Check the hashmap for a value with that key. 
       */
      int hash_map_value = hash_map_inst.getOrDefault( hash_map_key, HASH_MAP_NO_VALUE ).intValue();

      int distance_cur = hash_map_value;

      String debug_string = "";

      if ( hash_map_value == HASH_MAP_NO_VALUE )
      {
        /*
         * If there is no value for the key, than calculate the distance.
         * The distance ist difference between the index of the second waypoint and the index of the first waypoint.
         */
        int index_a = COLOR_MAP.indexOf( waypoint_last );
        int index_b = COLOR_MAP.indexOf( waypoint_next, index_a + 1 );

        distance_cur = index_b - index_a;

        hash_map_inst.put( hash_map_key, Integer.valueOf( distance_cur ) );

        /*
         * Update the debug_string
         */
        debug_string = String.format( "  index_a %2d  index_b %2d  distance %2d ", index_a, index_b, distance_cur );
      }
      else
      {
        debug_string = String.format( "  distance from hashmap %2d ", distance_cur );
      }

      /*
       * Add Up the total distance traveled.
       */
      distance_total_part_01 += distance_cur;

      /*
       * Do some debug stuff
       */
      if ( pKnzDebug )
      {
        wl( String.format( "Step %5d  Distance Traveled %5d    WayPoint Last '%s' Next '%s'    HashMap key '%s' Value %4d    %s ", cur_pgm_index, distance_total_part_01, waypoint_last, waypoint_next, hash_map_key, hash_map_value, debug_string ) );
      }

      waypoint_last = waypoint_next;
    }

    if ( pExpectDistance > 0 )
    {
      wl( String.format( "Step %5d  Distance Traveled %5d    %s ", 0, pExpectDistance, ( pExpectDistance == distance_total_part_01 ? "OK" : "#### Error ####" ) ) );
    }

    if ( !pKnzDebug )
    {
      wl( "Result Part 1 " + distance_total_part_01 );
    }

    wl( "" );
    wl( "" );
  }

  private static int calcDistance( char char1, char char2 )
  {
    String hash_map_key = char1 + " -> " + char2;

    int hash_map_value = hash_map_inst.getOrDefault( hash_map_key, HASH_MAP_NO_VALUE ).intValue();

    if ( hash_map_value != HASH_MAP_NO_VALUE )
    {
      return hash_map_value;
    }

    int index_a = COLOR_MAP.indexOf( char1 );
    
    int index_b = COLOR_MAP.indexOf( char2, index_a + 1 );

    int distance_cur = index_b - index_a;

    hash_map_inst.put( hash_map_key, Integer.valueOf( distance_cur ) );

    return index_b - index_a;
  };

  private static void calculate02( String pProgramm, int pExpectDistance, boolean pKnzDebug )
  {
    wl( "---- Calculate Part 02 ----" );

    if ( pKnzDebug )
    {
      wl( "" );
      wl( String.format( "Programm '%s' expected distance %d", pProgramm, pExpectDistance ) );
      wl( "" );
    }

    /*
     * *******************************************************************************************************
     * Calculate the frequency of each Instruction
     * *******************************************************************************************************
     */
    int[] instruction_map = { 0, 0, 0, 0, 0, 0, 0 };

    pProgramm.chars().filter( c -> c != ' ' ).forEach( c -> {

      char waypoint_next = (char) c;

           if ( waypoint_next == 'r' ) { instruction_map[ INDEX_RED     ]++; }
      else if ( waypoint_next == 'o' ) { instruction_map[ INDEX_ORANGE  ]++; }
      else if ( waypoint_next == 'y' ) { instruction_map[ INDEX_YELLOW  ]++; }
      else if ( waypoint_next == 'g' ) { instruction_map[ INDEX_GREEN   ]++; }
      else if ( waypoint_next == 'b' ) { instruction_map[ INDEX_BLUE    ]++; }
      else if ( waypoint_next == 'v' ) { instruction_map[ INDEX_VILOET  ]++; }
    } );

    if ( pKnzDebug )
    {
      wl( "" );
      wl( pProgramm );
      wl( "" );
      wl( COLOR_MAP );
      wl( "" );
    }

    wl( String.format( "Instructions %s  amount %4d ", "RED    ", instruction_map[ INDEX_RED    ] ) );
    wl( String.format( "Instructions %s  amount %4d ", "ORANGE ", instruction_map[ INDEX_ORANGE ] ) );
    wl( String.format( "Instructions %s  amount %4d ", "YELLOW ", instruction_map[ INDEX_YELLOW ] ) );
    wl( String.format( "Instructions %s  amount %4d ", "GREEN  ", instruction_map[ INDEX_GREEN  ] ) );
    wl( String.format( "Instructions %s  amount %4d ", "BLUE   ", instruction_map[ INDEX_BLUE   ] ) );
    wl( String.format( "Instructions %s  amount %4d ", "VILOET ", instruction_map[ INDEX_VILOET ] ) );
    wl( "" );

    /*
     * *******************************************************************************************************
     * Calculate the frequency of each Instruction
     * *******************************************************************************************************
     */
    String pgm_rearranged = "";

    char waypoint_last = 'r';

    int distance_total_part_2 = 0;

    for ( int cur_pgm_index = 0; cur_pgm_index < pProgramm.length(); cur_pgm_index++ )
    {
      char waypoint_next = ' ';

      int distance_red    = 0;
      int distance_orange = 0;
      int distance_yellow = 0;
      int distance_green  = 0;
      int distance_blue   = 0;
      int distance_v      = 0;

      int distance_best   = 0;

      /*
       * Room for improvements - Use a function  
       */
      
      if ( instruction_map[ INDEX_RED ] > 0 )
      {
        distance_red = calcDistance( waypoint_last, 'r' );

        if ( distance_red > distance_best )
        {
          distance_best = distance_red;
          waypoint_next = 'r';
        }
      }

      if ( instruction_map[ INDEX_ORANGE ] > 0 )
      {
        distance_orange = calcDistance( waypoint_last, 'o' );

        if ( distance_orange > distance_best )
        {
          distance_best = distance_orange;
          waypoint_next = 'o';
        }
      }

      if ( instruction_map[ INDEX_YELLOW ] > 0 )
      {
        distance_yellow = calcDistance( waypoint_last, 'y' );

        if ( distance_yellow > distance_best )
        {
          distance_best = distance_yellow;
          waypoint_next = 'y';
        }
      }

      if ( instruction_map[ INDEX_GREEN ] > 0 )
      {
        distance_green = calcDistance( waypoint_last, 'g' );

        if ( distance_green > distance_best )
        {
          distance_best = distance_green;
          waypoint_next = 'g';
        }
      }

      if ( instruction_map[ INDEX_BLUE ] > 0 )
      {
        distance_blue = calcDistance( waypoint_last, 'b' );

        if ( distance_blue > distance_best )
        {
          distance_best = distance_blue;
          waypoint_next = 'b';
        }
      }

      if ( instruction_map[ INDEX_VILOET ] > 0 )
      {
        distance_v = calcDistance( waypoint_last, 'v' );

        if ( distance_v > distance_best )
        {
          distance_best = distance_v;
          waypoint_next = 'v';
        }
      }
      
      /*
       * Decrease the number of available instructions for the next waypoint.
       */
           if ( waypoint_next == 'r' ) { instruction_map[ INDEX_RED     ]--; }
      else if ( waypoint_next == 'o' ) { instruction_map[ INDEX_ORANGE  ]--; }
      else if ( waypoint_next == 'y' ) { instruction_map[ INDEX_YELLOW  ]--; }
      else if ( waypoint_next == 'g' ) { instruction_map[ INDEX_GREEN   ]--; }
      else if ( waypoint_next == 'b' ) { instruction_map[ INDEX_BLUE    ]--; }
      else if ( waypoint_next == 'v' ) { instruction_map[ INDEX_VILOET  ]--; }

      /*
       * Add up the total distance traveled for part 2.
       */
      distance_total_part_2 += distance_best;

      if ( pKnzDebug )
      {
        wl( String.format( "Step %5d  Distance Traveled %5d    WayPoint Last '%s' Next '%s'   r %d  o %d  y %d  g %d  b %d  v %d", cur_pgm_index, distance_total_part_2, waypoint_last, waypoint_next, distance_red, distance_orange, distance_yellow, distance_green, distance_blue, distance_v ) );
      }

      pgm_rearranged += waypoint_next;

      waypoint_last = waypoint_next;
    }

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "Programm rearranged " + pgm_rearranged );
    }

    wl( "" );
    wl( "Result Part 2 " + distance_total_part_2 );
    wl( "" );
  }

  private static String getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day02_input.txt";

    try
    {
      string_array = Files.readAllLines( Path.of( datei_input ) );
    }
    catch ( IOException e )
    {
      e.printStackTrace();
    }

    return string_array.get( 0 );
  }

  private static void wl( String pString ) // wl = short for "write log"
  {
    System.out.println( pString );
  }

}

