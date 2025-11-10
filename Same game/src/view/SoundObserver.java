package view;

import java.io.File;
import javax.sound.sampled.*;

import model.IGameModel;

public class SoundObserver implements GameObserver {

    private final IGameModel model;

    public SoundObserver(IGameModel model) {
        this.model = model;
        model.addObserver(this);
    }
    
    public static void playsound(String soundFileName)
    {
    	try
    	{
    		File soundFile = new File(soundFileName);
    		AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundFile);
    		Clip clip = AudioSystem.getClip();
    		clip.open(audioIn);
    		clip.start();
    	} catch (Exception e)
    		{
    			e.printStackTrace();
    		}
    }

    @Override
    public void update() {
    	this.playsound("move.wav");
        if (model.hasWon()) {
            System.out.println("🎉 You won!");
        } else if (!model.canMove()) {
        	this.playsound("lose.wav");
            System.out.println("❌ No more moves!");
        }
    }
}
