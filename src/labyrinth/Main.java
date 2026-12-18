package labyrinth;

import java.util.Set;

import labyrinth.model.Game;
import labyrinth.model.Maze;
import labyrinth.model.Tile;
import labyrinth.model.TileKind;
import labyrinth.model.Direction;
import labyrinth.model.None;
import labyrinth.model.Treasure;
import labyrinth.model.StartingPosition;
import labyrinth.util.MazeFormatter;
import labyrinth.util.collection.ArrayGrid;
import labyrinth.util.collection.*;

public class Main {
    public static void main(String[] args){
        // on regarde si on veut la version démo 4x4
        boolean demo = args.length > 0 && args[0].equals("4x4");
        
        // on lance la partie
        Game game = new Game(demo);

        // on ouvre les slots pour les joueurs (on en met 2 pour tester)
        game.getSlot(0).open();
        game.getSlot(1).open();
        
        // on initialise le jeu
        game.init();

        Maze maze = game.getMaze();
        MazeFormatter formatter = new MazeFormatter();
        
        // affichage du plateau
        System.out.println("Labyrinthe " + (demo ? "4x4" : "7x7") + ":");
        System.out.println(formatter.format(game));
    }
}