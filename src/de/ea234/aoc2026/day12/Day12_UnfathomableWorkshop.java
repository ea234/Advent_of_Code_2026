package de.ea234.aoc2026.day12;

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
 * --- Day 12: Unfathomable Workshop ---
 * https://adventofcode.com/2026/day/12
 *
 *
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day12/Day12_UnfathomableWorkshop.java
 * 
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
 * If you were to immediately deploy (in mundane mode) each room requested by room
 * T, room T's 5x5 map of room names would expand into a 25x25 map of walls and floors:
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
 * Step 1: Parsing input                                   OK
 * Step 2: Generate Map and mark Entrances with T B L R    OK
 * Step 3: Find the shortest ways between Entrances
 *         - Map Generation for each combination           OK
 *         - Path traversal algorithm                      OK
 *         - Correct path steps                            OK
 *         - Place path steps into hashmap                 OK
 *
 * Step 4: Generate the recursion map                      OK
 *      
 * Step 5: Do a Path search for 1 recursion map without the expansion
 *         (Test the routine to traverse a recursion map)
 *         - Find all Entrances on row 0
 *           They are each aligned, so the rooms can connect together
 *         - Pathtraversal end
 *         
 *         for every row from recursion grid
 *            
 *            for every column from recursion grid
 *              
 *                String room_name_center = recursion_grid.get( cur_row, cur_col ) 
 *                
 *                String room_name_above  = recursion_grid.get( cur_row - 1, cur_col     ); 
 *                String room_name_below  = recursion_grid.get( cur_row + 1, cur_col     );
 *                String room_name_left   = recursion_grid.get( cur_row,     cur_col - 1 );
 *                String room_name_right  = recursion_grid.get( cur_row,     cur_col + 1 );
 *                 
 *                Room cur_room = hashmap.get( room_name_center );
 *                
 *                Room room_above = hashmap.getOrDefault( room_name_above, null );
 *                Room room_below = hashmap.getOrDefault( room_name_below, null );
 *                Room room_left  = hashmap.getOrDefault( room_name_left,  null );
 *                Room room_right = hashmap.getOrDefault( room_name_right, null );
 *               
 *                go up 
 *                room_above.hasConnectionToTop - if yes, than go to room above - do recursion
 *         
 *         From cur to above  - Entrance T from cur, Entrance B from destination                
 *         From cur to below  - Entrance B from cur, Entrance T from destination                
 *         From cur to left   - Entrance L from cur, Entrance R from destination
 *         From cur to right  - Entrance R from cur, Entrance L from destination
 *    
 *         Room cur_room   = hash_map.getOrDefault( recursion_prop.getProperty( "M" + grid_map_nr + "R" + cur_row + "C" + cur_col, "KEY_NO_ROOM_THERE" ), null );
 *           
 *         if ( cur_room.getRoomEntranceAnyEnabled(                                                                              ) )
 *         {
 *           Room room_above = hash_map.getOrDefault( recursion_prop.getProperty( "M" + grid_map_nr + "R" + ( cur_row - 1 ) + "C" + cur_col,         "KEY_NO_ROOM_THERE" ), null );
 *           Room room_below = hash_map.getOrDefault( recursion_prop.getProperty( "M" + grid_map_nr + "R" + ( cur_row + 1 ) + "C" + cur_col,         "KEY_NO_ROOM_THERE" ), null );
 *           Room room_left  = hash_map.getOrDefault( recursion_prop.getProperty( "M" + grid_map_nr + "R" + cur_row         + "C" + ( cur_col - 1 ), "KEY_NO_ROOM_THERE" ), null );
 *           Room room_right = hash_map.getOrDefault( recursion_prop.getProperty( "M" + grid_map_nr + "R" + cur_row         + "C" + ( cur_col - 1 ), "KEY_NO_ROOM_THERE" ), null );
 *           
 *           if ( ( room_above != null ) && ( cur_room.getRoomEntranceTopEnabled()    && room_above.getRoomEntranceBottomEnabled() ) ) {  up path enabled     }
 *           if ( ( room_below != null ) && ( cur_room.getRoomEntranceBottomEnabled() && room_below.getRoomEntranceTopEnabled()    ) ) {  down path enabled   }
 *           if ( ( room_left  != null ) && ( cur_room.getRoomEntranceLeftEnabled()   && room_left.getRoomEntranceRightEnabled()   ) ) {  left path enabled   }
 *           if ( ( room_right != null ) && ( cur_room.getRoomEntranceRightEnabled()  && room_right.getRoomEntranceLeftEnabled()   ) ) {  right path enabled  }
 *         }
 *      
 * 
 * Reading the room information ----------------------------------------------------------
 * createRecursionMap( T )
 * createRoomMap( T )
 * createRecursionMap( t )
 * createRoomMap( t )
 * createRecursionMap( 9 )
 * createRoomMap( 9 )
 * createRecursionMap( 2 )
 * createRoomMap( 2 )
 * 
 * ------------------------------------------------------------------
 * ------------------------------------------------------------------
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
 * doPath( T )
 * Workmap  2 - Path T B - B T - Step Count     6 
 * Workmap  3 - Path T L - L T - Step Count     8 
 * Workmap  4 - Path T R - R T - Step Count     4 
 * Workmap  5 - Path B L - L B - Step Count     4 
 * Workmap  6 - Path B R - R B - Step Count     4 
 * Workmap  7 - Path R L - L R - Step Count     6 
 * 
 * ##T##     ##T##     ##T##     ##T##     ##T##     ##T##     ##T##
 * ##..#     ##++#     ##++#     ##++#     ##oo#     ##..#     ##..#
 * L.#.R     L.#+R     ++#+R     Lo#++     ++#oR     L.#++     ++#+R
 * #...#     #.++#     #+++#     #ooo#     #++o#     #.++#     #+++#
 * ##B##     ##+##     ##B##     ##B##     ##B##     ##B##     ##B##
 * 
 * ##T##       T         T         T         T         T         T  
 * ##..#       ++        ++        ++        ..        ..        .. 
 * L.#.R     L. +R     ++ +R     L. ++     ++ .R     L. ++     ++ +R
 * #...#      .++       +++       ...       ++.       .++       +++ 
 * ##B##       +         B         B         B         B         B  
 * 
 * Entrances enabled status - Top true    Bottom true    Left true    Right true 
 * 
 * 
 * ------------------------------------------------------------------
 * ------------------------------------------------------------------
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
 * doPath( t )
 * Workmap  2 - Path T B - B T - Step Count    -1 
 * Workmap  3 - Path T L - L T - Step Count    -1 
 * Workmap  4 - Path T R - R T - Step Count     4 
 * Workmap  5 - Path B L - L B - Step Count     4 
 * Workmap  6 - Path B R - R B - Step Count    -1 
 * Workmap  7 - Path R L - L R - Step Count    -1 
 * 
 * ##T##     ##T##     ##T##     ##T##     ##T##     ##T##     ##T##
 * ##..#     ##oo#     ##oo#     ##++#     ##..#     ##..#     ##oo#
 * L.#.R     L.#oR     L.#oR     L.#++     ++#.R     Lo#.R     L.#oR
 * #..##     #..##     #..##     #..##     #++##     #oo##     #..##
 * ##B##     ##B##     ##B##     ##B##     ##B##     ##B##     ##B##
 * 
 * ##T##       T         T         T         T         T         T  
 * ##..#       ..        ..        ++        ..        ..        .. 
 * L.#.R     L. .R     L. .R     L. ++     ++ .R     L. .R     L. .R
 * #..##      ..        ..        ..        ++        ..        ..  
 * ##B##       B         B         B         B         B         B  
 * 
 * Entrances enabled status - Top true    Bottom true    Left true    Right true 
 * 
 * 
 * ------------------------------------------------------------------
 * ------------------------------------------------------------------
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
 * doPath( 9 )
 * Workmap  2 - Path T B - B T - Step Count    -1 
 * Workmap  3 - Path T L - L T - Step Count    -1 
 * Workmap  4 - Path T R - R T - Step Count    -1 
 * Workmap  5 - Path B L - L B - Step Count    -1 
 * Workmap  6 - Path B R - R B - Step Count    -1 
 * Workmap  7 - Path R L - L R - Step Count    -1 
 * 
 * ##T##     ##T##     ##T##     ##T##     ##T##     ##T##     ##T##
 * ###.#     ###.#     ###.#     ###.#     ###.#     ###.#     ###o#
 * L.#.R     L.#.R     L.#.R     L.#.R     L.#.R     L.#.R     L.#oR
 * #.###     #.###     #.###     #.###     #.###     #.###     #.###
 * ##B##     ##B##     ##B##     ##B##     ##B##     ##B##     ##B##
 * 
 * ##T##       T         T         T         T         T         T  
 * ###.#        .         .         .         .         .         . 
 * L.#.R     L. .R     L. .R     L. .R     L. .R     L. .R     L. .R
 * #.###      .         .         .         .         .         .   
 * ##B##       B         B         B         B         B         B  
 * 
 * Entrances enabled status - Top false   Bottom false   Left false   Right false
 * 
 * 
 * ------------------------------------------------------------------
 * ------------------------------------------------------------------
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
 * doPath( 2 )
 * Workmap  2 - Path T B - B T - Step Count    -1 
 * Workmap  3 - Path T L - L T - Step Count     4 
 * Workmap  4 - Path T R - R T - Step Count    -1 
 * Workmap  5 - Path B L - L B - Step Count    -1 
 * Workmap  6 - Path B R - R B - Step Count     4 
 * Workmap  7 - Path R L - L R - Step Count    -1 
 * 
 * ##T##     ##T##     ##T##     ##T##     ##T##     ##T##     ##T##
 * #..##     #oo##     #++##     #oo##     #..##     #..##     #..##
 * L.#.R     Lo#.R     ++#.R     Lo#.R     L.#oR     L.#++     L.#oR
 * ##..#     ##..#     ##..#     ##..#     ##oo#     ##++#     ##oo#
 * ##B##     ##B##     ##B##     ##B##     ##B##     ##B##     ##B##
 * 
 * ##T##       T         T         T         T         T         T  
 * #..##      ..        ++        ..        ..        ..        ..  
 * L.#.R     L. .R     ++ .R     L. .R     L. .R     L. ++     L. .R
 * ##..#       ..        ..        ..        ..        ++        .. 
 * ##B##       B         B         B         B         B         B  
 * 
 * Entrances enabled status - Top true    Bottom true    Left true    Right true 
 * 
 * 
 * ------------------------------------------------------------------
 * 
 * Traversing grid
 * 
 * end_locations.row 5
 * end_locations.col 5
 * 
 * 92tt9
 * 2929t
 * TTt2T
 * ttt29
 * 99t9t
 *      
 * 
 * 
 * 
 * Room r
 * 
 * doPath( r )
 * Workmap  2 - Path T B - B T - Step Count    38 
 * Workmap  3 - Path T L - L T - Step Count    30 
 * Workmap  4 - Path T R - R T - Step Count    30 
 * Workmap  5 - Path B L - L B - Step Count    34 
 * Workmap  6 - Path B R - R B - Step Count    34 
 * Workmap  7 - Path R L - L R - Step Count    26 
 * 
 * #########T#########     #########T#########     #########T#########     #########T#########     #########T#########     #########T#########     #########T#########
 * #.#...............#     #.#......+++......#     #o#......+++......#     #.#......+++......#     #o#ooooooooooooooo#     #.#...............#     #o#ooooooooooooooo#
 * #.#########.#######     #.#########+#######     #o#########+#######     #.#########+#######     #o#########o#######     #.#########.#######     #o#########o#######
 * #.#.#...#.......#.#     #.#.#...#..+++..#.#     #o#o#ooo#..+++..#o#     #.#.#...#..+++..#.#     #o#o#ooo#ooooooo#o#     #.#.#...#.......#.#     #o#o#ooo#ooooooo#o#
 * #.#.#.#######.###.#     #.#.#.#######+###.#     #o#o#o#######+###o#     #.#.#.#######+###.#     #o#o#o#######o###o#     #.#.#.#######.###.#     #o#o#o#######o###o#
 * #.#.#.#.......#.#.#     #.#.#.#..+++++#.#.#     #o#o#o#..+++++#o#o#     #.#.#.#..+++++#.#.#     #o#o#o#ooooooo#o#o#     #.#.#.#.......#.#.#     #o#o#o#ooooooo#o#o#
 * #.#.#.###.#.###.#.#     #.#.#.###+#o###.#.#     #o#o#o###+#o###o#o#     #.#.#.###+#o###.#.#     #o#o#o###o#o###o#o#     #.#.#.###.#.###.#.#     #o#o#o###o#o###o#o#
 * #.#.#.#...#.#.....#     #.#.#.#..+#o#.....#     #o#o#o#..+#o#ooooo#     #.#.#.#..+#o#.....#     #o#o#o#ooo#o#ooooo#     #.#.#.#...#.#.....#     #o#o#o#ooo#o#ooooo#
 * #.#.#.###.#####.###     #.#.#.###+#####.###     #o#o#o###+#####o###     #.#.#.###+#####.###     #o#o#o###o#####o###     #.#.#.###.#####.###     #o#o#o###o#####o###
 * L.....#.....#.....R     L.....#..+..#.....R     ++++++#+++oo#oooooR     L.....#..+++#++++++     ++++++#+++oo#oooooR     L.....#..+++#++++++     ++++++#+++++#+++++R
 * #####.#.#.#.#.#####     #####.#.#+#.#.#####     #####+#+#o#o#o#####     #####.#.#o#+#+#####     #####+#+#+#o#o#####     #####.#.#+#+#+#####     #####+#+#o#+#+#####
 * #.......#.#.....#.#     #.......#+#.....#.#     #....+++#o#ooooo#o#     #.......#o#+++oo#o#     #....+++#+#ooooo#o#     #.......#+#+++oo#o#     #....+++#o#+++oo#o#
 * ###.#.#.#.#######.#     ###.#.#.#+#######.#     ###.#o#o#o#######o#     ###.#.#.#o#######o#     ###.#o#o#+#######o#     ###.#.#.#+#######o#     ###.#o#o#o#######o#
 * #.#.#.#.#.........#     #.#.#.#.#+++++++..#     #.#.#o#o#ooooooooo#     #.#.#.#.#ooooooooo#     #.#.#o#o#+++++++oo#     #.#.#.#.#+++++++oo#     #.#.#o#o#ooooooooo#
 * #.#.###.###.#.#.###     #.#.###.###o#o#+###     #.#.###o###o#o#o###     #.#.###.###o#o#o###     #.#.###o###o#o#+###     #.#.###.###o#o#+###     #.#.###o###o#o#o###
 * #...#...#...#.#...#     #...#...#ooo#o#+..#     #...#ooo#ooo#o#ooo#     #...#...#ooo#o#ooo#     #...#ooo#ooo#o#+oo#     #...#...#ooo#o#+oo#     #...#ooo#ooo#o#ooo#
 * ###.###.#######.###     ###.###.#######+###     ###.###o#######o###     ###.###.#######o###     ###.###o#######+###     ###.###.#######+###     ###.###o#######o###
 * #...#...#.........#     #...#...#+++++++oo#     #...#ooo#ooooooooo#     #...#...#ooooooooo#     #...#ooo#+++++++oo#     #...#...#+++++++oo#     #...#ooo#ooooooooo#
 * #########B#########     #########+#########     #########B#########     #########B#########     #########B#########     #########B#########     #########B#########
 * 
 * #########T#########              T                       T                       T                       T                       T                       T         
 * #.#...............#      . ......+++......       . ......+++......       . ......+++......       . ...............       . ...............       . ............... 
 * #.#########.#######      .         +             .         +             .         +             .         .             .         .             .         .       
 * #.#.#...#.......#.#      . . ... ..+++.. .       . . ... ..+++.. .       . . ... ..+++.. .       . . ... ....... .       . . ... ....... .       . . ... ....... . 
 * #.#.#.#######.###.#      . . .       +   .       . . .       +   .       . . .       +   .       . . .       .   .       . . .       .   .       . . .       .   . 
 * #.#.#.#.......#.#.#      . . . ..+++++ . .       . . . ..+++++ . .       . . . ..+++++ . .       . . . ....... . .       . . . ....... . .       . . . ....... . . 
 * #.#.#.###.#.###.#.#      . . .   + .   . .       . . .   + .   . .       . . .   + .   . .       . . .   . .   . .       . . .   . .   . .       . . .   . .   . . 
 * #.#.#.#...#.#.....#      . . . ..+ . .....       . . . ..+ . .....       . . . ..+ . .....       . . . ... . .....       . . . ... . .....       . . . ... . ..... 
 * #.#.#.###.#####.###      . . .   +     .         . . .   +     .         . . .   +     .         . . .   .     .         . . .   .     .         . . .   .     .   
 * L.....#.....#.....R     L..... ..+.. .....R     ++++++ +++.. .....R     L..... ..+++ ++++++     ++++++ +++.. .....R     L..... ..+++ ++++++     ++++++ +++++ +++++R
 * #####.#.#.#.#.#####          . . + . .               + + . . .               . . . + +               + + + . .               . . + + +               + + . + +     
 * #.......#.#.....#.#      ....... + ..... .       ....+++ . ..... .       ....... . +++.. .       ....+++ + ..... .       ....... + +++.. .       ....+++ . +++.. . 
 * ###.#.#.#.#######.#        . . . +       .         . . . .       .         . . . .       .         . . . +       .         . . . +       .         . . . .       . 
 * #.#.#.#.#.........#      . . . . +++++++..       . . . . .........       . . . . .........       . . . . +++++++..       . . . . +++++++..       . . . . ......... 
 * #.#.###.###.#.#.###      . .   .   . . +         . .   .   . . .         . .   .   . . .         . .   .   . . +         . .   .   . . +         . .   .   . . .   
 * #...#...#...#.#...#      ... ... ... . +..       ... ... ... . ...       ... ... ... . ...       ... ... ... . +..       ... ... ... . +..       ... ... ... . ... 
 * ###.###.#######.###        .   .       +           .   .       .           .   .       .           .   .       +           .   .       +           .   .       .   
 * #...#...#.........#      ... ... +++++++..       ... ... .........       ... ... .........       ... ... +++++++..       ... ... +++++++..       ... ... ......... 
 * #########B#########              +                       B                       B                       B                       B                       B         
 * 
 * Entrances enabled status - Top true    Bottom true    Left true    Right true 
 * 
 * 
 * 
 * 
 * Room K
 * 
 * 
 * doPath( K )
 * Workmap  2 - Path T B - B T - Step Count    -1 
 * Workmap  3 - Path T L - L T - Step Count    30 
 * Workmap  4 - Path T R - R T - Step Count    26 
 * Workmap  5 - Path B L - L B - Step Count    -1 
 * Workmap  6 - Path B R - R B - Step Count    -1 
 * Workmap  7 - Path R L - L R - Step Count    30 
 * 
 * #########T#########     #########T#########     #########T#########     #########T#########     #########T#########     #########T#########     #########T#########
 * #.....#.#...#.....#     #ooooo#o#ooo#ooooo#     #.....#.#+++#.....#     #.....#.#+++#.....#     #.....#.#...#.....#     #.....#.#...#.....#     #.....#o#ooo#ooooo#
 * ###.###.###.#.#####     ###o###o###o#o#####     ###.###.###+#.#####     ###.###.###+#.#####     ###.###.###.#.#####     ###.###.###.#.#####     ###.###o###o#o#####
 * #...#.#...........#     #ooo#o#ooooooooooo#     #...#.#....+......#     #...#.#....+......#     #...#.#...........#     #...#.#...........#     #...#.#ooooooooooo#
 * ###.#.#####.#####.#     ###o#o#####o#####o#     ###.#.#####+#####.#     ###.#.#####+#####.#     ###.#.#####.#####.#     ###.#.#####.#####.#     ###.#.#####o#####o#
 * #...#.#.........#.#     #ooo#o#ooooooooo#o#     #...#.#....+....#.#     #...#.#....+....#.#     #...#.#.........#.#     #...#.#.........#.#     #...#.#ooooooooo#o#
 * ###.#.#####.#####.#     ###o#o#####o#####o#     ###.#.#####+#####.#     ###.#.#####+#####.#     ###.#.#####.#####.#     ###.#.#####.#####.#     ###.#.#####o#####o#
 * #.#...#.........#.#     #o#ooo#ooooooooo#o#     #o#...#..+++oooo#.#     #.#...#..+++oooo#.#     #.#...#.........#.#     #.#...#.........#.#     #o#...#ooooooooo#o#
 * #.###.###.#.#######     #o###o###o#o#######     #o###.###+#o#######     #.###.###+#o#######     #.###.###.#.#######     #.###.###.#.#######     #o###.###o#o#######
 * L.#.#.....#.....#.R     Lo#o#ooooo#ooooo#oR     ++#o#..+++#ooooo#oR     L.#.#....+#ooooo#++     L.#.#.....#.....#.R     L.#.#.....#.....#.R     ++#o#..+++#ooooo#+R
 * #.#.###.#.#######.#     #o#o###o#o#######o#     #+#o###+#o#######o#     #.#.###.#+#######+#     #.#.###.#.#######.#     #.#.###.#.#######.#     #+#o###+#+#######+#
 * #...#...#.........#     #ooo#ooo#ooooooooo#     #+++#+++#ooooooooo#     #...#...#+++++++++#     #...#...#.........#     #...#...#.........#     #+++#+++#+++++++++#
 * ###.#.#.#####.#####     ###o#o#o#####o#####     ###+#+#o#####o#####     ###.#.#.#####o#####     ###.#.#.#####.#####     ###.#.#.#####.#####     ###+#+#o#####o#####
 * #.....#.....#...#.#     #ooooo#ooooo#ooo#o#     #..+++#ooooo#ooo#o#     #.....#.....#ooo#.#     #.....#.....#...#.#     #.....#.....#...#.#     #..+++#ooooo#ooo#o#
 * #.#.#.#.#.#######.#     #o#o#o#o#o#######o#     #.#o#o#o#o#######o#     #.#.#.#.#.#######.#     #.#.#.#.#.#######.#     #.#.#.#.#.#######.#     #.#o#o#o#o#######o#
 * #.#.#.#.#.........#     #o#o#o#o#ooooooooo#     #.#o#o#o#ooooooooo#     #.#.#.#.#.........#     #.#.#.#.#.........#     #.#.#.#.#.........#     #.#o#o#o#ooooooooo#
 * ###.#.#############     ###o#o#############     ###o#o#############     ###.#.#############     ###.#.#############     ###.#.#############     ###o#o#############
 * #...#.#...........#     #ooo#o#...........#     #ooo#o#...........#     #...#.#...........#     #...#.#ooooooooooo#     #...#.#ooooooooooo#     #ooo#o#...........#
 * #########B#########     #########B#########     #########B#########     #########B#########     #########B#########     #########B#########     #########B#########
 * 
 * #########T#########              T                       T                       T                       T                       T                       T         
 * #.....#.#...#.....#      ..... . ... .....       ..... . +++ .....       ..... . +++ .....       ..... . ... .....       ..... . ... .....       ..... . ... ..... 
 * ###.###.###.#.#####        .   .   . .             .   .   + .             .   .   + .             .   .   . .             .   .   . .             .   .   . .     
 * #...#.#...........#      ... . ...........       ... . ....+......       ... . ....+......       ... . ...........       ... . ...........       ... . ........... 
 * ###.#.#####.#####.#        . .     .     .         . .     +     .         . .     +     .         . .     .     .         . .     .     .         . .     .     . 
 * #...#.#.........#.#      ... . ......... .       ... . ....+.... .       ... . ....+.... .       ... . ......... .       ... . ......... .       ... . ......... . 
 * ###.#.#####.#####.#        . .     .     .         . .     +     .         . .     +     .         . .     .     .         . .     .     .         . .     .     . 
 * #.#...#.........#.#      . ... ......... .       . ... ..+++.... .       . ... ..+++.... .       . ... ......... .       . ... ......... .       . ... ......... . 
 * #.###.###.#.#######      .   .   . .             .   .   + .             .   .   + .             .   .   . .             .   .   . .             .   .   . .       
 * L.#.#.....#.....#.R     L. . ..... ..... .R     ++ . ..+++ ..... .R     L. . ....+ ..... ++     L. . ..... ..... .R     L. . ..... ..... .R     ++ . ..+++ ..... +R
 * #.#.###.#.#######.#      . .   . .       .       + .   + .       .       . .   . +       +       . .   . .       .       . .   . .       .       + .   + +       + 
 * #...#...#.........#      ... ... .........       +++ +++ .........       ... ... +++++++++       ... ... .........       ... ... .........       +++ +++ +++++++++ 
 * ###.#.#.#####.#####        . . .     .             + + .     .             . . .     .             . . .     .             . . .     .             + + .     .     
 * #.....#.....#...#.#      ..... ..... ... .       ..+++ ..... ... .       ..... ..... ... .       ..... ..... ... .       ..... ..... ... .       ..+++ ..... ... . 
 * #.#.#.#.#.#######.#      . . . . .       .       . . . . .       .       . . . . .       .       . . . . .       .       . . . . .       .       . . . . .       . 
 * #.#.#.#.#.........#      . . . . .........       . . . . .........       . . . . .........       . . . . .........       . . . . .........       . . . . ......... 
 * ###.#.#############        . .                     . .                     . .                     . .                     . .                     . .             
 * #...#.#...........#      ... . ...........       ... . ...........       ... . ...........       ... . ...........       ... . ...........       ... . ........... 
 * #########B#########              B                       B                       B                       B                       B                       B         
 * 
 * Entrances enabled status - Top true    Bottom false   Left true    Right true
 *  
 * </pre>
 */
