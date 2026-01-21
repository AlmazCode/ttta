package com.ttta.core;

import java.sql.*;
import java.util.LinkedHashMap;
import java.util.Map;

import com.ttta.entity.PlayerData;
import com.ttta.utils.StringUtils;

public class DataBase {
    
    private static final String HOST        = "localhost";
    private static final String PORT        = "1764";
    private static final String DB_NAME     = "ttta";
    private static final String USER        = "postgres";
    private static final String PASSWORD    = "wsp042";

    private Connection connection;

    public DataBase() throws SQLException, ClassNotFoundException {
        createDatabaseIfNotExists();
        createTablesIfNotExist();
    }

    private void createDatabaseIfNotExists() throws SQLException, ClassNotFoundException {
        String defaultUrl = String.format("jdbc:postgresql://%s:%s/postgres", HOST, PORT);
        
        try (Connection baseConnection = DriverManager.getConnection(defaultUrl, USER, PASSWORD);
             Statement stmt = baseConnection.createStatement()) {
            
            String checkDb = "SELECT 1 FROM pg_database WHERE datname = ?";
            try (PreparedStatement pstmt = baseConnection.prepareStatement(checkDb)) {
                pstmt.setString(1, DB_NAME);
                var rs = pstmt.executeQuery();
                
                if (!rs.next()) {
                    String createDb = "CREATE DATABASE " + DB_NAME;
                    stmt.executeUpdate(createDb);
                }
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при работе с базой данных: " + e.getMessage());
            throw e;
        }
        
        connection = getConnection();
    }

    public Connection getConnection() throws SQLException {
        String url = String.format("jdbc:postgresql://%s:%s/%s", HOST, PORT, DB_NAME);
        return DriverManager.getConnection(url, USER, PASSWORD);
    }

    private void createTablesIfNotExist() throws SQLException {
        Statement stmt = connection.createStatement();
        String createTables = Constants.SQL.CREATE_TABLES;
        stmt.execute(createTables);
    }

    public PlayerData register(String login, String password) throws SQLException {
        String sql = Constants.SQL.REGISTER_PLAYER;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, login);
            pstmt.setString(2, StringUtils.textToSHA256(password));
            pstmt.executeUpdate();
            return login(login, password);
        } catch (SQLException e) {
            if (e.getSQLState().equals("23505")) {
                return null;
            }
            throw e;
        }
    }

    public PlayerData login(String login, String password) throws SQLException {
        String sql = Constants.SQL.LOGIN_PLAYER;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, login);
            pstmt.setString(2, StringUtils.textToSHA256(password));
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return getPlayerStats(rs.getInt("id"));
            }
            return null;
        }
    }

    public int addMatch(Match match) throws SQLException {
        String sql = Constants.SQL.ADD_MATCH;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, match.player1.id);
            pstmt.setInt(2, match.player2.id);
            if (match.winner != null) {
                pstmt.setInt(3, match.winner.id);
            } else {
                pstmt.setNull(3, Types.INTEGER);
            }
            pstmt.setInt(4, match.moves);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int matchId = rs.getInt("id");
                updatePlayerStats(match.player1, match.winner);
                updatePlayerStats(match.player2, match.winner);
                if (match.winner != null)
                    updateElo(match.winner, match.loser);
                return matchId;
            }
            
            throw new SQLException("Unable to create match");
        }
    }

    private void updatePlayerStats(PlayerData player, PlayerData winner) throws SQLException {
        connection.setAutoCommit(false);
        
        try {
            String updateMatches = Constants.SQL.UPDATE_PLAYER_MATCHES;
            
            try (PreparedStatement pstmt = connection.prepareStatement(updateMatches)) {
                player.matches ++;
                pstmt.setInt(1, player.id);
                pstmt.executeUpdate();
            }
            
            if (winner == player) {
                String updateWinner = Constants.SQL.UPDATE_PLAYER_WINS;
                                
                try (PreparedStatement pstmtWin = connection.prepareStatement(updateWinner)) {
                    player.wins ++;
                    pstmtWin.setInt(1, player.id);
                    pstmtWin.executeUpdate();
                }
            } else {
                String updateWinner = Constants.SQL.UPDATE_PLAYER_LOSSES;
                                
                try (PreparedStatement pstmtWin = connection.prepareStatement(updateWinner)) {
                    player.losses ++;
                    pstmtWin.setInt(1, player.id);
                    pstmtWin.executeUpdate();
                }
            }

            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    private void updateElo(PlayerData winner, PlayerData loser) throws SQLException {        
        String updateElo = Constants.SQL.UPDATE_PLAYER_ELO;
        try (PreparedStatement pstmt = connection.prepareStatement(updateElo)) {
            PlayerData.calculateNewElo(winner, loser);

            pstmt.setInt(1, winner.elo);
            pstmt.setInt(2, winner.id);
            pstmt.executeUpdate();
            
            pstmt.setInt(1, loser.elo);
            pstmt.setInt(2, loser.id);
            pstmt.executeUpdate();
        }
    }

    public PlayerData getPlayerStats(int playerId) throws SQLException {
        String sql = Constants.SQL.GET_PLAYER_STATS;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, playerId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String login = rs.getString("login");
                int elo = rs.getInt("elo");
                int wins = rs.getInt("wins");
                int losses = rs.getInt("losses");
                int matches = rs.getInt("matches");
                
                return new PlayerData(playerId, login, elo, wins, losses, matches);
            }
            return null;
        }
    }

    public Map<String, Integer> getLeaderboard() throws SQLException {
        String sql = Constants.SQL.GET_LEADERBOARD;
        Map<String, Integer> list = new LinkedHashMap<>();
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.put(rs.getString("login"), rs.getInt("elo"));
            }
        }
        return list;
    }

    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}