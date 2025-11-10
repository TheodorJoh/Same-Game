package controller;

import util.Direction;
import util.Position;

public interface GameController
{
	void newGame();
	
	void exit();
	
	void reset();
	
	void move(Direction dir);
	
	void select(Position pos);
}