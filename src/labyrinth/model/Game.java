package labyrinth.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import labyrinth.model.strategy.DefaultPlayStrategy;
import labyrinth.model.strategy.Move;
import labyrinth.model.strategy.PlayStrategy;
import labyrinth.service.serialization.GameDTO;
import labyrinth.service.serialization.PlayerDTO;
import labyrinth.util.graph.Graph;
import labyrinth.util.graph.MazeToGraphAdapter;
import labyrinth.util.graph.Paths;
import labyrinth.util.observable.ObservableValue;
import labyrinth.util.observable.SimpleObservableValue;

public class Game {
    private final UUID id;
    private  Slot[] slots;
    private  Maze maze;
    private final SimpleObservableValue<GameState> state;
    private final SimpleObservableValue<Player> currentPlayer;
    private final SimpleObservableValue<Paths<Tile>> currentPaths;

    private static final PlayStrategy STRATEGY = new DefaultPlayStrategy();

    private boolean demo;

    public Game() {
        this(false);
    }

    public Game(boolean demo) {
        this.id = UUID.randomUUID();
        this.demo = demo;
        // on crée les 4 emplacements de joueurs
        this.slots = new Slot[4];
        for (int i = 0; i < 4; i++) {
            this.slots[i] = new Slot(this, i);
        }
        this.state = new SimpleObservableValue<>(GameState.SETUP);
        this.maze = null;
        this.currentPlayer = new SimpleObservableValue<>(null);
        this.currentPaths = new SimpleObservableValue<>(null);
    }

    public UUID getId() {
        return id;
    }

    public List<Slot> getSlots() {
        return List.of(slots);
    }

    public GameState getState(){
        return state.getValue();
    }

    public ObservableValue<GameState> stateProperty() {
        return state.asReadOnly();
    }

    public Slot getSlot(int index) {
        if (index >= 0 && index < 4) {
            return slots[index];
        }
        return null;
    }

    public Player getCurrentPlayer(){
        if (getState() == GameState.SETUP) {
            return null;
        }
        return currentPlayer.getValue();
    }

    public ObservableValue<Player> currentPlayerProperty() {
        return currentPlayer.asReadOnly();
    }

    private void updatePaths() {
        Player current = currentPlayer.getValue();
        if (maze != null && current != null) {
            Graph<Tile> graph = MazeToGraphAdapter.getGraph(maze);
            currentPaths.setValue(new Paths<>(graph, maze.getTile(current)));
        } else {
            currentPaths.setValue(null);
        }
    }

    public Paths<Tile> getPaths() {
        return currentPaths.getValue();
    }

    public ObservableValue<Paths<Tile>> pathsProperty() {
        return currentPaths.asReadOnly();
    }

    public Maze getMaze() {
        return maze;
    }

    public Tile getTile(Player player) {
        return maze.getTile(player);
    }

    //ajout des methodes de tp4
    //réinitialisition du jeu
    public void reset(){
        state.setValue(GameState.SETUP);
        currentPlayer.setValue(null);
        maze = null;
        // Close all slots to remove old players and allow adding new ones
        for (Slot slot:slots){
            if(slot.getPlayer()!= null){
                slot.close();
            }
        }
    }
    //inisialiser la partie(aléatoire labyrinth)
    public void init(){
        if(getState() != GameState.SETUP){throw new IllegalStateException();}

        // on crée le labyrinthe tout neuf
        this.maze =MazeBuilder.buildStandardMaze();

        // on met les joueurs sur leurs cases de départ
        for(Slot slot: slots){
            Player player = slot.getPlayer();
            if (player != null){
                maze.getStartingTile(player).addPlayer(player);
            }
        }
        
        // on choisit un joueur au hasard parmi ceux qui ont rejoint
        List<Player> activePlayers = new java.util.ArrayList<>();
        for (Slot slot : slots) {
            Player player = slot.getPlayer();
            if (player != null) {
                activePlayers.add(player);
                // Distribution des trésors (6 trésors par défaut si 4 joueurs, total 24)
                // Pour simplifier, on en donne 6 à chacun pour la démo/TP
                List<Integer> treasures = new ArrayList<>();
                for (int i = 0; i < 6; i++) treasures.add(player.getId() * 6 + i); 
                player.getDeck().init(treasures);
            }
        }

        if (activePlayers.isEmpty()) {
            throw new IllegalStateException("Il faut au moins un joueur pour commencer");
        }

        Random random = new Random();
        currentPlayer.setValue(activePlayers.get(random.nextInt(activePlayers.size())));

        updatePaths();
        // On s'assure que le labyrinthe est bien assigné avant de changer l'état
        state.setValue(GameState.MAZE_MOVE);
        // On laisse l'UI respirer avant de lancer le tour (surtout si c'est un bot)
        // Mais on le fait après un petit délai pour être sûr que l'UI a fini son rendu
        new Thread(() -> {
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            javafx.application.Platform.runLater(this::startTurn);
        }).start();
    }

