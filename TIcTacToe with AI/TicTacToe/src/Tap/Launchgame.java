package Tap;

import java.util.Random;
import java.util.Scanner;

class TicTacToe{
	
	static char[][]board;
	
	public TicTacToe() {
		
		board = new char[3][3];
		// 3 row 3 column
		initBoard();
		
	}
	static void initBoard() {
		for(int i=0; i<board.length; i++) {
			
			for(int j=0; j<board[i].length; j++) {
				
				board[i][j]=' ';
				//for having spaces
				
			}
		}
	}
	
	static void dispBoard() 
	{
		
		System.out.println(".............");
		for(int i=0; i<board.length; i++) {
			System.out.println();
			
			System.out.print("| ");	
			
				for(int j=0; j<board[i].length; j++) 
				{
						
						
					System.out.print(board[i][j] + " | ");
					
				}
				
				System.out.println();
				System.out.println(".............");
			}
				
		}

	static void placeMark(int row, int col, char mark) {//for square bracket
		
		if(row>=0 && row<=2 && col>=0 && col<=2) { 
			
			board[row][col] = mark;
		}
		else {
			System.out.println("Invalidposition");
		}
		
	}
	
	static Boolean checkColWin() { // why giving static = without having to create object call this function(accessable)

		
		for(int j=0; j<=2; j++) {
			//check not empty character & character
			if(board[0][j]!=' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
				
				return true;
				
			}
		}
		return false;
	}

	static boolean checkRowWin() {
		
		for(int i=0; i<=2; i++) {
			//check not empty character & character
			if(board[i][0]!=' ' && board[i][0] == board[i][1] && 
					
					board[i][1]==board[i][2]) {//checking row win
				
				return true;
			}
		}
		return false;
	}
	
	static boolean checkDiagonal() {
		
		if(board[0][0]!=' ' && board[0][0]==board[1][1] 
				
		&& board[1][1]== board[2][2] || board[0][0]!=' '&&
		board[0][0]==board[1][1] && board[1][1]== board[2][2] )
		{
			return true;
			
		}
		else {
			return false;
		}
	}
	 static boolean checkDraw()
	 {
		 
		 for(int i=0; i<=2; i++) {
			 
			 for(int j=0; j<=2; j++) {
				 
				 if(board[i][j]==' ') { //draw case checking ,all box is full not empty
					 return false;
				 }
			 }
			
			 
		 }
		 return true;
	}
}

abstract class Player{
	String name;
	char mark;
	
	abstract void makeMove();
	
Boolean isValidMove(int row,int col){
		
		if(row>=0 && row<=2 &&  col>=0 && col<=2) {
			
			if(TicTacToe.board[row][col]==' ') {//checking row&col is empty
				
				return true;
			}
		}
		return false;
	}
}
class humanplayer extends Player{
	
	
	
	humanplayer(String name, char mark){
		
		this.name=name;
		this.mark=mark;
		
		
		
	}
	
	void makeMove() {
		int row;
		int col;
		Scanner scan=new Scanner(System.in);
		do{//first giving move then checking condition correct
			System.out.println("Enter the row and col");//giving chance to player up to right move(valid move)
			row=scan.nextInt();
			col=scan.nextInt();
		}while(!isValidMove(row, col));
		
		TicTacToe.placeMark(row, col, mark);//is valid coordinate place mark on board
		
		
	}
	
	

	
}

class AIPlayer extends Player{
	
	String name;
	char mark;
	
	AIPlayer(String name, char mark){
		
		this.name=name;
		this.mark=mark;
		
		
		
	}
	
	void makeMove() {
		int row;
		int col;
		Scanner scan=new Scanner(System.in);
		do{//first giving move then checking condition correct
			
			Random r=	new Random(); // random obj in java.util.packege;
			row=r.nextInt(3); // 3-  0 upto 3(0 1 2 ) // automatic generete integer
			col=r.nextInt(3);
			
			
		}while(!isValidMove(row, col));
		
		TicTacToe.placeMark(row, col, mark);//is valid coordinate place mark on board
		
		
	}
	
	

	
}

public class Launchgame {

	public static void main(String[] args) {	
		TicTacToe t=new TicTacToe();
		
		
		humanplayer p1=new humanplayer("SHAMS ",'x');
		AIPlayer p2=new AIPlayer("AI ",'o');
		
		Player cp;//seeing which player currently playing p1=x
		cp = p1;
		
		while(true) { //infinite loop
			
			System.out.println(cp.name + " turn ");
			cp.makeMove();
			TicTacToe.dispBoard(); // display board
			if(TicTacToe.checkColWin() ||  TicTacToe.checkRowWin() || TicTacToe.checkDiagonal()) {
				
				System.out.println(cp.name + "has won");
				break;     //if someone win break
			}
			else if(TicTacToe.checkDraw()) {
				System.out.println("Game is Draw");
				break;
			}
			else {
				if(cp == p1) {
					
					cp = p2;
				}
				else {					//exchanging terms
					cp = p1;
				}
			}
		}
	}

}
