package labyrinth.service.persistence;

import labyrinth.service.serialization.GameDTO;
import labyrinth.util.observable.ObservableValue;
import java.util.List;
import java.util.UUID;

public interface PersistenceService {
    void saveGame(GameDTO gameDTO);
    GameDTO loadLatestGame();
    UUID createUserProfile(String name);
    List<UserProfile> getUserProfiles();
    UserProfile getUserProfile(UUID userId);
    void setUserName(UUID userId, String name);
    void deleteUserProfile(UUID userId);
    ObservableValue<UUID> profileUpdateProperty();
}