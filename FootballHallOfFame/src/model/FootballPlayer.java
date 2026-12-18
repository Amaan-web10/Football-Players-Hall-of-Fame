package model;

public class FootballPlayer extends Person {
    private static final long serialVersionUID = 1L;
    private String country;
    private String primaryPosition;
    private String secondaryPosition;
    private String preferredFoot;
    private String weakFoot;
    private int totalGoals;
    private int mainFootGoals;
    private int weakFootGoals;
    private int headerGoals;
    private int penaltyGoals;
    private int assists;
    private String awards;
    private int totalMotm;
    private ClubCareer clubCareer;
    private InternationalCareer internationalCareer;

    public FootballPlayer(String name, String country, String primaryPosition, String secondaryPosition,
            String preferredFoot, String weakFoot, int totalGoals, int mainFootGoals,
            int weakFootGoals, int headerGoals, int penaltyGoals, int assists,
            String awards, int totalMotm, ClubCareer clubCareer,
            InternationalCareer internationalCareer) {
        super(name);
        this.country = country;
        this.primaryPosition = primaryPosition;
        this.secondaryPosition = secondaryPosition;
        this.preferredFoot = preferredFoot;
        this.weakFoot = weakFoot;
        this.totalGoals = totalGoals;
        this.mainFootGoals = mainFootGoals;
        this.weakFootGoals = weakFootGoals;
        this.headerGoals = headerGoals;
        this.penaltyGoals = penaltyGoals;
        this.assists = assists;
        this.awards = awards;
        this.totalMotm = totalMotm;
        this.clubCareer = clubCareer;
        this.internationalCareer = internationalCareer;
    }

    public String getCountry() { return country; }
    public String getPrimaryPosition() { return primaryPosition; }
    public String getSecondaryPosition() { return secondaryPosition; }
    public String getPreferredFoot() { return preferredFoot; }
    public String getWeakFoot() { return weakFoot; }
    public int getTotalGoals() { return totalGoals; }
    public int getMainFootGoals() { return mainFootGoals; }
    public int getWeakFootGoals() { return weakFootGoals; }
    public int getHeaderGoals() { return headerGoals; }
    public int getPenaltyGoals() { return penaltyGoals; }
    public int getAssists() { return assists; }
    public String getAwards() { return awards; }
    public int getTotalMotm() { return totalMotm; }
    public ClubCareer getClubCareer() { return clubCareer; }
    public InternationalCareer getInternationalCareer() { return internationalCareer; }

    public void updateFrom(FootballPlayer p) {
        setName(p.getName());
        country=p.country; primaryPosition=p.primaryPosition; secondaryPosition=p.secondaryPosition;
        preferredFoot=p.preferredFoot; weakFoot=p.weakFoot; totalGoals=p.totalGoals;
        mainFootGoals=p.mainFootGoals; weakFootGoals=p.weakFootGoals; headerGoals=p.headerGoals;
        penaltyGoals=p.penaltyGoals; assists=p.assists; awards=p.awards; totalMotm=p.totalMotm;
        clubCareer=p.clubCareer; internationalCareer=p.internationalCareer;
    }

    @Override
    public String displayDetails() {
        return getName() + " (" + country + ") - " + primaryPosition +
               " | Goals: " + totalGoals + " | Assists: " + assists + " | MOTM: " + totalMotm;
    }
}
