import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void main(String[] args) {
		Game game = new Game();
		game.run();
	}

	private double lv = 0.005;
	private double uv = 0.01;
	private int b = 3;
	private double r = 0.025;
	private int score = 0;
	private int highScore = 0;
	private Player player = new Player(0.5, 0.5, 0.01);
	private Ball[] balls = new Ball[b];

	public void run() {
		
		for(int i = 0; i < b; i++) {
			balls[i] = new Ball(lv, uv);
		}
		
		StdDraw.enableDoubleBuffering();
		
		long st = System.currentTimeMillis();
		long dt = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			boolean collision = false;
			for(int i = 0; i < b; i++) {
				
			
				balls[i].x = balls[i].x + balls[i].xVel;
				balls[i].y = balls[i].y + balls[i].yVel;
				if(balls[i].x + r > 1 || balls[i].x - r < 0) { 
					balls[i].xVel = -balls[i].xVel;
				}
				if(balls[i].y + r > 1 || balls[i].y - r < 0) { 
					balls[i].yVel = -balls[i].yVel;
				}
				for(int j = 0; j < b; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(balls[i].x - balls[j].x, 2) + Math.pow(balls[i].y - balls[j].y, 2));
						if(d < 2 * r) {
							balls[i].xVel = -balls[i].xVel;
							balls[i].yVel = -balls[i].yVel;
						}
					}
				}
				
				double d = Math.sqrt(Math.pow(balls[i].x - player.x, 2) + Math.pow(balls[i].y - player.y, 2));
				if(d < 2 * r) {
					collision = true;
				}
			}
			
			if(collision) {
				b = 3;
				balls = new Ball[b];
				for(int i = 0; i < b; i++) {
					balls[i] = new Ball(lv, uv);
					score = 0;
					st = System.currentTimeMillis();
					dt = System.currentTimeMillis();
					player.x = 0.5;
					player.y = 0.5;
				}
				
				
			}
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				player.y = player.y + player.speed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				player.y = player.y - player.speed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				player.x = player.x - player.speed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				player.x = player.x + player.speed;
			}
			
			if(player.x > 1) {
				player.x = 1;
			}
			if(player.x < 0) {
				player.x = 0;
			}
			if(player.y > 1) {
				player.y = 1;
			}
			if(player.y < 0) {
				player.y = 0;
			}
			
			long now = System.currentTimeMillis();
			if(now > st + 1000) {
				score++;
				if(score > highScore) {
					highScore = score;
				}
				st = now;
			}
			
			if(now > dt + 10000) {
				b++;
				Ball[] newBalls = new Ball[b];
				for(int i = 0; i < b - 1; i++) {
					newBalls[i] = balls[i];
				}
				newBalls[b-1] = new Ball(lv, uv);
				balls = newBalls;
				dt = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < b; i++) {
				StdDraw.filledCircle(balls[i].x, balls[i].y, r);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(player.x, player.y, r);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
