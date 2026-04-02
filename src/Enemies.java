import edu.princeton.cs.introcs.StdDraw;
import java.awt.Color;

public class Enemies {

    private int enemyCount;
    private double[] enemyXCoordinates;
    private double[] enemyYCoordinates;
    private double[] enemyXVelocity;
    private double[] enemyYVelocity;
    private double lowerVelocity;
    private double upperVelocity;
    private double radius;

    public Enemies(int enemyCount, double lowerVelocity, double upperVelocity, double radius) {
        this.enemyCount = enemyCount;
        this.lowerVelocity = lowerVelocity;
        this.upperVelocity = upperVelocity;
        this.enemyXCoordinates = new double[enemyCount];
        this.enemyYCoordinates = new double[enemyCount];
        this.enemyXVelocity = new double[enemyCount];
        this.enemyYVelocity = new double[enemyCount];
        this.radius = radius;
    }

    public void initiateEnemies() {
        for (int i = 0; i < enemyCount; i++) {
            enemyXCoordinates[i] = Math.random();
            enemyYCoordinates[i] = Math.random();
            enemyXVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
            enemyYVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
        }
    }

    public void enemiesMove() {
        for (int i = 0; i < enemyCount; i++) {
            enemyXCoordinates[i] = enemyXCoordinates[i] + enemyXVelocity[i];
            enemyYCoordinates[i] = enemyYCoordinates[i] + enemyYVelocity[i];
            if (enemyXCoordinates[i] + radius > 1 || enemyXCoordinates[i] - radius < 0) {
                enemyXVelocity[i] = -enemyXVelocity[i];
            }
            if (enemyYCoordinates[i] + radius > 1 || enemyYCoordinates[i] - radius < 0) {
                enemyYVelocity[i] = -enemyYVelocity[i];
            }
        }
    }

    public void addMoreEnemies() {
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
    }

    public void drawEnemies() {
        StdDraw.setPenColor(Color.red);
        for (int i = 0; i < enemyCount; i++) {
            StdDraw.filledCircle(enemyXCoordinates[i], enemyYCoordinates[i], radius);
        }
    }

    public void checkForCollisions(int i) {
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
    }

    public int getEnemyCount() {
        return this.enemyCount;
    }

    public double getX(int i) { 
        return this.enemyXCoordinates[i]; 
    }

    public double getY(int i) { 
        return this.enemyYCoordinates[i]; 
    }

}
