package tictactoe;

public class xCommand implements Command{
	private TicTacToeClient client;
	
	private int row;
	private int col;
	
	public xCommand(TicTacToeClient client, int row, int col) {
		this.client = client;
		this.row = row;
		this.col = col;		
	}
	
	public void execute() {
		//Implement this method
		// only place the X if it is X's turn and the space is empty
		if (client.isPlayerXTurn() && client.isSpaceEmpty(row, col)) {
			client.setX(row, col);
			client.changeTurn();
		}
	}
	

}


