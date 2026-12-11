package tictactoe;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

// Unit tests for the Command pattern classes: xCommand, oCommand and CommandManager
public class CommandTest {

	private TicTacToeClient client;
	private CommandManager manager;

	@Before
	public void setUp() {
		client = new TicTacToeClient();
		manager = new CommandManager();
	}

	@Test
	public void testXCommandExecute() {
		Command c = new xCommand(client, 1, 2);
		c.execute();
		assertTrue(client.isSpaceX(1, 2));
		assertTrue(client.isPlayerOTurn());
	}

	@Test
	public void testOCommandExecute() {
		client.placeX(0, 0); // X goes first
		Command c = new oCommand(client, 2, 1);
		c.execute();
		assertTrue(client.isSpaceO(2, 1));
		assertTrue(client.isPlayerXTurn());
	}

	@Test
	public void testCommandManagerRunsCommand() {
		manager.executeCommand(new xCommand(client, 0, 0));
		assertTrue(client.isSpaceX(0, 0));
	}

	@Test
	public void testOCommandDoesNothingOnXTurn() {
		manager.executeCommand(new oCommand(client, 0, 0));
		assertTrue(client.isSpaceEmpty(0, 0));
		assertTrue(client.isPlayerXTurn());
	}

	@Test
	public void testXCommandDoesNothingOnTakenSpace() {
		client.setO(1, 1); // put an O there directly
		manager.executeCommand(new xCommand(client, 1, 1));
		assertTrue(client.isSpaceO(1, 1));
		assertFalse(client.isSpaceX(1, 1));
	}
}
