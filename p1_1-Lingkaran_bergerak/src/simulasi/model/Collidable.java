package simulasi.model;
public interface Collidable {
    boolean isColliding(PhysicsObject other);
    void onCollide(PhysicsObject other);
}
