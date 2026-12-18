package labyrinth.model;

//deplacement du labyrinth
public record MazeMove(Direction direction,int index) {
    public MazeMove getOpposite(){
        return new MazeMove(direction.getOpposite(),index);
    }
}
