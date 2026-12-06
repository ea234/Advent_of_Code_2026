package de.ea234.aoc2026.day06;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <pre>
 * 
 * --- Day 6: Obscured Airfield ---
 * https://adventofcode.com/2026/day/6
 * 
 * https://www.reddit.com/r/adventofcode/comments/1ye1n5c/2026_day_6_solutions
 * 
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day06/Day06_ObscuredAirfield.java
 * 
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
 * 
 * Edge 1 Vcount     8  Light-ID    2   Connections  2   Connects to    5      9   null   null
 * Edge 2 Vcount     0  Light-ID    3   Connections  2   Connects to    1      8   null   null
 * Edge 3 Vcount     0  Light-ID    4   Connections  2   Connects to    1      9   null   null
 * Edge 4 Vcount     6  Light-ID    7   Connections  2   Connects to    8      5   null   null
 * 
 * Max V Vcount    17  Light-ID    9   Connections  3   Connects to    6      2      4   null
 * 
 * 
 * AirPortLight List ----------------------------------------------------------------------
 * 
 * Vcount    11  Light-ID    1   Connections  3   Connects to    4      6      3   null
 * Vcount     8  Light-ID    2   Connections  2   Connects to    5      9   null   null
 * Vcount     0  Light-ID    3   Connections  2   Connects to    1      8   null   null
 * Vcount     0  Light-ID    4   Connections  2   Connects to    1      9   null   null
 * Vcount    15  Light-ID    5   Connections  3   Connects to    7      6      2   null
 * Vcount    14  Light-ID    6   Connections  4   Connects to    9      8      1      5
 * Vcount     6  Light-ID    7   Connections  2   Connects to    8      5   null   null
 * Vcount    13  Light-ID    8   Connections  3   Connects to    7      6      3   null
 * Vcount    17  Light-ID    9   Connections  3   Connects to    6      2      4   null
 * 
 * Number of Lights 9
 * 
 * 
 * Result Part 1 0
 * Result Part 2 0
 * 
 * 
 * 4--9--2     4--1--3     3--8--7     3--8--7
 * |  |  |     |  |  |     |  |  |     |  |  |
 * 1--6--5     9--6--8     1--6--5     1--6--5
 * |  |  |     |  |  |     |  |  |     |  |  |
 * 3--8--7     2--5--7     4--9--2     4--9--2
 * 
 * 
 * ---------------------------------------------------------------------------------------------- 
 * Edge 1 Vcount    30  Light-ID  294   Connections  2   Connects to  690     76   null   null
 * Edge 2 Vcount  1308  Light-ID 1136   Connections  2   Connects to  555   1341   null   null
 * Edge 3 Vcount  2658  Light-ID 1674   Connections  2   Connects to  460    354   null   null
 * Edge 4 Vcount    26  Light-ID  491   Connections  2   Connects to 1349   1586   null   null
 * 
 * Max V Vcount  6722  Light-ID  621   Connections  4   Connects to  961    780    142    761
 * 
 * 
 * Number of Lights 1681
 * 
 * 
 *  621 - To Low
 * 1463 - To High
 * 
 * ----------------------------------------------------------------------------------------------------------------
 * Neuer Algorithmus:
 * 
 * EckpunktAusgang = die erste Ecke mit nur 2 Verbindungen
 * EckpunktSpalte1 = die mit dem ersten Algorithmus gefundene Ecke
 * EckpunktZeile1  = die mit dem zweiten Algorithmus gefundene Ecke
 * 
 * Demnach ist 
 * EckpunktAusgang = R0S0     - Row 0 und Spalte 0
 * EckpunktSpalte1 = R0S(n)   - Row 0 und Spalte n, wobei n die durch rekursion ermittelte Anzahl von Spalten ist
 * EckpunktZeile1  = R(n)S0   - Row n und Spalte 0, wobei n die durch rekurstion ermittelte Anzahl von Zeilen ist.
 * 
 * ----------------------------------------------------------------------
 * Startpunkt ist EckpunktAusgang
 * 
 * Dieser Eckpunkt wird bei Row 0 und Spalte 0 platziert.
 * 
 * Dieser Eckpunkt hat 2 Verbindungen.
 * Diese 2 Verbindungen kennen sich nicht, da es keine diagonalen Verbindungen gibt. 
 * 
 * Eine dieser Verbindungen wird ausgewählt um Koordinate R0C1 zu werden.
 * 
 * ---- Ermittlung der Spaltenanzahl ----
 * 
 * Suche die beiden Verbindungen, welche ihrerseits nur 3 Verbindungen haben
 * Es wird intern die erste Zeile erstellt.
 * Die Ausrichtung der Ecken ist egal, daher kann mit einer Ecke angefangen werden.
 * 
 * Davon wird eine Verbindung ausgesucht, und zur nächsten spalte gekürt.
 * 
 * Es wird zu der eben erwählten ID gewechselt.
 * 
 * Dort werden die beiden verbindungen gesucht, welche weniger als 4 Verbindungen habe.
 * 
 * Die Verbindung, von der man gekommen ist wird ausgeschlossen.
 * Das wäre ein Rückschritt zum Vorgänger.
 * Es muss aber der Schritt zum Nachfolger gemacht werden.
 * 
 * Der aktuelle Knoten wird als "R" + pCurRow + "C" + pCurCol einer Propertie map gespeichert.
 * (= aufbau einer Map in einer Hashmap)
 * 
 * Es werden diese Schritte solange ausgeführt, bis ein Knoten mit nur 2 Verbindungen gefunden wird.
 * Das ist die erste Ecke auf die man gestossen ist.
 * 
 * Es wird die Rekursion aufgelöst. Es wird die Anzahl der Spalten zurückgegeben.
 * 
 * ---- Ermittlung der Zeilenanzahl ----
 * Danach wird bei der Ausgangsecke die andere Verbindung gewählt.
 * 
 * Hier werden danach auch alle Knoten mit weniger als 4 Verbindungen betrachtet.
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
 * Light-ID    2   Connections  2   Connects to    5      9   null   null
 * Row   0  Col   1 Light-ID    5   Connections  3   Connects to    7      6      2   null
 * Row   0  Col   2 Light-ID    7   Connections  2   Connects to    8      5   null   null
 * Light-ID    9   Connections  3   Connects to    6      2      4   null
 * Row   1  Col   1 Light-ID    6   Connections  4   Connects to    9      8      1      5
 * Row   1  Col   2 Light-ID    8   Connections  3   Connects to    7      6      3   null
 * Light-ID    4   Connections  2   Connects to    1      9   null   null
 * Row   2  Col   1 Light-ID    1   Connections  3   Connects to    4      6      3   null
 * 
 * 
 * Edge 1 Light-ID    2   Connections  2   Connects to    5      9   null   null
 * Edge 2 Light-ID    3   Connections  2   Connects to    1      8   null   null
 * Edge 3 Light-ID    4   Connections  2   Connects to    1      9   null   null
 * Edge 4 Light-ID    7   Connections  2   Connects to    8      5   null   null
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
 * Result Part 1 2 / 2 1
 * Result Part 1 3 / 2 1
 * 
 * Result Part 1 6
 * 
 * Result Part 1 0
 * Result Part 2 0
 * 
 * 
 *    2   5   7   .
 *    9   6   8   .
 *    4   1   3   .
 *    .   3   .   .
 *    .   .   .   .


 * 
 * Light-ID  294   Connections  2   Connects to  690     76   null   null
 * Row   0  Col   1 Light-ID  690   Connections  3   Connects to   85     99    294   null
 * Row   0  Col   2 Light-ID   99   Connections  3   Connects to  690    458   1119   null
 * Row   0  Col   3 Light-ID 1119   Connections  3   Connects to   99    550    355   null
 * Row   0  Col   4 Light-ID  550   Connections  3   Connects to  985    700   1119   null
 * Row   0  Col   5 Light-ID  985   Connections  3   Connects to  550    368   1156   null
 * Row   0  Col   6 Light-ID  368   Connections  3   Connects to  592    985    689   null
 * Row   0  Col   7 Light-ID  689   Connections  3   Connects to  368    921    228   null
 * Row   0  Col   8 Light-ID  921   Connections  3   Connects to 1551    372    689   null
 * Row   0  Col   9 Light-ID  372   Connections  3   Connects to  921    576   1469   null
 * Row   0  Col  10 Light-ID 1469   Connections  3   Connects to 1544    718    372   null
 * Row   0  Col  11 Light-ID  718   Connections  3   Connects to 1469    754    591   null
 * Row   0  Col  12 Light-ID  754   Connections  3   Connects to 1314    718     42   null
 * Row   0  Col  13 Light-ID   42   Connections  3   Connects to  265    754     79   null
 * Row   0  Col  14 Light-ID  265   Connections  3   Connects to   42   1407    240   null
 * Row   0  Col  15 Light-ID  240   Connections  3   Connects to 1262    265   1124   null
 * Row   0  Col  16 Light-ID 1262   Connections  3   Connects to  240    138    613   null
 * Row   0  Col  17 Light-ID  138   Connections  3   Connects to 1478    407   1262   null
 * Row   0  Col  18 Light-ID 1478   Connections  3   Connects to 1475     98    138   null
 * Row   0  Col  19 Light-ID 1475   Connections  3   Connects to 1679   1478   1109   null
 * Row   0  Col  20 Light-ID 1679   Connections  3   Connects to   32   1475   1436   null
 * Row   0  Col  21 Light-ID 1436   Connections  3   Connects to 1450   1679   1283   null
 * Row   0  Col  22 Light-ID 1283   Connections  3   Connects to  758   1436    910   null
 * Row   0  Col  23 Light-ID  910   Connections  3   Connects to  639    929   1283   null
 * Row   0  Col  24 Light-ID  929   Connections  3   Connects to  910   1556    482   null
 * Row   0  Col  25 Light-ID 1556   Connections  3   Connects to  929    954   1264   null
 * Row   0  Col  26 Light-ID  954   Connections  3   Connects to 1556   1309   1324   null
 * Row   0  Col  27 Light-ID 1324   Connections  3   Connects to  954    448    753   null
 * Row   0  Col  28 Light-ID  753   Connections  3   Connects to  129     92   1324   null
 * Row   0  Col  29 Light-ID  129   Connections  3   Connects to 1350    753   1193   null
 * Row   0  Col  30 Light-ID 1350   Connections  3   Connects to  129    978   1468   null
 * Row   0  Col  31 Light-ID 1468   Connections  3   Connects to 1350   1094    382   null
 * Row   0  Col  32 Light-ID  382   Connections  3   Connects to  601    428   1468   null
 * Row   0  Col  33 Light-ID  428   Connections  3   Connects to  999    382   1306   null
 * Row   0  Col  34 Light-ID 1306   Connections  3   Connects to 1273    428   1279   null
 * Row   0  Col  35 Light-ID 1279   Connections  3   Connects to 1142   1306     91   null
 * Row   0  Col  36 Light-ID 1142   Connections  3   Connects to 1230   1012   1279   null
 * Row   0  Col  37 Light-ID 1012   Connections  3   Connects to 1142   1678   1017   null
 * Row   0  Col  38 Light-ID 1678   Connections  3   Connects to 1012    460    839   null
 * Row   0  Col  39 Light-ID  460   Connections  3   Connects to  306   1678   1674   null
 * Row   0  Col  40 Light-ID 1674   Connections  2   Connects to  460    354   null   null
 * Light-ID   76   Connections  3   Connects to  310     85    294   null
 * Row   1  Col   1 Light-ID   85   Connections  4   Connects to  458    690   1503     76
 * Row   1  Col   2 Light-ID  458   Connections  4   Connects to   85     99   1395    355
 * Row   1  Col   3 Light-ID  355   Connections  4   Connects to  700    687    458   1119
 * Row   1  Col   4 Light-ID  700   Connections  4   Connects to  550   1156    355   1129
 * Row   1  Col   5 Light-ID 1156   Connections  4   Connects to  700    592    985    588
 * Light-ID  310   Connections  3   Connects to 1604     76   1503   null
 * Row   2  Col   1 Light-ID 1503   Connections  4   Connects to  983     85    310   1395
 * Row   2  Col   2 Light-ID 1395   Connections  4   Connects to  687   1503   1076    458
 * Row   2  Col   3 Light-ID  687   Connections  4   Connects to 1395    355    536   1129

 * </pre>
 */
