package simulasi.model.Blueprint;

import simulasi.model.Interfaces.Collidable;
import simulasi.model.Interfaces.Drawable;
import simulasi.model.Interfaces.Movable;

public abstract class PhysicsObject implements Movable, Collidable, Drawable {
    protected String name;
    protected double x;
    protected double y;
    protected double dx;
    protected double dy;

    public PhysicsObject(String name, double x, double y, double dx, double dy) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.dx = dx;
        this.dy = dy;
    }

    // Default implementasi move() untuk semua benda bergerak
    @Override
    public void move() {
        this.x += this.dx;
        this.y += this.dy;
    }

    // Abstract method: setiap bentuk mendefinisikan cara mengecek batas dinding
    public abstract void checkBoundary(double minX, double minY, double maxX, double maxY);

    // Getters & Setters
    public String getName() { return name; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getDx() { return dx; }
    public double getDy() { return dy; }
    public void setDx(double dx) { this.dx = dx; }
    public void setDy(double dy) { this.dy = dy; }

}