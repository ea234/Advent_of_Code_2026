package de.ea234.aoc2026.day07;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <pre>
 * --- Day 7: Lava Flows ---
 * https://adventofcode.com/2026/day/1
 * 
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day07/Day07_LavaFlows.java
 * 
 * 
 * Creating the location hashmap ----------------------------------------------------------
 * 
 * Location A      true - x   10606   y   13707  
 * Location B      false - x       0   y       0  - relative A      x      17 y    -161 
 * Location C      false - x       0   y       0  - relative D      x     -91 y      60 
 * Location D      false - x       0   y       0  - relative E      x       0 y       0 - between  E       B      
 * Location E      true - x   10379   y   13888  
 * Location F      true - x    9960   y   13817  
 * Location G      false - x       0   y       0  - relative H      x       0 y       0 
 * Location SHOVEL false - x       0   y       0  - relative F      x       0 y       0 - between  F       C      
 * 
 * Calculating the location coordinates ---------------------------------------------------
 * Relative Location A      true - x   10606   y   13707  
 * Relative Location B      false - x   10623   y   13546  - relative A      x      17 y    -161 
 * 
 * Between Location E      true - x   10379   y   13888  
 * Between Location B      true - x   10623   y   13546  - relative A      x      17 y    -161 
 * 
 * Between = Location D      false - x   10501   y   13717  - relative E      x     122 y     171 - between  E       B      
 * 
 * Key not present Location G      false - x       0   y       0  - relative H      x       0 y       0 
 * Round     0 - Ready Count     5
 * Relative Location D      true - x   10501   y   13717  - relative E      x     122 y     171 - between  E       B      
 * Relative Location C      false - x   10410   y   13777  - relative D      x     -91 y      60 
 * 
 * Between Location F      true - x    9960   y   13817  
 * Between Location C      true - x   10410   y   13777  - relative D      x     -91 y      60 
 * 
 * Between = Location SHOVEL false - x   10185   y   13797  - relative F      x     225 y      20 - between  F       C      
 * Round     1 - Ready Count     8
 * 
 * 
 * Result location data -------------------------------------------------------------------
 * 
 * Location A      true - x   10606   y   13707  
 * Location B      true - x   10623   y   13546  - relative A      x      17 y    -161 
 * Location C      true - x   10410   y   13777  - relative D      x     -91 y      60 
 * Location D      true - x   10501   y   13717  - relative E      x     122 y     171 - between  E       B      
 * Location E      true - x   10379   y   13888  
 * Location F      true - x    9960   y   13817  
 * Location G      true - x       0   y       0  - relative H      x       0 y       0 
 * Location SHOVEL true - x   10185   y   13797  - relative F      x     225 y      20 - between  F       C      
 * 
 * 
 * 
 * Location A      true - x   10606   y   13707  
 * Location B      true - x   10623   y   13546  - relative A      x      17 y    -161 
 * 
 * Result Part 1 10185,13797
 * 
 * 
 * 
 * </pre>
 */
public class Day07_LavaFlows
{
  public static void main( String[] args )
  {
    var test_input = new ArrayList< String >();

    test_input.add( "A is at 10606,13707"       );
    test_input.add( "B is +17,-161 from A"      );
    test_input.add( "C is -91,+60 from D"       );
    test_input.add( "E is at 10379,13888"       );
    test_input.add( "G is +0,-0 from H"         );
    test_input.add( "SHOVEL is between F and C" );
    test_input.add( "F is at 9960,13817"        );
    test_input.add( "D is between E and B"      );

    calculate01( test_input, true );

    calculate01( getListProd(), false );

    System.exit( 0 );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {
    /*
     * *******************************************************************************************************
     * Creating a HashMap with the locations
     * *******************************************************************************************************
     */

    var hash_map = new HashMap< String, Location >();

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "Creating the location hashmap ----------------------------------------------------------" );
    }

