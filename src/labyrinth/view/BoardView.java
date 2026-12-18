package labyrinth.view;

import javafx.beans.binding.Bindings;
import javafx.scene.layout.*;
import labyrinth.util.collection.Grid;
import labyrinth.viewmodel.CellViewModel;
import labyrinth.viewmodel.MazeViewModel;
import labyrinth.viewmodel.SlotViewModel;

public class BoardView extends StackPane {
    private final GridPane gridPane = new GridPane();

    public BoardView(MazeViewModel mazeViewModel) {
        getChildren().add(gridPane);
        Grid<CellViewModel> cells = mazeViewModel.getCellViewModels();
        int offset = 1;

        for (int row = 0; row < cells.getHeight(); row++) {
            for (int col = 0; col < cells.getWidth(); col++) {
                CellViewModel cellViewModel = cells.get(row, col);
                if (cellViewModel == null) {
                    throw new IllegalStateException(
                        "MazeViewModel returned a null CellViewModel at row=" + row + ", col=" + col +
                        ". Make sure the cell grid is fully initialized before building the board."
                    );
                }
                CellView cellView = new CellView(cellViewModel);
                gridPane.add(cellView, col + offset, row + offset);
            }
        }

        for (SlotViewModel svm : mazeViewModel.getSlotViewModels().values()) {
            SlotView slotView = new SlotView(svm, mazeViewModel.getExtraTileViewModel());
            int pos = svm.getMazeMove().index() + offset;
            switch (svm.getMazeMove().direction()) {
                case RIGHT -> gridPane.add(slotView, 0, pos);
                case LEFT  -> gridPane.add(slotView, cells.getWidth() + 2*offset - 1, pos);
                case DOWN  -> gridPane.add(slotView, pos, 0);
                case UP    -> gridPane.add(slotView, pos, cells.getHeight() + 2*offset - 1);
            }
        }

        gridPane.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        int totalCols = cells.getWidth() + 2;
        int totalRows = cells.getHeight() + 2;

        for (int i = 0; i < totalCols; i++) {
            ColumnConstraints cc = new ColumnConstraints();
            cc.setHgrow(Priority.ALWAYS);
            cc.setPercentWidth(100.0 / totalCols);
            gridPane.getColumnConstraints().add(cc);
        }
        for (int i = 0; i < totalRows; i++) {
            RowConstraints rc = new RowConstraints();
            rc.setVgrow(Priority.ALWAYS);
            rc.setPercentHeight(100.0 / totalRows);
            gridPane.getRowConstraints().add(rc);
        }

        gridPane.prefWidthProperty().bind(Bindings.min(widthProperty(), heightProperty()));
        gridPane.prefHeightProperty().bind(Bindings.min(widthProperty(), heightProperty()));
        gridPane.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
    }
}