    //tourne la tuile extra(supplementaire)
    public void rotateExtraTile(int nbTimes){
        if(getState() != GameState.MAZE_MOVE){throw new IllegalStateException();}
        // on remplace l'ancienne tuile par une nouvelle tournée
        maze.getExtraTile().rotate(nbTimes);
    }
    //insère la tuile extra dans labyrinth
    public void moveMaze(MazeMove move){
        if (getState() != GameState.MAZE_MOVE){throw new IllegalStateException();}
        maze.move(move);
        updatePaths();
        if (state.getValue() == GameState.MAZE_MOVE) {
            this.state.setValue(GameState.PLAYER_MOVE);
        }
    }
    //deplacer le joueur
    public void movePlayer(Tile tile){
        if (getState() != GameState.PLAYER_MOVE){throw new IllegalStateException();}

        // on regarde si la tuile est accessible (BFS)
        Paths<Tile> paths = currentPaths.getValue();
        if (paths == null || !paths.isAccessible(tile)) {
            return;
        }

        Player current = currentPlayer.getValue();
        maze.getTile(current).removePlayer(current);
        tile.addPlayer(current);
        
        // a-t-on trouvé un trésor ?
        if (tile.getContent() instanceof Treasure t) {
            Deck deck = current.getDeck();
            if (!deck.getDrawPile().isEmpty() && deck.getDrawPile().get(0) == t.id()) {
                System.out.println("Trouvé ! Trésor " + (char)('A' + t.id()) + " récupéré.");
                deck.discard();
            }
        }

        // gagné ? (tous les trésors ET retour à la case de départ)
        if(current.getDeck().getDrawPile().isEmpty() && tile == maze.getStartingTile(current)){
            state.setValue(GameState.GAME_OVER);
        }else { 
            // On ne change pas l'état si on est déjà en GAME_OVER ou autre état terminal
            if (state.getValue() == GameState.PLAYER_MOVE) {
                state.setValue(GameState.TURN_END);
            }
            
            // Pour les humains, on finit le tour automatiquement après un petit délai
            // Les bots gèrent déjà leur propre appel à endTurn() dans startTurn()
            if (!current.isBot() && state.getValue() == GameState.TURN_END) {
                new Thread(() -> {
                    try { Thread.sleep(800); } catch (InterruptedException ignored) {}
                    javafx.application.Platform.runLater(this::endTurn);
                }).start();
            }
        }
    }

    //met fin du tour
    public void endTurn(){
       if(getState() != GameState.TURN_END){throw new IllegalStateException();}
       
       // on cherche l'index du joueur actuel
        List<Player> playersA =new ArrayList<>();
       for (Slot slot: slots){
           if(slot.getPlayer() != null){
               playersA.add(slot.getPlayer());
           }
       }
       int currentIndex = playersA.indexOf(currentPlayer.getValue());

       
       // on passe au joueur suivant qui existe
        currentPlayer.setValue(playersA.get((currentIndex + 1)%playersA.size()));

        updatePaths();
       state.setValue(GameState.MAZE_MOVE);
       new Thread(() -> {
           try { Thread.sleep(200); } catch (InterruptedException ignored) {}
           javafx.application.Platform.runLater(this::startTurn);
       }).start();
    }

    public void startTurn() {
        Player current = currentPlayer.getValue();
        if (current != null && current.isBot() && state.getValue() == GameState.MAZE_MOVE) {
            new Thread(() -> {
                try { Thread.sleep(800); } catch (InterruptedException ignored) {}
                javafx.application.Platform.runLater(() -> {
                    // Double vérification de l'état car Platform.runLater est asynchrone
                    if (state.getValue() != GameState.MAZE_MOVE) return;

                    Move move = STRATEGY.getNextMove(new GameDTO(this));
                    if (move != null) {
                        rotateExtraTile(move.nbRotations());
                        moveMaze(move.mazeMove());
                        
                        // Petit délai avant de bouger le pion
                        new Thread(() -> {
                            try { Thread.sleep(800); } catch (InterruptedException ignored) {}
                            javafx.application.Platform.runLater(() -> {
                                if (state.getValue() != GameState.PLAYER_MOVE) return;
                                
                                movePlayer(maze.getTiles().get(move.destination()));
                                
                                // On s'assure de passer au tour suivant si on n'a pas gagné
                                if (state.getValue() != GameState.GAME_OVER) {
                                    if (state.getValue() == GameState.PLAYER_MOVE) {
                                        state.setValue(GameState.TURN_END);
                                    }
                                    if (state.getValue() == GameState.TURN_END) {
                                        endTurn();
                                    }
                                }
                            });
                        }).start();
                    } else {
                        // Si l'IA est vraiment bloquée, on force le passage
                        if (state.getValue() == GameState.MAZE_MOVE) {
                            state.setValue(GameState.PLAYER_MOVE);
                        }
                        if (state.getValue() == GameState.PLAYER_MOVE) {
                            state.setValue(GameState.TURN_END);
                        }
                        if (state.getValue() == GameState.TURN_END) {
                            endTurn();
                        }
                    }
                });
            }).start();
        }
    }

    public void updateFrom(GameDTO dto) {
        state.setValue(GameState.SETUP);
        List<Player> active = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            PlayerDTO pDto = dto.getPlayers().get(i);
            Slot slot = slots[i];
            if (pDto != null) {
                if (slot.getPlayer() == null) slot.open();
                slot.getPlayer().updateFrom(pDto);
                active.add(slot.getPlayer());
            } else if (slot.getPlayer() != null) {
                slot.close();
            }
        }

        this.maze = Maze.from(dto.getMaze(), active);
        this.state.setValue(dto.getState());

        if (dto.getCurrentPlayerIndex() != -1) {
            for (Player p : active) {
                if (p.getId() == dto.getCurrentPlayerIndex()) {
                    this.currentPlayer.setValue(p);
                    break;
                }
            }
        } else {
            this.currentPlayer.setValue(null);
        }
        updatePaths();
    }


}