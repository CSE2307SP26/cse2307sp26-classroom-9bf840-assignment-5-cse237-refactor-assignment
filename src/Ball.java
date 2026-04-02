public class Ball {

	private double x;
	private double y;
	private double xVelocity;
	private double yVelocity;

	public Ball(double x, double y, double xVelocity, double yVelocity) {
		this.x = x;
		this.y = y;
		this.xVelocity = xVelocity;
		this.yVelocity = yVelocity;
	}

	public void move() {
		x += xVelocity;
		y += yVelocity;
	}

	public void bounceOffWalls(double minimum, double maximum, double radius) {
		if (x + radius > maximum || x - radius < minimum) {
			xVelocity = -xVelocity;
		}
		if (y + radius > maximum || y - radius < minimum) {
			yVelocity = -yVelocity;
		}
	}

	public boolean isTouching(double otherX, double otherY, double minimumDistance) {
		double xDifference = x - otherX;
		double yDifference = y - otherY;
		double distance = Math.sqrt(xDifference * xDifference + yDifference * yDifference);
		return distance < minimumDistance;
	}

	public void reverseVelocity() {
		xVelocity = -xVelocity;
		yVelocity = -yVelocity;
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}
}