public class Day12_UnfathomableWorkshop
{
  private static final char              CHAR_NO_ENTRANCE_USED   = 'X';

  private static final char              CHAR_NO_EXIT_USED       = 'Y';
  
  private static final char              CHAR_TOP            = 'T';

  private static final char              CHAR_BOTTOM         = 'B';

  private static final char              CHAR_LEFT           = 'L';

  private static final char              CHAR_RIGHT          = 'R';

  private static final char              CHAR_PATH           = '.';

  private static final char              CHAR_NO_MAP         = '_';

  private static final char              CHAR_PATH_TO_GO     = '+';

  private static final char              CHAR_PATH_DISCARDED = 'o';

  private static final int               MAP_INDEX_INPUT     = 0;

  private static final int               MAP_INDEX_WORK      = 1;

  private static final char              DIRECTION_UP        = 'U';

  private static final char              DIRECTION_DOWN      = 'D';

  private static final char              DIRECTION_LEFT      = 'L';

  private static final char              DIRECTION_RIGHT     = 'R';

  private static final String            STR_COMBINE_SPACER  = "     ";

  private static HashMap< String, Room > hash_map_rooms      = null;

  private static Properties              recursion_prop      = null;

  private static int                     grid_height         = -1;

  private static int                     grid_width          = -1;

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

