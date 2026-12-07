
// SteeringBehaviours.java
class SteeringBehaviours {
    public static Vector2D seek(Vector2D current, Vector2D target) {
        return target.subtract(current).normalize();
    }

    public static Vector2D flee(Vector2D current, Vector2D threat) {
        return current.subtract(threat).normalize();
    }

    public Vector2D formations(Vector2D current, Vector2D target) {
        Vector2D toTarget = target.subtract(current);
        double distance = Math.sqrt(toTarget.x * toTarget.x + toTarget.y * toTarget.y);
        double slowingRadius = 100.0;
        double speed = 2.0;
        if (distance < slowingRadius) {
            speed = speed * (distance / slowingRadius);
        }
        return toTarget.normalize().multiply(speed);
    }
}
