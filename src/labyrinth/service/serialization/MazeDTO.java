package labyrinth.service.serialization;

import labyrinth.model.Maze;
import labyrinth.model.MazeMove;
import labyrinth.model.Tile;
import labyrinth.util.collection.ArrayGrid;
import labyrinth.util.collection.Grid;

import java.util.List;
import java.util.ArrayList;

public class MazeDTO {
    private final List<Integer> fixedRows;
    private final List<Integer> fixedColumns;
    private final Grid<TileDTO> tiles;
    private final TileDTO extraTile;
    private final MazeMove forbiddenMove;

    //le constructeur
    public MazeDTO(Maze maze){
        this.fixedRows = new ArrayList<>(maze.getFixedRows());
        this.fixedColumns = new ArrayList<>(maze.getFixedColumns());

        this.extraTile = new TileDTO(maze.getExtraTile());
        this.forbiddenMove = maze.getForbiddenMove();

        Grid<Tile> grid1 = maze.getTiles();
        this.tiles = new ArrayGrid<>(grid1.getWidth(),grid1.getHeight());

        for(int r=0;r <grid1.getHeight();r++){
            for(int c=0;c< grid1.getWidth();c++){
                Tile tile1= grid1.get(c,r);
                if(tile1 != null){
                    this.tiles.set(c,r,new TileDTO(tile1));
                }
            }
        }
    }

    //methodes
    public Grid<TileDTO> getTiles() {return tiles;}
    public List<Integer> getFixRows() {return fixedRows;}
    public List<Integer> getFixColumns() {return fixedColumns;}
    public TileDTO getExtraTile() {return extraTile;}
    public MazeMove getForbiddenMove() {return forbiddenMove;}
}
