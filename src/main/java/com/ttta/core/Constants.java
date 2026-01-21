package com.ttta.core;

public class Constants {
    public static final char FIRST_PLAYER   = 'x';
    public static final char SECOND_PLAYER  = 'o';
    public static final String APP_TITLE    = "~ TicTacToe Arena ~";
    public static final Integer BOARD_SIZE  = 3;

    public class Leaderboard {
        public static final Integer LB_PAGE_SIZE = 10;         
    }

    public class Game {
        public static final char ERROR_CODE = 'E';
        public static final char EMPTY_CODE = 'e';
        public static final char DRAW_CODE  = 'd';
        public static final char NULL_CODE  = 'n';
    }

    public class SQL {
        public static final String CREATE_TABLES = """
                CREATE TABLE IF NOT EXISTS player (
                    id SERIAL PRIMARY KEY,
                    login VARCHAR(16) UNIQUE NOT NULL,
                    password VARCHAR(255) NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    elo INTEGER DEFAULT 1000,
                    wins INTEGER DEFAULT 0,
                    losses INTEGER DEFAULT 0,
                    matches INTEGER DEFAULT 0
                );

                CREATE TABLE IF NOT EXISTS match (
                    id SERIAL PRIMARY KEY,
                    player1 INTEGER NOT NULL,
                    player2 INTEGER NOT NULL,
                    winner INTEGER,
                    moves INTEGER NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (player1) REFERENCES player(id) ON DELETE CASCADE,
                    FOREIGN KEY (player2) REFERENCES player(id) ON DELETE CASCADE,
                    FOREIGN KEY (winner) REFERENCES player(id) ON DELETE SET NULL
                );

                CREATE INDEX IF NOT EXISTS idx_match_player1 ON match(player1);
                CREATE INDEX IF NOT EXISTS idx_match_player2 ON match(player2);
                CREATE INDEX IF NOT EXISTS idx_match_winner ON match(winner);
                """;
        public static final String REGISTER_PLAYER          = "INSERT INTO player (login, password) VALUES (?, ?)";
        public static final String LOGIN_PLAYER             = "SELECT id FROM player WHERE login = ? AND password = ?";
        public static final String ADD_MATCH =
            "INSERT INTO match (player1, player2, winner, moves) VALUES (?, ?, ?, ?) RETURNING id";
        public static final String UPDATE_PLAYER_MATCHES    = "UPDATE player SET matches = matches + 1 WHERE id = ?";
        public static final String UPDATE_PLAYER_WINS       = "UPDATE player SET wins = wins + 1 WHERE id = ?";
        public static final String UPDATE_PLAYER_LOSSES     = "UPDATE player SET losses = losses + 1 WHERE id = ?";
        public static final String UPDATE_PLAYER_ELO        = "UPDATE player SET elo = ? WHERE id = ?";
        public static final String GET_PLAYER_STATS
            = "SELECT login, elo, wins, losses, matches FROM player WHERE id = ?";
        public static final String GET_LEADERBOARD          = "SELECT login, elo FROM player ORDER BY elo DESC";
        
    }
}