public class Day06_ObscuredAirfield
{
  private static HashMap< String, AirPortLight > hash_map_light = new HashMap< String, AirPortLight >();

  private static Properties                      prop_map       = null;

  public static void main( String[] args )
  {
    try
    {
      calculatePart01( "7-8;6-9,8;1-4,6;5-7,6,2;9-2,4;3-1;8-3", true );

      //calculatePart01(  "12-15;23-27,34-39;41-46,52-58;63-69,74-81;85-92",      true    );

      //calculate01( getListProd(), false );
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

  private static final char SEPERATOR_CHAR = '-';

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

          for ( String light_id_connected : light_conected_to_list )
          {
            //wl( String.format( "Light ID %-5s   Connected to %s", light_id_cur, light_id_connected ) );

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

    /*
     * Find the edges
     */

    AirPortLight edge_1 = null;
    AirPortLight edge_2 = null;
    AirPortLight edge_3 = null;
    AirPortLight edge_4 = null;

    for ( Map.Entry< String, AirPortLight > entry : hash_map_light.entrySet() )
    {
      AirPortLight air_port_light = entry.getValue();

      if ( air_port_light.getConnectCount() == 2 )
      {
        if ( edge_1 == null )
        {
          edge_1 = air_port_light;
        }
        else if ( edge_2 == null )
        {
          edge_2 = air_port_light;
        }
        else if ( edge_3 == null )
        {
          edge_3 = air_port_light;
        }
        else if ( edge_4 == null )
        {
          edge_4 = air_port_light;
        }
      }
    }

    prop_map = null;

    /*
     * Start the grid creation search 
     */
    edge_1.startCreateGrid( null, 0, 0 );

    wl( "" );
    wl( "" );
    wl( "Edge 1 " + edge_1.toString() );
    wl( "Edge 2 " + edge_2.toString() );
    wl( "Edge 3 " + edge_3.toString() );
    wl( "Edge 4 " + edge_4.toString() );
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
    wl( "Result Part 1 " + max_col + " / 2 " + ( max_col / 2 ) );
    wl( "Result Part 1 " + max_row + " / 2 " + ( max_row / 2 ) );
    wl( "" );
    wl( "Result Part 1 " + prop_map.getProperty( "R" + ( max_row / 2 ) + "C" + ( max_col / 2 ) ) );
    wl( "" );
    wl( "Result Part 1 " + result_part_01 );
    wl( "Result Part 2 " + result_part_02 );
    wl( "" );
    wl( "" );

    wl( getDebugGrid( "", " %3s", prop_map, 0, 0, max_row + 2, max_col + 2 ) );
  }

  private static int max_col = 0;

  private static int max_row = 0;

  public static void setGrid( int pRow, int pCol, String pID )
  {
    if ( pCol > max_col )
    {
      max_col = pCol;
    }

    if ( pRow > max_row )
    {
      max_row = pRow;
    }

    if ( pID == null )
    {
      return;
    }

    if ( prop_map == null )
    {
      prop_map = new Properties();

      max_col = 0;
      max_row = 0;
    }

    prop_map.setProperty( "R" + pRow + "C" + pCol, pID );

  }

  private static String getDebugGrid( String pPrefix, String pFormat, Properties pProperties, long pFromRow, long pFromCol, long pToRow, long pToCol )
  {
    String result_key = "";

    for ( int cur_row = (int) pFromRow; cur_row < pToRow; cur_row++ )
    {
      for ( int cur_col = (int) pFromCol; cur_col < pToCol; cur_col++ )
      {
        result_key += String.format( pFormat, pProperties.getProperty( pPrefix + "R" + cur_row + "C" + cur_col, "." ) );
      }

      result_key += "\n";
    }

    return result_key;
  }

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day06_input.txt";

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

    private String node_top      = null;

    private String node_left     = null;

    private String node_bottom   = null;

    private String node_right    = null;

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
      if ( connect_id_1 == null )
      {
        connect_id_1 = pID;
      }
      else if ( connect_id_2 == null )
      {
        connect_id_2 = pID;
      }
      else if ( connect_id_3 == null )
      {
        connect_id_3 = pID;
      }
      else if ( connect_id_4 == null )
      {
        connect_id_4 = pID;
      }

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

    public String getFirstID( String pAusschlussID )
    {
      if ( ( connect_id_1 != null ) && ( !connect_id_1.equals( pAusschlussID ) ) )
      {
        return connect_id_1;
      }

      if ( ( connect_id_2 != null ) && ( !connect_id_2.equals( pAusschlussID ) ) )
      {
        return connect_id_2;
      }

      if ( ( connect_id_3 != null ) && ( !connect_id_3.equals( pAusschlussID ) ) )
      {
        return connect_id_3;
      }

      if ( ( connect_id_4 != null ) && ( !connect_id_4.equals( pAusschlussID ) ) )
      {
        return connect_id_4;
      }

      return null;

    }

    public String getBottomID( String pID1, String pID2, String pID3 )
    {
      var pAusschlussIDs = "," + pID1 + "," + pID2 + "," + pID3 + ",";

      if ( ( connect_id_1 != null ) && ( !pAusschlussIDs.contains( "," + connect_id_1 + "," ) ) )
      {
        return connect_id_1;
      }

      if ( ( connect_id_2 != null ) && ( !pAusschlussIDs.contains( "," + connect_id_2 + "," ) ) )
      {
        return connect_id_2;
      }

      if ( ( connect_id_3 != null ) && ( !pAusschlussIDs.contains( "," + connect_id_3 + "," ) ) )
      {
        return connect_id_3;
      }

      if ( ( connect_id_4 != null ) && ( !pAusschlussIDs.contains( "," + connect_id_4 + "," ) ) )
      {
        return connect_id_4;
      }

      return null;
    }

    public String getFirstIDWithXConnection( String pAusschlussID, int pConnectionCount )
    {
      if ( ( connect_id_1 != null ) && ( !connect_id_1.equals( pAusschlussID ) ) )
      {
        var air_port_light = getHashMapLight( connect_id_1 );

        if ( air_port_light.getConnectCount() == pConnectionCount )
        {
          return connect_id_1;
        }
      }

      if ( ( connect_id_2 != null ) && ( !connect_id_2.equals( pAusschlussID ) ) )
      {
        var air_port_light = getHashMapLight( connect_id_2 );

        if ( air_port_light.getConnectCount() == pConnectionCount )
        {
          return connect_id_2;
        }
      }

      if ( ( connect_id_3 != null ) && ( !connect_id_3.equals( pAusschlussID ) ) )
      {
        var air_port_light = getHashMapLight( connect_id_3 );

        if ( air_port_light.getConnectCount() == pConnectionCount )
        {
          return connect_id_3;
        }
      }

      if ( ( connect_id_4 != null ) && ( !connect_id_4.equals( pAusschlussID ) ) )
      {
        var air_port_light = getHashMapLight( connect_id_4 );

        if ( air_port_light.getConnectCount() == pConnectionCount )
        {
          return connect_id_4;
        }
      }

      return null;

    }

    public int startCreateGrid( String pFromID, int pRow, int pCol )
    {
      setGrid( pRow, pCol, id );

      wl( this.toString() );

      if ( pCol > 2000 ) return 0;

      /*
       * The ID for the top node comes from the parameter "pFromID"
       */
      node_top = pFromID;

      /*
       * For Column 0 there is no left node.
       */
      node_left = null;

      if ( node_top == null )
      {
        node_right = getFirstID( "no_exception_id" );

        node_bottom = getFirstID( node_right );
      }
      else
      {

        if ( this.getConnectCount() == 2 )
        {
          /*
           * If this instance only has 2 Connections and it is not 
           * the start edge (that would be row 0 and with a null reference 
           * to the top node), the second edge is found.
           * 
           * There is no bottom node
           */
          node_bottom = null;
        }
        else
        {
          /*
           * Bottom ID
           * First try to find a node with 3 Connections.
           * If there is no node with 3 connections, than find
           * a node with 2 connections.
           */
          node_bottom = getFirstIDWithXConnection( pFromID, 3 );

          if ( node_bottom == null )
          {
            node_bottom = getFirstIDWithXConnection( pFromID, 2 );
          }

        }

        node_right = getBottomID( node_top, node_left, node_bottom );
      }

      /*
       * ************************************************************
       * COL Search
       * ************************************************************
       */

      var air_port_light = getHashMapLight( node_right );

      if ( node_top == null )
      {
        air_port_light.startColSearchForRow0( id, pRow, pCol + 1 );
      }
      else
      {
        air_port_light.startColSearchForRowX( id, pRow, pCol + 1 );
      }

      /*
       * ************************************************************
       * ROW Search
       * ************************************************************
       */
      if ( node_bottom != null )
      {
        air_port_light = getHashMapLight( node_bottom );

        air_port_light.startCreateGrid( id, pRow + 1, pCol );
      }

      return 0;
    }

    public void startColSearchForRow0( String pFromID, int pRow, int pCol )
    {
      wl( String.format( "Row %3d  Col %3d ", pRow, pCol ) + this.toString() );

      setGrid( pRow, pCol, id );

      if ( pCol > 2000 ) return;

      /*
       * top node from the properties
       * The key for the top is: "R" + ( pRow - 1 )  + "C" + pCol 
       * Is there is no value, the id for the top node will be null.
       * If there is a value, than its the value from a previous row search
       */
      node_top = prop_map.getProperty( "R" + ( pRow - 1 ) + "C" + pCol );

      /*
       * left node 
       * The left node is the node from which the process entered this function.
       */
      node_left = pFromID;

      /*
       * 
       */

      if ( getConnectCount() == 2 )
      {
        /*
         * Since the Algorithm is in the first row  
         * and the current node only has 2 Connections, 
         * an Edge is found. 
         * 
         * There is no right node.
         * 
         */

        node_right = null;

        node_bottom = getFirstIDWithXConnection( pFromID, 3 );

        setGrid( pRow + 1, pCol, node_bottom );

        return;
      }

      int max_node_count = 3;

      /*
       * right node
       * Get the first node with 3 connections, which isnt the from id
       */
      node_right = getFirstIDWithXConnection( pFromID, max_node_count );

      /*
       * If there is no node with 3 connections, try a node with 2 connections
       */
      if ( node_right == null )
      {
        max_node_count--;

        node_right = getFirstIDWithXConnection( pFromID, max_node_count );
      }

      /*
       * The bottom ID is the node with 4 connections
       */
      node_bottom = getFirstIDWithXConnection( pFromID, 4 );

      setGrid( pRow + 1, pCol, node_bottom );

      /*
       * Next Colum 
       */
      var air_port_light = getHashMapLight( node_right );

      air_port_light.startColSearchForRow0( id, pRow, pCol + 1 );
    }

    public void startColSearchForRowX( String pFromID, int pRow, int pCol )
    {
      setGrid( pRow, pCol, id );

      wl( String.format( "Row %3d  Col %3d ", pRow, pCol ) + this.toString() );

      if ( pCol > 4 ) return;

      /*
       * top node from the properties
       * The key for the top is: "R" + ( pRow - 1 )  + "C" + pCol 
       * Is there is no value, the id for the top node will be null.
       * If there is a value, than its the value from a previous row search
       */
      node_top = prop_map.getProperty( "R" + ( pRow - 1 ) + "C" + pCol );

      /*
       * left node 
       * The left node is the node from which the process entered this function.
       */
      node_left = pFromID;

      /*
       * ************************************************************
       * Edge Bottom Right
       * ************************************************************
       */
      if ( getConnectCount() == 2 )
      {
        /*
         * - no node right
         * - no node bottom
         */
        node_right = null;
        node_bottom = null;

        return;
      }

      /*
       * ************************************************************
       * End node with 3 Connections
       * ************************************************************
       */
      if ( getConnectCount() == 3 )
      {
        /*
         * In the second row, with connection count 3, this is 
         * the end node. There are no more right nodes.
         */
        node_right = null;

        /*
         * Get the bottom ID.
         * This must not the top node or left node
         * Since there are only 3 connections, there is only one
         * connection id left.
         */
        node_bottom = getBottomID( node_top, node_right, node_left );

        setGrid( pRow + 1, pCol, node_bottom );

        return;
      }

      /*
       * ************************************************************
       * Node in between
       * ************************************************************
       */

      /*
       * Right Node
       * Second Row, the right node has been the bottom node from 
       * another calc-run 
       */

      node_right = prop_map.getProperty( "R" + pRow + "C" + ( pCol + 1 ) );

      /*
       * Get the bottom ID.
       * This must not the top node or left node
       * Since there are only 3 connections, there is only one
       * connection id left.
       */
      node_bottom = getBottomID( node_top, node_right, node_left );

      setGrid( pRow + 1, pCol, node_bottom );

      /*
       * Next Colum 
       */
      var air_port_light = getHashMapLight( node_right );

      air_port_light.startColSearchForRowX( id, pRow, pCol + 1 );
    }

    /*
     * EckpunktAusgang = die erste Ecke mit nur 2 Verbindungen
     * EckpunktSpalte1 = die mit dem ersten Algorithmus gefundene Ecke
     * EckpunktZeile1  = die mit dem zweiten Algorithmus gefundene Ecke
     * 
     * Demnach ist 
     * EckpunktAusgang = R0S0     - Row 0 und Spalte 0
     * EckpunktSpalte1 = R0S(n)   - Row 0 und Spalte n, wobei n die durch rekursion ermittelte Anzahl von Spalten ist
     * EckpunktZeile1  = R(n)S0   - Row n und Spalte 0, wobei n die durch rekurstion ermittelte Anzahl von Zeilen ist.
     * 
     * ----------------------------------------------------------------------
     * Startpunkt ist EckpunktAusgang
     * 
     * Dieser Eckpunkt wird bei Row 0 und Spalte 0 platziert.
     * 
     * Dieser Eckpunkt hat 2 Verbindungen.
     * Diese 2 Verbindungen kennen sich nicht, da es keine diagonalen Verbindungen gibt. 
     * 
     * Eine dieser Verbindungen wird ausgewählt um Koordinate R0C1 zu werden.
     * 
     * ---- Ermittlung der Spaltenanzahl ----
     * 
     * Suche die beiden Verbindungen, welche ihrerseits nur 3 Verbindungen haben
     * Es wird intern die erste Zeile erstellt.
     * Die Ausrichtung der Ecken ist egal, daher kann mit einer Ecke angefangen werden.
     * 
     * Davon wird eine Verbindung ausgesucht, und zur nächsten spalte gekürt.
     * 
     * Es wird zu der eben erwählten ID gewechselt.
     * 
     * Dort werden die beiden verbindungen gesucht, welche weniger als 4 Verbindungen habe.
     * 
     * Die Verbindung, von der man gekommen ist wird ausgeschlossen.
     * Das wäre ein Rückschritt zum Vorgänger.
     * Es muss aber der Schritt zum Nachfolger gemacht werden.
     * 
     * Der aktuelle Knoten wird als "R" + pCurRow + "C" + pCurCol einer Propertie map gespeichert.
     * (= aufbau einer Map in einer Hashmap)
     * 
     * Es werden diese Schritte solange ausgeführt, bis ein Knoten mit nur 2 Verbindungen gefunden wird.
     * Das ist die erste Ecke auf die man gestossen ist.
     * 
     * Es wird die Rekursion aufgelöst. Es wird die Anzahl der Spalten zurückgegeben.
     * 
     * ---- Ermittlung der Zeilenanzahl ----
     * Danach wird bei der Ausgangsecke die andere Verbindung gewählt.
     * 
     * Hier werden danach auch alle Knoten mit weniger als 4 Verbindungen betrachtet.
     * 
     */
  }
}
