package model;

import util.Direction;

public class MoveHandler2048 implements Moveable {
    
    public MoveHandler2048(int[][] aBoard, int aScore, int aSize )
    {
        board = aBoard;
        SIZE = aSize;
        merged = new boolean[SIZE][SIZE];
        score = 0;
    }


    public boolean applyMove(Direction direction)
    {
        resetMerrgedmatrix();
        return switch(direction)
        {
            case UP -> moveUp();
            case DOWN -> moveDown();
            case LEFT -> moveLeft();
            case RIGHT -> moveRight();
        };
    }

    /*
    private boolean moveLeft(){
    	boolean moved = false;
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if(board[row][col]==0){
                    for (int i = col+1; i < SIZE; i++) {
                        if(board[row][i]!=0){
                            board[row][col]=board[row][i];
                            board[row][i]=0;
                            moved = true;
                            break;
                        }
                    }
                }
                else{
                    for (int i = col+1; i < SIZE; i++) {
                        if(board[row][i]!=0){
                            if(board[row][i] == board[row][col]) {
                                board[row][col] *= 2;
                                score += board[row][col];
                                board[row][i] = 0;
                                moved = true;
                            }
                            break;
                        }
                    }
                }
            }
        }
        return moved;
    }
    */
    private boolean moveLeft()
    {
    	boolean moved = false;
    	for (int row = 0; row < SIZE; row++)
    	{
    		int[] current = new int[SIZE];
    		int index = 0;
    		
    		
    		// Step 1: Compress -- extract all zeros
    		for (int col = 0; col < SIZE; col++)
    		{
    			if (board[row][col] != 0)
    				current[index++] = board[row][col];
    		}
    	
    	
    		// Step 2: Merge
    		int[] mergedRow = new int[SIZE];
    		int mergedIndex = 0;
    		for (int i = 0; i < SIZE; i++)
    		{
    			if (i < SIZE - 1 && current[i] == current[i + 1] && current[i] != 0)
    			{
    				mergedRow[mergedIndex++] = current[i] * 2;
    				score += current[i] * 2;
    				i++; // skip next;
    				moved = true;
    			}
    			else if (current[i] != 0)
    			{
    				mergedRow[mergedIndex++] = current[i];
    			}
    		}
    		
    		// Step 3: write back to board
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] != mergedRow[col]) {
                    board[row][col] = mergedRow[col];
                    moved = true;
                }
            }
        }
    	return moved;
    }
    
    private boolean moveRight() {
        boolean moved = false;

        for (int row = 0; row < SIZE; row++) {
            int[] current = new int[SIZE];
            int index = 0;
            for (int col = SIZE - 1; col >= 0; col--) {
                if (board[row][col] != 0) {
                    current[index++] = board[row][col];
                }
            }

            int[] mergedRow = new int[SIZE];
            int mergedIndex = 0;
            for (int i = 0; i < index; i++) {
                if (i + 1 < index && current[i] == current[i + 1]) {
                    mergedRow[mergedIndex++] = current[i] * 2;
                    score += current[i] * 2;
                    i++;
                    moved = true;
                } else {
                    mergedRow[mergedIndex++] = current[i];
                }
            }

            for (int col = SIZE - 1, i = 0; col >= 0; col--, i++) {
                if (board[row][col] != mergedRow[i]) {
                    board[row][col] = mergedRow[i];
                    moved = true;
                }
            }
        }

        return moved;
    }
    

    private boolean moveUp() {
        boolean moved = false;

        for (int col = 0; col < SIZE; col++) {
            int[] current = new int[SIZE];
            int index = 0;
            for (int row = 0; row < SIZE; row++) {
                if (board[row][col] != 0) {
                    current[index++] = board[row][col];
                }
            }

            int[] mergedCol = new int[SIZE];
            int mergedIndex = 0;
            for (int i = 0; i < index; i++) {
                if (i + 1 < index && current[i] == current[i + 1]) {
                    mergedCol[mergedIndex++] = current[i] * 2;
                    score += current[i] * 2;
                    i++;
                    moved = true;
                } else {
                    mergedCol[mergedIndex++] = current[i];
                }
            }

            for (int row = 0; row < SIZE; row++) {
                if (board[row][col] != mergedCol[row]) {
                    board[row][col] = mergedCol[row];
                    moved = true;
                }
            }
        }

        return moved;
    }

    private boolean moveDown() {
        boolean moved = false;

        for (int col = 0; col < SIZE; col++) {
            int[] current = new int[SIZE];
            int index = 0;
            for (int row = SIZE - 1; row >= 0; row--) {
                if (board[row][col] != 0) {
                    current[index++] = board[row][col];
                }
            }

            int[] mergedCol = new int[SIZE];
            int mergedIndex = 0;
            for (int i = 0; i < index; i++) {
                if (i + 1 < index && current[i] == current[i + 1]) {
                    mergedCol[mergedIndex++] = current[i] * 2;
                    score += current[i] * 2;
                    i++;
                    moved = true;
                } else {
                    mergedCol[mergedIndex++] = current[i];
                }
            }

            for (int row = SIZE - 1, i = 0; row >= 0; row--, i++) {
                if (board[row][col] != mergedCol[i]) {
                    board[row][col] = mergedCol[i];
                    moved = true;
                }
            }
        }

        return moved;
    }
    private void resetMerrgedmatrix()
    {
        for (int row = 0; row < SIZE; row++)
        {
            for (int col = 0; col < SIZE; col++)
            {
                merged[row][col] = false;
            }
        }
    }
    
    public int getUpdatedScore() {
        return score;
    }


    private boolean merge(int targetRow, int targetCol, int sourceRow, int sourceCol) {
        if (board[targetRow][targetCol] == board[sourceRow][sourceCol] &&
            !merged[targetRow][targetCol]) {

            board[targetRow][targetCol] *= 2;
            board[sourceRow][sourceCol] = 0;
            score += board[targetRow][targetCol];
            merged[targetRow][targetCol] = true;
            return true;
        }
        return false;
    }

    
    private int[][] board;
    private boolean[][] merged;
    private int score;
    private final int SIZE;
}
