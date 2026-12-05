package de.ea234.aoc2026.day05;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * <pre>
 * 
 * --- Day 5: Rhythmic Factory ---
 * https://adventofcode.com/2026/day/5
 * 
 * https://www.reddit.com/r/adventofcode/comments/1yd9869/2026_day_5_solutions/
 * 
 * https://github.com/ea234/Advent_of_Code_2026/blob/main/src/de/ea234/aoc2026/day05/Day5_RhythmicFactory.java
 * 
 * Test FancyMicrowaveButtons -------------------------------------------------------------
 * 
 * Button APPEND_NUMBER   [1]          Number A   1  - Display from          to        1
 * Button APPEND_NUMBER   [2]          Number A   2  - Display from        1 to       12
 * Button APPEND_NUMBER   [3]          Number A   3  - Display from       12 to      123
 * 
 * Button MULTIPLICATION  [*2]         Number A   2  - Display from        1 to        2
 * Button DIVISION        [/2]         Number A   2  - Display from        2 to        1
 * 
 * Button REPLACE         [1->8]       Number A   1   Number B   8  - Display from      101 to      808
 * 
 * Button TO_OCTAL        [oct]          - Display from      123 to      173
 * Button TO_OCTAL        [oct]          - Display from      173 to      255
 * 
 * Button BACKSPACE       [bksp]         - Display from      123 to       12
 * Button BACKSPACE       [bksp]         - Display from       12 to        1
 * Button BACKSPACE       [bksp]         - Display from        1 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * 
 * Test Backtracking ----------------------------------------------------------------------
 * 
 * [A]
 * [A, B]
 * [A, B, C]
 * [A, B, D]
 * [A, B, E]
 * [A, B, F]
 * [A, C]
 * [A, C, D]
 * [A, C, E]
 * [A, C, F]
 * [A, D]
 * [A, D, E]
 * [A, D, F]
 * [A, E]
 * [A, E, F]
 * [A, F]
 * [B]
 * [B, C]
 * [B, C, D]
 * [B, C, E]
 * [B, C, F]
 * [B, D]
 * [B, D, E]
 * [B, D, F]
 * [B, E]
 * [B, E, F]
 * [B, F]
 * [C]
 * [C, D]
 * [C, D, E]
 * [C, D, F]
 * [C, E]
 * [C, E, F]
 * [C, F]
 * [D]
 * [D, E]
 * [D, E, F]
 * [D, F]
 * [E]
 * [E, F]
 * [F]
 *
 * </pre>
 */
public class Day5_RhythmicFactory
{
  public static void main( String[] args )
  {
    startTestButtons();

    startTestBackTracking();

    System.exit( 0 );
  }

  private static void startTestBackTracking()
  {
    wl( "" );
    wl( "Test Backtracking ----------------------------------------------------------------------" );
    wl( "" );

    //List< String > input_list = List.of( "[9]", "[*9]", "[/2]", "[1->9]", "[oct]", "[bksp]" );
    
    List< String > input_list = List.of( "A", "B", "C", "D", "E", "F" );

    Combinations combinations = new Combinations( input_list, 3 );

    List< List< String > > ergebnis = combinations.calcList();

    ergebnis.forEach( System.out::println );

    wl( "" );
  }

  private static void startTestButtons()
  {
    FancyMicrowaveButton button_append_1       = new FancyMicrowaveButton( "[1]"    );
    FancyMicrowaveButton button_append_2       = new FancyMicrowaveButton( "[2]"    );
    FancyMicrowaveButton button_append_3       = new FancyMicrowaveButton( "[3]"    );

    FancyMicrowaveButton button_multiply_by_2  = new FancyMicrowaveButton( "[*2]"   );
    FancyMicrowaveButton button_divide_by_2    = new FancyMicrowaveButton( "[/2]"   );

    FancyMicrowaveButton button_replace_1_to_8 = new FancyMicrowaveButton( "[1->8]" );

    FancyMicrowaveButton button_to_octal       = new FancyMicrowaveButton( "[oct]"  );

    FancyMicrowaveButton button_backspace      = new FancyMicrowaveButton( "[bksp]" );


    String display_value = "";

    display_value = doAction( button_append_1, display_value );
    display_value = doAction( button_append_2, display_value );
    display_value = doAction( button_append_3, display_value );

    wl( "" );

    display_value = "1";
    display_value = doAction( button_multiply_by_2, display_value );
    display_value = doAction( button_divide_by_2,   display_value );

    wl( "" );

    display_value = "101";
    display_value = doAction( button_replace_1_to_8, display_value );

    wl( "" );

    display_value = "123";
    display_value = doAction( button_to_octal, display_value );
    display_value = doAction( button_to_octal, display_value );

    wl( "" );

    display_value = "123";
    display_value = doAction( button_backspace, display_value );
    display_value = doAction( button_backspace, display_value );
    display_value = doAction( button_backspace, display_value );
    display_value = doAction( button_backspace, display_value );
  }

  private static String doAction( FancyMicrowaveButton pButton, String pDisplayValue )
  {
    String display_value = pDisplayValue;

    display_value = pButton.doAction( display_value );

    wl( String.format( "%s  - Display from %8s to %8s", pButton.toString(), pDisplayValue, display_value ) );

    return display_value;
  }

  private static void wl( String pString ) // wl = short for "write log"
  {
    System.out.println( pString );
  }

  private enum ButtonType
  {
    UNKNOWN, APPEND_NUMBER, MULTIPLICATION, DIVISION, REPLACE, TO_OCTAL, BACKSPACE
  }

