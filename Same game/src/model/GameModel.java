package model;

import java.util.*;

import util.Direction;
import view.GameObserver;

public class GameModel implements IGameModel{
    /**
     * Initilaizes a new GameModel instance with an empty 4x4 board,
     * a score of zero, and tow randomly placed initial tiles.
     */
    public GameModel(int boardSize)
    {
    	BOARD_SIZE = boardSize;
        board = new int[BOARD_SIZE][BOARD_SIZE];
        gameObservers = new ArrayList<GameObserver>();
        random = new Random();
        reset();
    }

	/**
	 * Attempt to move the tiles on the board  in the given direction.
     * Tiles merge if they have the same value
     * 
	 * @param direction the direction to move the tiles.
	 * 
	 * @return true if the move changed the board, otherwise false
	 */
    @Override
	public boolean move(Direction direction)
    {
        MoveHandler2048 moveHandler = new MoveHandler2048(board, score, BOARD_SIZE);
        boolean moved = moveHandler.applyMove(direction);
        // notify the observers
        if (moved)
        {
            score += moveHandler.getUpdatedScore();
            generateRandomTiles();
            if (checkForWin()) won = true;
            if (!canMove()) lost = true;
            notifyObservers();
        }
        return moved;
    }
	
	/**
	 * Determines whether hte player has won the game by reaching the 2048 tiles
	 * 
	 * @return {@code true} if 2048 is present, false otherwise
	 */
    @Override
	public boolean hasWon()
    {
        return won;
    }
	
	/**
	 * Determines if any further moves are possible (empty tiles or mergable tiles available).
     * 
	 * @return true if at least one move is possible, false if game over
	 */
	@Override
    public boolean canMove()
    {
        return hasEmptyTiles() || hasMergableTiles();
    }
	
	
	/**
	 * Retrieves a copy of the current game board
     * 
	 * @return a copy of the game board
	 */
    @Override
	public int[][] getBoard()
    {
        int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++)
            copy[i] = board[i].clone();
        return copy;
    }
	
	
	/**
	 * Retrieves the player's current score
     * 
	 * @return current score
	 */
	@Override
    public int getScore()
    {
        return score;
    }

	/**
	 * Retrieves the size of the game board.
     * 
	 * @return the board size
	 */
    @Override
	public int getSize()
    {
        return BOARD_SIZE;
    }
	
	/**
	 * Resets the game stats to its initial configuration:
     * clears the board, resets the score, and places two random tiles.
	 */
	@Override
    public void reset()
    {
        for (int i = 0; i < BOARD_SIZE; i++)
        {
            for (int j = 0; j < BOARD_SIZE; j++)
                board[i][j] = 0;
        }
        score = 0;
        won = false;
        lost = false;
        generateRandomTiles();
        notifyObservers();
    }
	
	/**
	 * Registers an observer to receive notifications when the game state changes.
     * 
	 * @param observer the observer to register
	 */
    @Override
	public void addObserver(GameObserver observer)
    {
        if (!gameObservers.contains(observer)) gameObservers.add(observer);
    }
	
	/**
	 * Unregisters an observer so it no longer receives state-change notifications.
	 *
	 * @param observer the observer to unregister
	 */
    @Override
	public void removeObserver(GameObserver observer)
    {
        if (gameObservers.contains(observer)) gameObservers.remove(observer);
    }

    /**
     * Checks if the game has ended due to no moves left (loss condition).
     * 
     * @return ture if the player has lost, false otherwise
     */
    public boolean isLost()
    {
        return lost;
    }
	
    /**
     * Determines if the game is currently active
     * 
     * @return true if the game is still running
     */
    public boolean isRunning()
    {
        return !lost && !won;
    }

    private boolean checkForWin() {
        for (int[] row : board)
            for (int val : row)
                if (val == 2048) return true;
        return false;
    }
    

    private boolean hasEmptyTiles()
    {
        for (int i = 0; i < getSize(); i++)
        {
            for (int j = 0; j < getSize(); j++)
            {
                if (this.board[i][j] == 0)
                    return true;
            }
        }
        return false;
    }

    private boolean hasMergableTiles()
    {
        for (int row = 0; row < BOARD_SIZE; row++)
        {
            for (int col = 0; col < BOARD_SIZE; col++)
            {
                // check right
                if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) return true;
                // check down                
                if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) return true;
            }
        }

        return false;
    }


    private void generateRandomTiles()
    {
        ArrayList<Integer[]> emp = emptyTiles();
        if (emp.isEmpty() && !hasMergableTiles())
        {
            lost = true;
            notifyObservers();
            return;
        }
        Integer[] ind = emp.get(random.nextInt(emp.size()));
        board[ind[0]][ind[1]] = (random.nextInt(2) + 1) * 2;
    }

    private ArrayList<Integer[]> emptyTiles()
    {
        ArrayList<Integer[]> emp = new ArrayList<>();
        for (int i = 0; i < BOARD_SIZE; i++)
        {
            for (int j = 0; j < BOARD_SIZE; j++)
            {
                if (board[i][j] == 0)
                {
                    emp.add(new Integer[] {i, j});
                }
            }
        }
        return emp;
    }

    private void notifyObservers()
    {
        for (GameObserver go : gameObservers)
            go.update();
    }

    private int[][] board;
    private final int BOARD_SIZE;
    private ArrayList<GameObserver> gameObservers;
    private Random random;
    private boolean won, lost;
    private int score;

}
