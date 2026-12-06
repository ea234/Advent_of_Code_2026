package de.ea234.aoc2026.day06;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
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
 *
 * ****************************************************************************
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
 * Finding Edge Lights --------------------------------------------------------------------
 * 
 * Edge 1 Light-ID    2   Connections  2   Connects to    5      9   null   null
 * Edge 2 Light-ID    3   Connections  2   Connects to    1      8   null   null
 * Edge 3 Light-ID    4   Connections  2   Connects to    1      9   null   null
 * Edge 4 Light-ID    7   Connections  2   Connects to    8      5   null   null
 * 
 * Light-ID    2   Connections  2   Connects to    5      9   null   null
 * Row   0  Col   1 Light-ID    5   Connections  3   Connects to    7      6      2   null
 * Row   0  Col   2 Light-ID    7   Connections  2   Connects to    8      5   null   null
 * 
 * Light-ID    9   Connections  3   Connects to    6      2      4   null
 * Row   1  Col   1 Light-ID    6   Connections  4   Connects to    9      8      1      5
 * Row   1  Col   2 Light-ID    8   Connections  3   Connects to    7      6      3   null
 * 
 * Light-ID    4   Connections  2   Connects to    1      9   null   null
 * Row   2  Col   1 Light-ID    1   Connections  3   Connects to    4      6      3   null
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
 *      2     5     7
 *      9     6     8
 *      4     1     3
 *      .     3     .
 * 
 * 
 * creating light list from input ---------------------------------------------------------
 * 
 * 
 * Number of Lights 1681
 * 
 * Result Part 1 40 / 2 20
 * Result Part 1 41 / 2 20
 * 
 * Result Part 1 1360
 * 
 * Result Part 1 0
 * Result Part 2 0
 * 
 * 
 *    294   690    99  1119   550   985   368   689   921   372  1469   718   754    42   265   240  1262   138  1478  1475  1679  1436  1283   910   929  1556   954  1324   753   129  1350  1468   382   428  1306  1279  1142  1012  1678   460  1674
 *     76    85   458   355   700  1156   592   228  1551   576  1544   591  1314    79  1407  1124   613   407    98  1109    32  1450   758   639   482  1264  1309   448    92  1193   978  1094   601   999  1273    91  1230  1017   839   306   354
 *    310  1503  1395   687  1129   588  1525   600  1301   521   842    47  1108  1502  1521  1079  1338  1609   935   209   424   861   786  1651  1170   757   231  1382  1269   644   789    43  1393   666   402  1506   469   708   552  1111  1532
 *   1604   983  1076   536  1603    54   434   607  1588  1106   400  1087  1184  1451  1320  1472  1222  1611  1474  1130   199    87  1292   719  1422   363   606   647  1630  1431  1571  1505  1510   784    70  1235   584  1412  1123   417  1537
 *    205   799  1270  1591  1530   373   969   903  1241   495   271   544   188  1074  1445  1580   165  1639   504  1276   242  1089  1208   794   558  1085  1181   802   384  1593  1311  1386  1282   502   540   869   244   141   615  1289  1569
 *   1461  1141   322  1673  1022  1016  1052    64   146   532    41  1447   822  1037   834   791  1332  1086  1266   102   706  1573  1113   110    21   203  1032   411   841  1677   763   535  1252   342   973   575   773  1486  1592   361   723
 *   1660   755  1427  1084   356  1261   508   814   371   339   174  1365  1149   862  1541   581  1191   553   925  1139   824   812  1638   744   870  1233   216   915  1599   810   133   484  1356  1256   816   617   691   134  1501  1188   620
 *   1378   125   275    50  1575   344   169   776  1657  1168  1064    88  1176   889  1096  1296   769   318   186   531   247   490   359   136   683   614  1531  1209  1602    62   990  1038  1669  1417  1600   554  1198   864   324  1655   641
 *    481   655   981  1310   211   949   529   340   511  1153   694  1244   859   236  1061   336  1594   750   904  1565  1092  1335    72   767   347  1439  1212   897   507  1239  1288  1158   293  1648   760   111   565  1091  1125   143  1597
 *   1138   239   357   296  1042   624   759   819   277   632  1114  1619   343  1014  1426  1004  1649  1598  1410  1333   479   494   779   589   838   880   446    13   406   292  1150   725  1387     2  1385  1384  1509   358  1511   735  1413
 *    107   924  1425   775  1036  1325  1229  1098   560  1559  1570   473   383   329   916  1133   663   516   797   709   756   873  1515  1620  1404   413   682   618  1495   625    74   790  1590    80   370   559  1221   350   444   421  1654
 *    122  1122   315   594   813    94  1497   153  1628  1216  1157   230   517  1587   229  1274   561   660   140   333    20  1574  1213  1155   223   156   302   844   727  1629   751   937   303   854  1476  1363  1242   595   724  1228  1368
 *    713  1632   677   878   195  1607  1567   191  1059   867   408   722  1367    44   738   259   968  1293   951  1351  1543    40   702   423   401  1540  1152   137   672  1174  1026  1180   414   952  1281  1647  1297  1416   405  1097     9
 *    930  1088   436  1018   101  1118  1260  1219   988  1080  1002   241   346  1369  1614  1192  1343   472   200   338   115   202  1550   204   650   159   549   801   685  1040   117   251  1494  1406   848   403  1435  1190   957  1373  1542
 *   1100   295   224   352   287  1121   876  1643   474   818  1380  1126  1605  1601    39   730   855   679  1015  1257   651   100   308  1211  1671   272  1534  1477  1255   840   497    28   492   391  1298   638   938   852   245   670   684
 *    569   681    97  1132   634  1075  1636  1539  1558   170  1346  1337  1287   217  1195  1372   233   563  1545  1381  1021  1459  1625   527   564   796   427   248   987   705  1634    22  1081   380  1624   847  1635   891   416  1001   172
 *    676  1561  1218  1357  1631   335   568  1524  1275   895   274   389  1000  1028   510   749    15   455   768  1069  1127  1246    75   658   480  1376  1483  1278  1003   130   431  1020   283   387  1187   994  1029   269   825   762   905
 *     23   970   393   124   189  1110   176  1317   894  1175   437  1617  1315  1374  1596   505   489    30   253   419  1449   877   301   461  1197  1254   546  1307  1383   800   525   587  1054   330   574   731   980   795   820   599   365
 *    119   711  1396  1305  1277  1294  1659   612  1286  1560   580   212   468   179   522   715  1616   345   993   464  1554  1226  1259    52  1401   626  1267   252   853  1135  1290  1056  1438  1224   913   635   190   821   524   168   646
 *    234  1104  1253  1658  1589  1430   258   906  1248    90  1613   974  1656    96   965  1463   450   593   557   425   901  1165   721  1471   940  1518  1462  1031   266  1466   611   415   506   898  1182  1299  1402  1143   433   132  1077
 *   1409  1232   887  1166   462   501   548  1437   267  1146  1664   208   163   476  1034   196   693   872  1583   860  1360   420  1217   609  1663   147  1516  1448   483   443   673   578   958  1488   213   664   765    10  1205  1392   150
 *   1090  1250   105  1206   312  1107  1400  1051  1327   939   888  1102   714  1467   257  1581  1388  1480   395    29   126   317  1470   206  1454   716  1227   123    55   388   353   227   192   675  1522   364   409   222  1160   374   866
 *    264  1646  1653   941   215   692  1633  1334  1336   268  1443  1641  1557  1024   783  1500   503   377  1479  1419   778     7   832   545   319   960  1025   590   466  1529   167  1238   602   823  1453   669  1456   739   113   360  1526
 *   1680   249  1321  1645   313   631   392   936  1508   665   771   803  1083  1484   879    17   198  1185  1203   193   667   766   323  1009   605   426   260  1668   811   378    46   654  1167   278   720   530  1058   538    25    67   526
 *    551  1207   157   583  1120   442  1145   616    82   826   808   108  1302   207   175  1053   764  1514   238   362  1055   976  1163  1078   843  1147    19  1340    77   518  1440  1670   152  1533   262  1364   911   640   255   598   187
 *   1048   858  1433   309  1405   649   596   807  1520  1116  1312   698   752   178  1465   964   498   955   145  1485  1322   585   726   173   183  1429  1452  1173  1046   850  1178   586   788   155     8  1043   166  1442  1606   254   856
 *   1423   688   221   747  1030   299   997   214  1517   210  1268  2026   945  1555  1057   835   533   285   326  1220  1622   674  1328   184   917   457   804   926  1318   717   562   304   896  1223   966   151  1507    71  1371  1027  1352
 *    884   487   907   514     1   979  1112   893   781  1513   815   445  1420   280    37   701   471   120   397  1547   630  1627    16   281   933   543  1512   256   298   874  1394   337   627   741   493   805   736   710   451    63  1183
 *   1023    93  1644  1304  1140  1610   171    68  1568   934   927   435  1397  1672   447   943  1650   121   703  1667   243  1065  1421  1251  1361   320  1553  1144   567   509   232  1008   250  1068   991   787  1082  1047    69  1481  1661
 *   1066  1247  1528   662   452  1536  1326   566   963  1177  1011  1563   967    61   809   579  1070  1578   881  1345   737   919   288   139  1258   777  1237    53   656   261   899   496   118  1236   604   430  1535   418  1353  1549  1527
 *    180   704  1050   539  1101   128  1148   972   439   537   149   441   912  1414  1618  1482   740   410   182  1546  1162   863    26   742   334  1006   542  1041  1033   914   846  1577   279   520  1640  1234   909  1434  1642   953   902
 *     60  1652   515   332   220   743   882   114   637   851   817  1105   828    95    48   830   946  1499   135    59   162   774   782   314   652  1362   161  1354   348   219    14  1455   449  1093  1496  1196  1504   785   865  1019  1303
 *    366  1128  1441   399  1582   642   982  1408   470   746   291   671  1117  1552   668   381   432   284   712   798  1621   463   263  1284  1164   792   148  1366   833  1411   177   732   780   478  1137  1210    11   103  1201   645  1595
 *    948  1626  1389    38   989  1489   556   734   116   376   772  1115   931    73   849   270    66    81  1103   499   106    31  1291   547   962  1490  1399  1323  1199  1377   158   761   621   142  1424  1498  1358  1049  1313   886   321
 *   1375   440   686   836  1676    34  1131  1579  1225   127   661   918  1189  1473  1612   883   394   237   831   622  1060   290  1538   729  1010  1319  1151   770  1013   582   438   996   961  1159  1005   477   956  1329  1063  1171   351
 *     57   643  1446   984  1202   485  1300  1194   379   475   947  1564   185  1272  1493   456   871   932   235    49   109   341   422   890   942   396  1062   390  1330  1344  1169   305  1370  1134  1308  1457  1492  1342   286    12   181
 *    868   226  1045   429  1487  1523   454  1095  1464     3  1359  1428   131   246   728   541  1215   875   923   160   404  1099  1339   793  1491  1584   465  1572   369  1415   707   659  1316   806    65   699  1073   975   398   300   412
 *   1204  1071   857  1347   572  1072    56    18  1519   325  1186   998  1403  1243   273   608   486   570   928  1665   225   648   316   201  1444   467  1662    27   636  1179   680  1161   528  1263   892   657     6   386   375  1608  1548
 *   1390   748  1280   197   573   610   995   194   311   653   571   900   623     5   488   920   619   695   597   977  1355   959   745   922    84    35  1067  1200   944  1637  1285  1154  1623    36   164  1271  1249  1348  1240    51  1666
 *   1341   827   513   577   385   331  1214   908   327  1379  1245  1458   696   328   733  1576   218  1566   845   678   144   986   512    83  1585    45  1265   276   697    78  1675  1231   519    33  1418   603  1039   459   453   633  1586
 *   1136   555   628   289    58   971  1172    89  1007   534  1460   523  1331   837  1562   829  1044   282   992   154   500   367   297   104    86   950   112  1295   349  1035  1615   307     4   885   629  1432  1398    24  1391  1349   491
 *      .   628     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .     .
 * 
 * </pre>
 */
