import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	private int score;
	private int highScore;
	private boolean playerHitEnemy;

	public Game(int score, int highScore) {
		this.score = score;
		this.highScore = highScore;
	}

	public static void main(String[] args) {
		Game game = new Game(0, 0);
		Player player = new Player(0.5, 0.5, 0.01, 0.025);
		Enemies enemies = new Enemies(3, 0.005, 0.01, 0.025);
		int enemyCount=enemies.getEnemyCount();
		game.setupGame();
		game.playGame(player, enemies, enemyCount);
	}

	public void updateTime(){
		long scoreUpdateTime = System.currentTimeMillis();
		long enemyUpdateTime = System.currentTimeMillis();
	}

	public void newMethod() {
		

		long now = System.currentTimeMillis();
		if (now > scoreUpdateTime + 1000) {
			score++;
			if (score > highScore) {
				highScore = score;
			}
			scoreUpdateTime = now;
		}

		if (now > enemyUpdateTime + 10000) {
			enemyCount++;
			double[] ballXnew = new double[enemyCount];
			double[] ballYnew = new double[enemyCount];
			double[] ballXVnew = new double[enemyCount];
			double[] ballYVnew = new double[enemyCount];
			for (int i = 0; i < enemyCount - 1; i++) {
				ballXnew[i] = enemyXCoordinates[i];
				ballYnew[i] = enemyYCoordinates[i];
				ballXVnew[i] = enemyXVelocity[i];
				ballYVnew[i] = enemyYVelocity[i];
			}
			ballXnew[enemyCount - 1] = Math.random();
			ballYnew[enemyCount - 1] = Math.random();
			ballXVnew[enemyCount - 1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
			ballYVnew[enemyCount - 1] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
			enemyXCoordinates = ballXnew;
			enemyYCoordinates = ballYnew;
			enemyXVelocity = ballXVnew;
			enemyYVelocity = ballYVnew;
			enemyUpdateTime = now;
		}
		StdDraw.setPenColor(Color.red);
		for (int i = 0; i < enemyCount; i++) {
			StdDraw.filledCircle(enemyXCoordinates[i], enemyYCoordinates[i], radius);
		}

		player.drawPlayer();
		StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);

		StdDraw.show();
		StdDraw.pause(10);

		// }
	}

	}

	public void setupGame() {
		StdDraw.enableDoubleBuffering();
		long scoreUpdateTime = System.currentTimeMillis();
		long enemyUpdateTime = System.currentTimeMillis();
	}

	public void playGame(Player player, Enemies enemies, int enemyCount) {
		while (true) {
			StdDraw.clear();
			boolean playerHitEnemy = false;
		}
		 player.playerMove();
		
		for (int i = 0; i < enemyCount; i++) {

			enemies.enemiesMoving(i);

			for (int j = 0; j < enemyCount; j++) {
				if (i != j) {
					double distanceBetweenPlayerAndEnemy = Math
							.sqrt(Math.pow(enemyXCoordinates[i] - enemyXCoordinates[j], 2)
									+ Math.pow(enemyYCoordinates[i] - enemyYCoordinates[j], 2));
					if (distanceBetweenPlayerAndEnemy < 2 * radius) {
						enemyXVelocity[i] = -enemyXVelocity[i];
						enemyYVelocity[i] = -enemyYVelocity[i];
					}
				}
			}

			double distanceBetweenPlayerAndEnemy = Math.sqrt(Math.pow(enemyXCoordinates[i] - playerXCoordinate, 2)
					+ Math.pow(enemyYCoordinates[i] - playerYCoordinate, 2));
			if (distanceBetweenPlayerAndEnemy < 2 * radius) {
				playerHitEnemy = true;
			}
		}
		if (playerHitEnemy) {
			enemyCount = 3;
			for (int i = 0; i < enemyCount; i++) {
				enemyXCoordinates[i] = Math.random();
				enemyYCoordinates[i] = Math.random();
				enemyXVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				enemyYVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
				score = 0;
				updateTime();
				playerXCoordinate = 0.5;
				playerYCoordinate = 0.5;
			}

		}

	}
}
