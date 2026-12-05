package de.ea234.aoc2026.day05;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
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
 * [A, A]
 * [A, A, A]
 * [A, A, B]
 * [A, A, C]
 * [A, A, D]
 * [A, A, E]
 * [A, A, F]
 * [A, B]
 * [A, B, B]
 * [A, B, C]
 * [A, B, D]
 * [A, B, E]
 * [A, B, F]
 * [A, C]
 * [A, C, C]
 * [A, C, D]
 * [A, C, E]
 * [A, C, F]
 * [A, D]
 * [A, D, D]
 * [A, D, E]
 * [A, D, F]
 * [A, E]
 * [A, E, E]
 * [A, E, F]
 * [A, F]
 * [A, F, F]
 * [B]
 * [B, B]
 * [B, B, B]
 * [B, B, C]
 * [B, B, D]
 * [B, B, E]
 * [B, B, F]
 * [B, C]
 * [B, C, C]
 * [B, C, D]
 * [B, C, E]
 * [B, C, F]
 * [B, D]
 * [B, D, D]
 * [B, D, E]
 * [B, D, F]
 * [B, E]
 * [B, E, E]
 * [B, E, F]
 * [B, F]
 * [B, F, F]
 * [C]
 * [C, C]
 * [C, C, C]
 * [C, C, D]
 * [C, C, E]
 * [C, C, F]
 * [C, D]
 * [C, D, D]
 * [C, D, E]
 * [C, D, F]
 * [C, E]
 * [C, E, E]
 * [C, E, F]
 * [C, F]
 * [C, F, F]
 * [D]
 * [D, D]
 * [D, D, D]
 * [D, D, E]
 * [D, D, F]
 * [D, E]
 * [D, E, E]
 * [D, E, F]
 * [D, F]
 * [D, F, F]
 * [E]
 * [E, E]
 * [E, E, E]
 * [E, E, F]
 * [E, F]
 * [E, F, F]
 * [F]
 * [F, F]
 * [F, F, F]
 * 
 * </pre>
 */
public class Day5_RhythmicFactory
{
  public static void main( String[] args )
  {
    //startTestButtons();

    //startTestBackTracking();

    calculatePart01( "[9] [*9] [/2] [1->9] [oct] [bksp]", true );

    System.exit( 0 );
  }

  private static void calculatePart01( String pString, boolean pKnzDebug )
  {
    wl( "Input " + pString );

    List< String > converted_string_list = Arrays.stream( pString.split( " " ) ).map( String::trim ).collect( Collectors.toList() );

    calculate01( converted_string_list, pKnzDebug );
  }

  private static void calculate01( List< String > pListInput, boolean pKnzDebug )
  {
    var hash_map_buttons = new HashMap< String, Day5_RhythmicFactory.FancyMicrowaveButton >();

    wl( "" );
    wl( "Creating the Buttons -------------------------------------------------------------------" );
    wl( "" );

    long result_part_01 = 0;

    long result_part_02 = 0;

    for ( String input_str : pListInput )
    {
      if ( !input_str.isBlank() )
      {
        hash_map_buttons.put( input_str, new FancyMicrowaveButton( input_str ) );
      }
    }

    wl( "" );

    if ( pKnzDebug )
    {
      hash_map_buttons.forEach( ( key, value ) -> wl( value.toString() ) );
    }

    wl( "" );
    wl( "Calculating the numbers according to the combination list ------------------------------" );
    wl( "" );

    var distinct_numbers = new Properties();

    var list_value = new ArrayList< String >();

    Combinations combinations = new Combinations( pListInput, 3 );

    List< List< String > > combination_list = combinations.calcList();

    for ( var cur_list : combination_list )
    {
      String display_value = "0";

      for ( String cur_button_label : cur_list )
      {
        FancyMicrowaveButton fmp = hash_map_buttons.get( cur_button_label );

        display_value = doAction( fmp, display_value, pKnzDebug );
      }

      wl( "" );

      //if ( Long.valueOf( display_value ) > 0 )
      {
        list_value.add( String.format( "Result: %4s   Buttons %s", display_value, cur_list.toString() ) );

        if ( distinct_numbers.getProperty( display_value, null ) == null )
        {
          distinct_numbers.setProperty( display_value, cur_list.toString() );

          result_part_01 += Long.valueOf( display_value );
        }
      }
    }

    wl( "" );
    wl( "Result Numbers and pressed Keys --------------------------------------------------------" );
    wl( "" );

    list_value.forEach( cur_string -> wl( cur_string ) );

    wl( "" );
    wl( "" );
    wl( "Result Part 1 " + result_part_01 );
    wl( "Result Part 2 " + result_part_02 );
    wl( "" );
    wl( "" );
  }