public class Day06_ObscuredAirfield
{
  private static final char SEPERATOR_CHAR = '-';

  private static HashMap< String, AirPortLight > hash_map_light = new HashMap< String, AirPortLight >();

  private static Properties                      prop_map       = null;

  public static void main( String[] args )
  {
    try
    {
      calculatePart01( "7-8;6-9,8;1-4,6;5-7,6,2;9-2,4;3-1;8-3", true );

      calculate01( getListProd(), false );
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
    /*
     * *******************************************************************************************************
     * Creating Light Instances
     * *******************************************************************************************************
     */
    
    hash_map_light = new HashMap< String, Day06_ObscuredAirfield.AirPortLight >();
    
    wl( "" );
    wl( "creating light list from input ---------------------------------------------------------" );
    wl( "" );

    long result_part_01 = 0;

    long result_part_02 = 0;

    for ( String input_str : pListInput )
    {
      if ( !input_str.isBlank() )
      {
        if ( pKnzDebug )
        {
          wl( "Input String " + input_str );
        }

        var index_dash = input_str.indexOf( SEPERATOR_CHAR );

        if ( index_dash > 0 )
        {
          /*
           * Get the light id from the input string.
           */
          var light_id_cur = input_str.substring( 0, index_dash );

          /*
           * Search the position of the seperator sign.
           */
          var light_conected_to_str = input_str.substring( index_dash + 1 );

          /*
           * Create a string list, with the connected IDs
           */
          var light_conected_to_list = Arrays.stream( light_conected_to_str.split( "," ) ).map( String::trim ).collect( Collectors.toList() );

          /*
           * Get the AirPortLight-Instance from the hash map (... or create it)
           */
          var outer_light_instance = getHashMapLight( light_id_cur );

          /*
           * Connect this air-port-light to all the other air-port-lights.
           */
          for ( String light_id_connected : light_conected_to_list )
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
    
    /*
     * *******************************************************************************************************
     * Finding Edges
     * *******************************************************************************************************
     */
    
    if ( pKnzDebug )
    {
      wl( "" );
      wl( "Finding Edge Lights --------------------------------------------------------------------" );
    }
   
    AirPortLight edge_1 = null;
    AirPortLight edge_2 = null;
    AirPortLight edge_3 = null;
    AirPortLight edge_4 = null;

    for ( Map.Entry< String, AirPortLight > entry : hash_map_light.entrySet() )
    {
      AirPortLight air_port_light = entry.getValue();

      /*
       * A edge light only has 2 connected other lights
       */
      if ( air_port_light.getConnectCount() == 2 )
      {
             if ( edge_1 == null ) { edge_1 = air_port_light; }
        else if ( edge_2 == null ) { edge_2 = air_port_light; }
        else if ( edge_3 == null ) { edge_3 = air_port_light; }
        else if ( edge_4 == null ) { edge_4 = air_port_light; }
      }
    }

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "Edge 1 " + edge_1.toString() );
      wl( "Edge 2 " + edge_2.toString() );
      wl( "Edge 3 " + edge_3.toString() );
      wl( "Edge 4 " + edge_4.toString() );
    }
    
    /*
     * *******************************************************************************************************
     * Create Grid
     * *******************************************************************************************************
     */

    prop_map = null;

    /*
     * Start the grid creation.
     * Use the first found edge. 
     */
    edge_1.startCreateGrid( null, 0, 0, pKnzDebug );

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "AirPortLight List ----------------------------------------------------------------------" );
      wl( "" );

      hash_map_light.forEach( ( s, air_port_light ) -> wl( air_port_light.toString() ) );
    }

    /*
     * *******************************************************************************************************
     * Debug-Info and Result Printing
     * *******************************************************************************************************
     */
    wl( "" );
    wl( "Number of Lights " + hash_map_light.size() );
    wl( "" );
    wl( "Result Part 1 " + max_col + " / 2 " + ( max_col / 2 ) );
    wl( "Result Part 1 " + max_row + " / 2 " + ( max_row / 2 ) );
    wl( "" );
    wl( "Result Part 1 " + prop_map.getProperty( "R" + ( max_row / 2 ) + "C" + ( max_col / 2 ) ) );
    wl( "Result Part 2 " + result_part_02 );
    wl( "" );
    wl( "" );

    wl( getDebugGrid( "", " %5s", prop_map, 0, 0, max_row + 1, max_col + 1) );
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


    public String getFirstIdExcludeID( String pExcludeID )
    {
      if ( ( connect_id_1 != null ) && ( !connect_id_1.equals( pExcludeID ) ) ) { return connect_id_1; }

      if ( ( connect_id_2 != null ) && ( !connect_id_2.equals( pExcludeID ) ) ) { return connect_id_2; }

      if ( ( connect_id_3 != null ) && ( !connect_id_3.equals( pExcludeID ) ) ) { return connect_id_3; }

      if ( ( connect_id_4 != null ) && ( !connect_id_4.equals( pExcludeID ) ) ) { return connect_id_4; }

      return null;
    }


    public String getFirstIdExcludeIDs( String pID1, String pID2, String pID3 )
    {
      var str_exclude_id = "," + pID1 + "," + pID2 + "," + pID3 + ",";

      if ( ( connect_id_1 != null ) && ( !str_exclude_id.contains( "," + connect_id_1 + "," ) ) ) { return connect_id_1; }

      if ( ( connect_id_2 != null ) && ( !str_exclude_id.contains( "," + connect_id_2 + "," ) ) ) { return connect_id_2; }
      
      if ( ( connect_id_3 != null ) && ( !str_exclude_id.contains( "," + connect_id_3 + "," ) ) ) { return connect_id_3; }
      
      if ( ( connect_id_4 != null ) && ( !str_exclude_id.contains( "," + connect_id_4 + "," ) ) ) { return connect_id_4; }

      return null;
    }


    public String getFirstIDWithXConnection( String pAusschlussID, int pConnectionCount )
    {
      if ( ( connect_id_1 != null ) && ( !connect_id_1.equals( pAusschlussID ) ) )
      {
        var air_port_light = getHashMapLight( connect_id_1 );

        if ( air_port_light.getConnectCount() == pConnectionCount ) { return connect_id_1; }
      }

      if ( ( connect_id_2 != null ) && ( !connect_id_2.equals( pAusschlussID ) ) )
      {
        var air_port_light = getHashMapLight( connect_id_2 );

        if ( air_port_light.getConnectCount() == pConnectionCount ) { return connect_id_2; }
      }

      if ( ( connect_id_3 != null ) && ( !connect_id_3.equals( pAusschlussID ) ) )
      {
        var air_port_light = getHashMapLight( connect_id_3 );

        if ( air_port_light.getConnectCount() == pConnectionCount ) { return connect_id_3; }
      }

      if ( ( connect_id_4 != null ) && ( !connect_id_4.equals( pAusschlussID ) ) )
      {
        var air_port_light = getHashMapLight( connect_id_4 );

        if ( air_port_light.getConnectCount() == pConnectionCount ) { return connect_id_4; }
      }

      return null;
    }


    public int startCreateGrid( String pFromID, int pRow, int pCol, boolean pKnzDebug )
    {
      setGrid( pRow, pCol, id );
      
      if ( pKnzDebug ) 
      {
        wl( "" );
        wl( this.toString() );
      }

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
        node_right = getFirstIdExcludeID( "no_exception_id" );

        node_bottom = getFirstIdExcludeID( node_right );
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

        node_right = getFirstIdExcludeIDs( node_top, node_left, node_bottom );
      }

      /*
       * ************************************************************
       * COL Search
       * ************************************************************
       */

      var air_port_light = getHashMapLight( node_right );

      if ( node_top == null )
      {
        air_port_light.startColSearchForRow0( id, pRow, pCol + 1, pKnzDebug );
      }
      else
      {
        air_port_light.startColSearchForRowX( id, pRow, pCol + 1, pKnzDebug );
      }

      /*
       * ************************************************************
       * ROW Search
       * ************************************************************
       */
      if ( node_bottom != null )
      {
        air_port_light = getHashMapLight( node_bottom );

        air_port_light.startCreateGrid( id, pRow + 1, pCol, pKnzDebug );
      }

      return 0;
    }

