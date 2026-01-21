package com.ttta.utils;

import com.ttta.core.Board;
import com.ttta.core.Console;
import com.ttta.core.Constants;


public class BoardRenderer {

    private static final String BOX_TOP_LEFT        = Console.Color.Fore.BRIGHT_WHITE + "┌" + Console.Color.Style.RESET;
    private static final String BOX_TOP_RIGHT       = Console.Color.Fore.BRIGHT_WHITE + "┐" + Console.Color.Style.RESET;
    private static final String BOX_BOTTOM_LEFT     = Console.Color.Fore.BRIGHT_WHITE + "└" + Console.Color.Style.RESET;
    private static final String BOX_BOTTOM_RIGHT    = Console.Color.Fore.BRIGHT_WHITE + "┘" + Console.Color.Style.RESET;

    private static final String BOX_VERTICAL        = Console.Color.Fore.BRIGHT_WHITE + "│" + Console.Color.Style.RESET;
    private static final String BOX_HORIZONTAL      = Console.Color.Fore.BRIGHT_WHITE + "─" + Console.Color.Style.RESET;

    private static final String BOX_LEFT_JUNCTION   = Console.Color.Fore.BRIGHT_WHITE + "├" + Console.Color.Style.RESET;
    private static final String BOX_RIGHT_JUNCTION  = Console.Color.Fore.BRIGHT_WHITE + "┤" + Console.Color.Style.RESET;
    private static final String BOX_TOP_JUNCTION    = Console.Color.Fore.BRIGHT_WHITE + "┬" + Console.Color.Style.RESET;
    private static final String BOX_BOTTOM_JUNCTION = Console.Color.Fore.BRIGHT_WHITE + "┴" + Console.Color.Style.RESET;
    private static final String BOX_CENTER_JUNCTION = Console.Color.Fore.BRIGHT_WHITE + "┼" + Console.Color.Style.RESET;

    private static final String BORDER_TOP = renderTop();
    private static final String BORDER_BOTTOM = renderBottom();
    private static final String BORDER_BRANCH = renderBranch();


    public static String render(Board board) {
        StringBuilder sb = new StringBuilder();

        sb.append(BORDER_TOP).append('\n');

        for (int row = 0; row < Constants.BOARD_SIZE; row++) {
            sb.append(renderRow(board, row));

            if (row < Constants.BOARD_SIZE - 1) {
                sb.append('\n')
                  .append(BORDER_BRANCH)
                  .append('\n');
            }
        }

        sb.append('\n').append(BORDER_BOTTOM);
        return sb.toString();
    }

    private static String renderRow(Board board, int row) {
        StringBuilder sb = new StringBuilder();
        sb.append(BOX_VERTICAL);

        for (int col = 0; col < Constants.BOARD_SIZE; col++) {
            int index = row * Constants.BOARD_SIZE + col;
            sb.append(renderCell(board.getCellAt(index), index))
              .append(BOX_VERTICAL);
        }

        return sb.toString();
    }

    private static String renderTop() {
        return renderBorder(BOX_TOP_LEFT, BOX_TOP_JUNCTION, BOX_TOP_RIGHT);
    }

    private static String renderBottom() {
        return renderBorder(BOX_BOTTOM_LEFT, BOX_BOTTOM_JUNCTION, BOX_BOTTOM_RIGHT);
    }

    private static String renderBranch() {
        return renderBorder(BOX_LEFT_JUNCTION, BOX_CENTER_JUNCTION, BOX_RIGHT_JUNCTION);
    }

    private static String renderBorder(String left, String middle, String right) {
        StringBuilder sb = new StringBuilder();
        sb.append(left);

        for (int i = 0; i < Constants.BOARD_SIZE; i++) {
            sb.append(BOX_HORIZONTAL.repeat(Constants.BOARD_SIZE));
            if (i < Constants.BOARD_SIZE - 1)
                sb.append(middle);
        }

        sb.append(right);
        return sb.toString();
    }

    private static String renderCell(char c, Integer index) {
        int left  = (Constants.BOARD_SIZE - 1) / 2;
        int right = Constants.BOARD_SIZE - 1 - left;

        String cellColor;

        switch (Character.toLowerCase(c)) {
            case Constants.FIRST_PLAYER:
                cellColor = Console.Color.Fore.RED;
                break;
            
            case Constants.SECOND_PLAYER:
                cellColor = Console.Color.Fore.BLUE;
                break;
        
            default:
                cellColor = Console.Color.Fore.BRIGHT_BLACK;
                break;
        }

        return cellColor + " ".repeat(left)
            + ((c == Constants.Game.EMPTY_CODE) ? index + 1 : String.valueOf(Character.toUpperCase(c)))
            + " ".repeat(right) + Console.Color.Style.RESET;
    }
}
