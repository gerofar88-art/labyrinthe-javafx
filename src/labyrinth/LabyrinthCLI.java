package labyrinth;

import labyrinth.model.*;
import labyrinth.util.MazeFormatter;
import labyrinth.util.graph.Paths;

import java.util.List;
import java.util.Scanner;

public class LabyrinthCLI {
    private final Game game;
    private final MazeFormatter formatter;
    private final Scanner scanner;

    public LabyrinthCLI() {
        this.game = new Game();
        this.formatter = new MazeFormatter();
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("--- Labyrinthe ---");
        
        setupPlayers();
        game.init();
        if (game.getCurrentPlayer().isBot()) {
            game.startTurn();
        }

        while (game.getState() != GameState.GAME_OVER) {
            playTurn();
        }

        System.out.println("\n--- PARTIE FINIE ---");
        System.out.println(formatter.format(game));
        System.out.println("Bravo " + game.getCurrentPlayer() + ", tu as gagné !");
    }

    private void setupPlayers() {
        int nb = 0;
        while (nb < 1 || nb > 4) {
            System.out.print("Nombre de joueurs (1-4) : ");
            String input = scanner.nextLine();
            try {
                nb = Integer.parseInt(input);
                if (nb < 1 || nb > 4) {
                    System.out.println("Entre 1 et 4 joueurs s'il te plaît.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Il faut un nombre !");
            }
        }

        int bots = -1;
        while (bots < 0 || bots > nb) {
            System.out.print("Nombre de bots (0-" + nb + ") : ");
            try {
                bots = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Il faut un nombre !");
            }
        }

        for (int i = 0; i < nb; i++) {
            boolean isBot = i >= (nb - bots);
            game.getSlot(i).open(isBot);
            System.out.println("Joueur P" + i + (isBot ? " (Bot)" : "") + " ajouté.");
        }
    }

    private void playTurn() {
        // on montre le plateau
        System.out.println("\n" + formatter.format(game));
        System.out.println("Tour de : " + game.getCurrentPlayer());
        
        Player p = game.getCurrentPlayer();
        if (!p.getDeck().getDrawPile().isEmpty()) {
            int target = p.getDeck().getDrawPile().get(0);
            System.out.println("Objectif : " + (char)('A' + target));
        }

        if (p.isBot()) {
            System.out.println("Le bot réfléchit...");
            // Le tour du bot est géré par Game.startTurn() appelé lors de endTurn() 
            // ou manuellement ici pour le premier tour si nécessaire
            // Mais normalement startTurn() s'en occupe.
            // Si on est bloqué ici c'est que le bot n'a pas encore joué.
            // On s'assure que le bot joue.
            if (game.getState() == GameState.PLAYER_MOVE || game.getState() == GameState.MAZE_MOVE) {
                 // Game.startTurn() aurait dû être appelé.
            }
            // Pour la CLI, on attend juste que l'état passe à TURN_END
        } else {
            handleRotation();
            handleMazeMove();
            System.out.println("\n" + formatter.format(game));
            handlePlayerMove();
        }

        if (game.getState() == GameState.TURN_END) {
            game.endTurn();
        }
    }

    private void handleRotation() {
        boolean ok = false;
        while (!ok) {
            System.out.print("Rotation tuile extra (0-3) : ");
            String s = scanner.nextLine();
            try {
                int n = Integer.parseInt(s);
                if (n >= 0 && n <= 3) {
                    game.rotateExtraTile(n);
                    ok = true;
                } else {
                    System.out.println("Entre 0 et 3 !");
                }
            } catch (Exception e) {
                System.out.println("Nombre invalide.");
            }
        }
    }

    private void handleMazeMove() {
        boolean ok = false;
        while (!ok) {
            System.out.println("Où insérer ? (ex: RIGHT 1)");
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            String[] parts = input.split("\\s+");
            
            if (parts.length == 2) {
                try {
                    Direction dir = Direction.valueOf(parts[0].toUpperCase());
                    int idx = Integer.parseInt(parts[1]);
                    
                    game.moveMaze(new MazeMove(dir, idx));
                    ok = true;
                } catch (Exception e) {
                    System.out.println("Erreur : direction ou index invalide.");
                }
            } else {
                System.out.println("Format: DIRECTION INDEX");
            }
        }
    }

    private void handlePlayerMove() {
        Paths<Tile> paths = game.getPaths();
        Maze maze = game.getMaze();
        
        System.out.println("Déplacement (x y) ou 'STAY' :");
        
        boolean ok = false;
        while (!ok) {
            System.out.print("> ");
            String in = scanner.nextLine().trim();
            
            if (in.equalsIgnoreCase("STAY")) {
                game.movePlayer(maze.getTile(game.getCurrentPlayer()));
                ok = true;
            } else {
                String[] p = in.split("\\s+");
                if (p.length == 2) {
                    try {
                        int x = Integer.parseInt(p[0]);
                        int y = Integer.parseInt(p[1]);
                        
                        if (x >= 0 && x < maze.getTiles().getWidth() && y >= 0 && y < maze.getTiles().getHeight()) {
                            Tile t = maze.getTiles().get(x, y);
                            if (paths.isAccessible(t)) {
                                game.movePlayer(t);
                                ok = true;
                            } else {
                                System.out.println("Impossible d'aller là !");
                            }
                        } else {
                            System.out.println("Hors limites.");
                        }
                    } catch (Exception e) {
                        System.out.println("Coordonnées invalides.");
                    }
                } else {
                    System.out.println("Entre 'x y' ou 'STAY'.");
                }
            }
        }
    }

    public static void main(String[] args) {
        new LabyrinthCLI().run();
    }
}
