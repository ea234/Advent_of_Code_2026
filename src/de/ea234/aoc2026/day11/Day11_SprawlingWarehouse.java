package de.ea234.aoc2026.day11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * <pre>
 * 
 * --- Day 11: Sprawling Warehouse ---
 * https://adventofcode.com/2026/day/11
 * 
 * 
 * 
 * calculate 01 ------------------------------------------------------------
 * 
 * Instruction List
 * Nr    0  Type PLUS    ACC = ACC VAL - Op-Value              110 
 * Nr    1  Type MINUS   ACC = ACC VAL - Op-Value                5 
 * Nr    2  Type MINUS   ACC = ACC VAL - Op-Value                5  IF  LESS_THAN                   105
 * Nr    3  Type MINUS   ACC = ACC VAL - Op-Value                5  IF  GREATER_THAN                105
 * Nr    4  Type MINUS   ACC = ACC VAL - Op-Value                5  IF  LESS_THAN                   110
 * Nr    5  Type MINUS   ACC = ACC VAL - Op-Value                5  IF  GREATER_THAN                 99
 * 
 * Instruction    0 - Accumulator Value                0 +              110 =              110 
 * Instruction    1 - Accumulator Value              110 -                5 =              105    acc = acc - val 
 * Instruction    2 - Accumulator Value              105 - IF ACC <              105 - 
 * Instruction    3 - Accumulator Value              105 - IF ACC >              105 - 
 * Instruction    4 - Accumulator Value              105 -                5 =              100    acc = acc - val 
 * Instruction    5 - Accumulator Value              100 -                5 =               95    acc = acc - val 
 * 
 * Result Part 1 95
 * 
 * 
 * calculate 01 ------------------------------------------------------------
 * 
 * Instruction List
 * Nr    0  Type PLUS    ACC = VAL ACC - Op-Value              110 
 * Nr    1  Type MINUS   ACC = VAL ACC - Op-Value              220 
 * 
 * Instruction    0 - Accumulator Value                0 +              110 =              110 
 * Instruction    1 - Accumulator Value              220 -              110 =              110    acc = val - acc
 * 
 * Result Part 1 110
 * 
 * 
 * calculate 01 ------------------------------------------------------------
 * 
 * Instruction List
 * Nr    0  Type PLUS    ACC = ACC VAL - Op-Value               48  IF  LESS_THAN                   460
 * Nr    1  Type MINUS   ACC = VAL ACC - Op-Value             1538 
 * Nr    2  Type MINUS   ACC = VAL ACC - Op-Value             2109  IF  GREATER_THAN               1055
 * Nr    3  Type PLUS    ACC = ACC VAL - Op-Value              513 
 * Nr    4  Type PLUS    ACC = ACC VAL - Op-Value               -8  IF  GREATER_THAN               1554
 * Nr    5  Type MINUS   ACC = VAL ACC - Op-Value             3937 
 * Nr    6  Type MINUS   ACC = VAL ACC - Op-Value             4773  IF  GREATER_THAN               2385
 * Nr    7  Type PLUS    ACC = ACC VAL - Op-Value                1  IF  GREATER_THAN               2380
 * Nr    8  Type MINUS   ACC = VAL ACC - Op-Value             4765  IF  LESS_THAN                  2382
 * Nr    9  Type PLUS    ACC = ACC VAL - Op-Value               -1  IF  LESS_THAN                  2384
 * Nr   10  Type MINUS   ACC = VAL ACC - Op-Value             4769  IF  LESS_THAN                  2385
 * Nr   11  Type PLUS    ACC = ACC VAL - Op-Value             -359 
 * 
 * Instruction    0 - Accumulator Value             2026 - IF ACC <              460 - 
 * Instruction    1 - Accumulator Value             1538 -             2026 =             -488    acc = val - acc
 * Instruction    2 - Accumulator Value             -488 - IF ACC >             1055 - 
 * Instruction    3 - Accumulator Value             -488 +              513 =               25 
 * Instruction    4 - Accumulator Value               25 - IF ACC >             1554 - 
 * Instruction    5 - Accumulator Value             3937 -               25 =             3912    acc = val - acc
 * Instruction    6 - Accumulator Value             4773 -             3912 =              861    acc = val - acc
 * Instruction    7 - Accumulator Value              861 - IF ACC >             2380 - 
 * Instruction    8 - Accumulator Value             4765 -              861 =             3904    acc = val - acc
 * Instruction    9 - Accumulator Value             3904 - IF ACC <             2384 - 
 * Instruction   10 - Accumulator Value             3904 - IF ACC <             2385 - 
 * Instruction   11 - Accumulator Value             3904 +             -359 =             3545 
 * 
 * Result Part 1 3545
 * 
 * 
 * </pre>
 */
