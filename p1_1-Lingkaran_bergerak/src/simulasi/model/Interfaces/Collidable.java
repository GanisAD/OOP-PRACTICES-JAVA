package simulasi.model.Interfaces;

import simulasi.model.Blueprint.PhysicsObject;

public interface Collidable {
    boolean isColliding(PhysicsObject other);
    void onCollide(PhysicsObject other);
}
