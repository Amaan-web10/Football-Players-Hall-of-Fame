package ui;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import model.ClubCareer;
import model.FootballPlayer;
import model.InternationalCareer;
import service.PlayerService;

public class DashboardGUI extends JFrame {
    private final PlayerService playerService = new PlayerService();
    private final DefaultTableModel tableModel;
    private final JTable playerTable;
    private final JTextField searchField = new JTextField(20);
    private final JLabel countLabel = new JLabel();

    private static final Color BG = new Color(12, 19, 29);
    private static final Color PANEL = new Color(22, 32, 45);
    private static final Color PANEL_LIGHT = new Color(31, 44, 59);
    private static final Color GOLD = new Color(211, 176, 91);
    private static final Color GOLD_LIGHT = new Color(238, 211, 148);
    private static final Color TEXT = new Color(238, 240, 243);
    private static final Color MUTED = new Color(160, 171, 184);
    private static final Color BORDER = new Color(57, 70, 86);
    private static final Color BOX_TEXT = new Color(12, 12, 12);

    public DashboardGUI() {
        setTitle("Football Players Hall of Fame");
        setSize(1180, 760);
        setMinimumSize(new Dimension(960, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(14, 14));
        root.setBorder(new EmptyBorder(20, 22, 18, 22));
        root.setBackground(BG);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PANEL);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(105, 86, 48), 1),
                new EmptyBorder(22, 26, 22, 26)));
        JPanel headingText = new JPanel(new GridLayout(2, 1, 0, 7));
        headingText.setOpaque(false);
        JLabel title = new JLabel("FOOTBALL PLAYERS HALL OF FAME");
        title.setForeground(GOLD);
        title.setFont(new Font("Serif", Font.BOLD, 29));
        JLabel subtitle = new JLabel("A CELEBRATION OF THE GAME'S GREATEST LEGENDS");
        subtitle.setForeground(MUTED);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 11));
        headingText.add(title);
        headingText.add(subtitle);
        header.add(headingText, BorderLayout.CENTER);
        JLabel emblem = new JLabel("★");
        emblem.setForeground(GOLD);
        emblem.setFont(new Font("Serif", Font.PLAIN, 48));
        header.add(emblem, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        String[] columns = {"PLAYER", "COUNTRY", "PRIMARY POSITION", "GOALS", "ASSISTS", "MOTM", "CLUB TITLES"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        playerTable = new JTable(tableModel);
        playerTable.setRowHeight(36);
        playerTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        playerTable.setForeground(TEXT);
        playerTable.setBackground(PANEL);
        playerTable.setSelectionBackground(new Color(91, 76, 45));
        playerTable.setSelectionForeground(Color.WHITE);
        playerTable.setGridColor(BORDER);
        playerTable.setShowVerticalLines(false);
        playerTable.setIntercellSpacing(new Dimension(0, 1));
        playerTable.setFillsViewportHeight(true);
        playerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JTableHeader th = playerTable.getTableHeader();
        th.setFont(new Font("SansSerif", Font.BOLD, 12));
        th.setForeground(BOX_TEXT);
        th.setBackground(PANEL_LIGHT);
        th.setPreferredSize(new Dimension(0, 38));
        th.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
        JScrollPane tableScroll = new JScrollPane(playerTable);
        tableScroll.getViewport().setBackground(PANEL);
        tableScroll.setBorder(BorderFactory.createLineBorder(BORDER));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        toolbar.setBackground(PANEL);
        JLabel searchLabel = new JLabel("SEARCH LEGENDS");
        searchLabel.setForeground(GOLD_LIGHT);
        searchLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        styleField(searchField);
        toolbar.add(searchLabel);
        toolbar.add(searchField);
        JButton searchButton = button("Search");
        JButton showAllButton = button("Show All");
        toolbar.add(searchButton);
        toolbar.add(showAllButton);
        searchButton.addActionListener(e -> refreshTable(searchField.getText()));
        searchField.addActionListener(e -> refreshTable(searchField.getText()));
        showAllButton.addActionListener(e -> { searchField.setText(""); refreshTable(""); });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 9, 10));
        actions.setBackground(BG);
        JButton add = button("+  Add Player");
        JButton update = button("Update Selected");
        JButton delete = button("Delete Selected");
        JButton profile = button("View Profile");
        JButton compare = button("Compare Players");
        actions.add(add); actions.add(update); actions.add(delete); actions.add(profile); actions.add(compare);
        add.addActionListener(e -> openPlayerDialog(null));
        update.addActionListener(e -> editSelected());
        delete.addActionListener(e -> deleteSelected());
        profile.addActionListener(e -> viewSelectedProfile());
        compare.addActionListener(e -> comparePlayers());

        JPanel center = new JPanel(new BorderLayout(0, 12));
        center.setOpaque(false);
        center.add(toolbar, BorderLayout.NORTH);
        center.add(tableScroll, BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        countLabel.setForeground(MUTED);
        countLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        countLabel.setBorder(new EmptyBorder(4, 2, 0, 0));
        bottom.add(countLabel, BorderLayout.WEST);
        bottom.add(actions, BorderLayout.SOUTH);
        center.add(bottom, BorderLayout.SOUTH);
        root.add(center, BorderLayout.CENTER);
        setContentPane(root);
        refreshTable("");
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(13, 22, 33));
        field.setForeground(TEXT);
        field.setCaretColor(GOLD_LIGHT);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(7, 9, 7, 9)));
    }

    private JButton button(String text) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setBackground(PANEL_LIGHT);
        b.setForeground(BOX_TEXT);
        b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(116, 94, 53)),
                new EmptyBorder(9, 13, 9, 13)));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void refreshTable(String query) {
        tableModel.setRowCount(0);
        List<FootballPlayer> list = query == null || query.trim().isEmpty()
                ? playerService.getAllPlayers() : playerService.searchPlayers(query);
        for (FootballPlayer p : list) {
            tableModel.addRow(new Object[]{p.getName(), p.getCountry(), p.getPrimaryPosition(),
                    p.getTotalGoals(), p.getAssists(), p.getTotalMotm(), p.getClubCareer().getLeagueTitles()});
        }
        countLabel.setText("PLAYERS DISPLAYED: " + list.size() + "     |     TOTAL IN HALL OF FAME: " + playerService.getAllPlayers().size());
    }

    private String selectedPlayerName() {
        int row = playerTable.getSelectedRow();
        return row < 0 ? null : tableModel.getValueAt(playerTable.convertRowIndexToModel(row), 0).toString();
    }

    private void editSelected() {
        String name = selectedPlayerName();
        if (name == null) { message("Please select a player first."); return; }
        openPlayerDialog(playerService.searchPlayer(name));
    }

    private void deleteSelected() {
        String name = selectedPlayerName();
        if (name == null) { message("Please select a player first."); return; }
        int choice = JOptionPane.showConfirmDialog(this, "Remove " + name + " from the Hall of Fame?",
                "Confirm Removal", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            playerService.deletePlayer(name);
            refreshTable(searchField.getText());
        }
    }

    private void viewSelectedProfile() {
        String name = selectedPlayerName();
        if (name == null) { message("Please select a player first."); return; }
        FootballPlayer p = playerService.searchPlayer(name);
        JDialog dialog = new JDialog(this, p.getName() + " | Legend Profile", true);
        dialog.setSize(760, 690);
        dialog.setLocationRelativeTo(this);
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(18, 20, 18, 20));
        JLabel title = new JLabel(p.getName().toUpperCase() + "  |  " + p.getCountry().toUpperCase());
        title.setForeground(GOLD);
        title.setFont(new Font("Serif", Font.BOLD, 25));
        root.add(title, BorderLayout.NORTH);
        JTextArea area = new JTextArea(profileText(p));
        area.setEditable(false);
        area.setCaretPosition(0);
        area.setBackground(PANEL);
        area.setForeground(TEXT);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setMargin(new Insets(16, 16, 16, 16));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        root.add(scroll, BorderLayout.CENTER);
        JButton close = button("Close Profile");
        close.addActionListener(e -> dialog.dispose());
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setOpaque(false);
        footer.add(close);
        root.add(footer, BorderLayout.SOUTH);
        dialog.setContentPane(root);
        dialog.setVisible(true);
    }

    private String profileText(FootballPlayer p) {
        ClubCareer c = p.getClubCareer();
        InternationalCareer i = p.getInternationalCareer();
        return "PLAYER INFORMATION\n" +
            "Name: " + p.getName() + "\nCountry: " + p.getCountry() +
            "\nPrimary position: " + p.getPrimaryPosition() + "\nSecondary position: " + p.getSecondaryPosition() +
            "\nPreferred foot: " + p.getPreferredFoot() + "\nWeak foot: " + p.getWeakFoot() +
            "\n\nPERSONAL GLORY  |  INDIVIDUAL AWARDS\n" +
            "Total goals: " + p.getTotalGoals() + "\nMain-foot goals: " + p.getMainFootGoals() +
            "\nWeak-foot goals: " + p.getWeakFootGoals() + "\nHeader goals: " + p.getHeaderGoals() +
            "\nPenalty goals: " + p.getPenaltyGoals() + "\nAssists: " + p.getAssists() +
            "\nIndividual awards: " + p.getAwards() + "\nTotal MOTM: " + p.getTotalMotm() +
            "\n\nTROPHY CABINET  |  CLUB GLORY\n" +
            "Club trophies: " + c.getClubTrophies() + "\nLeagues played: " + c.getLeaguesPlayed() +
            "\nLeague titles: " + c.getLeagueTitles() + "\nLeague goals: " + c.getLeagueGoals() +
            "\nLeague assists: " + c.getLeagueAssists() + "\nUEFA Champions League: " + c.getChampionsLeagueAchievements() +
            "\nLeague MVP awards: " + c.getLeagueMvpAwards() +
            "\n\nNATIONAL GLORY  |  INTERNATIONAL TROPHIES\n" +
            "International trophies: " + i.getInternationalTrophies() +
            "\nNational team goals: " + i.getNationalTeamGoals() +
            "\nNational team assists: " + i.getNationalTeamAssists() +
            "\nInternational MVP awards: " + i.getInternationalMvpAwards();
    }

    private void comparePlayers() {
        List<FootballPlayer> players = playerService.getAllPlayers();
        if (players.size() < 2) { message("Add at least two players to compare."); return; }
        String[] names = players.stream().map(FootballPlayer::getName).toArray(String[]::new);
        JComboBox<String> first = new JComboBox<>(names);
        JComboBox<String> second = new JComboBox<>(names);
        if (names.length > 1) second.setSelectedIndex(1);
        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
        panel.setBackground(PANEL);
        JLabel one = new JLabel("First player:"); one.setForeground(TEXT);
        JLabel two = new JLabel("Second player:"); two.setForeground(TEXT);
        panel.add(one); panel.add(first); panel.add(two); panel.add(second);
        if (JOptionPane.showConfirmDialog(this, panel, "Choose Players", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        if (first.getSelectedItem().equals(second.getSelectedItem())) { message("Choose two different players."); return; }
        FootballPlayer a = playerService.searchPlayer(first.getSelectedItem().toString());
        FootballPlayer b = playerService.searchPlayer(second.getSelectedItem().toString());
        String comparison = String.format("%-24s %-18s %-18s\n", "STATISTIC", a.getName(), b.getName()) +
            String.format("%-24s %-18d %-18d\n", "Goals", a.getTotalGoals(), b.getTotalGoals()) +
            String.format("%-24s %-18d %-18d\n", "Assists", a.getAssists(), b.getAssists()) +
            String.format("%-24s %-18d %-18d\n", "MOTM", a.getTotalMotm(), b.getTotalMotm()) +
            String.format("%-24s %-18d %-18d\n", "League titles", a.getClubCareer().getLeagueTitles(), b.getClubCareer().getLeagueTitles()) +
            String.format("%-24s %-18d %-18d\n", "National team goals", a.getInternationalCareer().getNationalTeamGoals(), b.getInternationalCareer().getNationalTeamGoals());
        JTextArea area = new JTextArea(comparison, 9, 65);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));
        area.setBackground(PANEL); area.setForeground(TEXT); area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Player Comparison", JOptionPane.INFORMATION_MESSAGE);
    }

    private void openPlayerDialog(FootballPlayer existing) {
        PlayerForm form = new PlayerForm(this, existing);
        form.setVisible(true);
        if (!form.isSubmitted()) return;
        FootballPlayer player = form.getPlayer();
        boolean success = existing == null ? playerService.addPlayer(player)
                : playerService.updatePlayer(existing.getName(), player);
        if (!success) message("A player with this name already exists. Please use a unique name.");
        else {
            refreshTable(searchField.getText());
            message(existing == null ? "Player added to the Hall of Fame!" : "Player profile updated!");
        }
    }

    private void message(String text) {
        JOptionPane pane = new JOptionPane(text, JOptionPane.INFORMATION_MESSAGE);
        JDialog d = pane.createDialog(this, "Hall of Fame");
        d.setVisible(true);
    }

}

