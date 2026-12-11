package tictactoe;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

// Unit tests for the game logic in TicTacToeClient (GUI is skipped)
public class TicTacToeClientTest {

	private TicTacToeClient client;

	@Before
	public void setUp() {
		client = new TicTacToeClient();
	}

	@Test
	public void testNewGameStartsWithXTurn() {
		assertTrue(client.isPlayerXTurn());
		assertFalse(client.isPlayerOTurn());
	}

	@Test
	public void testNewBoardIsEmpty() {
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 3; col++) {
				assertTrue(client.isSpaceEmpty(row, col));
				assertFalse(client.isSpaceX(row, col));
				assertFalse(client.isSpaceO(row, col));
			}
		}
	}

	@Test
	public void testPlaceX() {
		client.placeX(0, 0);
		assertTrue(client.isSpaceX(0, 0));
		assertFalse(client.isSpaceEmpty(0, 0));
		assertFalse(client.isSpaceO(0, 0));
	}

	@Test
	public void testTurnChangesAfterEachMove() {
		client.placeX(0, 0);
		assertTrue(client.isPlayerOTurn());
		client.placeO(1, 1);
		assertTrue(client.isPlayerXTurn());
		assertTrue(client.isSpaceO(1, 1));
	}

	@Test
	public void testCannotPlaceOnTakenSpace() {
		client.placeX(1, 1);
		client.placeO(1, 1); // space already has X
		assertTrue(client.isSpaceX(1, 1));
		assertTrue(client.isPlayerOTurn()); // still O's turn
	}

	@Test
	public void testCannotPlaceWhenNotYourTurn() {
		client.placeO(0, 0); // it is X's turn, so nothing should happen
		assertTrue(client.isSpaceEmpty(0, 0));
		assertTrue(client.isPlayerXTurn());
	}

	@Test
	public void testXWinsWithRow() {
		client.placeX(0, 0);
		client.placeO(1, 0);
		client.placeX(0, 1);
		client.placeO(1, 1);
		client.placeX(0, 2);
		assertTrue(client.hasPlayerXWon());
		assertFalse(client.hasPlayerOWon());
		assertTrue(client.isGameOver());
	}

	@Test
	public void testOWinsWithColumn() {
		client.placeX(0, 0);
		client.placeO(0, 1);
		client.placeX(2, 2);
		client.placeO(1, 1);
		client.placeX(1, 0);
		client.placeO(2, 1);
		assertTrue(client.hasPlayerOWon());
		assertFalse(client.hasPlayerXWon());
		assertTrue(client.isGameOver());
	}

	@Test
	public void testXWinsWithDiagonal() {
		client.placeX(0, 0);
		client.placeO(0, 1);
		client.placeX(1, 1);
		client.placeO(0, 2);
		client.placeX(2, 2);
		assertTrue(client.hasPlayerXWon());
	}

	@Test
	public void testOWinsWithOtherDiagonal() {
		client.placeX(0, 0);
		client.placeO(0, 2);
		client.placeX(0, 1);
		client.placeO(1, 1);
		client.placeX(2, 2);
		client.placeO(2, 0);
		assertTrue(client.hasPlayerOWon());
	}

	@Test
	public void testTieGame() {
		// X O X
		// X O O
		// O X X
		client.placeX(0, 0);
		client.placeO(0, 1);
		client.placeX(0, 2);
		client.placeO(1, 1);
		client.placeX(1, 0);
		client.placeO(1, 2);
		client.placeX(2, 1);
		client.placeO(2, 0);
		client.placeX(2, 2);
		assertTrue(client.isBoardFull());
		assertFalse(client.hasPlayerXWon());
		assertFalse(client.hasPlayerOWon());
		assertTrue(client.isTie());
		assertTrue(client.isGameOver());
	}

	@Test
	public void testGameNotOverAtStart() {
		assertFalse(client.isGameOver());
		assertFalse(client.isTie());
		assertFalse(client.isBoardFull());
	}

	@Test
	public void testGameNotOverInMiddle() {
		client.placeX(0, 0);
		client.placeO(1, 1);
		assertFalse(client.isGameOver());
	}

	@Test
	public void testSetXSetOAndChangeTurn() {
		client.setX(2, 2);
		client.setO(2, 0);
		assertTrue(client.isSpaceX(2, 2));
		assertTrue(client.isSpaceO(2, 0));
		client.changeTurn();
		assertTrue(client.isPlayerOTurn());
	}
}