    calculate01( getListProd(), true );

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
          wl( "" );
          wl( "------------------------------------------------------------------" );
          wl( "------------------------------------------------------------------" );
          wl( "" );
          wl( cur_room.toString() );
          wl( "" );
          wl( "Recursion Expansion" );
          wl( cur_room.getRecursionMap() );

          cur_room.doPath();

          wl( "" );
          wl( cur_room.getRoomMapDebugPathGrids() );
          wl( "" );
          wl( cur_room.getRoomMapDebugPathGridsPath() );
          wl( "" );
          wl( cur_room.getDebugStrRoomEntrancesEnabled() );
          wl( "" );
        }
      }
    }

    wl( "" );
    wl( "------------------------------------------------------------------" );
    wl( "" );
    wl( "Traversing grid" );
    wl( "" );

    /*
     * Collect information about rooms that can't be entered.
     */
    var negative_rooms_prop = new Properties();

    var negative_rooms_str  = "";

    for ( String cur_room_name : room_order )
    {
      var cur_room = hash_map_rooms.getOrDefault( cur_room_name, null );

      if ( cur_room != null )
      {
        if ( cur_room.getRoomEntranceAnyEnabled() == false )
        {
          /*
           * Room has no path from any Entrance to any Entrance.
           * Mark the room name as invalid.
           */
          negative_rooms_str += cur_room_name;

          negative_rooms_prop.setProperty( "" + cur_room_name, "Room has no entrance enabled" );
        }
      }
    }
    
    /*
     * All starts with the first room from the input
     */
    var room_one = hash_map_rooms.getOrDefault( room_order.get( 0 ), null );

    if ( room_one == null )
    {
      wl( "#### Error #### Room One not found" );

      return;
    }

    /*
     * Get the recursion prop for storing the expanded grid.
     * (... just for starting purposes, lets do this. Maybe 
     *  one can use the recursion grid from the room itself.
     *  Maybe creating the expanded grid is not a thing)
     */
    recursion_prop = new Properties();

    Location end_locations = room_one.addRecursionMap( MAP_INDEX_INPUT, recursion_prop, MAP_INDEX_INPUT, 0, 0 );

    wl( "end_locations.row " + end_locations.row );
    wl( "end_locations.col " + end_locations.col );

    int grid_map_nr = MAP_INDEX_INPUT;

    grid_height = end_locations.row;
    grid_width  = end_locations.col;

    /*
     * Get a Debug-Map from the recursion grid.
     * (this could also be ditched in later versions)
     */
    var str_debug = new StringBuilder();

    for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
      {
        str_debug.append( "" + recursion_prop.getProperty( "M" + grid_map_nr + "R" + cur_row + "C" + cur_col, "." ) );
      }

      str_debug.append( "\n" );
    }

    wl( "" );
    wl( str_debug.toString() );

    
    int min_path_length = Integer.MAX_VALUE;
    int min_path_row = -1;

    recursion_prop.forEach( ( key, value ) -> wl( String.format( "Key %-10s  %s", key, value ) ) );

    /*
     * Loop over all Room-Names for column 0
     */
    for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
    {
      /*
       * Create the key for the current location
       * This is the map number, than the current row and column 0.
       */
      String cur_room_location_key = "M" + grid_map_nr + "R" + cur_row + "C0";

      /*
       * Get the room name from the recursion properties (=recursion map)
       */
      String cur_room_location_name = recursion_prop.getProperty( cur_room_location_key );

      /*
       * If there is no location name at that location key, 
       * continue with the next row.
       */
      if ( cur_room_location_name == null )
      {
        continue;
      }

      /*
       * If the room is marked as "negative", continue with the next row.
       */
      if ( negative_rooms_str.indexOf( cur_room_location_name ) > -1 )
      {
        continue;
      }

      /*
       * Get the room instance from the hash map.
       */
      Room cur_room = hash_map_rooms.getOrDefault( cur_room_location_name, null );

      /*
       * Check, if the room was found
       */
      if ( cur_room != null )
      {
        /*
         * Check if the left entrance to the room is enabled.
         * If the left entrance is not enabled, the room cant be entered at column 0.
         */
        if ( cur_room.getRoomEntranceLeftEnabled() )
        {
          /*
           * If the left entrance is enabled, do a path search.
           */
          rec_nr = 0;

          int cur_path_length = doRecPath( DIRECTION_RIGHT, grid_map_nr, cur_row, 0, 0, pKnzDebug );

          /*
           * If the result path length is greater than 0 and the  path 
           * length is less than the current min path length, a new 
           * shorter path is found. 
           */
          if ( ( cur_path_length > 0 ) && ( cur_path_length < min_path_length ) )
          {
            /*
             * Save the row for result presentation
             */
            min_path_row = cur_row;

            /*
             * Save the new min path length
             */
            min_path_length = cur_path_length;
          }
        }
      }

      str_debug.append( "\n" );
    }

    wl( "" );
    wl( "min_path_length " + min_path_length );
    wl( "min_path_row    " + min_path_row );
  }

  private static int rec_nr = 0;

  private static int doRecPath( char pDirection, int pWorkMap, int pRow, int pCol, int pStepCount, boolean pKnzDebug )
  {
    /*
     * Do some prevention for a runaway recursion
     */
    rec_nr++;

    if ( rec_nr > 5000 )
    {
      wl( "MAX RRECURSION END" );

      return 1;
    }

    /*
     * Prevent the row from getting negativ or to heigh
     */
    if ( ( pRow < 0 ) || ( pRow >= grid_height ) )
    {
      return -1;
    }

    /*
     * Prevent the col from getting negative or to heigh
     */
    if ( ( pCol < 0 ) || ( pCol >= grid_width ) )
    {
      return -1;
    }

    /*
     * Prevent the entering of visited rooms.
     * (Could be a mistake! ... )
     */
    if ( recursion_prop.getProperty( "M" + pWorkMap + "R" + pRow + "C" + pCol + "_CHECK", "0" ).charAt( 0 ) == '1' )
    {
      /*
       * Do not enter visited rooms.
       */
      return -1;
    }

    /*
     * Mark this position as visited
     */
    recursion_prop.setProperty( "M" + pWorkMap + "R" + pRow + "C" + pCol + "_CHECK", "1" );

    /*
     * Get the current room for the current location from the hashmap
     */
    Room cur_room = hash_map_rooms.getOrDefault( recursion_prop.getProperty( "M" + pWorkMap + "R" + pRow + "C" + pCol, "KEY_NO_ROOM_THERE" ), null );

    /*
     * If the room has no entrace enabled, return -1 
     */
    if ( cur_room.hasNoRoomEntranceEnabled() )
    {
      return -1;
    }

    /*
     * From which entrance was the room entered
     */
    char entrance_used = CHAR_NO_ENTRANCE_USED;

    if ( pDirection == DIRECTION_DOWN  ) entrance_used = CHAR_TOP;    // Direction is down, the algorithm used the top entrance
    if ( pDirection == DIRECTION_UP    ) entrance_used = CHAR_BOTTOM; // Direction is up, the algorithm used the bottom entrance
    if ( pDirection == DIRECTION_LEFT  ) entrance_used = CHAR_RIGHT;  // Direction is left, the algorithm used the right entrance
    if ( pDirection == DIRECTION_RIGHT ) entrance_used = CHAR_LEFT;   // Direction is right, the algorithm used the left entrance

    /*
     * Check for a path to the right Entrance.
     * Can the algorithm reach the right entrance, but only if the room is on the right col of the grid.
     * The room could not be entered from the right entrance, because the room has no right adjacent room to it.
     * And if both entraces are the same, the resulting steps would be 0.
     */
    if ( ( pCol == grid_width ) && ( cur_room.getRoomEntranceRightEnabled() ) )
    {
      int steps_to_left_exit = cur_room.getRoomDistanceInfo( entrance_used, CHAR_RIGHT );

      if ( steps_to_left_exit > 0 )
      {
        return steps_to_left_exit;
      }
    }

    /*
     * Set the step-count to this location to -1 (=no path)
     */
    int result_step_count = -1;

    /*
     * Create a variable for storing the used exit.
     */
    char exit_used = CHAR_NO_EXIT_USED;

    /*
     * Adjacent rooms
     * The room, from where the algorithm entered this room, will be null.
     * Prevent the room from where the algorithm came from, to get fetched.
     * 
     * if the direction is down, than there is no above room - the algorithm came from there
     * if the direction is up, than there is no below room
     * if the direction is right, than there is no left room
     * if the direction is left, than there is no right room.
     */

    String debug_string_rooms = String.format( " Cur %-6s %s   Up %-7s %s   Down %-7s %s   Left %-7s %s   Right %-7s %s ", 
        
        "M" + pWorkMap + "R" + pRow + "C" + pCol, recursion_prop.getProperty( "M" + pWorkMap + "R" + pRow + "C" + pCol, "_" ),

        "M" + pWorkMap + "R" + ( pRow - 1 ) + "C" + pCol,          recursion_prop.getProperty( "M" + pWorkMap + "R" + ( pRow - 1 ) + "C" + pCol,         "_" ),
        "M" + pWorkMap + "R" + ( pRow + 1 ) + "C" + pCol,          recursion_prop.getProperty( "M" + pWorkMap + "R" + ( pRow + 1 ) + "C" + pCol,         "_" ),
        "M" + pWorkMap + "R" + pRow         + "C" + ( pCol - 1 ),  recursion_prop.getProperty( "M" + pWorkMap + "R" + pRow         + "C" + ( pCol - 1 ), "_" ),
        "M" + pWorkMap + "R" + pRow         + "C" + ( pCol + 1 ),  recursion_prop.getProperty( "M" + pWorkMap + "R" + pRow         + "C" + ( pCol + 1 ), "_" )
        
        );
    
    
    Room room_above = pDirection == DIRECTION_DOWN  ? null : hash_map_rooms.getOrDefault( recursion_prop.getProperty( "M" + pWorkMap + "R" + ( pRow - 1 ) + "C" + pCol,         "KEY_NO_ROOM_THERE" ), null );
    Room room_below = pDirection == DIRECTION_UP    ? null : hash_map_rooms.getOrDefault( recursion_prop.getProperty( "M" + pWorkMap + "R" + ( pRow + 1 ) + "C" + pCol,         "KEY_NO_ROOM_THERE" ), null );
    Room room_left  = pDirection == DIRECTION_RIGHT ? null : hash_map_rooms.getOrDefault( recursion_prop.getProperty( "M" + pWorkMap + "R" + pRow         + "C" + ( pCol - 1 ), "KEY_NO_ROOM_THERE" ), null );
    Room room_right = pDirection == DIRECTION_LEFT  ? null : hash_map_rooms.getOrDefault( recursion_prop.getProperty( "M" + pWorkMap + "R" + pRow         + "C" + ( pCol + 1 ), "KEY_NO_ROOM_THERE" ), null );
    

    /*
     * First direction right
     */
    if ( ( result_step_count == -1 ) && ( room_right != null ) && ( cur_room.getRoomEntranceRightEnabled() && room_right.getRoomEntranceLeftEnabled() ) )
    {
      /*
       * right path enabled
       * Step count is 0  -> no path found yet
       * Right room is set -> there is a right room
       * This room has the right entrance (or exit) and the right room has the left entrance enabled -> the right room can be entered   
       */

      result_step_count = doRecPath( DIRECTION_RIGHT, pWorkMap, pRow, pCol + 1, pStepCount, pKnzDebug );

      if ( result_step_count > 0 )
      {
        exit_used = CHAR_RIGHT;
      }
    }

    if ( ( result_step_count == -1 ) && ( room_above != null ) && ( cur_room.getRoomEntranceTopEnabled() && room_above.getRoomEntranceBottomEnabled() ) )
    {
      /*
       * up path enabled
       */

      result_step_count = doRecPath( DIRECTION_UP, pWorkMap, pRow - 1, pCol, pStepCount, pKnzDebug );

      if ( result_step_count > 0 )
      {
        exit_used = CHAR_TOP;
      }
    }

    if ( ( result_step_count == -1 ) && ( room_below != null ) && ( cur_room.getRoomEntranceBottomEnabled() && room_below.getRoomEntranceTopEnabled() ) )
    {
      /*
       * down path enabled   
       */

      result_step_count = doRecPath( DIRECTION_DOWN, pWorkMap, pRow + 1, pCol, pStepCount, pKnzDebug );

      if ( result_step_count > 0 )
      {
        exit_used = CHAR_BOTTOM;
      }
    }

    /*
     * The last direction to be checked is left
     */
    if ( ( result_step_count == -1 ) && ( room_left != null ) && ( cur_room.getRoomEntranceLeftEnabled() && room_left.getRoomEntranceRightEnabled() ) )
    {
      /*
       * left path enabled
       */

      result_step_count = doRecPath( DIRECTION_LEFT, pWorkMap, pRow, pCol - 1, pStepCount, pKnzDebug );

      if ( result_step_count > 0 )
      {
        exit_used = CHAR_LEFT;
      }
    }


    /*
     * If the result step count is greater than 0, than a path is found.
     * 
     * Get from the current room the steps from the used entrance to the
     * used exit and add this value to the step counts. 
     */
    if ( result_step_count > 0 )
    {
      int steps_to_exit = cur_room.getRoomDistanceInfo( entrance_used, exit_used );

      result_step_count += steps_to_exit;
    }

    recursion_prop.setProperty( "M" + pWorkMap + "R" + pRow + "C" + pCol + "_CHECK", "0" );

    String debug_string_entrances = String.format( " -  %s to %s - step count %6d ", entrance_used, exit_used, result_step_count );

    if ( pKnzDebug ) 
    {
      wl( debug_string_rooms + debug_string_entrances );
    }

    return result_step_count;
  }

  private static class Room
  {
    private String                     room_name                    = "";

    private List< String >             recursion_list               = null;

    private Properties                 recursion_grid               = new Properties();

    private int                        recursion_map_height         = -1;

    private int                        recursion_map_width          = -1;

    /*
     * Everything concerning the Map starts with "room_map_"
     */

    private List< String >             room_map_list                = null;

    private HashMap< String, Integer > room_map_path_info           = new HashMap< String, Integer >();

    private Properties                 room_map_prop                = new Properties();

    private Location                   room_map_coords_top          = null;

    private Location                   room_map_coords_bottom       = null;

    private Location                   room_map_coords_right        = null;

    private Location                   room_map_coords_left         = null;

    private int                        room_map_height              = -1;

    private int                        room_map_width               = -1;

    private char                       room_map_cur_end_char        = 'x';

    private char                       room_map_cur_start_char      = 'x';

    private boolean                    room_entrance_top_enabled    = false;

    private boolean                    room_entrance_bottom_enabled = false;

    private boolean                    room_entrance_right_enabled  = false;

    private boolean                    room_entrance_left_enabled   = false;

    public Room()
    {
      /*
       * Nothing to initialize
       */
    }

    private int doDigestInput( List< String > pList, int pIndexStart )
    {
      var index_end = pIndexStart;

      /*
       * Room Names are at index 6 in the input String.
       */
      room_name = "" + pList.get( index_end ).charAt( 6 );

      /*
       * Step over the following blank line (... which should be there)
       */
      index_end += 2;

      /*
       * Read the information for recursive expansion
       */
      recursion_list = new ArrayList< String >();

      while ( !pList.get( index_end ).isBlank() )
      {
        recursion_list.add( pList.get( index_end ) );

        index_end++;
      }

      createRecursionMap();

      /*
       * Step over the blank line 
       */
      index_end++;

      /*
       * Read the map information
       */
      room_map_list = new ArrayList< String >();

      while ( !pList.get( index_end ).isBlank() )
      {
        room_map_list.add( pList.get( index_end ) );

        index_end++;
      }

      createRoomMap();

      //doPath(); // currently not here invoked

      /*
       * Consume the last blank line and return 
       * the end index.
       */
      return index_end++;
    }

    private void createRecursionMap()
    {
      wl( "createRecursionMap( " + room_name + " )" );

      /*
       * Set the map height to the size of the stored map lines
       */
      recursion_map_height = recursion_list.size();

      /*
       * Set the map width to the length of the first map line
       */
      recursion_map_width = recursion_list.get( 0 ).length();

      int cur_row = 0;

      /*
       * Loop over all input map lines 
       */
      for ( String cur_line : recursion_list )
      {
        /*
         * Loop over all characters for the current map line
         */
        for ( int cur_col = 0; cur_col < recursion_map_width; cur_col++ )
        {
          /*
           * Get the current character from the input line
           */
          var cur_char = cur_line.charAt( cur_col );

          /*
           * Set the current character to the input and work map
           */
          setRecursionMapChar( MAP_INDEX_INPUT, cur_row, cur_col, cur_char );
        }

        cur_row++;
      }
    }

    private int getRecursionMapHeight()
    {
      return recursion_map_height;
    }

    private int getRecursionMapWidth()
    {
      return recursion_map_width;
    }

    private void setRecursionMapChar( int pMap, int pRow, int pCol, char pChar )
    {
      recursion_grid.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
    }

    private char getRecursionMapChar( int pMap, int pRow, int pCol )
    {
      return recursion_grid.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
    }

    private Location addRecursionMap( int pSourceMapNr, Properties pProperties, int pMapNrDestination, int pStartRow, int pStartCol )
    {
      for ( int cur_row = 0; cur_row < recursion_map_height; cur_row++ )
      {
        for ( int cur_col = 0; cur_col < recursion_map_width; cur_col++ )
        {
          pProperties.setProperty( "M" + pMapNrDestination + "R" + ( pStartRow + cur_row ) + "C" + ( pStartCol + cur_col ), "" + getRecursionMapChar( pSourceMapNr, cur_row, cur_col ) );
        }
      }

      return new Location( pStartRow + recursion_map_height, pStartCol + recursion_map_width, CHAR_NO_MAP );
    }

    /*
     * Wrong move, don't do this.
     * The room can not be entered, but in the recursion expansion the 
     * recursion information of this room can contain valid rooms.
     * 
     * So by removing unreachable rooms, you remove the pattern for the recursive expansion.
     * 
     * (... and this is, why you should comment your code. Maybe it prevents you from wrong moves)
     */
    
    //private int removeUnreachableRoomsFromRecursionMap( int pMapNr, Properties pPropRoomNames )
    //{
    //  /*
    //   * Remove rooms from the recursion grid, which have no entrances enabled.
    //   * This will reduce the recursion path algorithm
    //   */
    //  
    //  int negative_room_count = 0;
    //  
    //  /*
    //   * Loop over all rows of the recursion grid
    //   */
    //  for ( int cur_row = 0; cur_row < recursion_map_height; cur_row++ )
    //  {
    //    /*
    //     * Loop over all columns of the recursion grid
    //     */
    //    for ( int cur_col = 0; cur_col < recursion_map_width; cur_col++ )
    //    {
    //      /*
    //       * Create the current location key
    //       */
    //      String cur_key = "M" + pMapNr + "R" +  cur_row  + "C" +  cur_col ;
    //      
    //      /*
    //       * Get the room number from the recursion grid of this room
    //       */
    //      String cur_room_nr = recursion_grid.getProperty( cur_key, "KEY_NO_ROOM_THERE" );
    //      
    //      /*
    //       * Check, if the room name exists in the properties
    //       */
    //      String is_negative_room = pPropRoomNames.getProperty( cur_room_nr, null );
    //      
    //      if ( is_negative_room != null ) 
    //      {            
    //        /*
    //         * If the room name is found, the location is removed from ... oh, error in the thought process
    //         */
    //        recursion_grid.remove( cur_key );
    //        
    //        negative_room_count++;
    //      }
    //    }
    //  }
    //
    //  return negative_room_count;
    //}    
    

    private void createRoomMap()
    {
      wl( "createRoomMap( " + room_name + " )" );

      /*
       * Set the map height to the size of the stored map lines
       */
      room_map_height = room_map_list.size();

      /*
       * Set the map width to the length of the first map line
       */
      room_map_width = room_map_list.get( 0 ).length();

      /*
       * Some helping variables for index checking.
       */
      int index_bottom = room_map_height - 1;
      int index_right  = room_map_width  - 1;

      int cur_row = 0;

      /*
       * Set all locations to "null"
       */
      room_map_coords_top    = null;
      room_map_coords_bottom = null;
      room_map_coords_right  = null;
      room_map_coords_left   = null;

      /*
       * Loop over all input map lines 
       */
      for ( String cur_line : room_map_list )
      {
        /*
         * Loop over all characters for the current map line
         */
        for ( int cur_col = 0; cur_col < room_map_width; cur_col++ )
        {
          /*
           * Get the current character from the input line
           */
          var cur_char = cur_line.charAt( cur_col );

          /*
           * Set the current character to the input and work map
           */
          setRoomMapChar( MAP_INDEX_INPUT, cur_row, cur_col, cur_char );

          /*
           * If the current character is a path, than check for 
           * the 4 map entrances. 
           */
          if ( cur_char == CHAR_PATH )
          {
            if ( ( cur_row == 0 ) && ( room_map_coords_top == null ) )
            {
              room_map_coords_top = new Location( cur_row, cur_col, CHAR_TOP );

              cur_char = CHAR_TOP;
            }

            if ( ( cur_row == index_bottom ) && ( room_map_coords_bottom == null ) )
            {
              room_map_coords_bottom = new Location( cur_row, cur_col, CHAR_BOTTOM );

              cur_char = CHAR_BOTTOM;
            }

            if ( ( cur_col == 0 ) && ( room_map_coords_left == null ) )
            {
              room_map_coords_left = new Location( cur_row, cur_col, CHAR_LEFT );

              cur_char = CHAR_LEFT;
            }

            if ( ( cur_col == index_right ) && ( room_map_coords_right == null ) )
            {
              room_map_coords_right = new Location( cur_row, cur_col, CHAR_RIGHT );

              cur_char = CHAR_RIGHT;
            }
          }

          setRoomMapChar( MAP_INDEX_WORK, cur_row, cur_col, cur_char );
        }

        cur_row++;
      }
    }

    private int getRoomDistanceInfo( char pEntranceFrom, char pEntranceTo ) 
    {
      return room_map_path_info.getOrDefault( pEntranceFrom + "-" + pEntranceTo, Integer.valueOf( 0 ) ).intValue();
    }

    private boolean getRoomEntranceTopEnabled()
    {
      return room_entrance_top_enabled;
    }

    private boolean getRoomEntranceBottomEnabled()
    {
      return room_entrance_bottom_enabled;
    }

    private boolean getRoomEntranceRightEnabled()
    {
      return room_entrance_right_enabled;
    }

    private boolean getRoomEntranceLeftEnabled()
    {
      return room_entrance_left_enabled;
    }

    private boolean getRoomEntranceAnyEnabled()
    {
      return room_entrance_top_enabled || room_entrance_bottom_enabled || room_entrance_right_enabled || room_entrance_left_enabled;
    }

    private Location getLocationTop()
    {
      return room_map_coords_top;
    }

    private Location getLocationBottom()
    {
      return room_map_coords_bottom;
    }

    private Location getLocationRight()
    {
      return room_map_coords_right;
    }

    private Location getLocationLeft()
    {
      return room_map_coords_left;
    }

    private void copyRoomMap( int pMapFrom, int pMapTo )
    {
      for ( int cur_row = 0; cur_row < room_map_height; cur_row++ )
      {
        for ( int cur_col = 0; cur_col < room_map_width; cur_col++ )
        {
          setRoomMapChar( pMapTo, cur_row, cur_col, getRoomMapChar( pMapFrom, cur_row, cur_col ) );
        }
      }
    }

    private String getRoomMapDebugPathGrids()
    {
      String cur_resultx = getRoomMapDebug( MAP_INDEX_WORK );

      for ( int cur_work_map = 2; cur_work_map < 8; cur_work_map++ )
      {
        String cur_map = getRoomMapDebug( cur_work_map );

        cur_resultx = combineStrings( cur_resultx, cur_map );
      }

      return cur_resultx;
    }

    private String getRoomMapDebugPathGridsPath()
    {
      String cur_resultx = getRoomMapDebug( 2 );

      for ( int cur_work_map = 3; cur_work_map < 8; cur_work_map++ )
      {
        String cur_map = getRoomMapDebug( cur_work_map );

        cur_resultx = combineStrings( cur_resultx, cur_map );
      }

      cur_resultx = cur_resultx.replaceAll( "#", " " );
      cur_resultx = cur_resultx.replaceAll( "" + CHAR_PATH_DISCARDED, "." );
      //cur_resultx = cur_resultx.replaceAll( "\\.", " " );

      return combineStrings( getRoomMapDebug( MAP_INDEX_WORK ), cur_resultx );
    }

    private void setRoomMapChar( int pMap, int pRow, int pCol, char pChar )
    {
      room_map_prop.setProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + pChar );
    }

    private char getRoomMapChar( int pMap, int pRow, int pCol )
    {
      return room_map_prop.getProperty( "M" + pMap + "R" + pRow + "C" + pCol, "" + CHAR_NO_MAP ).charAt( 0 );
    }

    private String getRoomMapDebug( int pMapNr )
    {
      if ( room_map_height == -1 ) return "Map not generated";

      var debug_map = new StringBuilder();

      for ( int cur_row = 0; cur_row < room_map_height; cur_row++ )
      {
        for ( int cur_col = 0; cur_col < room_map_width; cur_col++ )
        {
          debug_map.append( "" + getRoomMapChar( pMapNr, cur_row, cur_col ) );
        }

        debug_map.append( "\n" );
      }

      return debug_map.toString();
    }

    private void doPath()
    {
      wl( "doPath( " + room_name + " )" );

      int cur_work_map = 2;

      doPath( cur_work_map++, getLocationTop(),    getLocationBottom(), true ); // TB - BT

      doPath( cur_work_map++, getLocationTop(),    getLocationLeft(),   true ); // TL - LT
      doPath( cur_work_map++, getLocationTop(),    getLocationRight(),  true ); // TR - RT

      doPath( cur_work_map++, getLocationBottom(), getLocationLeft(),   true ); // BL - LB
      doPath( cur_work_map++, getLocationBottom(), getLocationRight(),  true ); // BR - RB

      doPath( cur_work_map++, getLocationRight(),  getLocationLeft(),   true ); // RL - LR
    }

    private int doPath( int pWorkMap, Location pLocationFrom, Location pLocationTo, boolean pKnzDebug )
    {
      /*
       * Place the current start and end character in the according variable.
       */
      room_map_cur_start_char = pLocationFrom.character;

      room_map_cur_end_char   = pLocationTo.character;

      /*
       * Copy the inputmap into the new workmap
       */
      copyRoomMap( MAP_INDEX_WORK, pWorkMap );

      /*
       * Search a path from the start to the end. 
       * The stepcount is -1 if there is no path.
       */
      int step_count = doPath( pWorkMap, "Start", pLocationFrom.row, pLocationFrom.col, 0, false );

      /*
       * Place the step_count information into the distance map
       */
      room_map_path_info.put( pLocationFrom.character + "-" + pLocationTo.character,   Integer.valueOf( step_count ) );

      room_map_path_info.put( pLocationTo.character   + "-" + pLocationFrom.character, Integer.valueOf( step_count ) );

      if ( step_count > 0 )
      {
        if ( pLocationFrom.character() == CHAR_TOP    ) { room_entrance_top_enabled    = true; }      
        if ( pLocationFrom.character() == CHAR_BOTTOM ) { room_entrance_bottom_enabled = true; }      
        if ( pLocationFrom.character() == CHAR_RIGHT  ) { room_entrance_right_enabled  = true; }      
        if ( pLocationFrom.character() == CHAR_LEFT   ) { room_entrance_left_enabled   = true; }      
        
        if ( pLocationTo.character()   == CHAR_TOP    ) { room_entrance_top_enabled    = true; }      
        if ( pLocationTo.character()   == CHAR_BOTTOM ) { room_entrance_bottom_enabled = true; }      
        if ( pLocationTo.character()   == CHAR_RIGHT  ) { room_entrance_right_enabled  = true; }      
        if ( pLocationTo.character()   == CHAR_LEFT   ) { room_entrance_left_enabled   = true; }      
      }

      /*
       * Do some debug stuff
       */
      if ( pKnzDebug )
      {
        wl( String.format( "Workmap %2d - Path %s %s - %s %s - Step Count %5d ", pWorkMap, pLocationFrom.character, pLocationTo.character, pLocationTo.character, pLocationFrom.character, step_count ) );
      }

      setRoomMapChar( pWorkMap, pLocationFrom.row, pLocationFrom.col, pLocationFrom.character );

      /*
       * Return the step count (... not really needed)
       */
      return step_count;
    }

    private int doPath( int pWorkMap, String pDirection, int pRow, int pCol, int pStepCount, boolean pKnzDebug )
    {
      /*
       * Get the current char from the map
       */
      char cur_char = getRoomMapChar( pWorkMap, pRow, pCol );

      /*
       * Check the current char for the current end char
       * 
       * If the current char is the end char, then a path is found.
       * Mark the spot in the working map. 
       * Return the step count to this location.
       */
      if ( cur_char == room_map_cur_end_char )
      {
        if ( pKnzDebug )
        {
          wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %3d - Cur Char %s - ### ENDCHAR Found ###", pDirection, pRow, pCol, pStepCount, cur_char ) );
        }

        setRoomMapChar( pWorkMap, pRow, pCol, CHAR_PATH_TO_GO );

        return pStepCount;
      }

      /*
       * The recursion ends when an entrance is found. 
       * This must be prohibited for the current start character.
       */
      if ( cur_char != room_map_cur_start_char )
      {
        /*
         * Check for an Entrance at the current location.
         * If cur_char is an entry char, then its no valid path
         */
        if ( ( cur_char == CHAR_BOTTOM ) || ( cur_char == CHAR_TOP ) || ( cur_char == CHAR_LEFT ) || ( cur_char == CHAR_TOP ) )
        {
          setRoomMapChar( pWorkMap, pRow, pCol, CHAR_PATH_DISCARDED );

          return -1; // found an entrance, but not the current end char
        }
      }

      /*
       * Place a temp character in the work map, so the algorithm 
       * will not go, where it came from.
       */
      setRoomMapChar( pWorkMap, pRow, pCol, CHAR_PATH_DISCARDED );

      /*
       * Determine the 4 surrounding characters
       */
      var char_up    = getRoomMapChar( pWorkMap, pRow - 1, pCol );
      var char_down  = getRoomMapChar( pWorkMap, pRow + 1, pCol );
      var char_left  = getRoomMapChar( pWorkMap, pRow, pCol - 1 );
      var char_right = getRoomMapChar( pWorkMap, pRow, pCol + 1 );

      if ( pKnzDebug )
      {
        wl( String.format( "Direction %-5s - Row %3d - Col %3d - Step %3d - Cur Char %s - up %s - down %s - left %s - right %s", pDirection, pRow, pCol, pStepCount, cur_char, char_up, char_down, char_left, char_right ) );
      }

      /*
       * Set the step-count to this location to -1 (=no path)
       */
      int result_step_count = -1;

      /*
       * Try the 4 directions, but only if, the according charcter is 
       * Path or the end character. 
       */
      if (   ( char_down  == CHAR_PATH ) || ( char_down  == room_map_cur_end_char ) )                                  result_step_count = doPath( pWorkMap, "Down",  pRow + 1, pCol,     pStepCount + 1, pKnzDebug );
      if ( ( ( char_right == CHAR_PATH ) || ( char_right == room_map_cur_end_char ) ) && ( result_step_count == -1 ) ) result_step_count = doPath( pWorkMap, "Right", pRow,     pCol + 1, pStepCount + 1, pKnzDebug );
      if ( ( ( char_up    == CHAR_PATH ) || ( char_up    == room_map_cur_end_char ) ) && ( result_step_count == -1 ) ) result_step_count = doPath( pWorkMap, "Up"  ,  pRow - 1, pCol,     pStepCount + 1, pKnzDebug );
      if ( ( ( char_left  == CHAR_PATH ) || ( char_left  == room_map_cur_end_char ) ) && ( result_step_count == -1 ) ) result_step_count = doPath( pWorkMap, "Left",  pRow,     pCol - 1, pStepCount + 1, pKnzDebug );

      /*
       * If the result-step count is not equal to -1, then the recursion has found a path.
       * Mark this location as a location on that path. 
       */
      if ( result_step_count != -1 )
      {
        setRoomMapChar( pWorkMap, pRow, pCol, CHAR_PATH_TO_GO );
      }

      return result_step_count;
    }

    private String getRecursionMap()
    {
      var result_str = new StringBuilder();

      for ( String cur_string : recursion_list )
      {
        result_str.append( cur_string );

        result_str.append( "\n" );
      }

      return result_str.toString();
    }

    private String getName()
    {
      return room_name;
    }

    private String getDebugStrRoomEntrancesEnabled()
    {
      return String.format( "Entrances enabled status - Top %-5s   Bottom %-5s   Left %-5s   Right %-5s", room_entrance_top_enabled, room_entrance_bottom_enabled, room_entrance_left_enabled, room_entrance_right_enabled );
    }

    public String toString()
    {
      return "Room " + room_name;
    }
  }

  private record Location( int row, int col, char character )
  {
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
}
/*
 * 
 * Reading the room information ----------------------------------------------------------
 * createRecursionMap( T )
 * createRoomMap( T )
 * createRecursionMap( t )
 * createRoomMap( t )
 * createRecursionMap( 9 )
 * createRoomMap( 9 )
 * createRecursionMap( 2 )
 * createRoomMap( 2 )
 * 
 * 
 * ------------------------------------------------------------------
 * ------------------------------------------------------------------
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
 * doPath( T )
 * Workmap  2 - Path T B - B T - Step Count     6 
 * Workmap  3 - Path T L - L T - Step Count     8 
 * Workmap  4 - Path T R - R T - Step Count     4 
 * Workmap  5 - Path B L - L B - Step Count     4 
 * Workmap  6 - Path B R - R B - Step Count     4 
 * Workmap  7 - Path R L - L R - Step Count     6 
 * 
 * ##T##     ##T##     ##T##     ##T##     ##T##     ##T##     ##T##
 * ##..#     ##++#     ##++#     ##++#     ##oo#     ##..#     ##..#
 * L.#.R     L.#+R     ++#+R     Lo#++     ++#oR     L.#++     ++#+R
 * #...#     #.++#     #+++#     #ooo#     #++o#     #.++#     #+++#
 * ##B##     ##+##     ##B##     ##B##     ##B##     ##B##     ##B##
 * 
 * ##T##       T         T         T         T         T         T  
 * ##..#       ++        ++        ++        ..        ..        .. 
 * L.#.R     L. +R     ++ +R     L. ++     ++ .R     L. ++     ++ +R
 * #...#      .++       +++       ...       ++.       .++       +++ 
 * ##B##       +         B         B         B         B         B  
 * 
 * Entrances enabled status - Top true    Bottom true    Left true    Right true 
 * 
 * 
 * ------------------------------------------------------------------
 * ------------------------------------------------------------------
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
 * doPath( t )
 * Workmap  2 - Path T B - B T - Step Count    -1 
 * Workmap  3 - Path T L - L T - Step Count    -1 
 * Workmap  4 - Path T R - R T - Step Count     4 
 * Workmap  5 - Path B L - L B - Step Count     4 
 * Workmap  6 - Path B R - R B - Step Count    -1 
 * Workmap  7 - Path R L - L R - Step Count    -1 
 * 
 * ##T##     ##T##     ##T##     ##T##     ##T##     ##T##     ##T##
 * ##..#     ##oo#     ##oo#     ##++#     ##..#     ##..#     ##oo#
 * L.#.R     L.#oR     L.#oR     L.#++     ++#.R     Lo#.R     L.#oR
 * #..##     #..##     #..##     #..##     #++##     #oo##     #..##
 * ##B##     ##B##     ##B##     ##B##     ##B##     ##B##     ##B##
 * 
 * ##T##       T         T         T         T         T         T  
 * ##..#       ..        ..        ++        ..        ..        .. 
 * L.#.R     L. .R     L. .R     L. ++     ++ .R     L. .R     L. .R
 * #..##      ..        ..        ..        ++        ..        ..  
 * ##B##       B         B         B         B         B         B  
 * 
 * Entrances enabled status - Top true    Bottom true    Left true    Right true 
 * 
 * 
 * ------------------------------------------------------------------
 * ------------------------------------------------------------------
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
 * doPath( 9 )
 * Workmap  2 - Path T B - B T - Step Count    -1 
 * Workmap  3 - Path T L - L T - Step Count    -1 
 * Workmap  4 - Path T R - R T - Step Count    -1 
 * Workmap  5 - Path B L - L B - Step Count    -1 
 * Workmap  6 - Path B R - R B - Step Count    -1 
 * Workmap  7 - Path R L - L R - Step Count    -1 
 * 
 * ##T##     ##T##     ##T##     ##T##     ##T##     ##T##     ##T##
 * ###.#     ###.#     ###.#     ###.#     ###.#     ###.#     ###o#
 * L.#.R     L.#.R     L.#.R     L.#.R     L.#.R     L.#.R     L.#oR
 * #.###     #.###     #.###     #.###     #.###     #.###     #.###
 * ##B##     ##B##     ##B##     ##B##     ##B##     ##B##     ##B##
 * 
 * ##T##       T         T         T         T         T         T  
 * ###.#        .         .         .         .         .         . 
 * L.#.R     L. .R     L. .R     L. .R     L. .R     L. .R     L. .R
 * #.###      .         .         .         .         .         .   
 * ##B##       B         B         B         B         B         B  
 * 
 * Entrances enabled status - Top false   Bottom false   Left false   Right false
 * 
 * 
 * ------------------------------------------------------------------
 * ------------------------------------------------------------------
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
 * doPath( 2 )
 * Workmap  2 - Path T B - B T - Step Count    -1 
 * Workmap  3 - Path T L - L T - Step Count     4 
 * Workmap  4 - Path T R - R T - Step Count    -1 
 * Workmap  5 - Path B L - L B - Step Count    -1 
 * Workmap  6 - Path B R - R B - Step Count     4 
 * Workmap  7 - Path R L - L R - Step Count    -1 
 * 
 * ##T##     ##T##     ##T##     ##T##     ##T##     ##T##     ##T##
 * #..##     #oo##     #++##     #oo##     #..##     #..##     #..##
 * L.#.R     Lo#.R     ++#.R     Lo#.R     L.#oR     L.#++     L.#oR
 * ##..#     ##..#     ##..#     ##..#     ##oo#     ##++#     ##oo#
 * ##B##     ##B##     ##B##     ##B##     ##B##     ##B##     ##B##
 * 
 * ##T##       T         T         T         T         T         T  
 * #..##      ..        ++        ..        ..        ..        ..  
 * L.#.R     L. .R     ++ .R     L. .R     L. .R     L. ++     L. .R
 * ##..#       ..        ..        ..        ..        ++        .. 
 * ##B##       B         B         B         B         B         B  
 * 
 * Entrances enabled status - Top true    Bottom true    Left true    Right true 
 * 
 * 
 * ------------------------------------------------------------------
 * 
 * Traversing grid
 * 
 * end_locations.row 5
 * end_locations.col 5
 * 
 * 92tt9
 * 2929t
 * TTt2T
 * ttt29
 * 99t9t
 * 
 * Key M0R0C1      2
 * Key M0R1C0      2
 * Key M0R0C0      9
 * Key M0R4C4      t
 * Key M0R3C4      9
 * Key M0R4C3      9
 * Key M0R2C4      T
 * Key M0R3C3      2
 * Key M0R4C2      t
 * Key M0R1C4      t
 * Key M0R2C3      2
 * Key M0R3C2      t
 * Key M0R4C1      9
 * Key M0R0C4      9
 * Key M0R1C3      9
 * Key M0R2C2      t
 * Key M0R3C1      t
 * Key M0R4C0      9
 * Key M0R0C3      t
 * Key M0R1C2      2
 * Key M0R2C1      T
 * Key M0R3C0      t
 * Key M0R0C2      t
 * Key M0R1C1      9
 * Key M0R2C0      T
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  T to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  R to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  L to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  B to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  R to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  L to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  L to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  T to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  R to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  L to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  T to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  R to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  R to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  T to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  R to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  R to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  R to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  L to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  L to x - step count     -1 
 *  Cur M0R2C0 T   Up M0R1C0  2   Down M0R3C0  t   Left M0R2C-1 _   Right M0R2C1  T  -  T to x - step count     -1 
 *  Cur M0R1C0 2   Up M0R0C0  9   Down M0R2C0  T   Left M0R1C-1 _   Right M0R1C1  9  -  L to x - step count     -1 
 *  Cur M0R1C0 2   Up M0R0C0  9   Down M0R2C0  T   Left M0R1C-1 _   Right M0R1C1  9  -  B to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  T to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  R to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  L to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  B to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  R to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  L to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  L to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  T to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  R to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  L to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  T to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  R to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  R to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  T to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  R to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  R to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  R to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  L to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  L to x - step count     -1 
 *  Cur M0R2C0 T   Up M0R1C0  2   Down M0R3C0  t   Left M0R2C-1 _   Right M0R2C1  T  -  L to x - step count     -1 
 *  Cur M0R1C0 2   Up M0R0C0  9   Down M0R2C0  T   Left M0R1C-1 _   Right M0R1C1  9  -  B to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  R to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  L to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  T to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  R to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  T to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  R to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  R to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  L to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  L to x - step count     -1 
 *  Cur M0R2C0 T   Up M0R1C0  2   Down M0R3C0  t   Left M0R2C-1 _   Right M0R2C1  T  -  B to x - step count     -1 
 *  Cur M0R1C0 2   Up M0R0C0  9   Down M0R2C0  T   Left M0R1C-1 _   Right M0R1C1  9  -  B to x - step count     -1 
 *  Cur M0R2C0 T   Up M0R1C0  2   Down M0R3C0  t   Left M0R2C-1 _   Right M0R2C1  T  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  T to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  R to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  L to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  B to x - step count     -1 
 *  Cur M0R1C0 2   Up M0R0C0  9   Down M0R2C0  T   Left M0R1C-1 _   Right M0R1C1  9  -  B to x - step count     -1 
 *  Cur M0R2C0 T   Up M0R1C0  2   Down M0R3C0  t   Left M0R2C-1 _   Right M0R2C1  T  -  R to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  T to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  L to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  B to x - step count     -1 
 *  Cur M0R4C2 t   Up M0R3C2  t   Down M0R5C2  _   Left M0R4C1  9   Right M0R4C3  9  -  T to x - step count     -1 
 *  Cur M0R1C0 2   Up M0R0C0  9   Down M0R2C0  T   Left M0R1C-1 _   Right M0R1C1  9  -  B to x - step count     -1 
 *  Cur M0R2C0 T   Up M0R1C0  2   Down M0R3C0  t   Left M0R2C-1 _   Right M0R2C1  T  -  R to x - step count     -1 
 *  Cur M0R2C1 T   Up M0R1C1  9   Down M0R3C1  t   Left M0R2C0  T   Right M0R2C2  t  -  R to x - step count     -1 
 *  Cur M0R0C1 2   Up M0R-1C1 _   Down M0R1C1  9   Left M0R0C0  9   Right M0R0C2  t  -  R to x - step count     -1 
 *  Cur M0R0C3 t   Up M0R-1C3 _   Down M0R1C3  9   Left M0R0C2  t   Right M0R0C4  9  -  L to x - step count     -1 
 *  Cur M0R0C2 t   Up M0R-1C2 _   Down M0R1C2  2   Left M0R0C1  2   Right M0R0C3  t  -  B to x - step count     -1 
 *  Cur M0R1C2 2   Up M0R0C2  t   Down M0R2C2  t   Left M0R1C1  9   Right M0R1C3  9  -  B to x - step count     -1 
 *  Cur M0R2C2 t   Up M0R1C2  2   Down M0R3C2  t   Left M0R2C1  T   Right M0R2C3  2  -  R to x - step count     -1 
 *  Cur M0R1C4 t   Up M0R0C4  9   Down M0R2C4  T   Left M0R1C3  9   Right M0R1C5  _  -  B to x - step count     -1 
 *  Cur M0R2C4 T   Up M0R1C4  t   Down M0R3C4  9   Left M0R2C3  2   Right M0R2C5  _  -  L to x - step count     -1 
 *  Cur M0R2C3 2   Up M0R1C3  9   Down M0R3C3  2   Left M0R2C2  t   Right M0R2C4  T  -  B to x - step count     -1 
 *  Cur M0R3C3 2   Up M0R2C3  2   Down M0R4C3  9   Left M0R3C2  t   Right M0R3C4  9  -  L to x - step count     -1 
 *  Cur M0R3C2 t   Up M0R2C2  t   Down M0R4C2  t   Left M0R3C1  t   Right M0R3C3  2  -  L to x - step count     -1 
 *  Cur M0R3C1 t   Up M0R2C1  T   Down M0R4C1  9   Left M0R3C0  t   Right M0R3C2  t  -  L to x - step count     -1 
 *  Cur M0R3C0 t   Up M0R2C0  T   Down M0R4C0  9   Left M0R3C-1 _   Right M0R3C1  t  -  L to x - step count     -1 
 * 
 * min_path_length 2147483647
 * min_path_row    -1
 */
