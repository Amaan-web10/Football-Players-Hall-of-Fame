package service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.FootballPlayer;

public class PlayerService {
    private final ArrayList<FootballPlayer> players = new ArrayList<>();
    private final File dataFile;

    public PlayerService() {
        String home = System.getProperty("user.home");
        File folder = new File(home, ".footballhalloffame");
        if (!folder.exists()) folder.mkdirs();
        dataFile = new File(folder, "players.dat");
        loadData();
    }

    public boolean addPlayer(FootballPlayer player) {
        if (searchPlayer(player.getName()) != null) return false;
        players.add(player);
        saveData();
        return true;
    }

    public FootballPlayer searchPlayer(String name) {
        for (FootballPlayer p : players)
            if (p.getName().equalsIgnoreCase(name.trim())) return p;
        return null;
    }

    public boolean updatePlayer(String oldName, FootballPlayer updated) {
        FootballPlayer existing = searchPlayer(oldName);
        if (existing == null) return false;
        FootballPlayer duplicate = searchPlayer(updated.getName());
        if (duplicate != null && duplicate != existing) return false;
        existing.updateFrom(updated);
        saveData();
        return true;
    }

    public boolean deletePlayer(String name) {
        FootballPlayer player = searchPlayer(name);
        if (player == null) return false;
        players.remove(player);
        saveData();
        return true;
    }

    public List<FootballPlayer> getAllPlayers() {
        return new ArrayList<>(players);
    }

    public List<FootballPlayer> searchPlayers(String query) {
        ArrayList<FootballPlayer> result = new ArrayList<>();
        String q = query.toLowerCase().trim();
        for (FootballPlayer p : players) {
            if (p.getName().toLowerCase().contains(q) ||
                p.getCountry().toLowerCase().contains(q) ||
                p.getPrimaryPosition().toLowerCase().contains(q)) result.add(p);
        }
        return result;
    }

    private void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(dataFile))) {
            out.writeObject(players);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        if (!dataFile.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(dataFile))) {
            Object data = in.readObject();
            if (data instanceof ArrayList<?>) players.addAll((ArrayList<FootballPlayer>) data);
        } catch (IOException | ClassNotFoundException ex) {
            System.err.println("Could not load saved player data: " + ex.getMessage());
        }
    }
}
