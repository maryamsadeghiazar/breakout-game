package core;

public abstract class Brick {

    private final int x;
    private final int y;
    private final int row;
    private final int col;
    private final int initialHp;
    private int hp;

    protected Brick(int x, int y, int row, int col, int initialHp) {
        this.x = x;
        this.y = y;
        this.row = row;
        this.col = col;
        this.initialHp = initialHp;
        this.hp = initialHp;
    }

    public abstract int getBaseScore();

    public boolean isExplosive() { return false; }

    public boolean isDestructible() { return true; }

    public void applyDamage(int amount) {
        hp = Math.max(0, hp - amount);
    }

    public boolean hit() {
        applyDamage(1);
        return isDestroyed();
    }

    public void reset() { hp = initialHp; }

    public boolean isDestroyed() { return hp <= 0; }
    public boolean isStrong() { return hp > 1; }
    public int getHp() { return hp; }
    public int getInitialHp() { return initialHp; }
    public int getRow() { return row; }
    public int getCol() { return col; }
    public int getX() { return x; }
    public int getY() { return y; }
}