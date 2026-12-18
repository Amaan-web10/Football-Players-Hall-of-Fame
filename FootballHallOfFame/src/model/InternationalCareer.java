package model;

import java.io.Serializable;

public class InternationalCareer implements Serializable {
    private static final long serialVersionUID = 1L;
    private String internationalTrophies;
    private int nationalTeamGoals;
    private int nationalTeamAssists;
    private int internationalMvpAwards;

    public InternationalCareer(String internationalTrophies, int nationalTeamGoals,
                               int nationalTeamAssists, int internationalMvpAwards) {
        this.internationalTrophies = internationalTrophies;
        this.nationalTeamGoals = nationalTeamGoals;
        this.nationalTeamAssists = nationalTeamAssists;
        this.internationalMvpAwards = internationalMvpAwards;
    }

    public String getInternationalTrophies() { return internationalTrophies; }
    public int getNationalTeamGoals() { return nationalTeamGoals; }
    public int getNationalTeamAssists() { return nationalTeamAssists; }
    public int getInternationalMvpAwards() { return internationalMvpAwards; }
}