class PlayerForm extends JDialog {
    private static final Color BG = new Color(12, 19, 29);
    private static final Color PANEL = new Color(22, 32, 45);
    private static final Color PANEL_LIGHT = new Color(31, 44, 59);
    private static final Color GOLD = new Color(211, 176, 91);
    private static final Color GOLD_LIGHT = new Color(238, 211, 148);
    private static final Color TEXT = new Color(238, 240, 243);
    private static final Color MUTED = new Color(160, 171, 184);
    private static final Color BORDER = new Color(57, 70, 86);
    private static final Color BOX_TEXT = new Color(12, 12, 12);

    private final JTextField[] fields = new JTextField[20];
    private final JTextField internationalTrophies = new JTextField("None");
    private final JTextField nationalGoals = new JTextField("0");
    private final JTextField nationalAssists = new JTextField("0");
    private final JTextField internationalMvp = new JTextField("0");
    private final JTextField clubTrophies = new JTextField("None");
    private boolean submitted = false;
    private FootballPlayer player;
    private final String[] labels = {
        "Player name", "Country / National team", "Primary position", "Secondary position",
        "Preferred foot", "Weak foot", "Total goals", "Main-foot goals", "Weak-foot goals",
        "Header goals", "Penalty goals", "Assists", "Individual awards (comma separated)", "Total MOTM",
        "Leagues played (comma separated)", "League titles", "League goals", "League assists",
        "UEFA Champions League achievements", "League MVP awards"
    };

