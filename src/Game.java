import java.awt.Color;
import java.awt.event.KeyEvent;
import edu.princeton.cs.introcs.StdDraw;

public class Game {

	// Game state class to hold all game variables
	public static class GameState {
		int ballCount;
		double[] ballX, ballY, ballXVelocity, ballYVelocity;
		int score;
		long scoreTimer, difficultyTimer;
		double playerX, playerY;
		int highScore;
	}

	// Initialize game state
	public static void initialize(GameState state, int initialBallCount, double initialPositions, double lowerVelocity, double upperVelocity) {
		state.ballCount = initialBallCount;
		state.ballX = new double[state.ballCount];
		state.ballY = new double[state.ballCount];
		state.ballXVelocity = new double[state.ballCount];
		state.ballYVelocity = new double[state.ballCount];
		state.score = 0;
		state.scoreTimer = System.currentTimeMillis();
		state.difficultyTimer = System.currentTimeMillis();
		state.playerX = initialPositions;
		state.playerY = initialPositions;
		for(int i = 0; i < state.ballCount; i++) {
			state.ballX[i] = Math.random();
			state.ballY[i] = Math.random();
			state.ballXVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
			state.ballYVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
		}
	}

	public static void main(String[] args) {
		double lowerVelocity = 0.005;
		double upperVelocity = 0.01;
		double radius = 0.025;
		double playerSpeed = 0.01;
		// new variables for magic numbers
		double canvasSize = 1.0;
		int scoreInterval = 1000;
		int difficultyInterval = 10000;
		int pauseInterval = 10;
		int initialBallCount = 3;
		double initialPositions = 0.5;
		
		GameState state = new GameState();
		initialize(state, initialBallCount, initialPositions, lowerVelocity, upperVelocity);
		StdDraw.enableDoubleBuffering();
		
		// Main game loop
		while (true) {
			
			StdDraw.clear();
			boolean gameEnded = false;
			for(int i = 0; i < state.ballCount; i++) {
				
			
				state.ballX[i] = state.ballX[i] + state.ballXVelocity[i];
				state.ballY[i] = state.ballY[i] + state.ballYVelocity[i];
				if(state.ballX[i] + radius > canvasSize || state.ballX[i] - radius < 0) { 
					state.ballXVelocity[i] = -state.ballXVelocity[i];
				}
				if(state.ballY[i] + radius > canvasSize || state.ballY[i] - radius < 0) { 
					state.ballYVelocity[i] = -state.ballYVelocity[i];
				}
				for(int j = 0; j < state.ballCount; j++) {
					if(i != j) {
						double distance = Math.sqrt(Math.pow(state.ballX[i] - state.ballX[j], 2) + Math.pow(state.ballY[i] - state.ballY[j], 2));
						if(distance < 2 * radius) {
							state.ballXVelocity[i] = -state.ballXVelocity[i];
							state.ballYVelocity[i] = -state.ballYVelocity[i];
						}
					}
				}
				
				double playerDistance = Math.sqrt(Math.pow(state.ballX[i] - state.playerX, 2) + Math.pow(state.ballY[i] - state.playerY, 2));
				if(playerDistance < 2 * radius) {
					gameEnded = true;
				}
			}
			
			if(gameEnded) {
				initialize(state, initialBallCount, initialPositions, lowerVelocity, upperVelocity);
			}
			
			// Player movement
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				state.playerY = state.playerY + playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				state.playerY = state.playerY - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				state.playerX = state.playerX - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				state.playerX = state.playerX + playerSpeed;
			}
			
			// Boundary checking for player
			if(state.playerX > 1) {
				state.playerX = 1;
			}
			if(state.playerX < 0) {
				state.playerX = 0;
			}
			if(state.playerY > 1) {
				state.playerY = 1;
			}
			if(state.playerY < 0) {
				state.playerY = 0;
			}
			
			// Score and difficulty
			long now = System.currentTimeMillis();
			if(now > state.scoreTimer + scoreInterval) {
				state.score++;
				if(state.score > state.highScore) {
					state.highScore = state.score;
				}
				state.scoreTimer = now;
			}
			
			// Add new ball every difficultyInterval milliseconds
			if(now > state.difficultyTimer + difficultyInterval) {
				state.ballCount++;
				double[] newBallX = new double[state.ballCount];
				double[] newBallY = new double[state.ballCount];
				double[] newBallXVelocity = new double[state.ballCount];
				double[] newBallYVelocity = new double[state.ballCount];
				for(int i = 0; i < state.ballCount - 1; i++) {
					newBallX[i] = state.ballX[i];
					newBallY[i] = state.ballY[i];
					newBallXVelocity[i] = state.ballXVelocity[i];
					newBallYVelocity[i] = state.ballYVelocity[i];
				}
				newBallX[state.ballCount-1] = Math.random();
				newBallY[state.ballCount-1] = Math.random();
				newBallXVelocity[state.ballCount-1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				newBallYVelocity[state.ballCount-1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				state.ballX = newBallX;
				state.ballY = newBallY;
				state.ballXVelocity = newBallXVelocity;
				state.ballYVelocity = newBallYVelocity;
				state.difficultyTimer = now;
			}

			// Drawing
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < state.ballCount; i++) {
				StdDraw.filledCircle(state.ballX[i], state.ballY[i], radius);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(state.playerX, state.playerY, radius);
			StdDraw.text(0.5, 0.1, "Score: " + state.score + " High Score: " + state.highScore);
			
			StdDraw.show();
			StdDraw.pause(pauseInterval);
			
		}
	}
}
