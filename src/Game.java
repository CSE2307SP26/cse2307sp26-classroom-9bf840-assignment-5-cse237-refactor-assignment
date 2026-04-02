import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	private int score;
	private int highScore;
	private boolean playerHitEnemy;
	private long scoreUpdateTime;
	private long enemyUpdateTime;

	public Game(int score, int highScore) {
		this.score = score;
		this.highScore = highScore;
	}

	public static void main(String[] args) {
		Game game = new Game(0, 0);
		Player player = new Player(0.5, 0.5, 0.01, 0.025);
		Enemies enemies = new Enemies(3, 0.005, 0.01, 0.025);
		int enemyCount = enemies.getEnemyCount();
		game.setupGame();
		game.playGame(player, enemies, enemyCount);
	}

	public void updateTime() {
		this.scoreUpdateTime = System.currentTimeMillis();
		this.enemyUpdateTime = System.currentTimeMillis();
	}

	public void setupGame() {
		StdDraw.enableDoubleBuffering();
		updateTime();
	}

	public void playGame(Player player, Enemies enemies, int enemyCount) {
		while (true) {
			StdDraw.clear();
			boolean playerHitEnemy = false;

			player.playerMove();
			enemies.enemiesMove();

			for (int i = 0; i < enemyCount; i++) {

				enemies.checkForCollisions(i);

				double distanceBetweenPlayerAndEnemy = Math.sqrt(Math.pow(enemies.getX(i) - player.getX(), 2)
						+ Math.pow(enemies.getY(i)- player.getY(), 2));
				if (distanceBetweenPlayerAndEnemy < 2 * player.getRadius()) {
					playerHitEnemy = true;
				}
			}
			if (playerHitEnemy) {
				enemyCount = 3;
				enemies.initiateEnemies();
				for (int i = 0; i < enemyCount; i++) {
					score = 0;
					updateTime();
					player.setPlayerCoordinates(0.5,0.5);
				}

			}
				long now = System.currentTimeMillis();
		if (now > scoreUpdateTime + 1000) {
			score++;
			if (score > highScore) {
				highScore = score;
			}
			scoreUpdateTime = now;
		}

		if (now > enemyUpdateTime + 10000) {
			enemies.addMoreEnemies();
			enemyUpdateTime = now;
		}
		enemies.drawEnemies();
		player.drawPlayer();
		StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);

		StdDraw.show();
		StdDraw.pause(10);
		}
	}
}