    PlayerForm(JFrame owner, FootballPlayer existing) {
        super(owner, existing == null ? "Add a Legend to the Hall of Fame" : "Edit Legend Profile", true);
        setSize(760, 690);
        setMinimumSize(new Dimension(680, 600));
        setLocationRelativeTo(owner);
        getContentPane().setBackground(BG);

        JPanel root = new JPanel(new BorderLayout(10, 12));
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(16, 18, 14, 18));
        JLabel heading = new JLabel(existing == null ? "REGISTER A FOOTBALL LEGEND" : "UPDATE PLAYER RECORD");
        heading.setForeground(GOLD);
        heading.setFont(new Font("Serif", Font.BOLD, 23));
        JLabel sub = new JLabel("Complete each chapter of the player's career.");
        sub.setForeground(MUTED);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        headingPanel.setOpaque(false);
        headingPanel.add(heading); headingPanel.add(sub);
        root.add(headingPanel, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 12));
        tabs.setBackground(PANEL);
        tabs.setForeground(BOX_TEXT);
        tabs.addTab("  Player Information  ", makeTab(new int[]{0,1,2,3,4,5}));
        tabs.addTab("  Personal Glory  ", makePersonalTab());
        tabs.addTab("  Club Glory  ", makeClubTab());
        tabs.addTab("  National Glory  ", makeNationalTab());
        root.add(tabs, BorderLayout.CENTER);

        JButton save = actionButton("Save Player");
        JButton cancel = actionButton("Cancel");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 4));
        buttons.setOpaque(false);
        buttons.add(cancel); buttons.add(save);
        root.add(buttons, BorderLayout.SOUTH);
        setContentPane(root);
        save.addActionListener(e -> savePlayer());
        cancel.addActionListener(e -> dispose());
        if (existing != null) fillExisting(existing);
        else {
            for (int index : new int[]{6,7,8,9,10,11,13,15,16,17,19}) fields[index].setText("0");
        }
    }

    private JPanel makeTab(int[] indexes) {
        JPanel panel = createFormPanel();
        addSectionTitle(panel, "PLAYER PROFILE", "Identity, position and playing style");
        for (int index : indexes) addField(panel, labels[index], fields[index] = new JTextField());
        return panel;
    }

    private JPanel makePersonalTab() {
        JPanel panel = createFormPanel();
        addSectionTitle(panel, "PERSONAL GLORY", "Career statistics and individual recognition");
        int[] indexes = {6,7,8,9,10,11,12,13};
        for (int index : indexes) addField(panel, labels[index], fields[index] = new JTextField());
        addHint(panel, "Goal breakdown is recorded separately from the total goals figure.");
        return panel;
    }

    private JPanel makeClubTab() {
        JPanel panel = createFormPanel();
        addSectionTitle(panel, "CLUB GLORY & TROPHY CABINET", "Honours and performance at club level");
        int[] indexes = {14,15,16,17,18,19};
        for (int index : indexes) addField(panel, labels[index], fields[index] = new JTextField());
        addField(panel, "Club trophies (comma separated)", clubTrophies);
        addHint(panel, "Example: UEFA Champions League, La Liga, Copa del Rey");
        return panel;
    }

    private JPanel makeNationalTab() {
        JPanel panel = createFormPanel();
        addSectionTitle(panel, "NATIONAL GLORY", "International honours and national-team records");
        addField(panel, "International trophies (comma separated)", internationalTrophies);
        addField(panel, "National team goals", nationalGoals);
        addField(panel, "National team assists", nationalAssists);
        addField(panel, "International MVP awards", internationalMvp);
        addHint(panel, "Example: FIFA World Cup, Copa América, UEFA European Championship");
        return panel;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(PANEL);
        panel.setBorder(new EmptyBorder(15, 18, 15, 18));
        return panel;
    }

    private int row = 0;
    private void addSectionTitle(JPanel panel, String title, String subtitle) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL; c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(2, 0, 14, 0);
        JPanel block = new JPanel(new GridLayout(2, 1, 0, 4));
        block.setOpaque(false);
        JLabel t = new JLabel(title); t.setForeground(GOLD); t.setFont(new Font("Serif", Font.BOLD, 18));
        JLabel s = new JLabel(subtitle); s.setForeground(MUTED); s.setFont(new Font("SansSerif", Font.PLAIN, 11));
        block.add(t); block.add(s); panel.add(block, c);
        row = 1;
    }

    private void addField(JPanel panel, String label, JTextField field) {
        field.setBackground(new Color(13, 22, 33));
        field.setForeground(TEXT);
        field.setCaretColor(GOLD_LIGHT);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(7, 9, 7, 9)));
        GridBagConstraints left = new GridBagConstraints();
        left.gridx = 0; left.gridy = row; left.weightx = 0.38; left.fill = GridBagConstraints.HORIZONTAL;
        left.anchor = GridBagConstraints.WEST; left.insets = new Insets(5, 0, 5, 12);
        JLabel l = new JLabel(label); l.setForeground(TEXT); l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        panel.add(l, left);
        GridBagConstraints right = new GridBagConstraints();
        right.gridx = 1; right.gridy = row++; right.weightx = 0.62; right.fill = GridBagConstraints.HORIZONTAL;
        right.insets = new Insets(5, 0, 5, 0);
        panel.add(field, right);
    }

    private void addHint(JPanel panel, String text) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = row++; c.gridwidth = 2; c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL; c.insets = new Insets(12, 0, 3, 0);
        JLabel hint = new JLabel(text); hint.setForeground(MUTED); hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        panel.add(hint, c);
    }

    private JButton actionButton(String text) {
        JButton b = new JButton(text);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setBackground(PANEL_LIGHT); b.setForeground(BOX_TEXT);
        b.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(116, 94, 53)),
                new EmptyBorder(9, 15, 9, 15)));
        return b;
    }

    private void fillExisting(FootballPlayer p) {
        ClubCareer c = p.getClubCareer();
        InternationalCareer i = p.getInternationalCareer();
        String[] values = {p.getName(), p.getCountry(), p.getPrimaryPosition(), p.getSecondaryPosition(),
            p.getPreferredFoot(), p.getWeakFoot(), String.valueOf(p.getTotalGoals()),
            String.valueOf(p.getMainFootGoals()), String.valueOf(p.getWeakFootGoals()),
            String.valueOf(p.getHeaderGoals()), String.valueOf(p.getPenaltyGoals()),
            String.valueOf(p.getAssists()), p.getAwards(), String.valueOf(p.getTotalMotm()),
            c.getLeaguesPlayed(), String.valueOf(c.getLeagueTitles()), String.valueOf(c.getLeagueGoals()),
            String.valueOf(c.getLeagueAssists()), c.getChampionsLeagueAchievements(), String.valueOf(c.getLeagueMvpAwards())};
        for (int n = 0; n < values.length; n++) fields[n].setText(values[n]);
        clubTrophies.setText(c.getClubTrophies());
        internationalTrophies.setText(i.getInternationalTrophies());
        nationalGoals.setText(String.valueOf(i.getNationalTeamGoals()));
        nationalAssists.setText(String.valueOf(i.getNationalTeamAssists()));
        internationalMvp.setText(String.valueOf(i.getInternationalMvpAwards()));
    }

    private int number(int index) { return Integer.parseInt(fields[index].getText().trim()); }
    private int number(JTextField field) { return Integer.parseInt(field.getText().trim()); }

    private void savePlayer() {
        try {
            for (int n = 0; n < fields.length; n++) {
                if (fields[n] == null || fields[n].getText().trim().isEmpty())
                    throw new IllegalArgumentException("Please complete: " + labels[n]);
            }
            JTextField[] required = {internationalTrophies, nationalGoals, nationalAssists, internationalMvp, clubTrophies};
            for (JTextField f : required) if (f.getText().trim().isEmpty())
                throw new IllegalArgumentException("Please complete all trophy and national glory fields. Type None if not applicable.");
            int[] nums = {6,7,8,9,10,11,13,15,16,17,19};
            for (int index : nums) if (number(index) < 0) throw new IllegalArgumentException("Statistics cannot be negative.");
            int ng = number(nationalGoals), na = number(nationalAssists), im = number(internationalMvp);
            if (ng < 0 || na < 0 || im < 0) throw new IllegalArgumentException("Statistics cannot be negative.");

            ClubCareer club = new ClubCareer(fields[14].getText().trim(), number(15), number(16), number(17),
                    fields[18].getText().trim(), number(19), clubTrophies.getText().trim());
            InternationalCareer international = new InternationalCareer(internationalTrophies.getText().trim(), ng, na, im);
            player = new FootballPlayer(fields[0].getText().trim(), fields[1].getText().trim(), fields[2].getText().trim(),
                fields[3].getText().trim(), fields[4].getText().trim(), fields[5].getText().trim(),
                number(6), number(7), number(8), number(9), number(10), number(11),
                fields[12].getText().trim(), number(13), club, international);
            submitted = true;
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter whole numbers (0 or higher) in all statistics fields.", "Invalid Number", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Please Check Your Entry", JOptionPane.WARNING_MESSAGE);
        }
    }

    boolean isSubmitted() { return submitted; }
    FootballPlayer getPlayer() { return player; }
}
