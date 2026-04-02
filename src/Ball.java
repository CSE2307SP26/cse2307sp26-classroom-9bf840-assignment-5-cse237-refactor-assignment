public class Ball {
    private double xPosition;
    private double yPosition;
    private double xPositionIncrement;
    private double yPositionIncrement;
    private final double radius = 0.025;

    public Ball(double xPos, double yPos, double xPosInc, double yPosInc) {
        xPosition = xPos;
        yPosition = yPos;
        xPositionIncrement = xPosInc;
        yPositionIncrement = yPosInc;
    }

    public double getRadius() {
        return radius;
    }

    public double getYPosition() {
        return yPosition;
    }

    public double getXPosition() {
        return xPosition;
    }

    public void setXPosition(double newX) {
        xPosition = newX;
    }

    public void setYPosition(double newY) {
        yPosition = newY;
    }

     public double getYPositionIncrement() {
        return yPositionIncrement;
    }

    public double getXPositionIncrement() {
        return xPositionIncrement;
    }

    public void setXPositionIncrement(double newXInc) {
        xPositionIncrement = newXInc;
    }

    public void setYPositionIncrement(double newYInc) {
        yPositionIncrement = newYInc;
    }

}
