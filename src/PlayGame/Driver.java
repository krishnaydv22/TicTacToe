package PlayGame;

import Game.TicTacToeGame;

public class Driver {
	public static void main(String[] args) {
		
		TicTacToeGame game = new TicTacToeGame();
		String winner = game.startGame();
		
		System.out.println("winner is " + winner);
		
	}

}