    for ( String input_str : pListInput )
    {
      if ( !input_str.isBlank() )
      {
        Location new_location = new Location( input_str );

        hash_map.put( new_location.getName(), new_location );
      }
    }

    if ( pKnzDebug )
    {
      wl( "" );

      for ( Map.Entry< String, Location > entry : hash_map.entrySet() )
      {
        wl( entry.getValue().toString() );
      }
    }

    /*
     * *******************************************************************************************************
     * Calculating the coordinates until the node SHOVEL is ready
     * *******************************************************************************************************
     */
    
    if ( pKnzDebug )
    {
      wl( "" );
      wl( "Calculating the location coordinates ---------------------------------------------------" );
    }

    var location_shovel = hash_map.get( "SHOVEL" );

    int calc_ready_count = 0;

    for ( int calc_round_nr = 0; calc_round_nr < 1000; calc_round_nr++ )
    {
      calc_ready_count = 0;

      for ( Map.Entry< String, Location > entry : hash_map.entrySet() )
      {
        calc_ready_count += entry.getValue().doCalc( hash_map, pKnzDebug );
      }

      wl( String.format( "Round %5d - Ready Count %5d", calc_round_nr, calc_ready_count ) );

      if ( location_shovel.isReady() )
      {
        break;
      }
    }

