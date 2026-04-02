public class EnemyBall extends Ball {

    private final boolean colorRed = false;
    
    public EnemyBall(double xPos, double yPos, double xPosInc, double yPosInc) {
        super(xPos, yPos, xPosInc, yPosInc);
    }

    public boolean getColorIsRed() {
        return colorRed;
    }

}
