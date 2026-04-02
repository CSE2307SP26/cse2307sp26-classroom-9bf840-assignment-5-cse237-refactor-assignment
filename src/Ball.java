import java.awt.Color;

import edu.princeton.cs.introcs.StdDraw;

public class Ball {

	private double x;
	private double y;
	private double velocityX;
	private double velocityY;
	private double radius;

	public Ball(double radius, double minVelocity, double maxVelocity) {
		this.radius = radius;
		this.x = Math.random();
		this.y = Math.random();
		this.velocityX = randomVelocity(minVelocity, maxVelocity);
		this.velocityY = randomVelocity(minVelocity, maxVelocity);
	}

	private double randomVelocity(double min, double max) {
		return Math.random() * (max - min) + min;
	}

	public void move() {
		x += velocityX;
		y += velocityY;
	}

	public void bounceOffWalls() {
		if (x + radius > 1 || x - radius < 0) {
			velocityX = -velocityX;
		}
		if (y + radius > 1 || y - radius < 0) {
			velocityY = -velocityY;
		}
	}

	public boolean isCollidingWith(Ball other) {
		double distance = distanceTo(other.x, other.y);
		return distance < 2 * radius;
	}

	public boolean isCollidingWith(double otherX, double otherY) {
		double distance = distanceTo(otherX, otherY);
		return distance < 2 * radius;
	}

	public void reverseDirection() {
		velocityX = -velocityX;
		velocityY = -velocityY;
	}

	public void draw() {
		StdDraw.setPenColor(Color.RED);
		StdDraw.filledCircle(x, y, radius);
	}

	private double distanceTo(double otherX, double otherY) {
		return Math.sqrt(Math.pow(x - otherX, 2) + Math.pow(y - otherY, 2));
	}
}
