package de.ea234.aoc2026.day04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;

/**
 * 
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
 * checkPattern( "o??v???y", "ovyvo" ) = 1
 * checkPattern( "o??v???y", "ovybo" ) = -1
 * checkPattern( "o??v???y", "o" ) = -1
 * checkPattern( "??bg?v??", "bvbg" ) = 2
 * 
 * checkPattern( "??b?????", "b" ) = 8
 * 
 * checkPattern( "?rv", "vr" ) = 1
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
 * </pre>
 */
public class Day04_PerilousPier
{
  private static final String COLOR_MAP = "roygbv";

  public static void main( String[] args )
  {
    //calculate01( "rgbrgbrgbr,?rv,o??v???y,??bg?v??,??b?????,???", 16, true );

/*
 *  o??v???y
 *  
 *  Doppelte Fragezeichen raus
 *  
 *  für jedes Fragezeichen die vorhergehende oder nachfolgende farbe wählen
 *  
 *  The barcode o??v???y requires a minimum of five instructions to reproduce, such as ovyvo. T
 *  these instructions would cause the barcode printer to produce ovyvoovy
 *  
 *  Der Match ist, dass am ende, auf den gegebenen positionen die vorgegebenen farben zu finden sind.
 *  Es muss ein minimum an mustern sein.
 *  
 *  Muster am anfang untersuchen, welches repeat muster vorhanden ist.
 *  
 *  123456789
 *  
 *  ovyvo ovyvo
 *  ovyvo
 *  ovyvo ovy
 *  
 *  o??v???y
 *  
 *  rekusion
 *  für jedes fragezeichen eine rekursion starten und sehen, ob das muster erreicht wird.
 *  
 *  
 *  Array check_positions 
 *  
 *  int 
 *  
 *  
 *  oXXvXX
 *  
 *  
 *  oVVoVVo
 *  
 *  ovyvoovy
 *  .vy.ovy
 *  o..v...yo..v...y
 *  oXoX
 *  oOoO
 *  oVoVoVoV
 *  
 *  o?v?y
 *  
 *  oovvy
 *  
 *  
 *  ????r??b
 *  
 *  checkPattern( "o??v???y", "ovyvo" ) = 1
 *  checkPattern( "o??v???y", "ovybo" ) = -1
 *  checkPattern( "o??v???y", "o" ) = -1
 *  
 *  
 *  das gesuchte muster ist kleiner als die länge der eingabe
 *  ist kein wildcard zeichen vorhanden...
 *  
 */

    // startTestCheckPattern();

    startTestGetPattern( "rgbrgbrgbr" );
    startTestGetPattern( "o??v???y"   );
    startTestGetPattern( "??b?????"   );

    System.exit( 0 );
  }

  private static void test01()
  {
    String input_string = "o??v???y";

    int nr_of_wild_card_chars = 0;

    int[] check_positions = new int[ input_string.length() ];

    for ( int input_index = 0; input_index < input_string.length(); input_index++ )
    {
      char cur_char = input_string.charAt( input_index );

      check_positions[ input_index ] = cur_char == '?' ? -1 : input_index;

      nr_of_wild_card_chars += cur_char == '?' ? 1 : 0;
    }
  }

  private static final String PATTERN_WILDCARD = "roygbv";

  private static int          recursion_nr     = 0;

  private static String       recursion_string = "";

  private static String startTestGetPattern( String pString )
  {
    recursion_nr = 0;
    recursion_string = pString;

    String result_string = getPattern( "", 0 );

    wl( "" );
    wl( "getPattern( \"" + pString + "\", 0 ) = " + result_string );
    wl( "" );

    return result_string;
  }

  private static String getPattern( String pCurPattern, int pIndexInputStr )
  {
    recursion_nr++;

    wl( String.format( "recursion_nr  %6d   - pCurPattern %s ", recursion_nr, pCurPattern ) );

    if ( recursion_nr > 1000 )
    {
      wl( "Recursion End" );

      System.exit( 0 );
    }

    if ( pIndexInputStr != 0 )
    {
      if ( pCurPattern.length() > recursion_string.length() )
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
        return_string = getPattern( pCurPattern + pattern_char, pIndexInputStr + 1 );

        if ( return_string != null )
        {
          return return_string;
        }
      }
    }
    else
    {
      /*
       * The Pattern was not found, 
       * and the input has no wildcard at the position
       */
      return_string = getPattern( pCurPattern + recursion_string.charAt( pIndexInputStr ), pIndexInputStr + 1 );

      if ( return_string != null )
      {
        return return_string;
      }
    }

    return return_string;
  }

  private static void calculate01( String pProgramm, int pExpectDistance, boolean pKnzDebug )
  {
    wl( "---- Calculate Part 01 ----" );

    wl( "" );
    wl( "" );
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
          char input_char = pInputString.charAt( input_index );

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

