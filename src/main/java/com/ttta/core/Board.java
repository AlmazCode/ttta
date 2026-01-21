package com.ttta.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Board {
    private char[] cells = new char[Constants.BOARD_SIZE * Constants.BOARD_SIZE];
    private List<Integer[]> wins;

    public Board() {
        Arrays.fill(cells, 'e');
        wins = generateWinConditions();
    }

    private List<Integer[]> generateWinConditions() {
        List<Integer[]> winConditions = new ArrayList<>();
        int n = Constants.BOARD_SIZE;

        for (int row = 0; row < n; row++) {
            Integer[] line = new Integer[n];
            for (int col = 0; col < n; col++) {
                line[col] = row * n + col;
            }
            winConditions.add(line);
        }

        for (int col = 0; col < n; col++) {
            Integer[] line = new Integer[n];
            for (int row = 0; row < n; row++) {
                line[row] = row * n + col;
            }
            winConditions.add(line);
        }

        Integer[] mainDiag = new Integer[n];
        for (int i = 0; i < n; i++) {
            mainDiag[i] = i * n + i;
        }
        winConditions.add(mainDiag);

        Integer[] antiDiag = new Integer[n];
        for (int i = 0; i < n; i++) {
            antiDiag[i] = i * n + (n - 1 - i);
        }
        winConditions.add(antiDiag);

        return winConditions;
    }

    public char updateCell(Integer cell, char player) {
        int idx = cell - 1;
        
        if (idx < 0 || idx >= cells.length)
            return Constants.Game.ERROR_CODE;

        else if (cells[idx] == 'e')
            cells[idx] = player;
        else
            return Constants.Game.ERROR_CODE;

        return checkWinner();
    }

    public char getCellAt(Integer idx) {
        return cells[idx];
    }

    private char checkWinner() {
        for (Integer[] w : wins) {
            if (cells[w[0]] != 'e') {
                boolean allSame = true;
                for (int i = 1; i < w.length; i++) {
                    if (cells[w[i]] != cells[w[0]]) {
                        allSame = false;
                        break;
                    }
                }
                if (allSame) {
                    return cells[w[0]];
                }
            }
        }

        for (char c : cells) {
            if (c == 'e') {
                return Constants.Game.NULL_CODE;
            }
        }

        return Constants.Game.DRAW_CODE;
    }
}