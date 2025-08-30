package main;

// Special class that stores constant values
// Depending on which constant is active, we will draw a different scene
public enum GameStates {
	PLAYING, MENU, SETTINGS;
	
	public static GameStates gameState = MENU;
	
	public static void SetGameState(GameStates state) {
		gameState = state;
	}
}
