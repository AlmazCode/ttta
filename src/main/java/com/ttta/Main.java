package com.ttta;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.ttta.core.Console;
import com.ttta.core.Constants;
import com.ttta.core.DataBase;
import com.ttta.core.Match;
import com.ttta.entity.PlayerData;
import com.ttta.enums.RenderLayer;
import com.ttta.utils.StringUtils;
import com.ttta.utils.TableRenderer;


public class Main {
    public static void main(String[] args) throws Exception {

        DataBase db = new DataBase();

        Boolean exitChosen = false;
        RenderLayer renderLayer = RenderLayer.Menu;

        PlayerData player1 = null;
        PlayerData player2 = null;

        while (!exitChosen) {
            
            //#region Menu
            if (renderLayer == RenderLayer.Menu) {
                printMenu();
                Integer choice = Console.getUserInput(">>> ", Integer.class);

                switch (choice) {

                    // auth selected
                    case 1:
                        renderLayer = RenderLayer.AuthMenu;
                        break;
                    // leaderboard selected
                    case 2:
                        renderLayer = RenderLayer.Leaderboard;
                        break;
                    // exit selected
                    case 3:
                        exitChosen = true;
                        break;
                    // otherwise, throw an error for 2 seconds
                    default:
                        System.out.println(Console.Color.Fore.RED + "Invalid choice!" + Console.Color.Style.RESET);
                        Thread.sleep(2000);
                        break;
                }
            }
            //#endregion

            //#region Auth Menu
            else if (renderLayer == RenderLayer.AuthMenu) {
                Console.clear();
                System.out.println(
                    Console.Color.Style.ITALIC +
                    "Enter `login` if you want to log in, `register` if you want to register:" +
                    Console.Color.Style.RESET);
                String player1Choice = StringUtils.formatToLowerCase(
                    Console.getUserInput("[Player 1]: >>> ", String.class));
                
                if (player1Choice.equals("register") || !player1Choice.equals("login")) {
                    Console.clear();
                    Console.printTitle("Registration [Player 1]", Console.Color.Fore.GREEN);
                    String player1Login;
                    String player1Password;

                    while (true) {
                        while (true) {
                            player1Login = Console.getUserInput("Enter login: ", String.class);

                            if (StringUtils.isValidLogin(player1Login)) {
                                break;
                            } else {
                                System.out.println(
                                    Console.Color.Fore.RED +
                                    "Incorrect login. Requirements: 3 to 16 characters long, can only contain Latin" +
                                    "letters, numbers, hyphens, and underscores, must start with a letter." +
                                    Console.Color.Style.RESET
                                );
                            }
                        }

                        while (true) {
                            player1Password = Console.getUserInput("Enter password: ", 
                                                String.class, true);

                            if (StringUtils.isValidPassword(player1Password)) {
                                break;
                            } else {
                                System.out.println(
                                    Console.Color.Fore.RED +
                                    "Incorrect password. Requirements: minimum 8 characters, must contain at least" +
                                    "one uppercase letter, one lowercase letter, one number, and one special" +
                                    "character (@#$%^&+=!*()_-.)." +
                                    Console.Color.Style.RESET
                                );
                            }
                        }

                        player1 = db.register(player1Login, player1Password);
                        if (player1 != null) {
                            break;
                        } else {
                            System.err.println(Console.Color.Fore.RED + 
                                "The login is already taken" + Console.Color.Style.RESET);
                        }
                    }
                }

                else if (player1Choice.equals("login")) {
                    Console.clear();
                    Console.printTitle("Log In [Player 1]", Console.Color.Fore.GREEN);
                    String player1Login;
                    String player1Password;

                    while (true) {
                        player1Login = Console.getUserInput("Enter login: ", String.class);
                        player1Password = Console.getUserInput("Enter password: ", 
                                            String.class, true);

                        player1 = db.login(player1Login, player1Password);
                        if (player1 != null) {
                            break;
                        } else {
                            System.err.println(Console.Color.Fore.RED + 
                                "Could not find an account with this information" + Console.Color.Style.RESET);
                        }
                    }
                }

                Console.clear();
                System.out.println(
                    Console.Color.Style.ITALIC +
                    "Enter `login` if you want to log in, `register` if you want to register:" +
                    Console.Color.Style.RESET);
                String player2Choice = StringUtils.formatToLowerCase(
                    Console.getUserInput("[Player 2]: >>> ", String.class));
                
                if (player2Choice.equals("register") || !player2Choice.equals("login")) {
                    Console.clear();
                    Console.printTitle("Registration [Player 2]", Console.Color.Fore.GREEN);
                    String player2Login;
                    String player2Password;

                    while (true) {
                        while (true) {
                            player2Login = Console.getUserInput("Enter login: ", String.class);

                            if (StringUtils.isValidLogin(player2Login)) {
                                break;
                            } else {
                                System.out.println(
                                    Console.Color.Fore.RED +
                                    "Incorrect login. Requirements: 3 to 16 characters long, can only contain Latin" +
                                    "letters, numbers, hyphens, and underscores, must start with a letter." +
                                    Console.Color.Style.RESET
                                );
                            }
                        }

                        while (true) {
                            player2Password = Console.getUserInput("Enter password: ", 
                                            String.class, true);

                            if (StringUtils.isValidPassword(player2Password)) {
                                break;
                            } else {
                                System.out.println(
                                    Console.Color.Fore.RED +
                                    "Incorrect password. Requirements: minimum 8 characters, must contain at least" +
                                    "one uppercase letter, one lowercase letter, one number, and one special" +
                                    "character (@#$%^&+=!*()_-.)." +
                                    Console.Color.Style.RESET
                                );
                            }
                        }

                        player2 = db.register(player2Login, player2Password);
                        if (player2 != null) {
                            break;
                        } else {
                            System.err.println(Console.Color.Fore.RED + 
                                "The login is already taken" + Console.Color.Style.RESET);
                        }
                    }
                }

                else if (player2Choice.equals("login")) {
                    Console.clear();
                    Console.printTitle("Log In [Player 2]", Console.Color.Fore.GREEN);
                    String player2Login;
                    String player2Password;

                    while (true) {
                        player2Login = Console.getUserInput("Enter login: ", String.class);
                        player2Password = Console.getUserInput("Enter password: ", 
                                            String.class, true);

                        player2 = db.login(player2Login, player2Password);
                        if (player2 != null) {
                            if (player2.login.equals(player1.login))
                                System.err.println(Console.Color.Fore.RED + 
                                "Another player has already logged into this account." + Console.Color.Style.RESET);
                            else
                                break;
                        } else {
                            System.err.println(Console.Color.Fore.RED + 
                                "Could not find an account with this information." + Console.Color.Style.RESET);
                        }
                    }
                }

                renderLayer = RenderLayer.Game;
            }
            //#endregion

            //#region Game
            else if (renderLayer == RenderLayer.Game) {
                while (true) {
                    Integer oldPlayer1Elo = player1.elo;
                    Integer oldPlayer2Elo = player2.elo;
                    
                    Match match = new Match(player1, player2);
                    match.startGame();
                    db.addMatch(match);

                    System.out.println(
                        '\n' + String.format(
                            "[%s] %d -> %d (%c%d)",
                            player1.login,
                            oldPlayer1Elo,
                            player1.elo,
                            (match.winner == player1 ? '+' : '\0'),
                            player1.elo - oldPlayer1Elo
                        )
                    );

                    System.out.println(
                        String.format(
                            "[%s] %d -> %d (%c%d)",
                            player2.login,
                            oldPlayer2Elo,
                            player2.elo,
                            (match.winner == player2 ? '+' : '\0'),
                            player2.elo - oldPlayer2Elo
                        ) + '\n'
                    );

                    String choice = StringUtils.formatToLowerCase(Console.getUserInput(
                        "Would you like to play again? (y/n)\n>>> ", String.class
                    ));

                    if (choice.equals("y")) {
                        continue;
                    } else {
                        player1 = null;
                        player2 = null;
                        renderLayer = RenderLayer.Menu;
                        break;
                    }
                }
            }
            //#endregion

            //#region Leaderboard
            else if (renderLayer == RenderLayer.Leaderboard) {
                Integer i = 1;
                Map<String, Integer> players = db.getLeaderboard();
                Integer numberOfPages = (int) Math.ceil((float) players.size() / Constants.Leaderboard.LB_PAGE_SIZE);

                while (true) {
                    Console.clear();
                    Console.printTitle("Leaderboard", Console.Color.Fore.GREEN);

                    List<Map.Entry<String, Integer>> slice =
                        new ArrayList<>(
                            players.entrySet())
                            .subList(Constants.Leaderboard.LB_PAGE_SIZE * (i - 1),
                            Math.min(Constants.Leaderboard.LB_PAGE_SIZE * i, players.size())
                        );

                    Integer playerIndex = (Constants.Leaderboard.LB_PAGE_SIZE * (i - 1)) + 1;
                    TableRenderer.renderLeaderboard(slice, playerIndex);
                    TableRenderer.renderPagination(i, numberOfPages);
                    System.out.println(
                        Console.Color.Style.ITALIC +
                        "1 - previous page, 2 - next, and 3 - exit" +
                        Console.Color.Style.RESET
                    );

                    Integer choice = Console.getUserInput(
                        ">>> ",
                        Integer.class
                    );

                    switch (choice) {
                        case 1:
                            if (i > 1) {
                                i--;
                            }
                            break;
                        case 2:
                            if (i < numberOfPages) {
                                i++;
                            }
                            break;
                        case 3:
                            renderLayer = RenderLayer.Menu;
                            break;
                        default:
                            System.out.println(Console.Color.Fore.RED + "Invalid choice!" + Console.Color.Style.RESET);
                            Thread.sleep(2000);
                            continue;
                    }

                    if (choice == 3) {
                        break;
                    }
                }
            }
            //#endregion
        }

        db.close();
        Console.closeScanners();
    }

    private static void printMenu() {
        Console.clear();
        
        Console.printTitle(Constants.APP_TITLE, Console.Color.Fore.GREEN);

        System.out.println("  [1] Play");
        System.out.println("  [2] Leaderboard");
        System.out.println("  [3] Exit");
        System.out.println();
    }
}