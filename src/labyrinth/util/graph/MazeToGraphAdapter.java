package labyrinth.util.graph;
import labyrinth.model.Direction;
import labyrinth.model.Maze;
import labyrinth.model.Position;
import labyrinth.model.Tile;
import labyrinth.util.collection.Grid;

public class MazeToGraphAdapter {
    public static Graph<Tile> getGraph(Maze maze) {
        Graph<Tile> graph = new Graph<>();
        Grid<Tile> tiles = maze.getTiles();
        int width = tiles.getWidth();
        int height = tiles.getHeight();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                Tile currentTile = tiles.get(x, y);
                graph.addNode(currentTile);
                Position currentPos = new Position(y, x); // Attention: Position(row, col) donc (y, x)

                for (Direction d : currentTile.getExits()) {
                    Position neighborPos = currentPos.move(d);
                    int nx = neighborPos.col();
                    int ny = neighborPos.row();

                    if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                        Tile neighborTile = tiles.get(nx, ny);
                        if (neighborTile.getExits().contains(d.getOpposite())) {
                            graph.addEdge(currentTile, neighborTile);
                        }
                    }
                }
            }
        }
        return graph;
    }
}
