package com.ttta.entity;

public class PlayerData {

    public static final Integer ELO_K_FACTOR = 32;

    public Integer id;
    public String login;
    public Integer elo;
    public Integer wins;
    public Integer losses;
    public Integer matches;
    public Double winrate;

    public PlayerData(Integer id, String login, Integer elo, Integer wins, Integer loses, Integer matches) {

        this.id         = id;
        this.login      = login;
        this.elo        = elo;
        this.wins       = wins;
        this.losses     = loses;
        this.matches    = matches;
    }

    public static void calculateNewElo(PlayerData winner, PlayerData loser) {
        double expectedWinner = 1.0 / (1.0 + Math.pow(10, (loser.elo - winner.elo) / 400.0));
        double expectedLoser = 1.0 / (1.0 + Math.pow(10, (winner.elo - loser.elo) / 400.0));
        
        int newWinnerElo = (int) Math.round(winner.elo + ELO_K_FACTOR * (1 - expectedWinner));
        int newLoserElo = (int) Math.round(loser.elo + ELO_K_FACTOR * (0 - expectedLoser));

        winner.elo = newWinnerElo;
        loser.elo = newLoserElo;
    }

    @Override
    public String toString() {
        return String.format("Player: %s | ELO: %d | Matches: %d | Wins: %d | Losses: %d",
                login, elo, matches, wins, losses, winrate);
    }
}