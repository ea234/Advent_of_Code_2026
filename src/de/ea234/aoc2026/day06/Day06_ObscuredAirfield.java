package de.ea234.aoc2026.day06;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <pre>
 * 
 * --- Day 6: Obscured Airfield ---
 * https://adventofcode.com/2026/day/6
 * 
 * 
 * 
 * 
 * 
 * -----------------------------------------------
 * Grundlegend
 * - Gesucht wird ein Grid mit einer ungeraden Anzahl von zeilen und spalten, 
 *   da es sonst keinen mittelpunkt geben würde.
 *   
 * - Es wird ein Zähler für jede Verbindung erstellt. 
 * - Ausgehend von den Ecken wird dieser Zähler hochgezählt.
 *   Für jede Kannte wird 1 step gezählt.
 *   Dabei wird die Anzahl der Schritte auf die Hälfte der gespeicherten ID begrenzt.
 * - Der Mittelpunkt wird so die meisten punkte erhalten
 * 
 *   
 * Für jede ID wird eine Instanz der Klasse AirPortLight erstellt.
 * Diese bekommt jeweils die Verbindungen.
 * Die Gegenverbindung wird ebenfalls gleich erstellt
 * 
 * 
 * Ecken Kanten
 * - Die Ecken haben am wenigsten Verbindungen.
 * - Es wird 4 Ecken geben.
 * - Es wird 4 Instanzen geben, mit jeweils 2 Verbindungen.
 *   
 * 
 * Lichter an den Kannten haben 3 Verbindungen
 * 
 *  
 * 
 * Input 7-8;6-9,8;1-4,6;5-7,6,2;9-2,4;3-1;8-3
 * 
 * creating light list from input ---------------------------------------------------------
 * 
 * Input String 7-8
 * Input String 6-9,8
 * Input String 1-4,6
 * Input String 5-7,6,2
 * Input String 9-2,4
 * Input String 3-1
 * Input String 8-3
 * 
 * 
 * AirPortLight List ----------------------------------------------------------------------
 * 
 * Light-ID    1   Connections  3   Connects to    4      6      3   null
 * Light-ID    2   Connections  2   Connects to    5      9   null   null
 * Light-ID    3   Connections  2   Connects to    1      8   null   null
 * Light-ID    4   Connections  2   Connects to    1      9   null   null
 * Light-ID    5   Connections  3   Connects to    7      6      2   null
 * Light-ID    6   Connections  4   Connects to    9      8      1      5
 * Light-ID    7   Connections  2   Connects to    8      5   null   null
 * Light-ID    8   Connections  3   Connects to    7      6      3   null
 * Light-ID    9   Connections  3   Connects to    6      2      4   null
 * 
 * Number of Lights 9
 * 
 * 
 * 4--9--2     4--1--3     3--8--7     3--8--7
 * |  |  |     |  |  |     |  |  |     |  |  |
 * 1--6--5     9--6--8     1--6--5     1--6--5
 * |  |  |     |  |  |     |  |  |     |  |  |
 * 3--8--7     2--5--7     4--9--2     4--9--2
 * 
 * 
 * Result Part 1 0
 * Result Part 2 0
 * 
 * </pre>
 */
public class Day06_ObscuredAirfield
{
  private static final char SEPERATOR_CHAR = '-';

  private static HashMap< String, AirPortLight > hash_map_light = new HashMap< String, AirPortLight >();

  public static void main( String[] args )
  {
    try
    {
      calculatePart01( "7-8;6-9,8;1-4,6;5-7,6,2;9-2,4;3-1;8-3", true );
    }
    catch ( Exception e )
    {
      wl( e.getMessage() );
      e.printStackTrace();
    }

    System.exit( 0 );
  }

