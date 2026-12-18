package labyrinth.model;

public enum Direction {
    //4 directions possible
    UP,
    RIGHT,
    DOWN,
    LEFT;

    //retourne la position opposée (pour verifier si 2tuiles se connectent)
    public Direction getOpposite() {
        return switch (this) {
            case UP -> DOWN;
            case RIGHT -> LEFT;
            case DOWN -> UP;
            case LEFT -> RIGHT;
        };
    }

    //tourner de n × 90
    public Direction getRotated(int nbTimes) {
        /*
        Direction[] values = values();
        int index = (this.ordinal() + nbTimes) % values.length;
        if (index < 0) index += values.length;
        return values[index];

         */
        return values()[((ordinal()+nbTimes)%4 +4)%4]; //+4 pour le negatif
    }

    // Alias utilisé par des test
    public Direction rotated(int nbTimes) {
        return getRotated(nbTimes);
    }

    //retourner en fonction d'une autre direction
    public Direction getRotated(Direction direction) {
        return switch (direction){
            case UP -> this;
            case RIGHT -> getRotated(1);
            case DOWN -> getRotated(2);
            case LEFT -> getRotated(-1);
        };
    }


}

/*
Direction.UP.getOpposite();
DOWN
 */
/*
----premiere methode--
Direction.UP.getRotated(1);  1
RIGHT
 */
/*
--2eme methode---
Direction.UP.getRotated(Direction.RIGHT);
RIGHT
 */