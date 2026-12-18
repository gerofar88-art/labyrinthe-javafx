package labyrinth.model.strategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import labyrinth.model.MazeMove;
import labyrinth.model.strategy.simulation.*;
import labyrinth.service.serialization.GameDTO;
import labyrinth.util.collection.Position;
import labyrinth.util.graph.Paths;

public class DefaultPlayStrategy implements PlayStrategy {
    private GameSimulation sim;
    private PlayerSimulation bot;
    private final Random rand = new Random();

    // Paramètres
    private static final int NB_CANDIDATES = 10;
    private static final int SIM_DEPTH = 3;
    private static final int NB_SIMS = 5;
    private static final double ALPHA = 0.5;

    @Override
    public Move getNextMove(GameDTO snapshot) {
        sim = new GameSimulation(snapshot);
        bot = sim.getCurrentPlayer();
        return computeNextMove();
    }

    private Move computeNextMove() {
        if (sim.hasWon(bot)) return null;

        List<ScoredMove> moves = computeMoves();
        if (moves.isEmpty()) return null;

        // Tri par score décroissant
        moves.sort((a, b) -> Integer.compare(b.score(), a.score()));

        // Deuxième passe : Monte-Carlo pour les meilleurs
        List<ScoredMove> candidates = moves.subList(0, Math.min(NB_CANDIDATES, moves.size()));
        ScoredMove best = null;

        for (ScoredMove m : candidates) {
            ScoredMove adjusted = adjust(m, SIM_DEPTH);
            if (best == null || adjusted.score() > best.score()) {
                best = adjusted;
            }
        }

        return best != null ? best.move() : moves.get(0).move();
    }

    private List<ScoredMove> computeMoves() {
        List<ScoredMove> res = new ArrayList<>();
        List<MazeMove> mazeMoves = sim.getValidMazeMoves();

        for (int rot = 0; rot < 4; rot++) {
            for (MazeMove mm : mazeMoves) {
                sim.modifyMaze(rot, mm);
                Paths<TileSimulation> paths = sim.computePaths();
                
                // On teste toutes les positions accessibles
                for (labyrinth.util.collection.Grid.Entry<TileSimulation> entry : sim.getMaze().getTiles()) {
                    TileSimulation tile = entry.value();
                    if (paths.isAccessible(tile)) {
                        Position pos = tile.getPosition();
                        sim.movePlayer(pos);
                        res.add(new ScoredMove(new Move(rot, mm, pos), getScore()));
                        sim.undoLastPlayerMove();
                    }
                }
                sim.undoLastMazeModification();
            }
        }
        return res;
    }

    private int getScore() {
        if (sim.hasWon(bot)) return 10000;
        if (sim.isGameOver()) return -10000;

        int n = bot.getDiscardPile().size();
        int d = sim.getDistanceToTarget(bot);
        return 100 * n - d;
    }

    private ScoredMove adjust(ScoredMove m, int depth) {
        sim.apply(m.move());
        int sum = 0;
        for (int i = 0; i < NB_SIMS; i++) {
            sum += simulate(depth);
        }
        sim.undoLastMove();
        
        int finalScore = (int) (m.score() + (ALPHA * sum) / NB_SIMS);
        return new ScoredMove(m.move(), finalScore);
    }

    private int simulate(int depth) {
        if (depth == 0 || sim.isGameOver()) return getScore();

        Move move = getBestRandomMove(5);
        if (move == null) return getScore();

        sim.apply(move);
        int res = simulate(depth - 1);
        sim.undoLastMove();
        return res;
    }

    private Move getBestRandomMove(int nb) {
        List<MazeMove> mazeMoves = sim.getValidMazeMoves();
        ScoredMove best = null;

        for (int i = 0; i < nb; i++) {
            int rot = rand.nextInt(4);
            MazeMove mm = mazeMoves.get(rand.nextInt(mazeMoves.size()));
            sim.modifyMaze(rot, mm);
            
            Paths<TileSimulation> paths = sim.computePaths();
            List<TileSimulation> targets = new ArrayList<>();
            for (labyrinth.util.collection.Grid.Entry<TileSimulation> entry : sim.getMaze().getTiles()) {
                TileSimulation t = entry.value();
                if (paths.isAccessible(t)) targets.add(t);
            }

            if (!targets.isEmpty()) {
                // On prend la position la plus proche de l'objectif
                TileSimulation bestTile = targets.get(0);
                int minD = sim.getDistanceToTarget(bestTile.getPosition(), sim.getCurrentPlayer());
                for (TileSimulation t : targets) {
                    int d = sim.getDistanceToTarget(t.getPosition(), sim.getCurrentPlayer());
                    if (d < minD) {
                        minD = d;
                        bestTile = t;
                    }
                }
                
                Position pos = bestTile.getPosition();
                sim.movePlayer(pos);
                int s = getScore();
                if (best == null || s > best.score()) {
                    best = new ScoredMove(new Move(rot, mm, pos), s);
                }
                sim.undoLastPlayerMove();
            }
            sim.undoLastMazeModification();
        }
        return best != null ? best.move() : null;
    }
}
