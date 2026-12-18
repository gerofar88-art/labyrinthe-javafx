package labyrinth.view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import labyrinth.model.GameState;
import labyrinth.viewmodel.GameViewModel;

public class MainView extends StackPane {
    private MazeView mazeView;

    public MainView(GameViewModel gameViewModel) {
        Button startBtn = new Button("Démarrer la partie");
        startBtn.setStyle("-fx-font-size: 20px; -fx-padding: 10 20;");
        startBtn.setOnAction(e -> gameViewModel.startGame());

        gameViewModel.stateProperty().addListener((obs, oldState, newState) -> {
            updateContent(gameViewModel, startBtn);
        });

        gameViewModel.mazeViewModelProperty().addListener((obs, old, newVal) -> {
            if (newVal != null) {
                updateContent(gameViewModel, startBtn);
            }
        });

        // État initial
        updateContent(gameViewModel, startBtn);
        
        setAlignment(Pos.CENTER);
    }

    private void updateContent(GameViewModel gameViewModel, Button startBtn) {
        getChildren().clear();
        GameState newState = gameViewModel.getState();
        
        if (newState == GameState.SETUP) {
            getChildren().add(startBtn);
        } else if (newState == GameState.GAME_OVER) {
            Button restartBtn = new Button("Joueur " + gameViewModel.getCurrentPlayer() + " a GAGNÉ !\nRecommencer ?");
            restartBtn.setStyle("-fx-font-size: 30px; -fx-text-alignment: center;");
            restartBtn.setOnAction(e -> gameViewModel.getMenuViewModel().newGame());
            getChildren().add(restartBtn);
        } else {
            // On ne crée MazeView que si MazeViewModel est dispo
            if (gameViewModel.getMazeViewModel() != null) {
                mazeView = new MazeView(gameViewModel.getMazeViewModel());
                getChildren().add(mazeView);
            } else {
                // Fallback ou chargement
                getChildren().add(new javafx.scene.control.Label("Chargement du labyrinthe..."));
            }
        }
    }
}
