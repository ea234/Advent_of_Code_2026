package de.ea234.aoc2026.day12;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
/**
 * --- Day 12: Unfathomable Workshop ---
 * https://adventofcode.com/2026/day/12
 * 
 *
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day12/Day12_UnfathomableWorkshop.java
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
 * Step 1: Parsing input                                   OK
 * Step 2: Generate Map and mark Entrances with T B L R    OK
 * Step 3: Find the shortest ways between Entrances
 *         - Map Generation for each combination           OK
 *         - Path traversal algorithm                      OK
 *         - Correct path steps                            --
 * 
 * Room T
 * 
 * Recursion Expansion
 * 92tt9
 * 2929t
 * TTt2T
 * ttt29
 * 99t9t
 * 
 * 
 * Map (Input and transformed map
 * 
 * ##.##     ##T##
 * ##..#     ##..#
 * ..#..     L.#.R
 * #...#     #...#
 * ##.##     ##B##
 * 
 * 
 * Room t
 * 
 * Recursion Expansion
 * t9tt9
 * 9t2tt
 * t9t9t
 * tt22t
 * 9tt29
 * 
 * 
 * Map (Input and transformed map
 * 
 * ##.##     ##T##
 * ##..#     ##..#
 * ..#..     L.#.R
 * #..##     #..##
 * ##.##     ##B##
 * 
 * 
 * Room 9
 * 
 * Recursion Expansion
 * 92229
 * ttt9t
 * t2ttt
 * t9t29
 * 9tt9t
 * 
 * 
 * Map (Input and transformed map
 * 
 * ##.##     ##T##
 * ###.#     ###.#
 * ..#..     L.#.R
 * #.###     #.###
 * ##.##     ##B##
 * 
 * 
 * Room 2
 * 
 * Recursion Expansion
 * 92299
 * 222t2
 * 222t2
 * 9t222
 * 29229
 * 
 * 
 * Map (Input and transformed map
 * 
 * ##.##     ##T##
 * #..##     #..##
 * ..#..     L.#.R
 * ##..#     ##..#
 * ##.##     ##B##
 *      
 * TR
 * TL
 * TB
 * 
 * RT
 * RL
 * RB
 * 
 * LT
 * LR
 * LB
 * 
 * BT
 * BR
 * BL 
 * 
 * Path From T To   L - Step Count    26 
 * Path From T To   R - Step Count    26 
 * Path From T To   B - Step Count    38 
 * Path From R To   L - Step Count    26 
 * Path From R To   B - Step Count    26 
 * Path From L To   B - Step Count    38
 *  
 * #########T#########     #########+#########     #########+#########     #########+#########     #########T#########     #########T#########
 * #.....#.#.....#...#     #.....#.#+++..#ooo#     #.....#.#+++..#ooo#     #.....#.#+++..#ooo#     #ooooo#o#ooooo#ooo#     #.....#.#.....#...#
 * #####.#.###.###.###     #####.#.###+###o###     #####.#.###+###o###     #####.#.###+###o###     #####o#o###o###o###     #####.#.###.###.###
 * #.#...#.....#.#...#     #.#...#....+#o#ooo#     #.#...#....+#o#ooo#     #.#...#....+#o#ooo#     #.#ooo#ooooo#o#ooo#     #.#...#.....#.#...#
 * #.###.#####.#.#.#.#     #.###.#####+#o#o#o#     #.###.#####+#o#o#o#     #.###.#####+#o#o#o#     #.###o#####o#o#o#o#     #.###.#####.#.#.#.#
 * #...#...........#.#     #...#....+++oooo#o#     #...#....+++oooo#o#     #...#....+++oooo#o#     #...#ooooooooooo#o#     #...#...........#.#
 * ###.#####.#.#######     ###.#####+#o#######     ###.#####+#o#######     ###.#####+#o#######     ###.#####o#o#######     ###.#####.#.#######
 * #.....#...#.......#     #.....#..+#ooooooo#     #.....#..+#ooooooo#     #.....#..+#ooooooo#     #.....#ooo#ooooooo#     #.....#...#.......#
 * #####.###.#########     #####.###+#########     #####.###+#########     #####.###+#########     #####.###o#########     #####.###.#########
 * L.#.........#...#.R     ++#..+++++oo#ooo#oR     L.#......+..#...#++     L.#......+..#...#.R     ++#..+++++oo#ooo#++     L.#.........#...#++
 * #.###.###.###.###.#     #+###+###o###o###o#     #.###.###+###.###+#     #.###.###+###.###.#     #+###+###+###o###+#     #.###.###.###.###+#
 * #.......#.........#     #+++++oo#ooooooooo#     #.......#+++++++++#     #.......#+++++....#     #+++++oo#+++++++++#     #.......#....+++++#
 * ###.###.#.#.#.#####     ###o###o#o#o#o#####     ###.###.#o#o#o#####     ###.###.#o#o#+#####     ###o###o#o#o#o#####     ###.###.#.#.#+#####
 * #.....#.#.#.#.....#     #ooooo#o#o#o#ooooo#     #.....#.#o#o#ooooo#     #.....#.#o#o#+....#     #ooooo#o#o#o#ooooo#     #.....#.#.#.#+....#
 * #.#.#.#.#.#.#.#####     #o#o#o#o#o#o#o#####     #.#.#.#.#o#o#o#####     #.#.#.#.#o#o#+#####     #o#o#o#o#o#o#o#####     #.#.#.#.#.#.#+#####
 * #.#.#.#.#.#.#.....#     #o#o#o#o#o#o#ooooo#     #.#.#.#.#o#o#ooooo#     #.#.#.#.#o#o#+++++#     #o#o#o#o#o#o#ooooo#     #.#.#.#.#.#.#+++++#
 * #.###.#.#########.#     #o###o#o#########o#     #.###.#.#########o#     #.###.#.#########+#     #o###o#o#########o#     #.###.#.#########+#
 * #.#...#.#.........#     #o#ooo#o#ooooooooo#     #.#...#.#ooooooooo#     #.#...#.#+++++++++#     #o#ooo#o#ooooooooo#     #.#...#.#+++++++++#
 * #########B#########     #########B#########     #########B#########     #########+#########     #########B#########     #########+#########
 *      
 *      
 * </pre>
 */
