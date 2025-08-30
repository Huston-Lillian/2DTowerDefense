package scenes;

import main.Game;

// Parent class / super class for all the scenes we will have
public class GameScene {

	private Game game;
	// Constructor
	public GameScene(Game game) {
		this.game = game;
	}
	
	
	// In case we have child classes that need to get to the game class
	public Game getGame() {
		//?
		return this.game;
	}
}
