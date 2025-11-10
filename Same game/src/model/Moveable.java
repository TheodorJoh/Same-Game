package model;

import util.Direction;

public interface Moveable 
{
    /**
     * Applies a move in a given direction on the board
     */
    boolean applyMove(Direction direction);
}
