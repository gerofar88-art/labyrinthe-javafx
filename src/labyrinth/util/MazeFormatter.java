package labyrinth.util;

import labyrinth.model.*;
import labyrinth.util.collection.Grid;
import java.util.ArrayList;
import java.util.List;

public class MazeFormatter {
    //affiche une tuile en ASCII
    public String format(Tile tile){
        if(tile == null) {
            return "           \n".repeat(4) + "           ";
        }
        // on regarde où sont les sorties (haut, bas, gauche, droite)
        boolean up = tile.getExits().contains(Direction.UP);
        boolean down = tile.getExits().contains(Direction.DOWN);
        boolean left = tile.getExits().contains(Direction.LEFT);
        boolean right = tile.getExits().contains(Direction.RIGHT);

        // on regarde ce qu'il y a au milieu de la tuile
        Content content = tile.getContent();
        String center = " ";
        if (content instanceof None) {
            center = " ";
        } else if (content instanceof Treasure t) {
            center = String.valueOf((char) ('A' + t.id()));
        } else if (content instanceof StartingPosition s) {
            // si le joueur est là, on cache le chiffre de départ
            center = tile.getPlayers().stream().anyMatch(p -> p.getId() == s.id()) ? " " : String.valueOf(s.id());
        }

        // on gère l'affichage des joueurs (P0, P1, etc.)
        String playersStr = "";
        if (!tile.getPlayers().isEmpty()) {
            StringBuilder pb = new StringBuilder();
            for (Player p : tile.getPlayers()) {
                pb.append(p.getId());
            }
            playersStr = pb.toString();
        }

        StringBuilder s= new StringBuilder();
        // bordure du haut
        s.append("\u250C\u2500\u2500\u2500");
        s.append(up ? "   " : "\u2500\u2500\u2500");
        s.append("\u2500\u2500\u2500\u2510\n");

        // ligne avec les joueurs
        if (!playersStr.isEmpty()) {
            s.append("\u2502 P").append(String.format("%-1s", playersStr)).append("      \u2502\n");
        } else {
            s.append("\u2502         \u2502\n");
        }

        // ligne du milieu avec le trésor ou le chiffre
        s.append(left ? " " : "\u2502");
        s.append("    ").append(center).append("    ");
        s.append(right ? " " : "\u2502").append("\n");

        // ligne vide
        s.append("\u2502         \u2502\n");

        // bordure du bas
        s.append("\u2514\u2500\u2500\u2500");
        s.append(down ? "   " : "\u2500\u2500\u2500");
        s.append("\u2500\u2500\u2500\u2518");

        return s.toString();
    };

    //affiche labyrinth
    public String format(Maze maze){
        Grid<Tile> grid = maze.getTiles();
        int h= grid.getHeight();
        int w= grid.getWidth();

        StringBuilder sb=new StringBuilder();
        for (int y=0; y<h; y++){
            List<String[]> parts = new ArrayList<>();

            for (int x=0; x<w; x++){
                Tile tile = grid.get(x,y);
                String[] line = format(tile).split("\n");
                parts.add(line);
            }
            int tileH = parts.get(0).length;
            for (int l=0;l<tileH ;l++){
                for (int x=0; x<w; x++){
                    if(x>0) sb.append(" ");
                    sb.append(parts.get(x)[l]);
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }
    //affiche
    public String format(Game game){
        StringBuilder sb = new StringBuilder();

        sb.append("état:").append(game.getState()).append("\n");
        //joueur courant
        if(game.getCurrentPlayer() != null){
            sb.append("Jpueur courant: P").append(game.getCurrentPlayer().getId()).append("\n");
        }
        //labyrinth
        if(game.getMaze() != null){
            sb.append(format(game.getMaze())).append("\n");
             sb.append("Tuile extra: \n");
             sb.append(format(game.getMaze().getExtraTile())).append("\n");
            //mouvement
            if(game.getMaze().getForbiddenMove() != null){
                MazeMove forbidden = game.getMaze().getForbiddenMove();
                sb.append("Mouvement interdit :").append(forbidden.direction()).append(",index").append(forbidden.index())
                        .append("\n");
            }
        }
       return sb.toString();
    }
}