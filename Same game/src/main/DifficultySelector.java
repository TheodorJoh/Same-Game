package main;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import controller.GameController;
import controller.KeyboardController;
import model.*;
import view.ConsoleView;
import view.FrameView;
import view.SoundObserver;

@SuppressWarnings("serial")
public class DifficultySelector extends JFrame {
    public DifficultySelector() {
        setTitle("Select Difficulty");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1));

        JButton easyB = new JButton("Easy (8x8)");
        JButton mediumB = new JButton("Medium (6x6)");
        JButton hardB = new JButton("Hard (4x4)");

        // Add buttons to the frame
        add(easyB);
        add(mediumB);
        add(hardB);

        // Hook up the buttons
        easyB.addActionListener(e -> launchGame(8));
        mediumB.addActionListener(e -> launchGame(6));
        hardB.addActionListener(e -> launchGame(4));
    }

    private void launchGame(int size) {
        dispose(); // close difficulty window

        IGameModel model = new GameModel(size);
        FrameView view = new FrameView(model);
        GameController controller = new KeyboardController(model);

        model.addObserver(view);
        model.addObserver(new SoundObserver(model));
        model.addObserver(new ConsoleView(model));
        model.reset();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DifficultySelector().setVisible(true);
        });
    }
}
