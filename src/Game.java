import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static void main(String[] args) {
		double initial_velocity = 0.005;
		double max_velocity = 0.01;

		Ball balls = new Ball(3, 0.02);
		Player player = new Player(0.5, 0.5, 0.01, 0.02);
		Score score = new Score();

		initializeBalls(balls, initial_velocity, max_velocity);
		
		StdDraw.enableDoubleBuffering();
			
		while (true) {
			
			StdDraw.clear();
			boolean collision = resetballs(balls, player);

			if (collision) {
				resetGame(balls, player, score, initial_velocity, max_velocity);
			}
			
			handlePlayerMovement(player);
			keepPlayerInBounds(player);
			
			long now = System.currentTimeMillis();
			if(now > score.scoreTime + 1000) {
				score.score++;
				if(score.score > score.history_highest_score) {
					score.history_highest_score = score.score;
				}
				score.scoreTime = now;
			}
			
			if(now > score.difficultyTime + 10000) {
				balls.count++;
				double[] ballXnew = new double[balls.count];
				double[] ballYnew = new double[balls.count];
				double[] ballXVnew = new double[balls.count];
				double[] ballYVnew = new double[balls.count];
				for(int i = 0; i < balls.count - 1; i++) {
					ballXnew[i] = balls.x_axis[i];
					ballYnew[i] = balls.y_axis[i];
					ballXVnew[i] = balls.xVelocity[i];
					ballYVnew[i] = balls.yVelocity[i];
				}
				ballXnew[balls.count-1] = Math.random();
				ballYnew[balls.count-1] = Math.random();
				ballXVnew[balls.count-1] = Math.random() * (max_velocity - initial_velocity) + initial_velocity;
				ballYVnew[balls.count-1] = Math.random() * (max_velocity - initial_velocity) + initial_velocity;
				balls.x_axis = ballXnew;
				balls.y_axis = ballYnew;
				balls.xVelocity = ballXVnew;
				balls.yVelocity = ballYVnew;
				score.difficultyTime = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < balls.count; i++) {
				StdDraw.filledCircle(balls.x_axis[i], balls.y_axis[i], balls.radius);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(player.x_axis, player.y_axis, player.radius);
			StdDraw.text(0.5, 0.1, "Score: " + score.score + " High Score: " + score.history_highest_score);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}

	private static void initializeBalls(Ball balls, double initial_velocity, double max_velocity) {
			for(int i = 0; i < balls.count; i++) {
				balls.x_axis[i] = Math.random();
				balls.y_axis[i] = Math.random();
				balls.xVelocity[i] = Math.random() * (max_velocity - initial_velocity) + initial_velocity;
				balls.yVelocity[i] = Math.random() * (max_velocity - initial_velocity) + initial_velocity;
		}
	}

	private static boolean resetballs(Ball balls, Player player) {
		boolean collision = false;
			for(int i = 0; i < balls.count; i++) {
				
				balls.x_axis[i] = balls.x_axis[i] + balls.xVelocity[i];
				balls.y_axis[i] = balls.y_axis[i] + balls.yVelocity[i];
				if(balls.x_axis[i] + balls.radius > 1 || balls.x_axis[i] - balls.radius < 0) { 
					balls.xVelocity[i] = -balls.xVelocity[i];
				}
				if(balls.y_axis[i] + balls.radius > 1 || balls.y_axis[i] - balls.radius < 0) { 
					balls.yVelocity[i] = -balls.yVelocity[i];
				}
				for(int j = 0; j < balls.count; j++) {
					if(i != j) {
						double d = Math.sqrt(Math.pow(balls.x_axis[i] - balls.x_axis[j], 2) + Math.pow(balls.y_axis[i] - balls.y_axis[j], 2));
						if(d < 2 * balls.radius) {
							balls.xVelocity[i] = -balls.xVelocity[i];
							balls.yVelocity[i] = -balls.yVelocity[i];
						}
					}
				}
				
				double d = Math.sqrt(Math.pow(balls.x_axis[i] - player.x_axis, 2) + Math.pow(balls.y_axis[i] - player.y_axis, 2));
				if(d < 2 * balls.radius) {
					collision = true;
				}
			}
			return collision;
	}

	private static void resetGame(Ball balls, Player player, Score score, double initial_velocity, double max_velocity){
				balls.count = 3;
				for(int i = 0; i < balls.count; i++) {
					balls.x_axis[i] = Math.random();
					balls.y_axis[i] = Math.random();
					balls.xVelocity[i] = Math.random() * (max_velocity - initial_velocity) + initial_velocity;
					balls.yVelocity[i] = Math.random() * (max_velocity - initial_velocity) + initial_velocity;
					score.reset();
					player.reset();
				}
	}

	private static void handlePlayerMovement(Player player) {
		if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				player.y_axis = player.y_axis + player.speed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				player.y_axis = player.y_axis - player.speed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				player.x_axis = player.x_axis - player.speed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				player.x_axis = player.x_axis + player.speed;
			}
	}

	private static void keepPlayerInBounds(Player player) {
    if (player.x_axis > 1) {
        player.x_axis = 1;
    }
    if (player.x_axis < 0) {
        player.x_axis = 0;
    }
    if (player.y_axis > 1) {
        player.y_axis = 1;
    }
    if (player.y_axis < 0) {
        player.y_axis = 0;
    }
}

}

class Ball{
	int count;
    double radius;
    double[] x_axis;
    double[] y_axis;
    double[] xVelocity;
    double[] yVelocity;

    Ball(int count, double radius) {
        this.count = count;
        this.radius = radius;
        x_axis = new double[count];
        y_axis = new double[count];
        xVelocity = new double[count];
        yVelocity = new double[count];
    }
}

class Player{
	double x_axis;
    double y_axis;
    double speed;
    double radius;

    Player(double x, double y, double speed, double radius) {
        this.x_axis = x;
        this.y_axis = y;
        this.speed = speed;
        this.radius = radius;
    }

    void reset() {
        x_axis = 0.5;
        y_axis = 0.5;
    }
}

class Score{
	int score;
    int history_highest_score;
    long scoreTime;
    long difficultyTime;

    Score() {
        long now = System.currentTimeMillis();
        score = 0;
        history_highest_score = 0;
        scoreTime = now;
        difficultyTime = now;
    }

    void reset() {
        score = 0;
        long now = System.currentTimeMillis();
        scoreTime = now;
        difficultyTime = now;
    }
}