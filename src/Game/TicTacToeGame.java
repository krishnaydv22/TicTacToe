package Game;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import Model.Board;
import Model.Pair;
import Model.PieceType;
import Model.Player;
import Model.PlayingPiece;
import Model.PlayingPieceO;
import Model.PlayingPieceX;

public class TicTacToeGame {
	
	Deque<Player> players;
	Board board;
	
	public TicTacToeGame() {
		intializeGame();
	}
	
	public void intializeGame() {
		
		players = new LinkedList<Player>();
		board = new Board(3);
		
		players.add(new Player("player1", new PlayingPieceO()));
		players.add(new Player("player2", new PlayingPieceX()));

		
		
		
	}
	
	public String startGame() {
		
     boolean status = true;
     
     while(status) {
 		Player player = players.removeFirst();
 		board.printBoard();

 		
 		List<Pair> freeSpace = board.getFreeSpace();
 		if(freeSpace.isEmpty()) {
 			status = false;
 			System.out.println("enter here");
 			continue;
 		}
 		System.out.print("Player : " + player.name + " - Please enter [row, column]: ");

 		Scanner sc = new Scanner(System.in);
 		
 		 String cords = sc.nextLine();
 		 String[] loc =  cords.split(",");
 		 
 		 int i = Integer.valueOf(loc[0]);
 		 int j = Integer.valueOf(loc[1]);

 		 
 		
 		 
 		boolean validMove = board.addPiece(i, j, player.playingPiece);
 		if(!validMove) {
 			 System.out.println("Incorrect position chosen, try again!");
             players.addFirst(player); // Add the player back to the queue(in the front)
             continue;

 			
 		}
 		players.addLast(player);
 		 
 		
 		 
 		
 		 boolean winner = isWinner(i, j, player.playingPiece.pieceType);
 		 if(winner) {
 			 board.printBoard();
 			 return "winner is : " + player.name;
 		 }
 		 
 		 
 		 
 	 }
     
     return "tie";
		
		
		
		
	}
	
	
	public boolean isWinner(int row, int col, PieceType type) {
		
		PlayingPiece[][] mat = board.board;
		   boolean rowMatch = true;
	        boolean columnMatch = true;
	        boolean diagonalMatch = true;
	        boolean antiDiagonalMatch = true;
	        
	        int size = mat.length;

		
		//check row
		
		for(int i = 0; i < mat.length; i++) {
			if(mat[row][i] == null || mat[row][i].pieceType != type) {
				rowMatch = false;
				break;
			}
		}
		
		//check col
		for(int i = 0; i < mat.length; i++) {
			if(mat[i][col] == null || mat[i][col].pieceType != type) {
				columnMatch = false;
				break;
			}
		}
	    // ✅ Check main diagonal ONLY if applicable
	    if (row == col) {
	        for (int i = 0; i < size; i++) {
	            if (mat[i][i] == null || mat[i][i].pieceType != type) {
	            	diagonalMatch = false;
	                break;
	            }
	        }
	    } else {
	    	diagonalMatch = false;
	    }

	    // ✅ Check anti-diagonal ONLY if applicable
	    if (row + col == size - 1) {
	        for (int i = 0; i < size; i++) {
	            if (mat[i][size - 1 - i] == null ||
	                mat[i][size - 1 - i].pieceType != type) {
	            	antiDiagonalMatch = false;
	                break;
	            }
	        }
	    } else {
	    	antiDiagonalMatch = false;
	    }		
		return rowMatch || columnMatch || diagonalMatch || antiDiagonalMatch;

		
	}
	

}