public class Day12_UnfathomableWorkshop
{
  private static final char   CHAR_TOP           = 'T';

  private static final char   CHAR_BOTTOM        = 'B';

  private static final char   CHAR_LEFT          = 'L';

  private static final char   CHAR_RIGHT         = 'R';

  private static final char   CHAR_PATH          = '.';

  private static final char   CHAR_WALL          = '#';

  private static final char   CHAR_NO_MAP        = '_';

  private static final int    MAP_INDEX_INPUT    = 0;

  private static final int    MAP_INDEX_WORK     = 1;

  private static final int    MAP_INDEX_PATH     = 2;

  private static final String STR_COMBINE_SPACER = "     ";

  public static void main( String[] args )
  {
    var test_input = new ArrayList< String >();

    test_input.add( "Room \"T\":"   );
    test_input.add( ""              );
    test_input.add( "92tt9"         );
    test_input.add( "2929t"         );
    test_input.add( "TTt2T"         );
    test_input.add( "ttt29"         );
    test_input.add( "99t9t"         );
    test_input.add( ""              );
    test_input.add( "##.##"         );
    test_input.add( "##..#"         );
    test_input.add( "..#.."         );
    test_input.add( "#...#"         );
    test_input.add( "##.##"         );
    test_input.add( ""              );
    test_input.add( "Room \"t\":"   );
    test_input.add( ""              );
    test_input.add( "t9tt9"         );
    test_input.add( "9t2tt"         );
    test_input.add( "t9t9t"         );
    test_input.add( "tt22t"         );
    test_input.add( "9tt29"         );
    test_input.add( ""              );
    test_input.add( "##.##"         );
    test_input.add( "##..#"         );
    test_input.add( "..#.."         );
    test_input.add( "#..##"         );
    test_input.add( "##.##"         );
    test_input.add( ""              );
    test_input.add( "Room \"9\":"   );
    test_input.add( ""              );
    test_input.add( "92229"         );
    test_input.add( "ttt9t"         );
    test_input.add( "t2ttt"         );
    test_input.add( "t9t29"         );
    test_input.add( "9tt9t"         );
    test_input.add( ""              );
    test_input.add( "##.##"         );
    test_input.add( "###.#"         );
    test_input.add( "..#.."         );
    test_input.add( "#.###"         );
    test_input.add( "##.##"         );
    test_input.add( ""              );
    test_input.add( "Room \"2\":"   );
    test_input.add( ""              );
    test_input.add( "92299"         );
    test_input.add( "222t2"         );
    test_input.add( "222t2"         );
    test_input.add( "9t222"         );
    test_input.add( "29229"         );
    test_input.add( ""              );
    test_input.add( "##.##"         );
    test_input.add( "#..##"         );
    test_input.add( "..#.."         );
    test_input.add( "##..#"         );
    test_input.add( "##.##"         );
    test_input.add( ""              );

    calculate01( test_input, true );

    //calculate01( getListProd(), true );

    System.exit( 0 );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {
    /*
     * *******************************************************************************************************
     * Creating a HashMap with the locations
     * *******************************************************************************************************
     */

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

    Room path_1 = null;

    if ( pKnzDebug )
    {
      wl( "" );

      for ( String cur_room_name : room_order )
      {
        var cur_room = hash_map.getOrDefault( cur_room_name, null );

        if ( cur_room != null )
        {
          if ( path_1 == null )
          {
            path_1 = cur_room;
          }

          wl( "" );
          wl( "" );
          wl( cur_room.toString() );
          wl( "" );
          wl( "Recursion Expansion" );
          wl( cur_room.getRecursionMap() );
          wl( "" );
          wl( "Map (Input and transformed map" );
          wl( "" );

          String input_map = cur_room.getDebugMap( MAP_INDEX_INPUT );

          String prop_map = cur_room.getDebugMap( MAP_INDEX_WORK );

          wl( combineStrings( input_map, prop_map ) );
        }
      }
    }

    wl( "" );

    path_1.doPath();

    wl( path_1.getDebugPathGrids() );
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
    private String                     m_name           = "";

    private List< String >             m_recursive_list = null;

    private List< String >             m_map_list       = null;

    private HashMap< String, Integer > m_distance       = new HashMap< String, Integer >();

    private Properties                 m_prop_grid      = new Properties();

    private Location                   coords_top       = null;

    private Location                   coords_bottom    = null;

    private Location                   coords_right     = null;

    private Location                   coords_left      = null;

    private int                        map_height       = -1;

    private int                        map_width        = -1;

    private char                       cur_end_char     = 'x';

    private char                       cur_start_char   = 'x';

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

      createMap();

      //doPath();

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

    private void createMap()
    {
      /*
       * Set the map height to the size of the stored map lines
       */
      map_height = m_map_list.size();

      /*
       * Set the map width to the length of the first map line
       */
      map_width = m_map_list.get( 0 ).length();

      /*
       * Some helping variables for index checking.
       */
      int index_bottom = map_height - 1;
      int index_right = map_width - 1;

      int cur_row = 0;

      /*
       * Set all locations to "null"
       */
      coords_top = null;
      coords_bottom = null;
      coords_right = null;
      coords_left = null;

      /*
       * Loop over all input map lines 
       */
      for ( String cur_line : m_map_list )
      {
        /*
         * Loop over all characters for the current map line
         */
        for ( int cur_col = 0; cur_col < map_width; cur_col++ )
        {
          /*
           * Get the current character from the input line
           */
          var cur_char = cur_line.charAt( cur_col );

          /*
           * Set the current character to the input and work map
           */
          setMapChar( MAP_INDEX_INPUT, cur_row, cur_col, cur_char );

          /*
           * If the current character is a path, than check for 
           * the 4 map entrances. 
           */
          if ( cur_char == CHAR_PATH )
          {
            if ( ( cur_row == 0 ) && ( coords_top == null ) )
            {
              coords_top = new Location( cur_row, cur_col, CHAR_TOP );

              cur_char = CHAR_TOP;
            }

            if ( ( cur_row == index_bottom ) && ( coords_bottom == null ) )
            {
              coords_bottom = new Location( cur_row, cur_col, CHAR_BOTTOM );

              cur_char = CHAR_BOTTOM;
            }

            if ( ( cur_col == 0 ) && ( coords_left == null ) )
            {
              coords_left = new Location( cur_row, cur_col, CHAR_LEFT );

              cur_char = CHAR_LEFT;
            }

            if ( ( cur_col == index_right ) && ( coords_right == null ) )
            {
              coords_right = new Location( cur_row, cur_col, CHAR_RIGHT );

              cur_char = CHAR_RIGHT;
            }
          }

          setMapChar( MAP_INDEX_WORK, cur_row, cur_col, cur_char );
        }

        cur_row++;
      }
    }

    private void setMapChar( int pMap, int pRow, int pCol, char pChar )
    {
      m_prop_grid.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
    }

    private char getMapChar( int pMap, int pRow, int pCol )
    {
      return m_prop_grid.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
    }

    public String getDebugMap( int pMapNr )
    {
      if ( map_height == -1 ) return "Map not generated";

      var debug_map = new StringBuilder();

      for ( int cur_row = 0; cur_row < map_height; cur_row++ )
      {
        for ( int cur_col = 0; cur_col < map_width; cur_col++ )
        {
          debug_map.append( "" + getMapChar( pMapNr, cur_row, cur_col ) );
        }

        debug_map.append( "\n" );
      }

      return debug_map.toString();
    }

    public Location getLocationTop()
    {
      return coords_top;
    }

    public Location getLocationBottom()
    {
      return coords_bottom;
    }

    public Location getLocationRight()
    {
      return coords_right;
    }

    public Location getLocationLeft()
    {
      return coords_left;
    }

    public void copyMap( int pMapFrom, int pMapTo )
    {
      for ( int cur_row = 0; cur_row < map_height; cur_row++ )
      {
        for ( int cur_col = 0; cur_col < map_width; cur_col++ )
        {
          setMapChar( pMapTo, cur_row, cur_col, getMapChar( pMapFrom, cur_row, cur_col ) );
        }
      }
    }

    private String getDebugPathGrids()
    {
      String cur_resultx = getDebugMap( MAP_INDEX_WORK );

      for ( int cur_work_map = 2; cur_work_map < 7; cur_work_map++ )
      {
        String cur_map = getDebugMap( cur_work_map );

        cur_resultx = combineStrings( cur_resultx, cur_map );
      }

      return cur_resultx;
    }

    private void doPath()
    {
      int cur_work_map = 2;

      doPath( cur_work_map++, getLocationTop(),   getLocationLeft(),   true );
      doPath( cur_work_map++, getLocationTop(),   getLocationRight(),  true );
      doPath( cur_work_map++, getLocationTop(),   getLocationBottom(), true );

      doPath( cur_work_map++, getLocationRight(), getLocationLeft(),   true );
      doPath( cur_work_map++, getLocationRight(), getLocationBottom(), true );

      doPath( cur_work_map++, getLocationLeft(),  getLocationBottom(), true );
    }

    public int doPath( int pWorkMap, Location pLocationFrom, Location pLocationTo, boolean pKnzDebug )
    {
      cur_start_char = pLocationFrom.character;
      cur_end_char = pLocationTo.character;

      recursion_counter = 0;

      copyMap( MAP_INDEX_WORK, pWorkMap );

      int step_count = doPath( pWorkMap, "Start", pLocationFrom.row, pLocationFrom.col, 0, false );

      if ( pKnzDebug )
      {
        wl( String.format( "Path From %s To %3s - Step Count %5d ", pLocationFrom.character, pLocationTo.character, step_count ) );
      }

      return step_count;
    }

    public int doPath( int pWorkMap, String pDirection, int pRow, int pCol, int pStepCount, boolean pKnzDebug )
    {
      /*
       * Get the current char from the map
       */
      char cur_char = getMapChar( pWorkMap, pRow, pCol );

      if ( cur_char == CHAR_PATH_DISCARDED )
      {
        return -1;
      }

      if ( cur_char == CHAR_NO_MAP )
      {
        return -1;
      }

      /*
       * Check the current char for the current end char
       */
      if ( cur_char == cur_end_char )
      {
        if ( pKnzDebug )
        {
          wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %3d - Cur Char %s - ### ENDCHAR Found ###", pDirection, pRow, pCol, pStepCount, cur_char ) );
        }

        setMapChar( pWorkMap, pRow, pCol, CHAR_PATH_TO_GO );

        return pStepCount;
      }

      if ( cur_char != cur_start_char )
      {
        /*
         * Check for an Entrance at the current location.
         * If cur_char is an entry char, then its no valid path
         */
        if ( ( cur_char == CHAR_BOTTOM ) || ( cur_char == CHAR_TOP ) || ( cur_char == CHAR_LEFT ) || ( cur_char == CHAR_TOP ) )
        {
          setMapChar( pWorkMap, pRow, pCol, CHAR_PATH_DISCARDED );

          return -1; // found an entrance, but not the current end char
        }
      }
      /*
       * Place a temp character in the work map, so the algorithm 
       * will not go, where it came from.
       */
      setMapChar( pWorkMap, pRow, pCol, CHAR_PATH_DISCARDED );

      /*
       * Determine the 4 surrounding characters
       */
      var char_up    = getMapChar( pWorkMap, pRow - 1, pCol );
      var char_down  = getMapChar( pWorkMap, pRow + 1, pCol );
      var char_left  = getMapChar( pWorkMap, pRow, pCol - 1 );
      var char_right = getMapChar( pWorkMap, pRow, pCol + 1 );

      int result_step_count = -1;

      if ( pKnzDebug )
      {
        wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %3d - Cur Char %s - up %s - down %s - left %s - right %s", pDirection, pRow, pCol, pStepCount, cur_char, char_up, char_down, char_left, char_right ) );
      }

      if ( ( char_down == CHAR_PATH ) || ( char_down == cur_end_char ) ) result_step_count = doPath( pWorkMap, "Down", pRow + 1, pCol, pStepCount + 1, pKnzDebug );

      if ( ( ( char_right == CHAR_PATH ) || ( char_right == cur_end_char ) ) && ( result_step_count == -1 ) ) result_step_count = doPath( pWorkMap, "Right", pRow, pCol + 1, pStepCount + 1, pKnzDebug );

      if ( ( ( char_up == CHAR_PATH ) || ( char_up == cur_end_char ) ) && ( result_step_count == -1 ) ) result_step_count = doPath( pWorkMap, "Up", pRow - 1, pCol, pStepCount + 1, pKnzDebug );

      if ( ( ( char_left == CHAR_PATH ) || ( char_left == cur_end_char ) ) && ( result_step_count == -1 ) ) result_step_count = doPath( pWorkMap, "Left", pRow, pCol - 1, pStepCount + 1, pKnzDebug );

      if ( result_step_count != -1 )
      {
        setMapChar( pWorkMap, pRow, pCol, CHAR_PATH_TO_GO );
      }

      return result_step_count;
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

  public record Location( int row, int col, char character )
  {
  }
}
