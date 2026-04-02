public class Player {

	private double x;
	private double y;

	public Player(double x, double y) {
		this.x = x;
		this.y = y;
	}

	public void moveBy(double xAmount, double yAmount) {
		x += xAmount;
		y += yAmount;
	}

	public void clampToArena(double minimum, double maximum) {
		x = clamp(x, minimum, maximum);
		y = clamp(y, minimum, maximum);
	}

	public void resetPosition(double x, double y) {
		this.x = x;
		this.y = y;
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	private double clamp(double value, double minimum, double maximum) {
		if (value < minimum) {
			return minimum;
		}
		if (value > maximum) {
			return maximum;
		}
		return value;
	}
}
