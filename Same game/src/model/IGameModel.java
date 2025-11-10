package model;

import util.Direction;
import view.GameObserver;

public interface IGameModel
{
	
	/**
	 * 
	 * @param direction the direction to move the tiles.
	 * 
	 * @return true if the move changed the board, otherwise false
	 */
	boolean move(Direction direction);
	
	/**
	 * Checks if the player has reached the 2048
	 * 
	 * @return true if 2048 is present, false otherwise
	 */
	boolean hasWon();
	
	/**
	 * Checks if any move is possible
	 * @return true if at least one move is possible, false if game over
	 */
	boolean canMove();
	
	
	/**
	 * Gets the current game board as a 2D array of integers
	 * @return a copy of the game board
	 */
	int[][] getBoard();
	
	
	/**
	 * Gets the current score
	 * @return current score
	 */
	int getScore();
	
	
	/**
	 * Resets the game to the initial state.
	 */
	void reset();
	
	/**
	 * Adds an observer to be notified on game state changes.
	 * @param observer the observer to register
	 */
	void addObserver(GameObserver observer);
	
	/**
	 * Removes a registered observer 
	 *
	 * @param observer the observer to unregister
	 */
	void removeObserver(GameObserver observer);

	/**
	 * Returns the size of the board (e.g. 4 for a 4x4 board)
	 * @return size
	 */
	int getSize();
	
}