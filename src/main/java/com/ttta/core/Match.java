package com.ttta.core;

import com.ttta.entity.PlayerData;
import com.ttta.utils.BoardRenderer;


public class Match {
    
    private Board board;
    
    public PlayerData player1   = null;
    public PlayerData player2   = null;
    public PlayerData winner    = null;
    public PlayerData loser     = null;
    public Integer moves        = 0;

    public Match(PlayerData player1, PlayerData player2) {
        this.board = new Board();
        this.player1 = player1;
        this.player2 = player2;
    }

    public void startGame() throws InterruptedException {        

        char playerToMove = Constants.FIRST_PLAYER;

        while (true) {
            Console.clear();
            System.out.println(BoardRenderer.render(board));
            System.out.println(
                Console.Color.Style.ITALIC +
                "Choose the cell you want to go to (1-" + Constants.BOARD_SIZE*Constants.BOARD_SIZE + ")." +
                Console.Color.Style.RESET
            );



            Integer playerChoice = Console.getUserInput(
                "[" + (playerToMove == Constants.FIRST_PLAYER ? player1.login : player2.login) + "] " +
                "[" + Character.toUpperCase(playerToMove) + "] >>> ",
                                                    Integer.class);
            
            if (playerChoice == null) {
                System.out.println(Console.Color.Fore.RED + "Incorrect choice!" + Console.Color.Style.RESET);
                Thread.sleep(2000);
                continue;
            }

            char res = board.updateCell(playerChoice, playerToMove);

            if (res == Constants.Game.ERROR_CODE) {
                System.out.println(Console.Color.Fore.RED + "Incorrect choice!" + Console.Color.Style.RESET);
                Thread.sleep(2000);
            } else if (res == Constants.Game.DRAW_CODE) {
                System.out.println(Console.Color.Fore.GREEN + "Draw!" + Console.Color.Style.RESET);
                return;
            } else if (res == Constants.Game.NULL_CODE) {
                if (playerToMove == Constants.FIRST_PLAYER)
                    playerToMove = Constants.SECOND_PLAYER;
                else
                    playerToMove = Constants.FIRST_PLAYER;
                moves ++;
            } else {
                Console.clear();
                System.out.println(BoardRenderer.render(board));

                if (res == Constants.FIRST_PLAYER) {
                    winner = player1;
                    loser = player2;
                    System.out.println(
                        Console.Color.Fore.RED + 
                        Character.toUpperCase(Constants.FIRST_PLAYER) + 
                        " wins!" +
                        Console.Color.Style.RESET
                    );
                } else if (res == Constants.SECOND_PLAYER) {
                    winner = player2;
                    loser = player1;
                    System.out.println(
                        Console.Color.Fore.BLUE + 
                        Character.toUpperCase(Constants.SECOND_PLAYER) + 
                        " wins!" +
                        Console.Color.Style.RESET
                    );
                }
                                
                return;
            }
        }
    }

}
