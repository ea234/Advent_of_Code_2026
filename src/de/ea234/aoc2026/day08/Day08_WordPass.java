package de.ea234.aoc2026.day08;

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
 * --- Day 8: Word Pass ---
 * https://adventofcode.com/2026/day/8
 * 
 * 
 * 
 * ResultSeed Length     5 - Step     1 - new_string a                    - reversed a                   
 * ResultSeed Length     6 - Step     2 - new_string bc                   - reversed cb                  
 * ResultSeed Length     8 - Step     3 - new_string cde                  - reversed edc                 
 * ResultSeed Length    11 - Step     4 - new_string deac                 - reversed caed                
 * ResultSeed Length    15 - Step     5 - new_string eacbe                - reversed ebcae               
 * ResultSeed Length    20 - Step     6 - new_string acbedc               - reversed cdebca              
 * ResultSeed Length    26 - Step     7 - new_string cbedcca              - reversed accdebc             
 * ResultSeed Length    33 - Step     8 - new_string bedccaed             - reversed deaccdeb            
 * ResultSeed Length    41 - Step     9 - new_string edccaedeb            - reversed bedeaccde           
 * ResultSeed Length    50 - Step    10 - new_string dccaedebca           - reversed acbedeaccd          
 * ResultSeed Length    60 - Step    11 - new_string ccaedebcaec          - reversed ceacbedeacc         
 * 
 * Seed Input  abcde
 * Seed Result abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccdeacbedeaccd ... deaccdceacbed
 * 
 * pass_password_index_start = 59
 * pass_password_index_end   = 67
 * 
 * Pass Password dceacbed
 * 
 * -------------------------------------------------------------------------------------------------------------
 * 
 * ResultSeed Length     8 - Step     1 - new_string g                    - reversed g                   
 * ResultSeed Length     9 - Step     2 - new_string sv                   - reversed vs                  
 * ResultSeed Length    11 - Step     3 - new_string vck                  - reversed kcv                 
 * ResultSeed Length    14 - Step     4 - new_string ckrt                 - reversed trkc                
 * ResultSeed Length    18 - Step     5 - new_string krtfg                - reversed gftrk               
 * ResultSeed Length    23 - Step     6 - new_string rtfgvs               - reversed svgftr
 * 
 *  ...
 *  
 * ResultSeed Length  1283 - Step    51 - new_string svggckrtvcksvtfgckrtvckskrtfgckrtvckvskrtfgckrtvcfg          - reversed gfcvtrkcgftrksvkcvtrkcgftrkskcvtrkcgftvskcvtrkcggvs         
 * ResultSeed Length  1334 - Step    52 - new_string vggckrtvcksvtfgckrtvckskrtfgckrtvckvskrtfgckrtvcfgvs         - reversed svgfcvtrkcgftrksvkcvtrkcgftrkskcvtrkcgftvskcvtrkcggv        
 * ResultSeed Length  1386 - Step    53 - new_string ggckrtvcksvtfgckrtvckskrtfgckrtvckvskrtfgckrtvcfgvskr        - reversed rksvgfcvtrkcgftrksvkcvtrkcgftrkskcvtrkcgftvskcvtrkcgg       
 * ResultSeed Length  1439 - Step    54 - new_string gckrtvcksvtfgckrtvckskrtfgckrtvckvskrtfgckrtvcfgvskrtf       - reversed ftrksvgfcvtrkcgftrksvkcvtrkcgftrkskcvtrkcgftvskcvtrkcg      
 * 
 * Seed Input  gsvckrtf
 * Seed Result gsvckrtfgvskcvtrkcgftrksvgftrcksvgfttvcksvgfkrtvcksvggckrtvc ... rkskcvtrkcgftvskcvtrk
 * 
 * pass_password_index_start = 1475
 * pass_password_index_end   = 1491
 * 
 * Pass Password vtrkcgftvskcvtrk
 * 
 * </pre>
 */
public class Day08_WordPass
{
  public static void main( String[] args )
  {
    calculate01( "abcde", 60, 8, true );

    calculate01( "gsvckrtf", 1476, 16, true );

    System.exit( 0 );
  }

  private static void calculate01( String pSeed, int pPasswordStart, int pPasswordLength, boolean pKnzDebug )
  {
    var result_seed = new StringBuilder( pSeed );

    /*
     * The index starts one position earlier, because zero based indexes
     */
    int pass_password_index_start = pPasswordStart - 1;

    /*
     * Calculate the end index of the pass password.
     * This is the length needed to calculate at minimum.
     */
    int pass_password_index_end = pass_password_index_start + pPasswordLength;

    int length_cur = 0;

    int cur_step = 0;

    while ( length_cur < pass_password_index_end )
    {
      cur_step++;

      length_cur = doStep( result_seed, cur_step, pKnzDebug );

      if ( cur_step == 90 )
      {
        wl( "BREAK POINT - END WHILE" );

        break;
      }
    }

    wl( "" );
    wl( "Seed Input  " + pSeed );
    wl( "Seed Result " + result_seed.substring( 0, 60 ) + " ... " + result_seed.substring( pass_password_index_start - 5, Math.min( pass_password_index_end, pass_password_index_end + 5 ) ) );
    wl( "" );
    wl( "pass_password_index_start = " + pass_password_index_start );
    wl( "pass_password_index_end   = " + pass_password_index_end );
    wl( "" );

    if ( pass_password_index_end < result_seed.length() )
    {
      wl( "Pass Password " + result_seed.substring( pass_password_index_start, pass_password_index_end ) );
    }
    else
    {
      wl( "Index Error" );
    }

    wl( "" );
  }

  private static int doStep( StringBuilder pResultSeed, int pStep, boolean pKnzDebug )
  {
    if ( ( pStep + pStep ) < pResultSeed.length() )
    {
      var new_string = pResultSeed.substring( ( pStep - 1 ), ( pStep - 1 ) + pStep );

      var reversed_string = reverseString( new_string );

      if ( pKnzDebug )
      {
        if ( new_string.length() < 160 )
        {
          int format_width = ( ( pStep / 20 ) + 1 ) * 20;

          wl( String.format( "ResultSeed Length %5d - Step %5d - new_string %-" + format_width + "s - reversed %-" + format_width + "s", pResultSeed.length(), pStep, new_string, reversed_string ) );
        }
      }

      pResultSeed.append( reversed_string );
    }
    else
    {
      wl( "XXX DO NOTHING BY NOW ");
    }

    return pResultSeed.length();
  }

  public static String reverseString( String input )
  {
    return new StringBuilder( input ).reverse().toString();
  }

  private static void wl( String pString ) // wl = short for "write log"
  {
    System.out.println( pString );
  }

}
