package labyrinth.model;

//les états du jeu
public enum GameState {
    SETUP, //inisialisation
    MAZE_MOVE, //deplacement du labyrinth
    PLAYER_MOVE, //deplacement du joueur courant
    TURN_END, //fin du tour
    GAME_OVER; //partie terminée
}