    public void startColSearchForRow0( String pFromID, int pRow, int pCol, boolean pKnzDebug )
    {
      if ( pKnzDebug )
      {
        wl( String.format( "Row %3d  Col %3d ", pRow, pCol ) + this.toString() );
      }

      setGrid( pRow, pCol, id );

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
       * Right Node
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
       * Next Colum in the same row 
       */
      var air_port_light = getHashMapLight( node_right );

      air_port_light.startColSearchForRow0( id, pRow, pCol + 1, pKnzDebug );
    }

    public void startColSearchForRowX( String pFromID, int pRow, int pCol, boolean pKnzDebug )
    {
      if ( pKnzDebug ) 
      {
        wl( String.format( "Row %3d  Col %3d ", pRow, pCol ) + this.toString() );
      }
      
      setGrid( pRow, pCol, id );

      /*
       * top node from the properties
       * The key for the top is: "R" + ( pRow - 1 )  + "C" + pCol 
       * Is there is no value, the id for the top node will be null.
       * If there is a value, than its the value from a previous row search
       */
      node_top = prop_map.getProperty( "R" + ( pRow - 1 ) + "C" + pCol );

      /*
       * Left Node 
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
        node_right  = null;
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
        node_bottom = getFirstIdExcludeIDs( node_top, node_right, node_left );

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
      node_bottom = getFirstIdExcludeIDs( node_top, node_right, node_left );

      setGrid( pRow + 1, pCol, node_bottom );

      /*
       * Next Colum 
       */
      var air_port_light = getHashMapLight( node_right );

      air_port_light.startColSearchForRowX( id, pRow, pCol + 1, pKnzDebug );
    }
  }
}
