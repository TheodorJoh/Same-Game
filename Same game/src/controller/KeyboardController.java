package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import model.IGameModel;
import util.Direction;
import util.Position;

public class KeyboardController extends KeyAdapter implements GameController
{

	public KeyboardController(IGameModel model)
	{
		this.model = model;
	}
	
	@Override
	public void keyPressed(KeyEvent e)
	{
		switch(e.getKeyCode())
	{
		case KeyEvent.VK_ENTER -> newGame();
		case KeyEvent.VK_W -> move(Direction.UP);
		case KeyEvent.VK_A -> move(Direction.LEFT);
		case KeyEvent.VK_D -> move(Direction.RIGHT);
		case KeyEvent.VK_S -> move(Direction.DOWN);
		case KeyEvent.VK_UP -> move(Direction.UP);
		case KeyEvent.VK_LEFT -> move(Direction.LEFT);
		case KeyEvent.VK_RIGHT -> move(Direction.RIGHT);
		case KeyEvent.VK_DOWN -> move(Direction.DOWN);
		case KeyEvent.VK_ESCAPE -> exit();
	}
	}
	
	@Override
	public void newGame() {
		model.reset();		
	}

	@Override
	public void exit() {
		System.exit(0);
	}

	@Override
	public void reset() {
		model.reset();
		
	}

	@Override
	public void move(Direction dir) {
		model.move(dir);
	}

	@Override
	public void select(Position pos) {}
	private final IGameModel model;
}