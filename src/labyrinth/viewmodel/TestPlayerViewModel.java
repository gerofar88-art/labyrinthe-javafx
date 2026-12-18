package labyrinth.viewmodel;

import javafx.beans.property.*;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import java.util.List;
import java.util.OptionalInt;

public class TestPlayerViewModel implements PlayerViewModel {
    private final int index;
    private final StringProperty name = new SimpleStringProperty();
    private final BooleanProperty active = new SimpleBooleanProperty(false);
    private final BooleanProperty locked = new SimpleBooleanProperty(false);
    private final ObjectProperty<Image> picture = new SimpleObjectProperty<>();
    private final BooleanProperty currentPlayer = new SimpleBooleanProperty(false);
    private final IntegerProperty nextTreasure = new SimpleIntegerProperty(-1);
    private final ObservableList<Integer> foundTreasures = FXCollections.observableArrayList();

    public TestPlayerViewModel(int index) {
        this.index = index;
        this.name.set("Joueur " + (index + 1));
    }

    @Override public int getIndex() { return index; }
    @Override public ObservableValue<String> nameProperty() { return name; }
    @Override public String getName() { return name.get(); }
    @Override public ObservableValue<Boolean> activeProperty() { return active; }
    @Override public boolean isActive() { return active.get(); }
    @Override public ObservableValue<Boolean> lockedProperty() { return locked; }
    @Override public boolean isLocked() { return locked.get(); }
    @Override public ObservableValue<Image> pictureProperty() { return picture; }
    @Override public Image getPicture() { return picture.get(); }
    @Override public ObservableValue<Boolean> currentPlayerProperty() { return currentPlayer; }
    @Override public boolean isCurrentPlayer() { return currentPlayer.get(); }
    @Override public ObservableValue<Integer> nextTreasureProperty() { return nextTreasure.asObject(); }
    @Override public OptionalInt getNextTreasure() { 
        return nextTreasure.get() == -1 ? OptionalInt.empty() : OptionalInt.of(nextTreasure.get()); 
    }
    @Override public ObservableList<Integer> foundTreasuresProperty() { return foundTreasures; }
    @Override public List<Integer> getFoundTreasures() { return foundTreasures; }

    public void setLocked(boolean locked) { this.locked.set(locked); }
    @Override public void addPlayer() { this.active.set(true); }
    @Override public void addBot() { 
        this.name.set(getName() + " (Bot)");
        this.active.set(true); 
    }
    @Override public void removePlayer() { this.active.set(false); }
    @Override
    public void addPlayer(java.util.UUID profileId) {
        this.active.set(true);
    }
}
