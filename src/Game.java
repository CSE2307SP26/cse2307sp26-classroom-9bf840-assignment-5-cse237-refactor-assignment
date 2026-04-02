import edu.princeton.cs.introcs.StdDraw;

public class Game {
    private Player player;
    private BallManager ballManager;
    private Score score;
    
    public static void main(String[] args) {
        Game game = new Game();
        game.run();
    }
    
    public Game() {
        player = new Player();
        ballManager = new BallManager();
        score = new Score();
    }
    
    public void run() {
        StdDraw.enableDoubleBuffering();
        
        while (true) {
            processFrame();
        }
    }
    
    private void processFrame() {
        StdDraw.clear();
        
        // Update game logic (matching original order)
        ballManager.update();
        player.handleInput();
        score.update();
        ballManager.addBallIfNeeded();
        
        // Check for collisions (original checks after all updates)
        if (ballManager.checkPlayerCollision(player)) {
            resetGame();
        }
        
        // Draw everything
        ballManager.draw();
        player.draw();
        score.draw();
        
        StdDraw.show();
        StdDraw.pause(10);
    }
    
    private void resetGame() {
        player.reset();
        ballManager.reset();
        score.reset();
    }
}

//I commented out original for my reference 
// public class Game {

// 	public static void main(String[] args) {
// 		double Ball_Speed_Min = 0.005;
// 		double Ball_Speed_Max = 0.01;
// 		int ballCount = 3;
// 		double ballRadius = 0.025;
// 		int score = 0;
// 		int highScore = 0;
// 		double playerXPosition = 0.5;
// 		double playerYPosition = 0.5;
// 		double playerSpeedIncrement = 0.01;
// 		double[] ballXPositions = new double[ballCount];
// 		double[] ballYPositions = new double[ballCount];
// 		double[] bxv = new double[ballCount];
// 		double[] bYv = new double[ballCount];
		
// 		for(int i = 0; i < ballCount; i++) {
// 			ballXPositions[i] = Math.random();
// 			ballYPositions[i] = Math.random();
// 			bxv[i] = Math.random() * (Ball_Speed_Max - Ball_Speed_Min) + Ball_Speed_Min;
// 			bYv[i] = Math.random() * (Ball_Speed_Max - Ball_Speed_Min) + Ball_Speed_Min;
// 		}
		
// 		StdDraw.enableDoubleBuffering();
		
// 		long st = System.currentTimeMillis();
// 		long dt = System.currentTimeMillis();
		
// 		while (true) {
			
// 			StdDraw.clear();
// 			boolean c = false;
// 			for(int i = 0; i < ballCount; i++) {
				
			
// 				ballXPositions[i] = ballXPositions[i] + bxv[i];
// 				ballYPositions[i] = ballYPositions[i] + bYv[i];
// 				if(ballXPositions[i] + ballRadius > 1 || ballXPositions[i] - ballRadius < 0) { 
// 					bxv[i] = -bxv[i];
// 				}
// 				if(ballYPositions[i] + ballRadius > 1 || ballYPositions[i] - ballRadius < 0) { 
// 					bYv[i] = -bYv[i];
// 				}
// 				for(int j = 0; j < ballCount; j++) {
// 					if(i != j) {
// 						double d = Math.sqrt(Math.pow(ballXPositions[i] - ballXPositions[j], 2) + Math.pow(ballYPositions[i] - ballYPositions[j], 2));
// 						if(d < 2 * ballRadius) {
// 							bxv[i] = -bxv[i];
// 							bYv[i] = -bYv[i];
// 						}
// 					}
// 				}
				
// 				double d = Math.sqrt(Math.pow(ballXPositions[i] - playerXPosition, 2) + Math.pow(ballYPositions[i] - playerYPosition, 2));
// 				if(d < 2 * ballRadius) {
// 					c = true;
// 				}
// 			}
			
// 			if(c) {
// 				ballCount = 3;
// 				for(int i = 0; i < ballCount; i++) {
// 					ballXPositions[i] = Math.random();
// 					ballYPositions[i] = Math.random();
// 					bxv[i] = Math.random() * (Ball_Speed_Max - Ball_Speed_Min) + Ball_Speed_Min;
// 					bYv[i] = Math.random() * (Ball_Speed_Max - Ball_Speed_Min) + Ball_Speed_Min;
// 					score = 0;
// 					st = System.currentTimeMillis();
// 					dt = System.currentTimeMillis();
// 					playerXPosition = 0.5;
// 					playerYPosition = 0.5;
// 				}
				
				
// 			}
			
// 			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
// 				playerYPosition = playerYPosition + playerSpeedIncrement;
// 			}
// 			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
// 				playerYPosition = playerYPosition - playerSpeedIncrement;
// 			}
// 			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
// 				playerXPosition = playerXPosition - playerSpeedIncrement;
// 			}
// 			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
// 				playerXPosition = playerXPosition + playerSpeedIncrement;
// 			}
			
// 			if(playerXPosition > 1) {
// 				playerXPosition = 1;
// 			}
// 			if(playerXPosition < 0) {
// 				playerXPosition = 0;
// 			}
// 			if(playerYPosition > 1) {
// 				playerYPosition = 1;
// 			}
// 			if(playerYPosition < 0) {
// 				playerYPosition = 0;
// 			}
			
// 			long now = System.currentTimeMillis();
// 			if(now > st + 1000) {
// 				score++;
// 				if(score > highScore) {
// 					highScore = score;
// 				}
// 				st = now;
// 			}
			
// 			if(now > dt + 10000) {
// 				ballCount++;
// 				double[] ballXnew = new double[ballCount];
// 				double[] ballYnew = new double[ballCount];
// 				double[] ballXVnew = new double[ballCount];
// 				double[] ballYVnew = new double[ballCount];
// 				for(int i = 0; i < ballCount - 1; i++) {
// 					ballXnew[i] = ballXPositions[i];
// 					ballYnew[i] = ballYPositions[i];
// 					ballXVnew[i] = bxv[i];
// 					ballYVnew[i] = bYv[i];
// 				}
// 				ballXnew[ballCount-1] = Math.random();
// 				ballYnew[ballCount-1] = Math.random();
// 				ballXVnew[ballCount-1] = Math.random() * (Ball_Speed_Max - Ball_Speed_Min) + Ball_Speed_Min;
// 				ballYVnew[ballCount-1] = Math.random() * (Ball_Speed_Max - Ball_Speed_Min) + Ball_Speed_Min;
// 				ballXPositions = ballXnew;
// 				ballYPositions = ballYnew;
// 				bxv = ballXVnew;
// 				bYv = ballYVnew;
// 				dt = now;
// 			}
// 			StdDraw.setPenColor(Color.red);
// 			for(int i = 0; i < ballCount; i++) {
// 				StdDraw.filledCircle(ballXPositions[i], ballYPositions[i], ballRadius);
// 			}
			
// 			StdDraw.setPenColor(Color.black);
// 			StdDraw.filledCircle(playerXPosition, playerYPosition, ballRadius);
// 			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
			
// 			StdDraw.show();
// 			StdDraw.pause(10);
			
// 		}
// 	}
// }
