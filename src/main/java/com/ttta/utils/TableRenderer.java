package com.ttta.utils;

import java.util.List;
import java.util.Map;

public class TableRenderer {
    
    private static final String VERTICAL_SEPARATOR      = "│";
    private static final String HORIZONTAL_SEPARATOR    = "─";
    private static final String INTERSECTION            = "┼";
    
    public static void renderTable(List<String> headers, List<List<String>> rows, List<Integer> columnWidths) {
        printRow(headers, columnWidths, true);
        
        printSeparator(columnWidths);
        
        for (List<String> row : rows) {
            printRow(row, columnWidths, false);
        }
    }
    
    public static void renderLeaderboard(List<Map.Entry<String, Integer>> data, Integer startIndex) {
        List<String> headers = List.of("#", "Player", "ELO");
        List<Integer> columnWidths = List.of(4, 20, 5);
        List<List<String>> rows = new java.util.ArrayList<>();
        
        Integer pi = startIndex;
        for (Map.Entry<String, Integer> e : data) {
            rows.add(List.of(
                pi.toString(),
                e.getKey(),
                e.getValue().toString()
            ));
            pi++;
        }
        
        renderTable(headers, rows, columnWidths);
    }
    
    public static void renderPagination(Integer currentPage, Integer totalPages) {
        System.out.println(
            String.format("\n[%d/%d]", currentPage, totalPages)
        );
    }

    private static void printRow(List<String> cells, List<Integer> columnWidths, boolean isHeader) {
        StringBuilder row = new StringBuilder(" ");
        
        for (int i = 0; i < cells.size(); i++) {
            String cell = cells.get(i);
            int width = columnWidths.get(i);
            
            if (isHeader) {
                row.append(String.format("%-" + width + "s", cell));
            } else {
                row.append(String.format("%-" + width + "s", cell));
            }
            
            if (i < cells.size() - 1) {
                row.append(" ").append(VERTICAL_SEPARATOR).append(" ");
            }
        }
        
        System.out.println(row);
    }
    
    private static void printSeparator(List<Integer> columnWidths) {
        StringBuilder separator = new StringBuilder();
        
        for (int i = 0; i < columnWidths.size(); i++) {
            separator.append(HORIZONTAL_SEPARATOR.repeat(columnWidths.get(i) + 2));
            
            if (i < columnWidths.size() - 1) {
                separator.append(INTERSECTION);
            }
        }
        
        System.out.println(separator);
    }
}

