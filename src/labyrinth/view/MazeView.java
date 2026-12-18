package labyrinth.view;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import labyrinth.model.GameState;
import labyrinth.viewmodel.MazeViewModel;
import labyrinth.viewmodel.SlotViewModel;

public class MazeView extends StackPane {
    private final TileView mobileTileView;

    public MazeView(MazeViewModel mazeViewModel) {
        BoardView boardView = new BoardView(mazeViewModel);
        TileView staticExtraTile = new TileView(mazeViewModel.getExtraTileViewModel());
        staticExtraTile.maxWidthProperty().bind(boardView.widthProperty().divide(9));
        staticExtraTile.maxHeightProperty().bind(boardView.heightProperty().divide(9));

        staticExtraTile.visibleProperty().bind(mazeViewModel.stateProperty().map(s ->
                s == GameState.MAZE_MOVE || s == GameState.PLAYER_MOVE || s == GameState.TURN_END
        ));

    // Calque statique pour la tuile libre
    StackPane staticContainer = new StackPane(staticExtraTile);
    staticContainer.setPickOnBounds(false);
    staticContainer.setMouseTransparent(true);

        StackPane baseLayer = new StackPane(boardView, staticContainer);
        StackPane.setAlignment(staticExtraTile, Pos.BOTTOM_LEFT);
        StackPane.setMargin(staticExtraTile, new Insets(0, 0, 20, 20));
        getChildren().add(baseLayer);

    // Calque mobile qui suit la souris
    Pane mobileLayer = new Pane();
    mobileLayer.setPickOnBounds(false);
    mobileLayer.setMouseTransparent(true);
    mobileTileView = new TileView(mazeViewModel.getExtraTileViewModel());
    mobileTileView.setMouseTransparent(true);
        mobileTileView.maxWidthProperty().bind(boardView.widthProperty().divide(9));
        mobileTileView.maxHeightProperty().bind(boardView.heightProperty().divide(9));
        mobileLayer.getChildren().add(mobileTileView);

        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(mobileLayer.widthProperty());
        clip.heightProperty().bind(mobileLayer.heightProperty());
        mobileLayer.setClip(clip);
        getChildren().add(mobileLayer);

    // Visibilité de la tuile mobile (seulement en MAZE_MOVE et si pas sur un slot)
    mobileTileView.visibleProperty().bind(Bindings.createBooleanBinding(
            () -> mazeViewModel.getState() == GameState.MAZE_MOVE && 
                  isHover() && 
                  mazeViewModel.getSlotViewModels().values().stream().noneMatch(SlotViewModel::isActive),
            mazeViewModel.stateProperty(), hoverProperty(), 
            Bindings.concat(mazeViewModel.getSlotViewModels().values().stream().map(SlotViewModel::activeProperty).toArray())
        ));

    // Suivi du curseur
    setOnMouseMoved(e -> {
            double hw = mobileTileView.getBoundsInLocal().getWidth() / 2;
            double hh = mobileTileView.getBoundsInLocal().getHeight() / 2;
            mobileTileView.relocate(e.getX() - hw, e.getY() - hh);
        });

    // Rotation au clavier et à la molette
    setOnMouseEntered(e -> requestFocus());
    setOnScroll((ScrollEvent e) -> {
            if (mazeViewModel.getState() == GameState.MAZE_MOVE) {
                mazeViewModel.rotateExtraTile(e.getDeltaY() > 0 ? -1 : 1);
            }
        });

        setFocusTraversable(true);
        setOnKeyPressed(e -> {
            if (mazeViewModel.getState() == GameState.MAZE_MOVE) {
                switch (e.getCode()) {
                    case A -> mazeViewModel.rotateExtraTile(-1);
                    case E -> mazeViewModel.rotateExtraTile(1);
                }
            }
        });

        hoverProperty().addListener((obs, o, n) -> { if (n) requestFocus(); });
    }
}
