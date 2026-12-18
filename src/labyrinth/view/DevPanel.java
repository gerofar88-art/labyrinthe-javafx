package labyrinth.view;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import labyrinth.model.GameState;
import labyrinth.viewmodel.TestCellViewModel;
import labyrinth.viewmodel.TestGameViewModel;
import labyrinth.viewmodel.TestMazeViewModel;
import labyrinth.viewmodel.TestTileViewModel;

public class DevPanel extends VBox {
  public DevPanel(TestGameViewModel gameViewModel) {
    TextField titleTextField = new TextField(gameViewModel.getTitle());
    Button confirmButton = new Button("OK");
    confirmButton.setOnAction(event -> gameViewModel.setTitle(titleTextField.getText()));
    getChildren().add(new HBox(new Label("Titre:"), titleTextField, confirmButton));

    HBox curPlayerBox = new HBox(5);
    TextField playerField = new TextField("0");
    Button setPlayerBtn = new Button("Set CP");
    setPlayerBtn.setOnAction(e -> gameViewModel.setCurrentPlayer(Integer.parseInt(playerField.getText())));
    curPlayerBox.getChildren().addAll(new Label("Joueur:"), playerField, setPlayerBtn);
    getChildren().add(curPlayerBox);

    HBox stateBox = new HBox(5);
    ComboBox<GameState> stateCombo = new ComboBox<>();
    stateCombo.getItems().addAll(GameState.values());
    stateCombo.setValue(gameViewModel.getState());
    stateCombo.setOnAction(e -> gameViewModel.setState(stateCombo.getValue()));
    stateBox.getChildren().addAll(new Label("État:"), stateCombo);
    getChildren().add(stateBox);

    Button randomizeButton = new Button("Randomize");
    randomizeButton.setOnAction(event -> {
        if (gameViewModel.getMazeViewModel() instanceof TestMazeViewModel stub) {
            stub.randomize();
        }
    });
    
    Button rotateButton = new Button("Rotate All");
    rotateButton.setOnAction(event -> {
        if (gameViewModel.getMazeViewModel() instanceof TestMazeViewModel stub) {
            stub.rotateAll(1);
        }
    });

    Button addP1Btn = new Button("P1 -> (0,0)");
    addP1Btn.setOnAction(e -> {
        if (gameViewModel.getMazeViewModel() != null) {
            TestCellViewModel cell = (TestCellViewModel) gameViewModel.getMazeViewModel().getCellViewModels().get(0, 0);
            ((TestTileViewModel)cell.getTileViewModel()).addPlayer(0);
        }
    });

    getChildren().addAll(randomizeButton, rotateButton, addP1Btn);
    setSpacing(10);
  }
}
