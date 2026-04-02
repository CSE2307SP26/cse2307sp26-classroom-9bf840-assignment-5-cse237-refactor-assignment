public class Ball {

    private Ball[] ball;

    public setBallsAndVelocity(int balls) {
        for(int i = 0; i < balls; i++) {
			ballX[i] = Math.random();
			ballY[i] = Math.random();
			ballXVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
			ballYVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
		}
    }

    public computeDistance (int d, double BallX, double BallY) {

    }
    
}
