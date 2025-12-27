package Model;

import java.util.ArrayList;
import java.util.List;




public class Board {
	int size;
	public PlayingPiece[][] board;
	
	public Board(int size) {
		this.size = size;
		board = new PlayingPiece[size][size];
	}
	
	
	public boolean addPiece(int row, int col, PlayingPiece piece) {
		
		if(board[row][col] != null) {
			return false;
		}
		
		board[row][col] = piece;
		return true;
		
		
		
	}
	
	
	public List<Pair> getFreeSpace(){
		
		List<Pair> list = new ArrayList<Pair>();
		for(int i = 0; i < board.length; i++) {
			for(int j = 0; j < board[0].length; j++) {
				if(board[i][j] == null) {
					list.add(new Pair(i,j));
					
				}
			}
		}
		
		return list;
		
	}
	
	
	public  void printBoard() {
		
		for(int i = 0; i < board.length; i++) {
			for(int j = 0; j < board.length; j++) {
				if(board[i][j] != null) {
					System.out.print( board[i][j].pieceType.name() + "  ");
				}else {
					System.out.print("   ");

					}
				
				System.out.print(" | ");
			}
			
			System.out.println("  ");
		}
	}

}
