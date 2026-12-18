package labyrinth.viewmodel;

import javafx.beans.property.*;
import javafx.beans.value.ObservableValue;
import labyrinth.model.Game;
import labyrinth.model.GameState;
import labyrinth.service.Services;
import java.util.ArrayList;
import java.util.List;

public class BaseGameViewModel implements GameViewModel {

    private final Game game;
    private final Services services;
    private final Property<String> titleProperty = new SimpleObjectProperty<>("Labyrinthe");
    private final ObjectProperty<GameState> state;
    private final ObjectProperty<BaseMazeViewModel> mazeViewModel = new SimpleObjectProperty<>();
    private final IntegerProperty currentPlayer = new SimpleIntegerProperty(0);
    private final List<PlayerViewModel> playerViewModels = new ArrayList<>();
    private final MenuViewModel menuViewModel;
    private final UserProfilesViewModel userProfilesViewModel;

    public BaseGameViewModel(Game game, Services services) {
        this.game = game;
        this.services = services;
        this.state = new SimpleObjectProperty<>(game.getState());
        this.userProfilesViewModel = new BaseUserProfilesViewModel(services.getPersistenceService(), game);
        this.menuViewModel = new BaseMenuViewModel(game, services);

        for (int i = 0; i < 4; i++) {
            playerViewModels.add(new BasePlayerViewModel(i, game, services.getPersistenceService()));
        }

        game.stateProperty().addListener((obs, old, newState) -> {
            if (newState != GameState.SETUP && mazeViewModel.get() == null && game.getMaze() != null) {
                mazeViewModel.set(new BaseMazeViewModel(game, state));
            }
            state.set(newState);
        });

        game.currentPlayerProperty().addListener((obs, old, newPlayer) -> {
            if (newPlayer != null) {
                currentPlayer.set(newPlayer.getId());
                for (PlayerViewModel pvm : playerViewModels) {
                    BasePlayerViewModel bpvm = (BasePlayerViewModel) pvm;
                    bpvm.setCurrentPlayer(bpvm.getIndex() == newPlayer.getId());
                }
                services.getDialogService().displayMessage("C'est au joueur " + (newPlayer.getId() + 1) + " !");
            }
        });

        state.addListener((obs, old, newState) -> {
            boolean isLocked = (newState != GameState.SETUP);
            for (PlayerViewModel pvm : playerViewModels) {
                ((BasePlayerViewModel) pvm).setLocked(isLocked);
            }
        });

        if (game.getCurrentPlayer() != null) {
            currentPlayer.set(game.getCurrentPlayer().getId());
        }

        if (game.getMaze() != null) {
            mazeViewModel.set(new BaseMazeViewModel(game, state));
        }
    }

    public UserProfilesViewModel getUserProfilesViewModel() {
        return userProfilesViewModel;
    }

    @Override public ObservableValue<String> titleProperty() { return titleProperty; }
    @Override public String getTitle() { return (String) titleProperty.getValue(); }
    @Override public ObservableValue<GameState> stateProperty() { return state; }
    @Override public GameState getState() { return state.get(); }
    @Override public MenuViewModel getMenuViewModel() { return menuViewModel; }
    @Override public MazeViewModel getMazeViewModel() { return mazeViewModel.get(); }
    @Override public List<PlayerViewModel> getPlayersViewModel() { return playerViewModels; }
    @Override public ObservableValue<Integer> currentPlayerProperty() { return currentPlayer.asObject(); }
    @Override public int getCurrentPlayer() { return currentPlayer.get(); }
    @Override public ObservableValue<MazeViewModel> mazeViewModelProperty() { return (ObservableValue<MazeViewModel>) (Object) mazeViewModel; }

    @Override
    public void startGame() {
        if (state.get() == GameState.SETUP) {
            services.getDialogService().displayMessage("Début de la partie !");
            game.init();
            
            // On s'assure que le MazeViewModel est créé si le jeu est prêt
            if (mazeViewModel.get() == null && game.getMaze() != null) {
                mazeViewModel.set(new BaseMazeViewModel(game, state));
            }
            
            // On synchronise l'état final
            state.set(game.getState());
        }
    }
}