public class Day11_SprawlingWarehouse
{
  public static void main( String[] args )
  {
    var test_input = new ArrayList< String >();

    test_input.add( "acc = acc + 110" );
    test_input.add( "acc = acc -   5" );
    test_input.add( "acc = acc -   5 if acc < 105" );
    test_input.add( "acc = acc -   5 if acc > 105" );
    test_input.add( "acc = acc -   5 if acc < 110" );
    test_input.add( "acc = acc -   5 if acc >  99" );

    calculate01( test_input, 0, true );

    test_input.clear();

    test_input.add( "acc = 110 + acc" );
    test_input.add( "acc = 220 - acc" );

    calculate01( test_input, 0, true );

    test_input.clear();

    test_input.add( "acc = acc + 48 if acc < 460" );
    test_input.add( "acc = 1538 - acc" );
    test_input.add( "acc = 2109 - acc if acc > 1055" );
    test_input.add( "acc = acc + 513" );
    test_input.add( "acc = acc + -8 if acc > 1554" );
    test_input.add( "acc = 3937 - acc" );
    test_input.add( "acc = 4773 - acc if acc > 2385" );
    test_input.add( "acc = acc + 1 if acc > 2380" );
    test_input.add( "acc = 4765 - acc if acc < 2382" );
    test_input.add( "acc = acc + -1 if acc < 2384" );
    test_input.add( "acc = 4769 - acc if acc < 2385" );
    test_input.add( "acc = acc + -359" );

    calculate01( test_input, 2026, true );

    test_input.clear();

    //calculate01( getListProd(), 2026, false );

    System.exit( 0 );
  }

  private static void calculate01( List< String > pList, long pAccumulatorStartValue, boolean pKnzDebug )
  {
    if ( pKnzDebug )
    {
      wl( "" );
      wl( "calculate 01 ------------------------------------------------------------" );
    }

    /*
     * *******************************************************************************************************
     * Get all instructions from the input list 
     * *******************************************************************************************************
     */

    var list_instructions = new ArrayList< Instruction >();

    int max_index = 0;

    for ( String cur_input : pList )
    {
      if ( !cur_input.isBlank() )
      {
        list_instructions.add( new Instruction( max_index, cur_input ) );

        max_index++;
      }
    }

    if ( pKnzDebug )
    {
      wl( "" );
      wl( "Instruction List" );

      for ( Instruction cur_inst : list_instructions )
      {
        wl( cur_inst.toString() );
      }

      wl( "" );
    }

    /*
     * *******************************************************************************************************
     * calc  
     * *******************************************************************************************************
     */

    long cur_accumulator = pAccumulatorStartValue;

    for ( Instruction cur_inst : list_instructions )
    {
      cur_accumulator = cur_inst.doCalc( cur_accumulator, pKnzDebug );
    }

    wl( "" );
    wl( "Result Part 1 " + cur_accumulator );
    wl( "" );
  }

  private static List< String > getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2026__day11_input.txt";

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

  private enum TYPE_COMPARE   {  NO_IF, LESS_THAN, GREATER_THAN };

  private enum TYPE_OPERAND   { UNKNOWN, ACC, VAL               };

  private enum TYPE_OPERATION {  UNKNOWN, PLUS, MINUS           };

  private static class Instruction
  {
    private int            m_instruction_nr = 0;

    private TYPE_COMPARE   m_type_compare   = TYPE_COMPARE.NO_IF;

    private TYPE_OPERATION m_type_operation = TYPE_OPERATION.UNKNOWN;

    private TYPE_OPERAND   m_type_op_1      = TYPE_OPERAND.UNKNOWN;

    private TYPE_OPERAND   m_type_op_2      = TYPE_OPERAND.UNKNOWN;

    private long           m_op_value       = 0;

    private long           m_cmp_value      = 0;

