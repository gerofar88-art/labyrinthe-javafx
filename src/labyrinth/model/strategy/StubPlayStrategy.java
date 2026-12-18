package labyrinth.model.strategy;

import labyrinth.service.serialization.GameDTO;
import labyrinth.model.MazeMove;
import labyrinth.util.collection.Position;
import java.util.List;

public class StubPlayStrategy implements PlayStrategy {
    @Override
    public Move getNextMove(GameDTO game) {
        int currentId = game.getCurrentPlayerIndex();
        
        // pas de rotation, pas de deplacement joueur (position actuelle)
        // on cherche un maze move valide (pas le forbidden)
        List<Integer> fixedCols = game.getMaze().getFixColumns();
        List<Integer> fixedRows = game.getMaze().getFixRows();
        
        // on prend le premier move qui n'est pas forbidden
        MazeMove mm = null;
        for (int i = 0; i < 7; i++) {
            boolean colFixed = false;
            for (int f : fixedCols) if (f == i) colFixed = true;
            if (!colFixed) {
                MazeMove m = new MazeMove(labyrinth.model.Direction.DOWN, i);
                if (!m.equals(game.getMaze().getForbiddenMove())) { mm = m; break; }
                m = new MazeMove(labyrinth.model.Direction.UP, i);
                if (!m.equals(game.getMaze().getForbiddenMove())) { mm = m; break; }
            }
            
            boolean rowFixed = false;
            for (int f : fixedRows) if (f == i) rowFixed = true;
            if (!rowFixed) {
                MazeMove m = new MazeMove(labyrinth.model.Direction.RIGHT, i);
                if (!m.equals(game.getMaze().getForbiddenMove())) { mm = m; break; }
                m = new MazeMove(labyrinth.model.Direction.LEFT, i);
                if (!m.equals(game.getMaze().getForbiddenMove())) { mm = m; break; }
            }
        }

        // Trouver la position actuelle du joueur
        Position pos = null;
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (game.getMaze().getTiles().get(c, r).getPlayers().contains(currentId)) {
                    pos = new Position(c, r);
                }
            }
        }
        
        return new Move(0, mm, pos);
    }
}
