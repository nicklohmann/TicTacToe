package tictactoe;


public class TicTacToeClient {
	private boolean xTurn;

	private int[][] spaces;

	private CommandManager commandManager;
	
	
	public TicTacToeClient() {
		spaces = new int[3][3]; 
		xTurn = true;
		commandManager = new CommandManager();
	}
	
	
	public boolean isPlayerXTurn() {
		return xTurn;
	}
	
	public boolean isPlayerOTurn() {
		return !xTurn;
	}
	

	public void placeX(int row, int col) {
		commandManager.executeCommand(new xCommand(this, row, col));
	}
	
	
	public void placeO(int row, int col) {
		commandManager.executeCommand(new oCommand(this, row, col));
	}
	
	
	public boolean isSpaceEmpty(int row, int col) {
		return (spaces[row][col] == 0);
	}
	
	public boolean isSpaceX(int row, int col) {
		return (spaces[row][col] == 1);
	}
	
	public boolean isSpaceO(int row, int col) {
		return (spaces[row][col] == 2);
	}
	
	public boolean hasPlayerXWon() {
		return hasThreeInARow(1);
	}
	
	public boolean hasPlayerOWon() {
		return hasThreeInARow(2);
	}
	
	public boolean isGameOver() {
		if (hasPlayerXWon() || hasPlayerOWon()) {
			return true;
		}
		return isBoardFull();
	}
	
	public boolean isTie() {
		return isBoardFull() && !hasPlayerXWon() && !hasPlayerOWon();
	}
	
	public boolean isBoardFull() {
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 3; col++) {
				if (spaces[row][col] == 0) {
					return false;
				}
			}
		}
		return true;
	}
	
	//xCommand and oCommand Methods
	public void setX(int row, int col) {
		spaces[row][col] = 1;
	}
	
	public void setO(int row, int col) {
		spaces[row][col] = 2;
	}
	
	public void changeTurn() {
		xTurn = !xTurn;
	}
	
	//checks for win
	private boolean hasThreeInARow(int player) {
		// rows
		for (int row = 0; row < 3; row++) {
			if (spaces[row][0] == player && spaces[row][1] == player && spaces[row][2] == player) {
				return true;
			}
		}
		// columns
		for (int col = 0; col < 3; col++) {
			if (spaces[0][col] == player && spaces[1][col] == player && spaces[2][col] == player) {
				return true;
			}
		}
		// diagonals
		if (spaces[0][0] == player && spaces[1][1] == player && spaces[2][2] == player) {
			return true;
		}
		if (spaces[0][2] == player && spaces[1][1] == player && spaces[2][0] == player) {
			return true;
		}
		return false;
	}
	
}
