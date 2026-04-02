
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
        this.radius=radius;

        for(int i = 0; i < enemyCount; i++) {
			enemyXCoordinates[i] = Math.random();
			enemyYCoordinates[i] = Math.random();
			enemyXVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
			enemyYVelocity[i] = Math.random() * (upperVelocity - lowerVelocity) + lowerVelocity;
		}
   
    }

    public void enemiesMoving(int i){
        enemyXCoordinates[i] = enemyXCoordinates[i] + enemyXVelocity[i];
				enemyYCoordinates[i] = enemyYCoordinates[i] + enemyYVelocity[i];
				if (enemyXCoordinates[i] + radius > 1 || enemyXCoordinates[i] - radius < 0) {
					enemyXVelocity[i] = -enemyXVelocity[i];
				}
				if (enemyYCoordinates[i] + radius > 1 || enemyYCoordinates[i] - radius < 0) {
					enemyYVelocity[i] = -enemyYVelocity[i];
				}
    }

    public int getEnemyCount(){
        return this.enemyCount;
    }



}
