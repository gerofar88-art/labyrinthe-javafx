package labyrinth.service.persistence;

import labyrinth.service.serialization.GameDTO;
import labyrinth.service.serialization.SerializationService;
import labyrinth.util.observable.ObservableValue;
import labyrinth.util.observable.SimpleObservableValue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SqlPersistenceService implements PersistenceService {
    private final Connection conn;
    private final SerializationService serializer;
    private final SimpleObservableValue<UUID> updated = new SimpleObservableValue<>(null);

    public SqlPersistenceService(SerializationService serializer) {
        this.serializer = serializer;
        try {
            Path path = Path.of(System.getProperty("user.home"), ".labyrinth");
            Files.createDirectories(path);
            String url = "jdbc:sqlite:" + path.resolve("labyrinth.db");
            this.conn = DriverManager.getConnection(url);
            initTables();
        } catch (Exception e) {
            throw new SqlException("Impossible de lancer la BDD", e);
        }
    }


    private void initTables() throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS profiles (id TEXT PRIMARY KEY, name TEXT)");
            st.execute("CREATE TABLE IF NOT EXISTS games (id TEXT PRIMARY KEY, timestamp INTEGER, data TEXT)");
        }
    }

    @Override
    public void saveGame(GameDTO dto) {
        String json = serializer.serialize(dto);
        long now = Instant.now().toEpochMilli();
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT OR REPLACE INTO games (id, timestamp, data) VALUES (?, ?, ?)")) {
            ps.setString(1, dto.getId().toString());
            ps.setLong(2, now);
            ps.setString(3, json);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new SqlException("Erreur lors de la sauvegarde", e);
        }
    }

    @Override
    public GameDTO loadLatestGame() {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT data FROM games ORDER BY timestamp DESC LIMIT 1")) {
            if (rs.next()) {
                return serializer.deserialize(rs.getString("data"));
            }
        } catch (SQLException e) {
            throw new SqlException("Erreur lors du chargement", e);
        }
        return null;
    }

    @Override
    public UUID createUserProfile(String name) {
        UUID id = UUID.randomUUID();
        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO profiles (id, name) VALUES (?, ?)")) {
            ps.setString(1, id.toString());
            ps.setString(2, name);
            ps.executeUpdate();
            updated.setValue(id);
            return id;
        } catch (SQLException e) {
            throw new SqlException("Erreur creation profil", e);
        }
    }

    @Override
    public List<UserProfile> getUserProfiles() {
        List<UserProfile> list = new ArrayList<>();
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, name FROM profiles")) {
            while (rs.next()) {
                list.add(new UserProfile(UUID.fromString(rs.getString("id")), rs.getString("name")));
            }
        } catch (SQLException e) {
            throw new SqlException("Erreur lecture profils", e);
        }
        return list;
    }

    @Override
    public UserProfile getUserProfile(UUID id) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT name FROM profiles WHERE id = ?")) {
            ps.setString(1, id.toString());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new UserProfile(id, rs.getString("name"));
                }
            }
        } catch (SQLException e) {
            throw new SqlException("Erreur lecture profil", e);
        }
        return null;
    }

    @Override
    public void setUserName(UUID id, String name) {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE profiles SET name = ? WHERE id = ?")) {
            ps.setString(1, name);
            ps.setString(2, id.toString());
            ps.executeUpdate();
            updated.setValue(id);
        } catch (SQLException e) {
            throw new SqlException("Erreur update profil", e);
        }
    }

    @Override
    public void deleteUserProfile(UUID id) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM profiles WHERE id = ?")) {
            ps.setString(1, id.toString());
            ps.executeUpdate();
            updated.setValue(id);
        } catch (SQLException e) {
            throw new SqlException("Erreur delete profil", e);
        }
    }

    @Override
    public ObservableValue<UUID> profileUpdateProperty() {
        return updated.asReadOnly();
    }
}