package view;

import java.awt.*;
import javax.swing.*;

import controller.KeyboardController;
import model.IGameModel;


public class FrameView extends JFrame implements GameObserver{
    
    public FrameView(IGameModel model)
    {
        this.model = model;
        model.addObserver(this);
        int size = model.getSize();

        setTitle("2048 - Frame View");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(size * 100 , size * 100));
        tileLabels = new JLabel[size][size];
        gridPanel = new JPanel(new GridLayout(size, size));


        for (int row = 0; row < size; row++)
        {
            for (int col = 0; col < size; col++)
            {
                JLabel label = new JLabel("", SwingConstants.CENTER);
                label.setOpaque(true);
                label.setFont(new Font("Arial", Font.BOLD, 24));
                label.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                tileLabels[row][col] = label;
                gridPanel.add(label);
            }
        }
        add(gridPanel);
        addKeyListener(new KeyboardController(model));     // ← attach controller
        setFocusable(true);             // ← ensure key events are captured
        requestFocusInWindow();         // ← give it focus immediately
        setVisible(true);
        update();
        
    }


    @Override
    public void update() {
        int[][] board = model.getBoard();

        for (int row = 0; row < model.getSize(); row++) {
            for (int col = 0; col < model.getSize(); col++) {
                int value = board[row][col];
                JLabel label = tileLabels[row][col];
                label.setText(value == 0 ? "" : String.valueOf(value));
                label.setBackground(getTileColor(value));
            }
        }
    }

    private Color getTileColor(int value)
    {
        return switch(value)
        {
            case 2 -> Color.decode("#F0FFFF");
            case 4 ->  Color.decode("#FDF5E6");
            case 8 -> Color.decode("#FFDAB9");
            case 16 -> Color.decode("#D3D3D3");
            case 32 -> Color.decode("#FFF5EE");
            case 64 -> Color.decode("#F5F5F5");
            case 128 -> Color.decode("#00FF00");
            case 256 -> Color.decode("#00FF7F");
            case 512 -> Color.decode("#FF7F50");
            case 1028 -> Color.decode("#FAFAD2");
            case 2048 -> Color.decode("#FFFFE0");
            default -> Color.white;
        };
    }

    

    private final IGameModel model;
    private final JPanel gridPanel;
    private final JLabel[][] tileLabels;
}