  private static final Pattern REG_EX_PATTERN_APPEND_NUMBER  = Pattern.compile( "\\[(\\d+)\\]" );

  private static final Pattern REG_EX_PATTERN_MULTIPLICATION = Pattern.compile( "\\[\\*(\\d+)\\]" );

  private static final Pattern REG_EX_PATTERN_DIVISTION      = Pattern.compile( "\\[/(\\d+)\\]" );

  private static final Pattern REG_EX_PATTERN_REPLACE        = Pattern.compile( "\\[(\\d+)->(\\d+)\\]" );

  private static class FancyMicrowaveButton
  {
    private ButtonType m_type     = ButtonType.UNKNOWN;

    private String     m_label    = "";

    private int        m_number_a = -1;

    private int        m_number_b = -1;

    public FancyMicrowaveButton( String pInput )
    {
      m_label = pInput;

      /*
       * Check for button append "[A]"
       */
      Matcher matcher = REG_EX_PATTERN_APPEND_NUMBER.matcher( m_label );

      if ( matcher.matches() )
      {
        m_number_a = Integer.parseInt( matcher.group( 1 ) );

        m_type = ButtonType.APPEND_NUMBER;

        return;
      }

      /*
       * Check for button multiplication "[*A]"
       */

      matcher = REG_EX_PATTERN_MULTIPLICATION.matcher( m_label );

      if ( matcher.matches() )
      {
        m_number_a = Integer.parseInt( matcher.group( 1 ) );

        m_type = ButtonType.MULTIPLICATION;

        return;
      }

      /*
       * Check for button division "[/A]"
       */

      matcher = REG_EX_PATTERN_DIVISTION.matcher( m_label );

      if ( matcher.matches() )
      {
        m_number_a = Integer.parseInt( matcher.group( 1 ) );

        m_type = ButtonType.DIVISION;

        return;
      }

      /*
       * Check for button replace "[A->B]"
       */

      matcher = REG_EX_PATTERN_REPLACE.matcher( m_label );

      if ( matcher.matches() )
      {
        String number = matcher.group( 1 );

        /*
         * First number (A)
         */
        m_number_a = Integer.parseInt( matcher.group( 1 ) );

        /*
         * Second number (B)
         */
        m_number_b = Integer.parseInt( matcher.group( 2 ) );

        m_type = ButtonType.REPLACE;

        return;
      }

      /*
       * Check for button to octal "[oct]"
       */

      if ( pInput.equalsIgnoreCase( "[oct]" ) )
      {
        m_type = ButtonType.TO_OCTAL;

        return;
      }

      /*
       * Check for button backspace "[bksp]"
       */

      if ( pInput.equalsIgnoreCase( "[bksp]" ) )
      {
        m_type = ButtonType.BACKSPACE;

        return;
      }
    }

    public String doAction( String pInput )
    {
      String display_value = pInput;

      if ( display_value.trim().length() == 0 )
      {
        display_value = "0";
      }

      long long_value = Long.valueOf( display_value );

      if ( m_type == ButtonType.APPEND_NUMBER )
      {
        long_value = ( long_value * 10 ) + m_number_a;
      }
      else if ( m_type == ButtonType.MULTIPLICATION )
      {
        long_value *= m_number_a;
      }
      else if ( m_type == ButtonType.DIVISION )
      {
        long_value /= m_number_a;
      }
      else if ( m_type == ButtonType.TO_OCTAL )
      {
        display_value = Long.toOctalString( long_value );

        long_value = Long.valueOf( display_value );
      }
      else if ( m_type == ButtonType.REPLACE )
      {
        display_value = display_value.replace( "" + m_number_a, "" + m_number_b );

        long_value = Long.valueOf( display_value );
      }
      else if ( m_type == ButtonType.BACKSPACE )
      {
        if ( display_value.length() == 1 )
        {
          long_value = 0;
        }
        else
        {
          display_value = display_value.substring( 0, display_value.length() - 1 );

          long_value = Long.valueOf( display_value );
        }
      }

      display_value = "" + long_value;

      if ( display_value.trim().length() == 0 )
      {
        display_value = "0";
      }

      return display_value;
    }

    public String toString()
    {
      return String.format( "Button %-15s %-10s   %s%s", m_type, m_label, ( m_number_a >= 0 ? String.format( "Number A %3d", m_number_a ) : "" ), ( m_number_b >= 0 ? String.format( "   Number B %3d", m_number_b ) : "" ) );
    }
  }


  private static class Combinations
  {
    private final List< String > m_list;

    private final int            m_max_combination_length;

    public Combinations( List< String > menge, int laenge )
    {
      this.m_list = new ArrayList<>( menge );

      this.m_max_combination_length = laenge;
    }

    public List< List< String > > calcList()
    {
      List< List< String > > result_list = new ArrayList<>();

      backtrack( 0, new ArrayList<>(), result_list );

      return result_list;
    }

    private void backtrack( int pStartElement, List< String > pCurrentList, List< List< String > > pResultList )
    {
      if ( !pCurrentList.isEmpty() )
      {
        pResultList.add( new ArrayList<>( pCurrentList ) );
      }

      /*
       * Check for termination
       */
      if ( pCurrentList.size() == m_max_combination_length )
      {
        return;
      }

      for ( int i = pStartElement; i < m_list.size(); i++ )
      {

        pCurrentList.add( m_list.get( i ) );

        backtrack( i + 1, pCurrentList, pResultList );

        /*
         * Backtracking
         */
        pCurrentList.remove( pCurrentList.size() - 1 );
      }
    }
  }



}
