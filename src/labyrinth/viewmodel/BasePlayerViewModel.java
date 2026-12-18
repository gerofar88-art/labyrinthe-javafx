package labyrinth.viewmodel;

import java.util.List;
import java.util.OptionalInt;
import java.util.UUID;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import labyrinth.model.Game;
import labyrinth.service.persistence.PersistenceService;

public class BasePlayerViewModel implements PlayerViewModel {
    private final int index;
    private final Game game;
    private final PersistenceService persistenceService;
    private final StringProperty name = new SimpleStringProperty();
    private final BooleanProperty active = new SimpleBooleanProperty(false);
    private final BooleanProperty locked = new SimpleBooleanProperty(false);
    private final BooleanProperty currentPlayer = new SimpleBooleanProperty(false);
    private final ObservableList<Integer> foundTreasures = FXCollections.observableArrayList();

    public BasePlayerViewModel(int index, Game game, PersistenceService persistenceService) {
        this.index = index;
        this.game = game;
        this.persistenceService = persistenceService;
        this.name.set("Joueur " + (index + 1));


        persistenceService.profileUpdateProperty().addListener(obs -> refreshName());
    }

    private void refreshName() {
        var player = game.getSlot(index).getPlayer();
        if (player == null) return;
        if (player.getUserId() != null) {
            var profile = persistenceService.getUserProfile(player.getUserId());
            if (profile != null) name.set(profile.name());
        } else if (player.isBot()) {
            name.set("Bot " + (index + 1));
        } else {
            name.set("Joueur " + (index + 1));
        }
    }

    @Override public int getIndex() { return index; }
    @Override public ObservableValue<String> nameProperty() { return name; }
    @Override public String getName() { return name.get(); }
    @Override public ObservableValue<Boolean> activeProperty() { return active; }
    @Override public boolean isActive() { return active.get(); }
    @Override public ObservableValue<Boolean> lockedProperty() { return locked; }
    @Override public boolean isLocked() { return locked.get(); }
    @Override public ObservableValue<Image> pictureProperty() { return null; }
    @Override public Image getPicture() { return null; }
    @Override public ObservableValue<Boolean> currentPlayerProperty() { return currentPlayer; }
    @Override public boolean isCurrentPlayer() { return currentPlayer.get(); }
    @Override public ObservableValue<Integer> nextTreasureProperty() { return null; }

    @Override
    public OptionalInt getNextTreasure() {
        if (game.getSlot(index).getPlayer() == null) return OptionalInt.empty();
        List<Integer> draw = game.getSlot(index).getPlayer().getDeck().getDrawPile();
        if (draw.isEmpty()) return OptionalInt.empty();
        return OptionalInt.of(draw.get(0));
    }

    @Override public ObservableList<Integer> foundTreasuresProperty() { return foundTreasures; }
    @Override public List<Integer> getFoundTreasures() { return foundTreasures; }

    public void setLocked(boolean lo) { locked.set(lo); }
    public void setCurrentPlayer(boolean b) { currentPlayer.set(b); }

    @Override
    public void addPlayer() {

        name.set("Joueur " + (index + 1));
        game.getSlot(index).open(); // open(null) — sans UUID
        active.set(true);
    }

    @Override
    public void addPlayer(UUID profileId) {
        // Joueur avec profil : on passe l'UUID au slot
        game.getSlot(index).open(profileId);
        var profile = persistenceService.getUserProfile(profileId);
        if (profile != null) name.set(profile.name());
        active.set(true);
    }

    @Override
    public void addBot() {
        game.getSlot(index).open(true);
        refreshName();
        active.set(true);
    }

    @Override
    public void removePlayer() {
        name.set("Joueur " + (index + 1));
        game.getSlot(index).close();
        active.set(false);
    }
}