  private static void calculatePart01( String pString, boolean pKnzDebug ) throws Exception
  {
    wl( "Input " + pString );

    var converted_string_list = Arrays.stream( pString.split( ";" ) ).map( String::trim ).collect( Collectors.toList() );

    calculate01( converted_string_list, pKnzDebug );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug ) throws Exception
  {
    wl( "" );
    wl( "creating light list from input ---------------------------------------------------------" );
    wl( "" );

    long result_part_01 = 0;

    long result_part_02 = 0;

    for ( String input_str : pListInput )
    {
      if ( !input_str.isBlank() )
      {
        wl( "Input String " + input_str );
        
        var index_dash = input_str.indexOf( SEPERATOR_CHAR );

        if ( index_dash > 0 )
        {
          var light_id_cur = input_str.substring( 0, index_dash );

          var light_conected_to_str = input_str.substring( index_dash + 1 );

          var light_conected_to_list = Arrays.stream( light_conected_to_str.split( "," ) ).map( String::trim ).collect( Collectors.toList() );

          var outer_light_instance = getHashMapLight( light_id_cur );
          
          for (String light_id_connected : light_conected_to_list)
          {
            /*
             * Set a connection to the light id (outer -> inner)
             */
            outer_light_instance.addConnection( light_id_connected );
            
            /*
             * Get the instance for the connected light id from the hashmap.
             */
            var inner_light_instance = getHashMapLight( light_id_connected );
            
            /*
             * Connect the inner light instance to the outer light id (inner -> outer)
             */
            inner_light_instance.addConnection( light_id_cur );
            
          } 
        }
      }
    }

    wl( "" );
    
    if ( pKnzDebug ) 
    {
      wl( "" );
      wl( "AirPortLight List ----------------------------------------------------------------------" );
      wl( "" );
      
      hash_map_light.forEach( ( s, air_port_light ) -> wl( air_port_light.toString() ) );
    }

    wl( "" );
    wl( "Number of Lights " + hash_map_light.size() );
    wl( "" );
    wl( "" );
    wl( "Result Part 1 " + result_part_01 );
    wl( "Result Part 2 " + result_part_02 );
    wl( "" );
    wl( "" );
  }

  private static void wl( String pString ) // wl = short for "write log"
  {
    System.out.println( pString );
  }
  
  
  private static AirPortLight getHashMapLight( String pID ) 
  {
    /*
     * Try to get the AirPortLight from the hash map.
     */
    var airport_light = hash_map_light.get( pID );
    
    /*
     * If the AirPortLight with that ID was not found,
     * create it and save it in the hash map.
     */
    if ( airport_light == null ) 
    {
      airport_light = new AirPortLight( pID );
      
      hash_map_light.put( pID, airport_light );
    }
    
    /*
     * Return the instance 
     */
    return airport_light;

  }

  private static class AirPortLight
  {
    private String id            = "";

    private String connect_id_1  = null;

    private String connect_id_2  = null;

    private String connect_id_3  = null;

    private String connect_id_4  = null;

    private String connect_save  = "";

    private int    connect_count = 0;

    public AirPortLight( String pID )
    {
      id = pID;
    }

    public void addConnection( String pID ) throws Exception
    {
      /*
       * The Airport-Light is already connected to the parameter ID
       * No double save
       */
      if ( connect_save.contains( "," + pID + "," ) )
      {
        return;
      }
      
      /*
       * Find a variable to store this connection
       */
      if ( connect_id_1 == null ) { connect_id_1 = pID; }
      else if ( connect_id_2 == null ) { connect_id_2 = pID; }
      else if ( connect_id_3 == null ) { connect_id_3 = pID; }
      else if ( connect_id_4 == null ) { connect_id_4 = pID; }

      /*
       * Save the ID to prevent double savings
       */
      connect_save += "," + pID + ",";

      /*
       * Increase connection count
       */
      connect_count++;
      
      if ( connect_count > 4 ) 
      {
        wl( "ERROR - Connection count > 4 " + id );
        
        throw new Exception( "ERROR - Connection count > 4 " + id );
      }
    }
    
    public int getConnectCount()
    {
      return connect_count;
    }
    
    public String toString()
    {
      return String.format( "Light-ID %4s   Connections %2d   Connects to %4s   %4s   %4s   %4s", id, connect_count, connect_id_1, connect_id_2, connect_id_3, connect_id_4 );
    }
  }

}