    /*
     * *******************************************************************************************************
     * Debug after calculation
     * *******************************************************************************************************
     */

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "Result location data -------------------------------------------------------------------" );
      wl( "" );

      for ( Map.Entry< String, Location > entry : hash_map.entrySet() )
      {
        wl( entry.getValue().toString() );
      }
    }

    /*
     * *******************************************************************************************************
     * Trying Part 2
     * *******************************************************************************************************
     */

    wl( "" );

    Location max_x_location = null;

    long max_x_value = 0;

    for ( Map.Entry< String, Location > entry : hash_map.entrySet() )
    {
      Location cur_c = entry.getValue();

      if ( cur_c.getX() > max_x_value )
      {
        max_x_value = cur_c.getX();

        max_x_location = cur_c;

        wl( entry.getValue().toString() );
      }
    }

    var location_giant_x = hash_map.get( "X" );

    wl( "" );
    wl( "Result Part 1 " + location_shovel.getCoordinates() );
    // wl( "Result Part 2 " + location_giant_x.getCoordinates() );
    wl( "" );
  }

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day07_input.txt";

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

  private static final Pattern REG_EX_PATTERN_FIXED_POSITIONS    = Pattern.compile( " is at (\\d+),(\\d+)" );

  private static final Pattern REG_EX_PATTERN_RELATIVE_POSITIONS = Pattern.compile( "is ([+-]\\d+),([+-]\\d+) from (\\S+)" );

  private static final Pattern REG_EX_PATTERN_IN_BETWEEN         = Pattern.compile( "is between (\\S+) and (\\S+)" );

  private static class Location
  {
    private String  m_name                   = "";

    private boolean is_ready                 = false;

    private long    location_x_abs           = 0;

    private long    location_y_abs           = 0;

    private String  location_relative_name_a = null;

    private String  location_relative_name_b = null;

    private long    location_x_relative      = 0;

    private long    location_y_relative      = 0;

    public Location( String pString )
    {
      int pos_delimiter = pString.indexOf( " is " );

      m_name = pString.substring( 0, pos_delimiter );

      /*
       * Absolute Position
       */

      Matcher matcher = REG_EX_PATTERN_FIXED_POSITIONS.matcher( pString );

      if ( matcher.find() )
      {
        location_x_abs = Long.parseLong( matcher.group( 1 ) );
        location_y_abs = Long.parseLong( matcher.group( 2 ) );

        is_ready = true;

        return;
      }

      /*
       * Relative Positions
       */
      matcher = REG_EX_PATTERN_RELATIVE_POSITIONS.matcher( pString );

      if ( matcher.find() )
      {
        location_x_relative = Long.parseLong( matcher.group( 1 ) );
        location_y_relative = Long.parseLong( matcher.group( 2 ) );

        location_relative_name_a = matcher.group( 3 );

        return;
      }

      /*
       * In between
       */

      matcher = REG_EX_PATTERN_IN_BETWEEN.matcher( pString );

      if ( matcher.find() )
      {
        location_relative_name_a = matcher.group( 1 );
        location_relative_name_b = matcher.group( 2 );
      }
    }

    public int doCalc( HashMap< String, Location > hash_map, boolean pKnzDebug )
    {
      /*
       * If this location is ready, than do nothing
       */
      if ( is_ready )
      {
        return 1;
      }

      if ( ( location_relative_name_a != null ) && ( location_relative_name_b == null ) )
      {
        Location loc_a = hash_map.get( location_relative_name_a );

        if ( loc_a == null )
        {
          if ( pKnzDebug )
          {
            wl( "" );
            wl( "Key not present " + this.toString() );
          }

          is_ready = true;

          return 0;
        }

        if ( loc_a.isReady() )
        {
          location_x_abs = loc_a.getX() + location_x_relative;

          location_y_abs = loc_a.getY() + location_y_relative;

          wl( "Relative " + loc_a.toString() );
          wl( "Relative " + this.toString() );

          is_ready = true;

          return 1;
        }

        return 0;
      }

      //if ( ( location_relative_name_a != null ) && ( location_relative_name_b != null ) )
      {
        Location loc_a = hash_map.get( location_relative_name_a );

        if ( loc_a == null )
        {
          if ( pKnzDebug )
          {
            wl( "" );
            wl( "Key A \"" + location_relative_name_a + "\"  not present " + this.toString() );
          }

          is_ready = true;

          return 0;
        }

        Location loc_b = hash_map.get( location_relative_name_b );

        if ( loc_b == null )
        {
          if ( pKnzDebug )
          {
            wl( "" );
            wl( "Key B \"" + location_relative_name_b + "\"  not present " + this.toString() );
          }

          is_ready = true;

          return 0;
        }

        if ( ( loc_a.isReady() ) && ( loc_b.isReady() ) )
        {
          if ( pKnzDebug )
          {
            wl( "" );
            wl( "Between " + loc_a.toString() );
            wl( "Between " + loc_b.toString() );
          }

          location_x_relative = Math.abs( ( loc_a.getX() - loc_b.getX() ) / 2 );
          location_y_relative = Math.abs( ( loc_a.getY() - loc_b.getY() ) / 2 );

          location_x_abs = Math.min( loc_a.getX(), loc_b.getX() ) + location_x_relative;
          location_y_abs = Math.min( loc_a.getY(), loc_b.getY() ) + location_y_relative;

          //location_x_abs = ( loc_a.getX() + loc_b.getX() ) / 2;
          //location_y_abs = ( loc_a.getY() + loc_b.getY() ) / 2;

          if ( pKnzDebug )
          {
            wl( "" );
            wl( "Between = " + toString() );
          }

          is_ready = true;

          return 1;
        }
      }

      return 0;
    }

    public long getX()
    {
      return location_x_abs;
    }

    public long getY()
    {
      return location_y_abs;
    }

    public String getName()
    {
      return m_name;
    }

    public boolean isReady()
    {
      return is_ready;
    }

    public String getCoordinates()
    {
      return location_x_abs + "," + location_y_abs;
    }

    public String toString()
    {
      String relative_s = location_relative_name_a != null ? String.format( "- relative %-6s x %7d y %7d ", location_relative_name_a, location_x_relative, location_y_relative ) : "";

      String between_s  = location_relative_name_b != null ? String.format( "- between  %-6s  %-6s ",       location_relative_name_a, location_relative_name_b ) : "";

      return String.format( "Location %-6s %b - x %7d   y %7d  %s%s", m_name, is_ready, location_x_abs, location_y_abs, relative_s, between_s );
    }
  }
}

