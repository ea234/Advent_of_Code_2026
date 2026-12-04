package de.ea234.aoc2026.day04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;

/**
 * <pre>
 * 
 * --- Day 4: Perilous Pier ---
 * https://adventofcode.com/2026/day/4
 * 
 * https://www.reddit.com/r/adventofcode/comments/5gdvve/2016_day_4_solutions
 * 
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day04/Day04_PerilousPier.java
 * 
 * Pattern Challenge 2025
 * --- Day 2: Gift Shop ---
 * https://adventofcode.com/2025/day/2
 * https://github.com/ea234/Advent_of_Code_2025/blob/main/src/de/ea234/day2/Day2GiftShop.java
 * 
 * 
 * checkPattern( "o??v???y", "ovyvo" ) =  1
 * checkPattern( "o??v???y", "ovybo" ) = -1
 * checkPattern( "o??v???y", "o"     ) = -1
 * checkPattern( "??bg?v??", "bvbg"  ) =  2
 *
 * checkPattern( "??b?????", "b"     ) =  8
 *
 * checkPattern( "?rv",      "vr"    ) =  1
 * 
 * ---------------------------------------------------------
 * 
 * recursion_nr       1   - pCurPattern  
 * recursion_nr       2   - pCurPattern r 
 * recursion_nr       3   - pCurPattern rg 
 * recursion_nr       4   - pCurPattern rgb 
 * 
 * getPattern( "rgbrgbrgbr", 0 ) = rgb
 * 
 * recursion_nr       1   - pCurPattern  
 * recursion_nr       2   - pCurPattern o 
 * recursion_nr       3   - pCurPattern or 
 * recursion_nr       4   - pCurPattern orr 
 * recursion_nr       5   - pCurPattern orrv 
 * recursion_nr       6   - pCurPattern orrvr 
 * recursion_nr       7   - pCurPattern orrvrr 
 * recursion_nr       8   - pCurPattern orrvrrr 
 * recursion_nr       9   - pCurPattern orrvrrry 
 * 
 * getPattern( "o??v???y", 0 ) = orrvrrry
 * 
 * recursion_nr       1   - pCurPattern  
 * recursion_nr       2   - pCurPattern r 
 * recursion_nr       3   - pCurPattern rr 
 * recursion_nr       4   - pCurPattern rrb 
 * 
 * getPattern( "??b?????", 0 ) = rrb
 * 
 * ---------------------------------------------------------------- 
 * Input rgbrgbrgbr            Pattern rgb                 
 * Input ?rv                   Pattern vr                  
 * Input o??v???y              Pattern oryvr               
 * Input ??bg?v??              Pattern rvbg                
 * Input ??b?????              Pattern b                   
 * Input ???                   Pattern r                   
 * 
 * 
 * Result Part 1 16
 * Result Part 2 0
 * ---------------------------------------------------------------
 * 
 * Result Part 1 8139
 * Result Part 2 0
 * 
 * </pre>
 */
public class Day04_PerilousPier
{
  private static final String PATTERN_WILDCARD = "roygbv";

  private static int          recursion_nr     = 0;

  private static String       recursion_string = "";

  public static void main( String[] args )
  {
    // startTestCheckPattern();

    startTestGetPattern( "rgbrgbrgbr", true );
    startTestGetPattern( "o??v???y", true );
    startTestGetPattern( "??b?????", true );

    calculatePart01( "rgbrgbrgbr,?rv,o??v???y,??bg?v??,??b?????,???", true );

    calculate01( getListProd(), false );

    System.exit( 0 );
  }

  private static void calculatePart01( String pString, boolean pKnzDebug )
  {
    List< String > converted_string_list = Arrays.stream( pString.split( "," ) ).map( String::trim ).collect( Collectors.toList() );

    calculate01( converted_string_list, pKnzDebug );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {
    long result_part_01 = 0;

    long result_part_02 = 0;

    Properties m_debug_prop = new Properties();

    for ( String input_str : pListInput )
    {
      if ( !input_str.isBlank() )
      {
        String result_string = startTestGetPattern( input_str, pKnzDebug );

        if ( result_string == null )
        {
          wl( "Result String is null. This should not happen " + input_str );
        }
        else
        {
          result_part_01 += result_string.length();

          m_debug_prop.setProperty( input_str, result_string );
        }
      }
    }

    wl( "" );

    if ( pKnzDebug )
    {
      m_debug_prop.forEach( ( key, value ) -> wl( String.format( "Input %-20s  Pattern %-20s", key, value ) ) );

      wl( "" );
    }

    /*
     * Preperations for part 2 
     */
    //String new_pattern = String.join( "", pListInput );
    //String result_string = startTestGetPattern( new_pattern, pKnzDebug );

    wl( "" );
    wl( "Result Part 1 " + result_part_01 );
    wl( "Result Part 2 " + result_part_02 );
    wl( "" );
    wl( "" );
  }

  private static String startTestGetPattern( String pString, boolean pKnzDebug )
  {
    recursion_nr     = 0;
    recursion_string = pString;

    String result_string = null;

    int cur_max_pattern_length = 0;

    /*
     * Loop for the maximum length of the sequence
     * The loop will end on the first minimum pattern sequence found.
     * 
     * If nothing is found, then we are in trouble.
     */
    while ( ( result_string == null ) && ( cur_max_pattern_length < pString.length() ) )
    {
      /*
       * Increase the max pattern length to be allowed in 
       * the recursive function.
       */
      cur_max_pattern_length++;

      /*
       * Start the recursive function
       */
      result_string = getPattern( "", 0, cur_max_pattern_length, pKnzDebug );
    }

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "getPattern( \"" + pString + "\", 0, " + cur_max_pattern_length + " ) = " + result_string );
      wl( "" );
    }

