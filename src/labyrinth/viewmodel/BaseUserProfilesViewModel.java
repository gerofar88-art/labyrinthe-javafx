package labyrinth.viewmodel;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import labyrinth.model.Game;
import labyrinth.service.persistence.PersistenceService;
import labyrinth.service.persistence.UserProfile;

import java.util.UUID;

public class BaseUserProfilesViewModel implements UserProfilesViewModel {

    private final PersistenceService persistenceService;
    private final Game game;

    private final ObservableList<UserProfile> userProfiles = FXCollections.observableArrayList();
    private final ObservableList<UserProfile> selectedUserProfiles = FXCollections.observableArrayList();

    public BaseUserProfilesViewModel(PersistenceService persistenceService, Game game) {
        this.persistenceService = persistenceService;
        this.game = game;

        // Chargement initial depuis la BDD
        refreshProfiles();

        // Se rafraîchit quand la BDD change (create/rename/delete)
        persistenceService.profileUpdateProperty().addListener(obs -> refreshProfiles());

        // Se synchronise quand les slots du jeu changent
        for (int i = 0; i < 4; i++) {
            game.getSlot(i).playerProperty().addListener(obs -> refreshSelectedProfiles());
        }
    }

    private void refreshProfiles() {
        userProfiles.setAll(persistenceService.getUserProfiles());
        refreshSelectedProfiles();
    }

    private void refreshSelectedProfiles() {
        selectedUserProfiles.clear();
        for (int i = 0; i < 4; i++) {
            var player = game.getSlot(i).getPlayer();
            if (player != null && player.getUserId() != null) {
                UUID profileId = player.getUserId();
                userProfiles.stream()
                        .filter(p -> p.uuid().equals(profileId))
                        .findFirst()
                        .ifPresent(selectedUserProfiles::add);
            }
        }
    }

    @Override
    public ObservableList<UserProfile> getUserProfiles() {
        return userProfiles;
    }

    @Override
    public ObservableList<UserProfile> getSelectedUserProfiles() {
        return selectedUserProfiles;
    }

    @Override
    public void createUserProfile(String userName) {
        persistenceService.createUserProfile(userName);
    }

    @Override
    public void renameUserProfile(UserProfile userProfile, String userName) {
        persistenceService.setUserName(userProfile.uuid(), userName);
    }

    @Override
    public void deleteUserProfile(UserProfile userProfile) {
        persistenceService.deleteUserProfile(userProfile.uuid());
    }
}