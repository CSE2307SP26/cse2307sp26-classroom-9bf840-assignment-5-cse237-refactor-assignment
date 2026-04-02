public class BallManager {

    public static final double ball_min_speed = 0.005;
    public static final double ball_max_speed = 0.01;
    public static final int initial_balls = 3;
    public static final double ball_radius = 0.025;

    public static int ballCount;
    public static double[] ballX;
    public static double[] ballY;
    public static double[] ballXVelocity;
    public static double[] ballYVelocity;

    public static void resetGame(){
        ballCount = initial_balls;
        ballX = new double[ballCount];
        ballY = new double[ballCount];
        ballXVelocity = new double[ballCount];	
        ballYVelocity = new double[ballCount];	

        for(int i = 0; i < ballCount; i++) {
            ballX[i] = Math.random();
            ballY[i] = Math.random();
            ballXVelocity[i] = Math.random() * (ball_max_speed - ball_min_speed) + ball_min_speed;
            ballYVelocity[i] = Math.random() * (ball_max_speed - ball_min_speed) + ball_min_speed;
        } 
    }
    
    public static void moveBalls(){
        for(int i = 0; i < ballCount; i++) {
                ballX[i] = ballX[i] + ballXVelocity[i]; 
                ballY[i] = ballY[i] + ballYVelocity[i];
        }
    }

    public static void handBallWallCollision(){
        for (int i = 0; i < ballCount; i++) {
            if(ballX[i] + ball_radius > 1 || ballX[i] - ball_radius < 0) { 
                    ballXVelocity[i] = -ballXVelocity[i];
            }
            if(ballY[i] + ball_radius > 1 || ballY[i] - ball_radius < 0) { 
                    ballYVelocity[i] = -ballYVelocity[i];
            }
        }
    }

    public static void handBallBallCollision(){
        for(int i = 0; i < ballCount; i++) {
            for(int j = 0; j < ballCount; j++) {
                if(distanceBetweenBalls(i, j) < 2 * ball_radius) { 
                    ballXVelocity[i] = -ballXVelocity[i];
                    ballYVelocity[i] = -ballYVelocity[i];
                }
            }
        }
    }

    public static void handBallPlayerCollision(Player player) {
        for(int i = 0; i < ballCount; i++) {
            double d = Math.sqrt(Math.pow(ballX[i] - player.x, 2) + Math.pow(ballY[i] - player.y, 2));
            if(d < 2 * ball_radius) { 
                    ballXVelocity[i] = -ballXVelocity[i];
                    ballYVelocity[i] = -ballYVelocity[i];
            }
        }
    }

    public static double distanceBetweenBalls(int i, int j) {
        return Math.sqrt(Math.pow(ballX[i] - ballX[j], 2) + Math.pow(ballY[i] - ballY[j], 2));
    }

    public static boolean checkPlayerCollision(Player player) {
        for(int i = 0; i < ballCount; i++) {
            double d = Math.sqrt(Math.pow(ballX[i] - player.x, 2) + Math.pow(ballY[i] - player.y, 2));
            if(d < 2 * ball_radius) {
                return true;
            }
        }
        return false;
    }

    public static void addNewBall(){
        ballCount++;
        double[]ballXnew = new double[ballCount];
        double[] ballYnew = new double[ballCount];
        double[] ballXVnew = new double[ballCount];
        double[] ballYVnew = new double[ballCount];
        
        for(int i = 0; i < ballCount - 1; i++) {
            ballXnew[i] = ballX[i];
            ballYnew[i] = ballY[i];
            ballXVnew[i] = ballXVelocity[i];
            ballYVnew[i] = ballYVelocity[i];
        }
        
        ballXnew[ballCount-1] = Math.random();
        ballYnew[ballCount-1] = Math.random();
        ballXVnew[ballCount-1] = Math.random() * (ball_max_speed - ball_min_speed) + ball_min_speed;
        ballYVnew[ballCount-1] = Math.random() * (ball_max_speed - ball_min_speed) + ball_min_speed;
        
        ballX = ballXnew;
        ballY = ballYnew;
        ballXVelocity = ballXVnew;
        ballYVelocity = ballYVnew;
    }

}