  private static void startTestBackTracking()
  {
    wl( "" );
    wl( "Test Backtracking ----------------------------------------------------------------------" );
    wl( "" );

    //List< String > input_list = List.of( "[9]", "[*9]", "[/2]", "[1->9]", "[oct]", "[bksp]" );

    List< String > input_list = List.of( "A", "B", "C", "D", "E", "F" );

    Combinations combinations = new Combinations( input_list, 3 );

    List< List< String > > combination_list = combinations.calcList();

    combination_list.forEach( System.out::println );

    wl( "" );
  }

  private static void startTestButtons()
  {
    wl( "" );
    wl( "Test FancyMicrowaveButtons -------------------------------------------------------------" );
    wl( "" );

    FancyMicrowaveButton button_append_1       = new FancyMicrowaveButton( "[1]"    );
    FancyMicrowaveButton button_append_2       = new FancyMicrowaveButton( "[2]"    );
    FancyMicrowaveButton button_append_3       = new FancyMicrowaveButton( "[3]"    );

    FancyMicrowaveButton button_multiply_by_2  = new FancyMicrowaveButton( "[*2]"   );
    FancyMicrowaveButton button_divide_by_2    = new FancyMicrowaveButton( "[/2]"   );

    FancyMicrowaveButton button_replace_1_to_8 = new FancyMicrowaveButton( "[1->8]" );

    FancyMicrowaveButton button_to_octal       = new FancyMicrowaveButton( "[oct]"  );

    FancyMicrowaveButton button_backspace      = new FancyMicrowaveButton( "[bksp]" );

    String display_value = "";

    display_value = doAction( button_append_1, display_value, true );
    display_value = doAction( button_append_2, display_value, true );
    display_value = doAction( button_append_3, display_value, true );

    wl( "" );

    display_value = "1";
    display_value = doAction( button_multiply_by_2, display_value, true );
    display_value = doAction( button_divide_by_2,   display_value, true );

    wl( "" );

    display_value = "101";
    display_value = doAction( button_replace_1_to_8, display_value, true );

    wl( "" );

    display_value = "123";
    display_value = doAction( button_to_octal, display_value, true );
    display_value = doAction( button_to_octal, display_value, true );

    wl( "" );

    display_value = "123";
    display_value = doAction( button_backspace, display_value, true );
    display_value = doAction( button_backspace, display_value, true );
    display_value = doAction( button_backspace, display_value, true );
    display_value = doAction( button_backspace, display_value, true );
  }

  private static String doAction( FancyMicrowaveButton pButton, String pDisplayValue, boolean pKnzDebug )
  {
    String display_value = pDisplayValue;

    display_value = pButton.doAction( display_value );

    if ( pKnzDebug )
    {
      wl( String.format( "%s  - Display from %8s to %8s", pButton.toString(), pDisplayValue, display_value ) );
    }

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

      for ( int i = 0; i < m_list.size(); i++ )
      {
        pCurrentList.add( m_list.get( i ) );

        // Reuse elements and allow different element orders
        backtrack( 0, pCurrentList, pResultList );

        /*
         * Backtracking
         */
        pCurrentList.remove( pCurrentList.size() - 1 );
      }
    }
  }

}

