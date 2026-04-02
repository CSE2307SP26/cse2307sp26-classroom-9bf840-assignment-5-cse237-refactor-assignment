import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {
	private static Player player;
	private static int score;
	private static int highScore;
	private static long scoreTime;
	private static long ballAddTime;

	public static void resetGame(){
		BallManager.resetGame();
		player = new Player();
		score = 0;
		scoreTime = System.currentTimeMillis();
		ballAddTime = System.currentTimeMillis();
	}

	private static void updateTime(){
		long now = System.currentTimeMillis();

		if(now > scoreTime + 1000) {
			score++;
			if (score > highScore){
				highScore = score;
			}
			scoreTime = now;
		}
		if(now > ballAddTime + 5000) {
			BallManager.addNewBall();
			ballAddTime = now;
		}

	}

	private static void drawGame(){
		StdDraw.setPenColor(Color.red);
		for(int i = 0; i < BallManager.ballCount; i++) {
			StdDraw.filledCircle(BallManager.ballX[i], BallManager.ballY[i], BallManager.ball_radius);
		}
			
		StdDraw.setPenColor(Color.black);
		StdDraw.filledCircle(player.x, player.y, BallManager.ball_radius);
		StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
	}

	public static void main(String[] args) {
		highScore = 0;
		resetGame();
		
		StdDraw.enableDoubleBuffering();
		
		while (true) {
			StdDraw.clear();
			BallManager.moveBalls();
			BallManager.handBallWallCollision();
			BallManager.handBallBallCollision();


			if(BallManager.checkPlayerCollision(player)) {
				resetGame();
			} 

			player.handleInput();
			player.keepOnScreen();

			updateTime();
			drawGame();

			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
