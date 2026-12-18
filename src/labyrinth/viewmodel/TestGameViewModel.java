package labyrinth.viewmodel;

import javafx.beans.property.*;
import javafx.beans.value.ObservableValue;
import java.util.ArrayList;
import java.util.List;
import labyrinth.model.GameState;

public class TestGameViewModel implements GameViewModel {
    private final Property<String> titleProperty = new SimpleObjectProperty<>("Labyrinthe");
    private final ObjectProperty<TestMazeViewModel> mazeViewModel = new SimpleObjectProperty<>();
    private final IntegerProperty currentPlayer = new SimpleIntegerProperty(0);
    private final List<PlayerViewModel> playerViewModels = new ArrayList<>();
    private final ObjectProperty<GameState> state = new SimpleObjectProperty<>(GameState.SETUP);
    private final MenuViewModel menuViewModel = new TestMenuViewModel();

    public TestGameViewModel() {
        for (int i = 0; i < 4; i++) {
            playerViewModels.add(new TestPlayerViewModel(i));
        }
        playerViewModels.get(0).addPlayer();
        playerViewModels.get(1).addPlayer();
        state.addListener((obs, old, newState) -> {
            boolean locked = (newState != GameState.SETUP);
            for (PlayerViewModel pvm : playerViewModels) {
                ((TestPlayerViewModel)pvm).setLocked(locked);
            }
            if (mazeViewModel.get() != null) {
                mazeViewModel.get().setState(newState);
            }
        });
    }

    @Override public ObservableValue<String> titleProperty() { return titleProperty; }
    @Override public ObservableValue<GameState> stateProperty() { return state; }
    @Override public MenuViewModel getMenuViewModel() { return menuViewModel; }
    @Override public MazeViewModel getMazeViewModel() { return mazeViewModel.get(); }
    @Override public List<PlayerViewModel> getPlayersViewModel() { return playerViewModels; }
    @Override public ObservableValue<Integer> currentPlayerProperty() { return currentPlayer.asObject(); }
    @Override public String getTitle() { return titleProperty.getValue(); }
    @Override public GameState getState() { return state.get(); }
    @Override public int getCurrentPlayer() { return currentPlayer.get(); }
    @Override public ObservableValue<MazeViewModel> mazeViewModelProperty() { return (ObservableValue<MazeViewModel>) (Object) mazeViewModel; }

    @Override public void startGame() {
        if (state.get() == GameState.SETUP) {
            mazeViewModel.set(new TestMazeViewModel());
            state.set(GameState.MAZE_MOVE);
        }
    }

    public void setTitle(String title) { titleProperty.setValue(title); }
    public void setState(GameState newState) { state.set(newState); }
    public void setCurrentPlayer(int id) { currentPlayer.set(id); }
}
