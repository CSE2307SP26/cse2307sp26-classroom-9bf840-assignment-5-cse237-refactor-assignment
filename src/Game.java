import java.awt.Color;
import edu.princeton.cs.introcs.StdDraw;

public class Game {

    static double minVelocity = 0.005;
    static double maxVelocity = 0.01;
    static double radius = 0.025;
    static int score = 0;
    static int highScore = 0;

    public static void main(String[] args) {
        StdDraw.enableDoubleBuffering();
        
        Player player = new Player(0.5, 0.5, 0.01, radius);
        Ball[] balls = initializeBalls(3);
        
        long scoreTimer = System.currentTimeMillis();
        long spawnTimer = System.currentTimeMillis();
        
        while (true) {
            StdDraw.clear();
            
            player.handleInput();
            for (int i = 0; i < balls.length; i++) {
                balls[i].move();
            }
            
            boolean isGameOver = checkCollisions(player, balls);
            
            if (isGameOver) {
                balls = initializeBalls(3); 
                score = 0;
                scoreTimer = System.currentTimeMillis();
                spawnTimer = System.currentTimeMillis();
                player = new Player(0.5, 0.5, 0.01, radius); 
            }
            
            long now = System.currentTimeMillis();
            if (now > scoreTimer + 1000) {
                score++;
                if (score > highScore) {
                    highScore = score;
                }
                scoreTimer = now;
            }
            
            if (now > spawnTimer + 10000) {
                balls = addBallToArray(balls);
                spawnTimer = now;
            }
            
            for (int i = 0; i < balls.length; i++) {
                balls[i].draw();
            }
            player.draw();
            
            StdDraw.setPenColor(Color.black);
            StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
            
            StdDraw.show();
            StdDraw.pause(10);
        }
    }

    private static Ball[] initializeBalls(int count) {
        Ball[] startingArray = new Ball[count];
        for(int i = 0; i < count; i++) {
            startingArray[i] = createRandomBall();
        }
        return startingArray;
    }

    private static Ball createRandomBall() {
        double x = Math.random();
        double y = Math.random();
        double vx = Math.random() * (maxVelocity - minVelocity) + minVelocity;
        double vy = Math.random() * (maxVelocity - minVelocity) + minVelocity;
        return new Ball(x, y, vx, vy, radius);
    }

    private static Ball[] addBallToArray(Ball[] oldArray) {
        Ball[] newArray = new Ball[oldArray.length + 1];
        for (int i = 0; i < oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }
        newArray[newArray.length - 1] = createRandomBall();
        return newArray;
    }

    private static boolean checkCollisions(Player player, Ball[] balls) {
        for (int i = 0; i < balls.length; i++) {
            for (int j = 0; j < balls.length; j++) {
                if (i != j) {
                    double d = Math.sqrt(Math.pow(balls[i].getX() - balls[j].getX(), 2) + Math.pow(balls[i].getY() - balls[j].getY(), 2));
                    if (d < balls[i].getRadius() * 2) {
                        balls[i].reverseDirection();
                    }
                }
            }
        }

        for (int i = 0; i < balls.length; i++) {
            double d = Math.sqrt(Math.pow(balls[i].getX() - player.getX(), 2) + Math.pow(balls[i].getY() - player.getY(), 2));
            if (d < radius * 2) {
                return true; 
            }
        }
        
        return false;
    }
}