    return result_string;
  }

  private static String getPattern( String pCurPattern, int pIndexInputStr, int pMaxPatternLength, boolean pKnzDebug )
  {
    recursion_nr++;

    //if ( ( pKnzDebug ) || ( recursion_nr % 50 == 0 ) )
    if ( pKnzDebug )
    {
      wl( String.format( "recursion_nr  %6d - pCurPattern %-10s  pIndexInputStr %2d   pMaxPatternLength %3d ", recursion_nr, pCurPattern, pIndexInputStr, pMaxPatternLength ) );
    }

    if ( recursion_nr > 100_000_000 )
    {
      wl( "Max Recursion -> End" );

      System.exit( 0 );
    }

    if ( pIndexInputStr != 0 )
    {
      /*
       * The pattern length must not exceed the recursion string
       */
      if ( pCurPattern.length() > recursion_string.length() )
      {
        return null;
      }

      /*
       * The pattern length must not exceed the required length
       */
      if ( pCurPattern.length() > pMaxPatternLength )
      {
        return null;
      }

      /*
       * Check the pattern "pCurPattern" with the recursion string.
       * 
       * If the pattern occurs in the recursion string one or more times, 
       * the result pattern was found.
       */
      if ( checkPattern( recursion_string, pCurPattern ) > 0 )
      {
        return pCurPattern;
      }
    }

    String return_string = null;

    /*
     * If the char at the current position is a wildcard, then
     * check all the other colors.
     */

    if ( recursion_string.charAt( pIndexInputStr ) == '?' )
    {
      /*
       * Check for a new pattern 
       */
      for ( char pattern_char : PATTERN_WILDCARD.toCharArray() )
      {
        return_string = getPattern( pCurPattern + pattern_char, pIndexInputStr + 1, pMaxPatternLength, pKnzDebug );

        if ( return_string != null )
        {
          return return_string;
        }
      }
    }
    else
    {
      /*
       * The Pattern was not found and the input has no wildcard at the index position.
       * The current pattern is extended by the char found at the index position.
       */
      return_string = getPattern( pCurPattern + recursion_string.charAt( pIndexInputStr ), pIndexInputStr + 1, pMaxPatternLength, pKnzDebug );
    }

    return return_string;
  }

  private static void startTestCheckPattern()
  {
    testCheckPattern( "o??v???y", "ovyvo" );
    testCheckPattern( "o??v???y", "ovybo" );
    testCheckPattern( "o??v???y", "o" );
    wl( "" );
    testCheckPattern( "??bg?v??", "bvbg" );
    wl( "" );
    testCheckPattern( "??b?????", "b" );
    wl( "" );
    testCheckPattern( "?rv", "vr" );
    wl( "" );
  }

  private static void testCheckPattern( String pInputString, String pPatternString )
  {
    wl( "checkPattern( \"" + pInputString + "\", \"" + pPatternString + "\" ) = " + checkPattern( pInputString, pPatternString ) );
  }

  private static int checkPattern( String pInputString, String pPatternString )
  {
    int pattern_count = 0;

    if ( ( pInputString != null ) && ( pPatternString != null ) )
    {
      int input_length = pInputString.length();

      int pattern_length = pPatternString.length();

      /*
       * Pattern length must be lower or equal the input string length
       */
      if ( pattern_length <= input_length )
      {
        int input_index = 0;

        int pattern_index = 0;

        /*
         * While-Loop over all input string characters
         */
        while ( input_index < input_length )
        {
          /*
           * Read the current chars from input an pattern
           */
          char input_char   = pInputString.charAt( input_index );

          char pattern_char = pPatternString.charAt( pattern_index );

          if ( input_char == pattern_char )
          {
            /*
             * OK, a match with two same characters in input and pattern string
             */
          }
          else if ( input_char == '?' )
          {
            /*
             * OK, the input char is a wildchar
             */
          }
          else
          {
            /*
             * Error, no match and no wildchar
             */

            return -1;
          }

          /*
           * Advance the pattern index. 
           * If the pattern index exceeds the pattern string, 
           * set the pattern index to 0 and increase the pattern count
           */

          pattern_index++;

          if ( pattern_index == pattern_length )
          {
            pattern_index = 0;

            pattern_count++;
          }

          /*
           * Advance the input index
           */

          input_index++;
        }
      }
    }

    return pattern_count;
  }

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day04_input.txt";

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
 * recursion_nr       1 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   1 
 * recursion_nr       2 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr       3 - pCurPattern rg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       4 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   2 
 * recursion_nr       5 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr       6 - pCurPattern rg          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr       7 - pCurPattern rgb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr       8 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   3 
 * recursion_nr       9 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   3 
 * recursion_nr      10 - pCurPattern rg          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr      11 - pCurPattern rgb         pIndexInputStr  3   pMaxPatternLength   3 
 * 
 * getPattern( "rgbrgbrgbr", 0, 3 ) = rgb
 * 
 * recursion_nr       1 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   1 
 * recursion_nr       2 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr       3 - pCurPattern rr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       4 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr       5 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       6 - pCurPattern y           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr       7 - pCurPattern yr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       8 - pCurPattern g           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr       9 - pCurPattern gr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      10 - pCurPattern b           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      11 - pCurPattern br          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      12 - pCurPattern v           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      13 - pCurPattern vr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      14 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   2 
 * recursion_nr      15 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      16 - pCurPattern rr          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      17 - pCurPattern rrv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      18 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      19 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      20 - pCurPattern orv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      21 - pCurPattern y           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      22 - pCurPattern yr          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      23 - pCurPattern yrv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      24 - pCurPattern g           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      25 - pCurPattern gr          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      26 - pCurPattern grv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      27 - pCurPattern b           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      28 - pCurPattern br          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      29 - pCurPattern brv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      30 - pCurPattern v           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      31 - pCurPattern vr          pIndexInputStr  2   pMaxPatternLength   2 
 * 
 * getPattern( "?rv", 0, 2 ) = vr
 * 
 * recursion_nr       1 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   1 
 * recursion_nr       2 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr       3 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       4 - pCurPattern oo          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       5 - pCurPattern oy          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       6 - pCurPattern og          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       7 - pCurPattern ob          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       8 - pCurPattern ov          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       9 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   2 
 * recursion_nr      10 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      11 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      12 - pCurPattern orr         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      13 - pCurPattern oro         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      14 - pCurPattern ory         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      15 - pCurPattern org         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      16 - pCurPattern orb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      17 - pCurPattern orv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      18 - pCurPattern oo          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      19 - pCurPattern oor         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      20 - pCurPattern ooo         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      21 - pCurPattern ooy         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      22 - pCurPattern oog         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      23 - pCurPattern oob         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      24 - pCurPattern oov         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      25 - pCurPattern oy          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      26 - pCurPattern oyr         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      27 - pCurPattern oyo         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      28 - pCurPattern oyy         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      29 - pCurPattern oyg         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      30 - pCurPattern oyb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      31 - pCurPattern oyv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      32 - pCurPattern og          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      33 - pCurPattern ogr         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      34 - pCurPattern ogo         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      35 - pCurPattern ogy         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      36 - pCurPattern ogg         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      37 - pCurPattern ogb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      38 - pCurPattern ogv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      39 - pCurPattern ob          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      40 - pCurPattern obr         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      41 - pCurPattern obo         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      42 - pCurPattern oby         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      43 - pCurPattern obg         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      44 - pCurPattern obb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      45 - pCurPattern obv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      46 - pCurPattern ov          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      47 - pCurPattern ovr         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      48 - pCurPattern ovo         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      49 - pCurPattern ovy         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      50 - pCurPattern ovg         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      51 - pCurPattern ovb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      52 - pCurPattern ovv         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      53 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   3 
 * recursion_nr      54 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   3 
 * recursion_nr      55 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr      56 - pCurPattern orr         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      57 - pCurPattern orrv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      58 - pCurPattern oro         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      59 - pCurPattern orov        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      60 - pCurPattern ory         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      61 - pCurPattern oryv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      62 - pCurPattern org         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      63 - pCurPattern orgv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      64 - pCurPattern orb         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      65 - pCurPattern orbv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      66 - pCurPattern orv         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      67 - pCurPattern orvv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      68 - pCurPattern oo          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr      69 - pCurPattern oor         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      70 - pCurPattern oorv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      71 - pCurPattern ooo         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      72 - pCurPattern ooov        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      73 - pCurPattern ooy         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      74 - pCurPattern ooyv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      75 - pCurPattern oog         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      76 - pCurPattern oogv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      77 - pCurPattern oob         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      78 - pCurPattern oobv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      79 - pCurPattern oov         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      80 - pCurPattern oovv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      81 - pCurPattern oy          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr      82 - pCurPattern oyr         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      83 - pCurPattern oyrv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      84 - pCurPattern oyo         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      85 - pCurPattern oyov        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      86 - pCurPattern oyy         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      87 - pCurPattern oyyv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      88 - pCurPattern oyg         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      89 - pCurPattern oygv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      90 - pCurPattern oyb         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      91 - pCurPattern oybv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      92 - pCurPattern oyv         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      93 - pCurPattern oyvv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      94 - pCurPattern og          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr      95 - pCurPattern ogr         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      96 - pCurPattern ogrv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      97 - pCurPattern ogo         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr      98 - pCurPattern ogov        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr      99 - pCurPattern ogy         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     100 - pCurPattern ogyv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     101 - pCurPattern ogg         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     102 - pCurPattern oggv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     103 - pCurPattern ogb         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     104 - pCurPattern ogbv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     105 - pCurPattern ogv         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     106 - pCurPattern ogvv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     107 - pCurPattern ob          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr     108 - pCurPattern obr         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     109 - pCurPattern obrv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     110 - pCurPattern obo         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     111 - pCurPattern obov        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     112 - pCurPattern oby         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     113 - pCurPattern obyv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     114 - pCurPattern obg         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     115 - pCurPattern obgv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     116 - pCurPattern obb         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     117 - pCurPattern obbv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     118 - pCurPattern obv         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     119 - pCurPattern obvv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     120 - pCurPattern ov          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr     121 - pCurPattern ovr         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     122 - pCurPattern ovrv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     123 - pCurPattern ovo         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     124 - pCurPattern ovov        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     125 - pCurPattern ovy         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     126 - pCurPattern ovyv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     127 - pCurPattern ovg         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     128 - pCurPattern ovgv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     129 - pCurPattern ovb         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     130 - pCurPattern ovbv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     131 - pCurPattern ovv         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     132 - pCurPattern ovvv        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     133 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   4 
 * recursion_nr     134 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   4 
 * recursion_nr     135 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     136 - pCurPattern orr         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     137 - pCurPattern orrv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     138 - pCurPattern orrvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     139 - pCurPattern orrvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     140 - pCurPattern orrvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     141 - pCurPattern orrvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     142 - pCurPattern orrvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     143 - pCurPattern orrvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     144 - pCurPattern oro         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     145 - pCurPattern orov        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     146 - pCurPattern orovr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     147 - pCurPattern orovo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     148 - pCurPattern orovy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     149 - pCurPattern orovg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     150 - pCurPattern orovb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     151 - pCurPattern orovv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     152 - pCurPattern ory         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     153 - pCurPattern oryv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     154 - pCurPattern oryvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     155 - pCurPattern oryvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     156 - pCurPattern oryvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     157 - pCurPattern oryvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     158 - pCurPattern oryvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     159 - pCurPattern oryvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     160 - pCurPattern org         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     161 - pCurPattern orgv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     162 - pCurPattern orgvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     163 - pCurPattern orgvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     164 - pCurPattern orgvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     165 - pCurPattern orgvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     166 - pCurPattern orgvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     167 - pCurPattern orgvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     168 - pCurPattern orb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     169 - pCurPattern orbv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     170 - pCurPattern orbvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     171 - pCurPattern orbvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     172 - pCurPattern orbvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     173 - pCurPattern orbvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     174 - pCurPattern orbvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     175 - pCurPattern orbvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     176 - pCurPattern orv         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     177 - pCurPattern orvv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     178 - pCurPattern orvvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     179 - pCurPattern orvvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     180 - pCurPattern orvvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     181 - pCurPattern orvvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     182 - pCurPattern orvvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     183 - pCurPattern orvvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     184 - pCurPattern oo          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     185 - pCurPattern oor         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     186 - pCurPattern oorv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     187 - pCurPattern oorvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     188 - pCurPattern oorvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     189 - pCurPattern oorvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     190 - pCurPattern oorvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     191 - pCurPattern oorvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     192 - pCurPattern oorvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     193 - pCurPattern ooo         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     194 - pCurPattern ooov        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     195 - pCurPattern ooovr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     196 - pCurPattern ooovo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     197 - pCurPattern ooovy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     198 - pCurPattern ooovg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     199 - pCurPattern ooovb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     200 - pCurPattern ooovv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     201 - pCurPattern ooy         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     202 - pCurPattern ooyv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     203 - pCurPattern ooyvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     204 - pCurPattern ooyvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     205 - pCurPattern ooyvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     206 - pCurPattern ooyvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     207 - pCurPattern ooyvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     208 - pCurPattern ooyvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     209 - pCurPattern oog         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     210 - pCurPattern oogv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     211 - pCurPattern oogvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     212 - pCurPattern oogvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     213 - pCurPattern oogvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     214 - pCurPattern oogvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     215 - pCurPattern oogvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     216 - pCurPattern oogvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     217 - pCurPattern oob         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     218 - pCurPattern oobv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     219 - pCurPattern oobvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     220 - pCurPattern oobvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     221 - pCurPattern oobvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     222 - pCurPattern oobvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     223 - pCurPattern oobvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     224 - pCurPattern oobvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     225 - pCurPattern oov         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     226 - pCurPattern oovv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     227 - pCurPattern oovvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     228 - pCurPattern oovvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     229 - pCurPattern oovvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     230 - pCurPattern oovvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     231 - pCurPattern oovvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     232 - pCurPattern oovvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     233 - pCurPattern oy          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     234 - pCurPattern oyr         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     235 - pCurPattern oyrv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     236 - pCurPattern oyrvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     237 - pCurPattern oyrvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     238 - pCurPattern oyrvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     239 - pCurPattern oyrvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     240 - pCurPattern oyrvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     241 - pCurPattern oyrvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     242 - pCurPattern oyo         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     243 - pCurPattern oyov        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     244 - pCurPattern oyovr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     245 - pCurPattern oyovo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     246 - pCurPattern oyovy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     247 - pCurPattern oyovg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     248 - pCurPattern oyovb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     249 - pCurPattern oyovv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     250 - pCurPattern oyy         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     251 - pCurPattern oyyv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     252 - pCurPattern oyyvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     253 - pCurPattern oyyvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     254 - pCurPattern oyyvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     255 - pCurPattern oyyvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     256 - pCurPattern oyyvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     257 - pCurPattern oyyvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     258 - pCurPattern oyg         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     259 - pCurPattern oygv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     260 - pCurPattern oygvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     261 - pCurPattern oygvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     262 - pCurPattern oygvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     263 - pCurPattern oygvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     264 - pCurPattern oygvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     265 - pCurPattern oygvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     266 - pCurPattern oyb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     267 - pCurPattern oybv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     268 - pCurPattern oybvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     269 - pCurPattern oybvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     270 - pCurPattern oybvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     271 - pCurPattern oybvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     272 - pCurPattern oybvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     273 - pCurPattern oybvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     274 - pCurPattern oyv         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     275 - pCurPattern oyvv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     276 - pCurPattern oyvvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     277 - pCurPattern oyvvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     278 - pCurPattern oyvvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     279 - pCurPattern oyvvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     280 - pCurPattern oyvvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     281 - pCurPattern oyvvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     282 - pCurPattern og          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     283 - pCurPattern ogr         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     284 - pCurPattern ogrv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     285 - pCurPattern ogrvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     286 - pCurPattern ogrvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     287 - pCurPattern ogrvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     288 - pCurPattern ogrvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     289 - pCurPattern ogrvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     290 - pCurPattern ogrvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     291 - pCurPattern ogo         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     292 - pCurPattern ogov        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     293 - pCurPattern ogovr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     294 - pCurPattern ogovo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     295 - pCurPattern ogovy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     296 - pCurPattern ogovg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     297 - pCurPattern ogovb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     298 - pCurPattern ogovv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     299 - pCurPattern ogy         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     300 - pCurPattern ogyv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     301 - pCurPattern ogyvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     302 - pCurPattern ogyvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     303 - pCurPattern ogyvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     304 - pCurPattern ogyvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     305 - pCurPattern ogyvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     306 - pCurPattern ogyvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     307 - pCurPattern ogg         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     308 - pCurPattern oggv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     309 - pCurPattern oggvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     310 - pCurPattern oggvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     311 - pCurPattern oggvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     312 - pCurPattern oggvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     313 - pCurPattern oggvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     314 - pCurPattern oggvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     315 - pCurPattern ogb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     316 - pCurPattern ogbv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     317 - pCurPattern ogbvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     318 - pCurPattern ogbvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     319 - pCurPattern ogbvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     320 - pCurPattern ogbvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     321 - pCurPattern ogbvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     322 - pCurPattern ogbvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     323 - pCurPattern ogv         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     324 - pCurPattern ogvv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     325 - pCurPattern ogvvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     326 - pCurPattern ogvvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     327 - pCurPattern ogvvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     328 - pCurPattern ogvvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     329 - pCurPattern ogvvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     330 - pCurPattern ogvvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     331 - pCurPattern ob          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     332 - pCurPattern obr         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     333 - pCurPattern obrv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     334 - pCurPattern obrvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     335 - pCurPattern obrvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     336 - pCurPattern obrvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     337 - pCurPattern obrvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     338 - pCurPattern obrvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     339 - pCurPattern obrvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     340 - pCurPattern obo         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     341 - pCurPattern obov        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     342 - pCurPattern obovr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     343 - pCurPattern obovo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     344 - pCurPattern obovy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     345 - pCurPattern obovg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     346 - pCurPattern obovb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     347 - pCurPattern obovv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     348 - pCurPattern oby         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     349 - pCurPattern obyv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     350 - pCurPattern obyvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     351 - pCurPattern obyvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     352 - pCurPattern obyvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     353 - pCurPattern obyvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     354 - pCurPattern obyvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     355 - pCurPattern obyvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     356 - pCurPattern obg         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     357 - pCurPattern obgv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     358 - pCurPattern obgvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     359 - pCurPattern obgvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     360 - pCurPattern obgvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     361 - pCurPattern obgvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     362 - pCurPattern obgvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     363 - pCurPattern obgvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     364 - pCurPattern obb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     365 - pCurPattern obbv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     366 - pCurPattern obbvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     367 - pCurPattern obbvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     368 - pCurPattern obbvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     369 - pCurPattern obbvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     370 - pCurPattern obbvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     371 - pCurPattern obbvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     372 - pCurPattern obv         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     373 - pCurPattern obvv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     374 - pCurPattern obvvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     375 - pCurPattern obvvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     376 - pCurPattern obvvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     377 - pCurPattern obvvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     378 - pCurPattern obvvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     379 - pCurPattern obvvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     380 - pCurPattern ov          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     381 - pCurPattern ovr         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     382 - pCurPattern ovrv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     383 - pCurPattern ovrvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     384 - pCurPattern ovrvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     385 - pCurPattern ovrvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     386 - pCurPattern ovrvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     387 - pCurPattern ovrvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     388 - pCurPattern ovrvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     389 - pCurPattern ovo         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     390 - pCurPattern ovov        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     391 - pCurPattern ovovr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     392 - pCurPattern ovovo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     393 - pCurPattern ovovy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     394 - pCurPattern ovovg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     395 - pCurPattern ovovb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     396 - pCurPattern ovovv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     397 - pCurPattern ovy         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     398 - pCurPattern ovyv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     399 - pCurPattern ovyvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     400 - pCurPattern ovyvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     401 - pCurPattern ovyvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     402 - pCurPattern ovyvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     403 - pCurPattern ovyvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     404 - pCurPattern ovyvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     405 - pCurPattern ovg         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     406 - pCurPattern ovgv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     407 - pCurPattern ovgvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     408 - pCurPattern ovgvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     409 - pCurPattern ovgvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     410 - pCurPattern ovgvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     411 - pCurPattern ovgvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     412 - pCurPattern ovgvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     413 - pCurPattern ovb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     414 - pCurPattern ovbv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     415 - pCurPattern ovbvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     416 - pCurPattern ovbvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     417 - pCurPattern ovbvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     418 - pCurPattern ovbvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     419 - pCurPattern ovbvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     420 - pCurPattern ovbvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     421 - pCurPattern ovv         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     422 - pCurPattern ovvv        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     423 - pCurPattern ovvvr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     424 - pCurPattern ovvvo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     425 - pCurPattern ovvvy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     426 - pCurPattern ovvvg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     427 - pCurPattern ovvvb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     428 - pCurPattern ovvvv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     429 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   5 
 * recursion_nr     430 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   5 
 * recursion_nr     431 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   5 
 * recursion_nr     432 - pCurPattern orr         pIndexInputStr  3   pMaxPatternLength   5 
 * recursion_nr     433 - pCurPattern orrv        pIndexInputStr  4   pMaxPatternLength   5 
 * recursion_nr     434 - pCurPattern orrvr       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     435 - pCurPattern orrvrr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     436 - pCurPattern orrvro      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     437 - pCurPattern orrvry      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     438 - pCurPattern orrvrg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     439 - pCurPattern orrvrb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     440 - pCurPattern orrvrv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     441 - pCurPattern orrvo       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     442 - pCurPattern orrvor      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     443 - pCurPattern orrvoo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     444 - pCurPattern orrvoy      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     445 - pCurPattern orrvog      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     446 - pCurPattern orrvob      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     447 - pCurPattern orrvov      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     448 - pCurPattern orrvy       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     449 - pCurPattern orrvyr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     450 - pCurPattern orrvyo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     451 - pCurPattern orrvyy      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     452 - pCurPattern orrvyg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     453 - pCurPattern orrvyb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     454 - pCurPattern orrvyv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     455 - pCurPattern orrvg       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     456 - pCurPattern orrvgr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     457 - pCurPattern orrvgo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     458 - pCurPattern orrvgy      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     459 - pCurPattern orrvgg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     460 - pCurPattern orrvgb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     461 - pCurPattern orrvgv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     462 - pCurPattern orrvb       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     463 - pCurPattern orrvbr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     464 - pCurPattern orrvbo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     465 - pCurPattern orrvby      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     466 - pCurPattern orrvbg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     467 - pCurPattern orrvbb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     468 - pCurPattern orrvbv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     469 - pCurPattern orrvv       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     470 - pCurPattern orrvvr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     471 - pCurPattern orrvvo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     472 - pCurPattern orrvvy      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     473 - pCurPattern orrvvg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     474 - pCurPattern orrvvb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     475 - pCurPattern orrvvv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     476 - pCurPattern oro         pIndexInputStr  3   pMaxPatternLength   5 
 * recursion_nr     477 - pCurPattern orov        pIndexInputStr  4   pMaxPatternLength   5 
 * recursion_nr     478 - pCurPattern orovr       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     479 - pCurPattern orovrr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     480 - pCurPattern orovro      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     481 - pCurPattern orovry      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     482 - pCurPattern orovrg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     483 - pCurPattern orovrb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     484 - pCurPattern orovrv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     485 - pCurPattern orovo       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     486 - pCurPattern orovor      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     487 - pCurPattern orovoo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     488 - pCurPattern orovoy      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     489 - pCurPattern orovog      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     490 - pCurPattern orovob      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     491 - pCurPattern orovov      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     492 - pCurPattern orovy       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     493 - pCurPattern orovyr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     494 - pCurPattern orovyo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     495 - pCurPattern orovyy      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     496 - pCurPattern orovyg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     497 - pCurPattern orovyb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     498 - pCurPattern orovyv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     499 - pCurPattern orovg       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     500 - pCurPattern orovgr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     501 - pCurPattern orovgo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     502 - pCurPattern orovgy      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     503 - pCurPattern orovgg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     504 - pCurPattern orovgb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     505 - pCurPattern orovgv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     506 - pCurPattern orovb       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     507 - pCurPattern orovbr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     508 - pCurPattern orovbo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     509 - pCurPattern orovby      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     510 - pCurPattern orovbg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     511 - pCurPattern orovbb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     512 - pCurPattern orovbv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     513 - pCurPattern orovv       pIndexInputStr  5   pMaxPatternLength   5 
 * recursion_nr     514 - pCurPattern orovvr      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     515 - pCurPattern orovvo      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     516 - pCurPattern orovvy      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     517 - pCurPattern orovvg      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     518 - pCurPattern orovvb      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     519 - pCurPattern orovvv      pIndexInputStr  6   pMaxPatternLength   5 
 * recursion_nr     520 - pCurPattern ory         pIndexInputStr  3   pMaxPatternLength   5 
 * recursion_nr     521 - pCurPattern oryv        pIndexInputStr  4   pMaxPatternLength   5 
 * recursion_nr     522 - pCurPattern oryvr       pIndexInputStr  5   pMaxPatternLength   5 
 * 
 * getPattern( "o??v???y", 0, 5 ) = oryvr
 * 
 * recursion_nr       1 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   1 
 * recursion_nr       2 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr       3 - pCurPattern rr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       4 - pCurPattern ro          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       5 - pCurPattern ry          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       6 - pCurPattern rg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       7 - pCurPattern rb          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       8 - pCurPattern rv          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       9 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      10 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      11 - pCurPattern oo          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      12 - pCurPattern oy          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      13 - pCurPattern og          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      14 - pCurPattern ob          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      15 - pCurPattern ov          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      16 - pCurPattern y           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      17 - pCurPattern yr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      18 - pCurPattern yo          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      19 - pCurPattern yy          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      20 - pCurPattern yg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      21 - pCurPattern yb          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      22 - pCurPattern yv          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      23 - pCurPattern g           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      24 - pCurPattern gr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      25 - pCurPattern go          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      26 - pCurPattern gy          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      27 - pCurPattern gg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      28 - pCurPattern gb          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      29 - pCurPattern gv          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      30 - pCurPattern b           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      31 - pCurPattern br          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      32 - pCurPattern bo          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      33 - pCurPattern by          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      34 - pCurPattern bg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      35 - pCurPattern bb          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      36 - pCurPattern bv          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      37 - pCurPattern v           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      38 - pCurPattern vr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      39 - pCurPattern vo          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      40 - pCurPattern vy          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      41 - pCurPattern vg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      42 - pCurPattern vb          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      43 - pCurPattern vv          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      44 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   2 
 * recursion_nr      45 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      46 - pCurPattern rr          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      47 - pCurPattern rrb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      48 - pCurPattern ro          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      49 - pCurPattern rob         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      50 - pCurPattern ry          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      51 - pCurPattern ryb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      52 - pCurPattern rg          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      53 - pCurPattern rgb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      54 - pCurPattern rb          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      55 - pCurPattern rbb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      56 - pCurPattern rv          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      57 - pCurPattern rvb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      58 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      59 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      60 - pCurPattern orb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      61 - pCurPattern oo          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      62 - pCurPattern oob         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      63 - pCurPattern oy          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      64 - pCurPattern oyb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      65 - pCurPattern og          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      66 - pCurPattern ogb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      67 - pCurPattern ob          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      68 - pCurPattern obb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      69 - pCurPattern ov          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      70 - pCurPattern ovb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      71 - pCurPattern y           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      72 - pCurPattern yr          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      73 - pCurPattern yrb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      74 - pCurPattern yo          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      75 - pCurPattern yob         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      76 - pCurPattern yy          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      77 - pCurPattern yyb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      78 - pCurPattern yg          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      79 - pCurPattern ygb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      80 - pCurPattern yb          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      81 - pCurPattern ybb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      82 - pCurPattern yv          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      83 - pCurPattern yvb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      84 - pCurPattern g           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      85 - pCurPattern gr          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      86 - pCurPattern grb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      87 - pCurPattern go          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      88 - pCurPattern gob         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      89 - pCurPattern gy          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      90 - pCurPattern gyb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      91 - pCurPattern gg          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      92 - pCurPattern ggb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      93 - pCurPattern gb          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      94 - pCurPattern gbb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      95 - pCurPattern gv          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      96 - pCurPattern gvb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr      97 - pCurPattern b           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr      98 - pCurPattern br          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr      99 - pCurPattern brb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     100 - pCurPattern bo          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     101 - pCurPattern bob         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     102 - pCurPattern by          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     103 - pCurPattern byb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     104 - pCurPattern bg          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     105 - pCurPattern bgb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     106 - pCurPattern bb          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     107 - pCurPattern bbb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     108 - pCurPattern bv          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     109 - pCurPattern bvb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     110 - pCurPattern v           pIndexInputStr  1   pMaxPatternLength   2 
 * recursion_nr     111 - pCurPattern vr          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     112 - pCurPattern vrb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     113 - pCurPattern vo          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     114 - pCurPattern vob         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     115 - pCurPattern vy          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     116 - pCurPattern vyb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     117 - pCurPattern vg          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     118 - pCurPattern vgb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     119 - pCurPattern vb          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     120 - pCurPattern vbb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     121 - pCurPattern vv          pIndexInputStr  2   pMaxPatternLength   2 
 * recursion_nr     122 - pCurPattern vvb         pIndexInputStr  3   pMaxPatternLength   2 
 * recursion_nr     123 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   3 
 * recursion_nr     124 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   3 
 * recursion_nr     125 - pCurPattern rr          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr     126 - pCurPattern rrb         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     127 - pCurPattern rrbg        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     128 - pCurPattern ro          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr     129 - pCurPattern rob         pIndexInputStr  3   pMaxPatternLength   3 
 * recursion_nr     130 - pCurPattern robg        pIndexInputStr  4   pMaxPatternLength   3 
 * recursion_nr     131 - pCurPattern ry          pIndexInputStr  2   pMaxPatternLength   3 
 * recursion_nr     132 - pCurPattern ryb         pInd
 * 
 * ...
 * 
 * recursion_nr     251 - pCurPattern robg        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     252 - pCurPattern robgr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     253 - pCurPattern robgo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     254 - pCurPattern robgy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     255 - pCurPattern robgg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     256 - pCurPattern robgb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     257 - pCurPattern robgv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     258 - pCurPattern ry          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     259 - pCurPattern ryb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     260 - pCurPattern rybg        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     261 - pCurPattern rybgr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     262 - pCurPattern rybgo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     263 - pCurPattern rybgy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     264 - pCurPattern rybgg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     265 - pCurPattern rybgb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     266 - pCurPattern rybgv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     267 - pCurPattern rg          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     268 - pCurPattern rgb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     269 - pCurPattern rgbg        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     270 - pCurPattern rgbgr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     271 - pCurPattern rgbgo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     272 - pCurPattern rgbgy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     273 - pCurPattern rgbgg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     274 - pCurPattern rgbgb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     275 - pCurPattern rgbgv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     276 - pCurPattern rb          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     277 - pCurPattern rbb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     278 - pCurPattern rbbg        pIndexInputStr  4   pMaxPatternLength   4 
 * recursion_nr     279 - pCurPattern rbbgr       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     280 - pCurPattern rbbgo       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     281 - pCurPattern rbbgy       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     282 - pCurPattern rbbgg       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     283 - pCurPattern rbbgb       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     284 - pCurPattern rbbgv       pIndexInputStr  5   pMaxPatternLength   4 
 * recursion_nr     285 - pCurPattern rv          pIndexInputStr  2   pMaxPatternLength   4 
 * recursion_nr     286 - pCurPattern rvb         pIndexInputStr  3   pMaxPatternLength   4 
 * recursion_nr     287 - pCurPattern rvbg        pIndexInputStr  4   pMaxPatternLength   4 
 * 
 * getPattern( "??bg?v??", 0, 4 ) = rvbg
 * 
 * recursion_nr       1 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   1 
 * recursion_nr       2 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr       3 - pCurPattern rr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       4 - pCurPattern ro          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       5 - pCurPattern ry          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       6 - pCurPattern rg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       7 - pCurPattern rb          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       8 - pCurPattern rv          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr       9 - pCurPattern o           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      10 - pCurPattern or          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      11 - pCurPattern oo          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      12 - pCurPattern oy          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      13 - pCurPattern og          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      14 - pCurPattern ob          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      15 - pCurPattern ov          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      16 - pCurPattern y           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      17 - pCurPattern yr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      18 - pCurPattern yo          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      19 - pCurPattern yy          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      20 - pCurPattern yg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      21 - pCurPattern yb          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      22 - pCurPattern yv          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      23 - pCurPattern g           pIndexInputStr  1   pMaxPatternLength   1 
 * recursion_nr      24 - pCurPattern gr          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      25 - pCurPattern go          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      26 - pCurPattern gy          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      27 - pCurPattern gg          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      28 - pCurPattern gb          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      29 - pCurPattern gv          pIndexInputStr  2   pMaxPatternLength   1 
 * recursion_nr      30 - pCurPattern b           pIndexInputStr  1   pMaxPatternLength   1 
 * 
 * getPattern( "??b?????", 0, 1 ) = b
 * 
 * recursion_nr       1 - pCurPattern             pIndexInputStr  0   pMaxPatternLength   1 
 * recursion_nr       2 - pCurPattern r           pIndexInputStr  1   pMaxPatternLength   1 
 * 
 * getPattern( "???", 0, 1 ) = r
 * 
 * 
 * Input rgbrgbrgbr            Pattern rgb                 
 * Input ?rv                   Pattern vr                  
 * Input o??v???y              Pattern oryvr               
 * Input ??bg?v??              Pattern rvbg                
 * Input ??b?????              Pattern b                   
 * Input ???                   Pattern r                   
 * 
 * 
 * Result Part 1 16
 * Result Part 2 0
 * 
 * 
 * 
 * 
 * Result Part 1 8139
 * Result Part 2 0
 * 
 * 
 * 
 * 
 * 
 */
