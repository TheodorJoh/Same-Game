package view;
import model.IGameModel;

/**
 * Displays the board on the console
 */
public class ConsoleView implements GameObserver {
    
    public ConsoleView(IGameModel igm)
    {
        this.igm = igm;
        igm.addObserver(this);
    }

    /**
     * Prints the board on the console
     */
    @Override
    public void update()
    {
        int[][] board = igm.getBoard();
        for (int i = 0; i < igm.getSize(); i++)
        {
            for (int j = 0; j < igm.getSize(); j++)
                System.out.printf("| %-4d ", board[i][j]);
            System.out.println("|");
            for (int x = 0; x < igm.getSize(); x++)
            {
            	System.out.print("-------");
            }
            System.out.println();
        }

        
    }

    private IGameModel igm;
}
