package core;

public class ExplosiveBrick extends Brick {

    public ExplosiveBrick(int x, int y, int row, int col) {
        super(x, y, row, col, 1);
    }

    @Override
    public int getBaseScore() {
        return Constants.BRICK_POINTS;
    }

    @Override
    public boolean isExplosive() { return true; }
}