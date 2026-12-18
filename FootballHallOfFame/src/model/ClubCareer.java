package model;

import java.io.Serializable;

public class ClubCareer implements Serializable {
    private static final long serialVersionUID = 1L;
    private String leaguesPlayed;
    private int leagueTitles;
    private int leagueGoals;
    private int leagueAssists;
    private String championsLeagueAchievements;
    private int leagueMvpAwards;
    private String clubTrophies;

    public ClubCareer(String leaguesPlayed, int leagueTitles, int leagueGoals,
                      int leagueAssists, String championsLeagueAchievements,
                      int leagueMvpAwards, String clubTrophies) {
        this.leaguesPlayed = leaguesPlayed;
        this.leagueTitles = leagueTitles;
        this.leagueGoals = leagueGoals;
        this.leagueAssists = leagueAssists;
        this.championsLeagueAchievements = championsLeagueAchievements;
        this.leagueMvpAwards = leagueMvpAwards;
        this.clubTrophies = clubTrophies;
    }

    public String getLeaguesPlayed() { return leaguesPlayed; }
    public int getLeagueTitles() { return leagueTitles; }
    public int getLeagueGoals() { return leagueGoals; }
    public int getLeagueAssists() { return leagueAssists; }
    public String getChampionsLeagueAchievements() { return championsLeagueAchievements; }
    public int getLeagueMvpAwards() { return leagueMvpAwards; }
    public String getClubTrophies() { return clubTrophies == null ? "" : clubTrophies; }
}