    public Instruction( int pInstructionNr, String pInput )
    {
      m_instruction_nr = pInstructionNr;

      /*
       * I could have used a regular expression, generated by chatgpt. 
       * But where is the fun in that?
       */

      /*
       * Get the index of the "equal" char.
       */
      int index_eq = pInput.indexOf( '=' );

      /*
       * Get the index of the operation char.
       * First try '+', if thats not present, try '-'
       */
      int index_op = pInput.indexOf( " + " );

      if ( index_op > 0 )
      {
        m_type_operation = TYPE_OPERATION.PLUS;
      }
      else
      {
        index_op = pInput.indexOf( " - " );

        if ( index_op > 0 )
        {
          m_type_operation = TYPE_OPERATION.MINUS;
        }
      }

      /*
       * Check for an "if"
       */
      int index_if = pInput.indexOf( "if" );

      /*
       * Find the index of the word 'acc', after the "equal" character
       */
      int index_acc = pInput.indexOf( "acc", index_eq );

      String op_value_str = "";

      if ( index_acc < index_op )
      {
        m_type_op_1 = TYPE_OPERAND.ACC;

        m_type_op_2 = TYPE_OPERAND.VAL;

        if ( index_if == -1 )
        {
          /*
           * If the instruction has no 'if' statement, the 
           * Instruction value is from the index of the opperand 
           * to the end of the string 
           */
          op_value_str = pInput.substring( index_op + 3 ).trim();
        }
        else
        {
          /*
           * If there is an 'if' statement, the instruction value
           * is betwen the opperator and the 'if' string. 
           */
          op_value_str = pInput.substring( index_op + 3, index_if ).trim();
        }
      }
      else
      {
        m_type_op_1 = TYPE_OPERAND.VAL;

        m_type_op_2 = TYPE_OPERAND.ACC;

        /*
         * The instruction value is between '=' and '+' (or '-')
         */
        op_value_str = pInput.substring( index_eq + 1, index_op ).trim();
      }

      m_op_value = Long.valueOf( op_value_str );

      /*
       * IF
       */

      if ( index_if > 0 )
      {
        int index_cmp_type = pInput.indexOf( '<' );

        if ( index_cmp_type > 0 )
        {
          m_type_compare = TYPE_COMPARE.LESS_THAN;
        }
        else
        {
          index_cmp_type = pInput.indexOf( '>' );

          if ( index_op > 0 )
          {
            m_type_compare = TYPE_COMPARE.GREATER_THAN;
          }
        }

        m_cmp_value = Long.valueOf( pInput.substring( index_cmp_type + 1 ).trim() );
      }
    }

    public long doCalc( long pAccumulatorValue, boolean pKnzDebug )
    {
      if ( m_type_compare == TYPE_COMPARE.GREATER_THAN )
      {
        if ( pAccumulatorValue <= m_cmp_value )
        {
          if ( pKnzDebug )
          {
            wl( String.format( "Instruction %4d - Accumulator Value %16d - IF ACC > %16d - ", m_instruction_nr, pAccumulatorValue, m_cmp_value ) );
          }

          return pAccumulatorValue;
        }
      }

      if ( m_type_compare == TYPE_COMPARE.LESS_THAN )
      {
        if ( pAccumulatorValue >= m_cmp_value )
        {
          if ( pKnzDebug )
          {
            wl( String.format( "Instruction %4d - Accumulator Value %16d - IF ACC < %16d - ", m_instruction_nr, pAccumulatorValue, m_cmp_value ) );
          }

          return pAccumulatorValue;
        }
      }

      if ( m_type_operation == TYPE_OPERATION.PLUS )
      {
        /*
         * Plus Order of operation is not significant.
         * Just add the op-value to the accumulator value
         */

        if ( pKnzDebug )
        {
          wl( String.format( "Instruction %4d - Accumulator Value %16d + %16d = %16d ", m_instruction_nr, pAccumulatorValue, m_op_value, ( pAccumulatorValue + m_op_value ) ) );
        }

        return pAccumulatorValue + m_op_value;
      }

      /*
       * Type Minus
       */

      if ( m_type_op_1 == TYPE_OPERAND.VAL )
      {
        if ( pKnzDebug )
        {
          wl( String.format( "Instruction %4d - Accumulator Value %16d - %16d = %16d    acc = val - acc", m_instruction_nr, m_op_value, pAccumulatorValue, ( m_op_value - pAccumulatorValue ) ) );
        }

        return m_op_value - pAccumulatorValue;
      }

      if ( pKnzDebug )
      {
        wl( String.format( "Instruction %4d - Accumulator Value %16d - %16d = %16d    acc = acc - val ", m_instruction_nr, pAccumulatorValue, m_op_value, ( pAccumulatorValue - m_op_value ) ) );
      }

      return pAccumulatorValue - m_op_value;
    }

    public String toString()
    {
      String str_if = "";

      if ( m_type_compare != TYPE_COMPARE.NO_IF )
      {
        str_if = String.format( " IF  %-14s %16d", m_type_compare, m_cmp_value );
      }

      return String.format( "Nr %4d  Type %-6s  ACC = %s %s - Op-Value %16d %s", m_instruction_nr, m_type_operation, m_type_op_1, m_type_op_2, m_op_value, str_if );
    }
  }
}
