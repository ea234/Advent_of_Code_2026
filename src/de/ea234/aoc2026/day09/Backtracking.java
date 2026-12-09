package de.ea234.aoc2026.day09;

import java.util.ArrayList;
import java.util.List;

public class Backtracking {

    public static void main(String[] args) {

        String[] elements = { "CHAR_NO_MAP", "CHAR_NO_TRACE", "CHAR_OBSTRUCTION", "CHAR_TRACE_VERTICAL","CHAR_TRACE_HORIZONTAL","CHAR_TRACE_ABOVE_AND_RIGHT","CHAR_TRACE_ABOVE_AND_LEFT","CHAR_TRACE_BELOW_AND_RIGHT","CHAR_TRACE_BELOW_AND_LEFT"};

        List<List<String>> results = new ArrayList<>();

        backtrack(elements, 0, new ArrayList<>(), results);

        for (List<String> result : results) {
            System.out.println(result);
        }

        System.out.println("Anzahl: " + results.size());
    }

    static void backtrack(
            String[] elements,
            int start,
            List<String> current,
            List<List<String>> results) {

        if (current.size() == 4) {
            results.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < elements.length; i++) {

            current.add(elements[i]);

            backtrack(elements, i + 1, current, results);

            current.remove(current.size() - 1);
        }
    }
}