/*
 * Input [9] [*9] [/2] [1->9] [oct] [bksp]
 * 
 * Creating the Buttons -------------------------------------------------------------------
 * 
 * 
 * Button DIVISION        [/2]         Number A   2
 * Button MULTIPLICATION  [*9]         Number A   9
 * Button REPLACE         [1->9]       Number A   1   Number B   9
 * Button BACKSPACE       [bksp]       
 * Button APPEND_NUMBER   [9]          Number A   9
 * Button TO_OCTAL        [oct]        
 * 
 * Calculating the numbers according to the combination list ------------------------------
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from       99 to      999
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from       99 to      891
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * Button DIVISION        [/2]         Number A   2  - Display from       99 to       49
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from       99 to       99
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * Button TO_OCTAL        [oct]          - Display from       99 to      143
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * Button BACKSPACE       [bksp]         - Display from       99 to        9
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from       81 to      819
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from       81 to      729
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * Button DIVISION        [/2]         Number A   2  - Display from       81 to       40
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from       81 to       89
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * Button TO_OCTAL        [oct]          - Display from       81 to      121
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * Button BACKSPACE       [bksp]         - Display from       81 to        8
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        4 to       49
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        4 to       36
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * Button DIVISION        [/2]         Number A   2  - Display from        4 to        2
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        4 to        4
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * Button TO_OCTAL        [oct]          - Display from        4 to        4
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * Button BACKSPACE       [bksp]         - Display from        4 to        0
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from       11 to      119
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from       11 to       99
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * Button DIVISION        [/2]         Number A   2  - Display from       11 to        5
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from       11 to       99
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * Button TO_OCTAL        [oct]          - Display from       11 to       13
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * Button BACKSPACE       [bksp]         - Display from       11 to        1
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        9 to       99
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        9 to       81
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button DIVISION        [/2]         Number A   2  - Display from        9 to        4
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        9 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button TO_OCTAL        [oct]          - Display from        9 to       11
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * Button BACKSPACE       [bksp]         - Display from        9 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button APPEND_NUMBER   [9]          Number A   9  - Display from        0 to        9
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button MULTIPLICATION  [*9]         Number A   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button DIVISION        [/2]         Number A   2  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button REPLACE         [1->9]       Number A   1   Number B   9  - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button TO_OCTAL        [oct]          - Display from        0 to        0
 * 
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * Button BACKSPACE       [bksp]         - Display from        0 to        0
 * 
 * 
 * Result Numbers and pressed Keys --------------------------------------------------------
 * 
 * Result:    9   Buttons [[9]]
 * Result:   99   Buttons [[9], [9]]
 * Result:  999   Buttons [[9], [9], [9]]
 * Result:  891   Buttons [[9], [9], [*9]]
 * Result:   49   Buttons [[9], [9], [/2]]
 * Result:   99   Buttons [[9], [9], [1->9]]
 * Result:  143   Buttons [[9], [9], [oct]]
 * Result:    9   Buttons [[9], [9], [bksp]]
 * Result:   81   Buttons [[9], [*9]]
 * Result:  819   Buttons [[9], [*9], [9]]
 * Result:  729   Buttons [[9], [*9], [*9]]
 * Result:   40   Buttons [[9], [*9], [/2]]
 * Result:   89   Buttons [[9], [*9], [1->9]]
 * Result:  121   Buttons [[9], [*9], [oct]]
 * Result:    8   Buttons [[9], [*9], [bksp]]
 * Result:    4   Buttons [[9], [/2]]
 * Result:   49   Buttons [[9], [/2], [9]]
 * Result:   36   Buttons [[9], [/2], [*9]]
 * Result:    2   Buttons [[9], [/2], [/2]]
 * Result:    4   Buttons [[9], [/2], [1->9]]
 * Result:    4   Buttons [[9], [/2], [oct]]
 * Result:    0   Buttons [[9], [/2], [bksp]]
 * Result:    9   Buttons [[9], [1->9]]
 * Result:   99   Buttons [[9], [1->9], [9]]
 * Result:   81   Buttons [[9], [1->9], [*9]]
 * Result:    4   Buttons [[9], [1->9], [/2]]
 * Result:    9   Buttons [[9], [1->9], [1->9]]
 * Result:   11   Buttons [[9], [1->9], [oct]]
 * Result:    0   Buttons [[9], [1->9], [bksp]]
 * Result:   11   Buttons [[9], [oct]]
 * Result:  119   Buttons [[9], [oct], [9]]
 * Result:   99   Buttons [[9], [oct], [*9]]
 * Result:    5   Buttons [[9], [oct], [/2]]
 * Result:   99   Buttons [[9], [oct], [1->9]]
 * Result:   13   Buttons [[9], [oct], [oct]]
 * Result:    1   Buttons [[9], [oct], [bksp]]
 * Result:    0   Buttons [[9], [bksp]]
 * Result:    9   Buttons [[9], [bksp], [9]]
 * Result:    0   Buttons [[9], [bksp], [*9]]
 * Result:    0   Buttons [[9], [bksp], [/2]]
 * Result:    0   Buttons [[9], [bksp], [1->9]]
 * Result:    0   Buttons [[9], [bksp], [oct]]
 * Result:    0   Buttons [[9], [bksp], [bksp]]
 * Result:    0   Buttons [[*9]]
 * Result:    9   Buttons [[*9], [9]]
 * Result:   99   Buttons [[*9], [9], [9]]
 * Result:   81   Buttons [[*9], [9], [*9]]
 * Result:    4   Buttons [[*9], [9], [/2]]
 * Result:    9   Buttons [[*9], [9], [1->9]]
 * Result:   11   Buttons [[*9], [9], [oct]]
 * Result:    0   Buttons [[*9], [9], [bksp]]
 * Result:    0   Buttons [[*9], [*9]]
 * Result:    9   Buttons [[*9], [*9], [9]]
 * Result:    0   Buttons [[*9], [*9], [*9]]
 * Result:    0   Buttons [[*9], [*9], [/2]]
 * Result:    0   Buttons [[*9], [*9], [1->9]]
 * Result:    0   Buttons [[*9], [*9], [oct]]
 * Result:    0   Buttons [[*9], [*9], [bksp]]
 * Result:    0   Buttons [[*9], [/2]]
 * Result:    9   Buttons [[*9], [/2], [9]]
 * Result:    0   Buttons [[*9], [/2], [*9]]
 * Result:    0   Buttons [[*9], [/2], [/2]]
 * Result:    0   Buttons [[*9], [/2], [1->9]]
 * Result:    0   Buttons [[*9], [/2], [oct]]
 * Result:    0   Buttons [[*9], [/2], [bksp]]
 * Result:    0   Buttons [[*9], [1->9]]
 * Result:    9   Buttons [[*9], [1->9], [9]]
 * Result:    0   Buttons [[*9], [1->9], [*9]]
 * Result:    0   Buttons [[*9], [1->9], [/2]]
 * Result:    0   Buttons [[*9], [1->9], [1->9]]
 * Result:    0   Buttons [[*9], [1->9], [oct]]
 * Result:    0   Buttons [[*9], [1->9], [bksp]]
 * Result:    0   Buttons [[*9], [oct]]
 * Result:    9   Buttons [[*9], [oct], [9]]
 * Result:    0   Buttons [[*9], [oct], [*9]]
 * Result:    0   Buttons [[*9], [oct], [/2]]
 * Result:    0   Buttons [[*9], [oct], [1->9]]
 * Result:    0   Buttons [[*9], [oct], [oct]]
 * Result:    0   Buttons [[*9], [oct], [bksp]]
 * Result:    0   Buttons [[*9], [bksp]]
 * Result:    9   Buttons [[*9], [bksp], [9]]
 * Result:    0   Buttons [[*9], [bksp], [*9]]
 * Result:    0   Buttons [[*9], [bksp], [/2]]
 * Result:    0   Buttons [[*9], [bksp], [1->9]]
 * Result:    0   Buttons [[*9], [bksp], [oct]]
 * Result:    0   Buttons [[*9], [bksp], [bksp]]
 * Result:    0   Buttons [[/2]]
 * Result:    9   Buttons [[/2], [9]]
 * Result:   99   Buttons [[/2], [9], [9]]
 * Result:   81   Buttons [[/2], [9], [*9]]
 * Result:    4   Buttons [[/2], [9], [/2]]
 * Result:    9   Buttons [[/2], [9], [1->9]]
 * Result:   11   Buttons [[/2], [9], [oct]]
 * Result:    0   Buttons [[/2], [9], [bksp]]
 * Result:    0   Buttons [[/2], [*9]]
 * Result:    9   Buttons [[/2], [*9], [9]]
 * Result:    0   Buttons [[/2], [*9], [*9]]
 * Result:    0   Buttons [[/2], [*9], [/2]]
 * Result:    0   Buttons [[/2], [*9], [1->9]]
 * Result:    0   Buttons [[/2], [*9], [oct]]
 * Result:    0   Buttons [[/2], [*9], [bksp]]
 * Result:    0   Buttons [[/2], [/2]]
 * Result:    9   Buttons [[/2], [/2], [9]]
 * Result:    0   Buttons [[/2], [/2], [*9]]
 * Result:    0   Buttons [[/2], [/2], [/2]]
 * Result:    0   Buttons [[/2], [/2], [1->9]]
 * Result:    0   Buttons [[/2], [/2], [oct]]
 * Result:    0   Buttons [[/2], [/2], [bksp]]
 * Result:    0   Buttons [[/2], [1->9]]
 * Result:    9   Buttons [[/2], [1->9], [9]]
 * Result:    0   Buttons [[/2], [1->9], [*9]]
 * Result:    0   Buttons [[/2], [1->9], [/2]]
 * Result:    0   Buttons [[/2], [1->9], [1->9]]
 * Result:    0   Buttons [[/2], [1->9], [oct]]
 * Result:    0   Buttons [[/2], [1->9], [bksp]]
 * Result:    0   Buttons [[/2], [oct]]
 * Result:    9   Buttons [[/2], [oct], [9]]
 * Result:    0   Buttons [[/2], [oct], [*9]]
 * Result:    0   Buttons [[/2], [oct], [/2]]
 * Result:    0   Buttons [[/2], [oct], [1->9]]
 * Result:    0   Buttons [[/2], [oct], [oct]]
 * Result:    0   Buttons [[/2], [oct], [bksp]]
 * Result:    0   Buttons [[/2], [bksp]]
 * Result:    9   Buttons [[/2], [bksp], [9]]
 * Result:    0   Buttons [[/2], [bksp], [*9]]
 * Result:    0   Buttons [[/2], [bksp], [/2]]
 * Result:    0   Buttons [[/2], [bksp], [1->9]]
 * Result:    0   Buttons [[/2], [bksp], [oct]]
 * Result:    0   Buttons [[/2], [bksp], [bksp]]
 * Result:    0   Buttons [[1->9]]
 * Result:    9   Buttons [[1->9], [9]]
 * Result:   99   Buttons [[1->9], [9], [9]]
 * Result:   81   Buttons [[1->9], [9], [*9]]
 * Result:    4   Buttons [[1->9], [9], [/2]]
 * Result:    9   Buttons [[1->9], [9], [1->9]]
 * Result:   11   Buttons [[1->9], [9], [oct]]
 * Result:    0   Buttons [[1->9], [9], [bksp]]
 * Result:    0   Buttons [[1->9], [*9]]
 * Result:    9   Buttons [[1->9], [*9], [9]]
 * Result:    0   Buttons [[1->9], [*9], [*9]]
 * Result:    0   Buttons [[1->9], [*9], [/2]]
 * Result:    0   Buttons [[1->9], [*9], [1->9]]
 * Result:    0   Buttons [[1->9], [*9], [oct]]
 * Result:    0   Buttons [[1->9], [*9], [bksp]]
 * Result:    0   Buttons [[1->9], [/2]]
 * Result:    9   Buttons [[1->9], [/2], [9]]
 * Result:    0   Buttons [[1->9], [/2], [*9]]
 * Result:    0   Buttons [[1->9], [/2], [/2]]
 * Result:    0   Buttons [[1->9], [/2], [1->9]]
 * Result:    0   Buttons [[1->9], [/2], [oct]]
 * Result:    0   Buttons [[1->9], [/2], [bksp]]
 * Result:    0   Buttons [[1->9], [1->9]]
 * Result:    9   Buttons [[1->9], [1->9], [9]]
 * Result:    0   Buttons [[1->9], [1->9], [*9]]
 * Result:    0   Buttons [[1->9], [1->9], [/2]]
 * Result:    0   Buttons [[1->9], [1->9], [1->9]]
 * Result:    0   Buttons [[1->9], [1->9], [oct]]
 * Result:    0   Buttons [[1->9], [1->9], [bksp]]
 * Result:    0   Buttons [[1->9], [oct]]
 * Result:    9   Buttons [[1->9], [oct], [9]]
 * Result:    0   Buttons [[1->9], [oct], [*9]]
 * Result:    0   Buttons [[1->9], [oct], [/2]]
 * Result:    0   Buttons [[1->9], [oct], [1->9]]
 * Result:    0   Buttons [[1->9], [oct], [oct]]
 * Result:    0   Buttons [[1->9], [oct], [bksp]]
 * Result:    0   Buttons [[1->9], [bksp]]
 * Result:    9   Buttons [[1->9], [bksp], [9]]
 * Result:    0   Buttons [[1->9], [bksp], [*9]]
 * Result:    0   Buttons [[1->9], [bksp], [/2]]
 * Result:    0   Buttons [[1->9], [bksp], [1->9]]
 * Result:    0   Buttons [[1->9], [bksp], [oct]]
 * Result:    0   Buttons [[1->9], [bksp], [bksp]]
 * Result:    0   Buttons [[oct]]
 * Result:    9   Buttons [[oct], [9]]
 * Result:   99   Buttons [[oct], [9], [9]]
 * Result:   81   Buttons [[oct], [9], [*9]]
 * Result:    4   Buttons [[oct], [9], [/2]]
 * Result:    9   Buttons [[oct], [9], [1->9]]
 * Result:   11   Buttons [[oct], [9], [oct]]
 * Result:    0   Buttons [[oct], [9], [bksp]]
 * Result:    0   Buttons [[oct], [*9]]
 * Result:    9   Buttons [[oct], [*9], [9]]
 * Result:    0   Buttons [[oct], [*9], [*9]]
 * Result:    0   Buttons [[oct], [*9], [/2]]
 * Result:    0   Buttons [[oct], [*9], [1->9]]
 * Result:    0   Buttons [[oct], [*9], [oct]]
 * Result:    0   Buttons [[oct], [*9], [bksp]]
 * Result:    0   Buttons [[oct], [/2]]
 * Result:    9   Buttons [[oct], [/2], [9]]
 * Result:    0   Buttons [[oct], [/2], [*9]]
 * Result:    0   Buttons [[oct], [/2], [/2]]
 * Result:    0   Buttons [[oct], [/2], [1->9]]
 * Result:    0   Buttons [[oct], [/2], [oct]]
 * Result:    0   Buttons [[oct], [/2], [bksp]]
 * Result:    0   Buttons [[oct], [1->9]]
 * Result:    9   Buttons [[oct], [1->9], [9]]
 * Result:    0   Buttons [[oct], [1->9], [*9]]
 * Result:    0   Buttons [[oct], [1->9], [/2]]
 * Result:    0   Buttons [[oct], [1->9], [1->9]]
 * Result:    0   Buttons [[oct], [1->9], [oct]]
 * Result:    0   Buttons [[oct], [1->9], [bksp]]
 * Result:    0   Buttons [[oct], [oct]]
 * Result:    9   Buttons [[oct], [oct], [9]]
 * Result:    0   Buttons [[oct], [oct], [*9]]
 * Result:    0   Buttons [[oct], [oct], [/2]]
 * Result:    0   Buttons [[oct], [oct], [1->9]]
 * Result:    0   Buttons [[oct], [oct], [oct]]
 * Result:    0   Buttons [[oct], [oct], [bksp]]
 * Result:    0   Buttons [[oct], [bksp]]
 * Result:    9   Buttons [[oct], [bksp], [9]]
 * Result:    0   Buttons [[oct], [bksp], [*9]]
 * Result:    0   Buttons [[oct], [bksp], [/2]]
 * Result:    0   Buttons [[oct], [bksp], [1->9]]
 * Result:    0   Buttons [[oct], [bksp], [oct]]
 * Result:    0   Buttons [[oct], [bksp], [bksp]]
 * Result:    0   Buttons [[bksp]]
 * Result:    9   Buttons [[bksp], [9]]
 * Result:   99   Buttons [[bksp], [9], [9]]
 * Result:   81   Buttons [[bksp], [9], [*9]]
 * Result:    4   Buttons [[bksp], [9], [/2]]
 * Result:    9   Buttons [[bksp], [9], [1->9]]
 * Result:   11   Buttons [[bksp], [9], [oct]]
 * Result:    0   Buttons [[bksp], [9], [bksp]]
 * Result:    0   Buttons [[bksp], [*9]]
 * Result:    9   Buttons [[bksp], [*9], [9]]
 * Result:    0   Buttons [[bksp], [*9], [*9]]
 * Result:    0   Buttons [[bksp], [*9], [/2]]
 * Result:    0   Buttons [[bksp], [*9], [1->9]]
 * Result:    0   Buttons [[bksp], [*9], [oct]]
 * Result:    0   Buttons [[bksp], [*9], [bksp]]
 * Result:    0   Buttons [[bksp], [/2]]
 * Result:    9   Buttons [[bksp], [/2], [9]]
 * Result:    0   Buttons [[bksp], [/2], [*9]]
 * Result:    0   Buttons [[bksp], [/2], [/2]]
 * Result:    0   Buttons [[bksp], [/2], [1->9]]
 * Result:    0   Buttons [[bksp], [/2], [oct]]
 * Result:    0   Buttons [[bksp], [/2], [bksp]]
 * Result:    0   Buttons [[bksp], [1->9]]
 * Result:    9   Buttons [[bksp], [1->9], [9]]
 * Result:    0   Buttons [[bksp], [1->9], [*9]]
 * Result:    0   Buttons [[bksp], [1->9], [/2]]
 * Result:    0   Buttons [[bksp], [1->9], [1->9]]
 * Result:    0   Buttons [[bksp], [1->9], [oct]]
 * Result:    0   Buttons [[bksp], [1->9], [bksp]]
 * Result:    0   Buttons [[bksp], [oct]]
 * Result:    9   Buttons [[bksp], [oct], [9]]
 * Result:    0   Buttons [[bksp], [oct], [*9]]
 * Result:    0   Buttons [[bksp], [oct], [/2]]
 * Result:    0   Buttons [[bksp], [oct], [1->9]]
 * Result:    0   Buttons [[bksp], [oct], [oct]]
 * Result:    0   Buttons [[bksp], [oct], [bksp]]
 * Result:    0   Buttons [[bksp], [bksp]]
 * Result:    9   Buttons [[bksp], [bksp], [9]]
 * Result:    0   Buttons [[bksp], [bksp], [*9]]
 * Result:    0   Buttons [[bksp], [bksp], [/2]]
 * Result:    0   Buttons [[bksp], [bksp], [1->9]]
 * Result:    0   Buttons [[bksp], [bksp], [oct]]
 * Result:    0   Buttons [[bksp], [bksp], [bksp]]
 * 
 * 
 * Result Part 1 4268
 * Result Part 2 0
 */

