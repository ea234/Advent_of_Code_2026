package de.ea234.aoc2026.day04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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
 * 
 * 
 * </pre>
 */
public class Day04_PerilousPier
{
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
 */

    startTestCheckPattern();
    
    System.exit( 0 );
  }

  private static void test01()
  {
    String input_string = "o??v???y";

    int[] check_positions = new int[ input_string.length() ];

    for ( int input_index = 0; input_index < input_string.length(); input_index++ )
    {
      char cur_char = input_string.charAt( input_index );

      check_positions[ input_index ] = cur_char == '?' ? -1 : input_index;
    }
  }
  
  private static String recursion_string = "";
  

  private static void calculate01( String pProgramm, boolean pKnzDebug )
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

