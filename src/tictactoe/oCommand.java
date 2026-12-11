package tictactoe;

public class oCommand implements Command{
	private TicTacToeClient client;
	
	private int row;
	private int col;
	
	public oCommand(TicTacToeClient client, int row, int col) {
		this.client = client;
		this.row = row;
		this.col = col;		
	}
	
	public void execute() {
		
		if (client.isPlayerOTurn() && client.isSpaceEmpty(row, col)) {
			client.setO(row, col);
			client.changeTurn();
		}
	}
	

}


