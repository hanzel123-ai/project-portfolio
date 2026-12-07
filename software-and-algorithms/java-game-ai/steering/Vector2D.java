// Vector2D.java
class Vector2D {
    double x, y;

    public Vector2D() {
        this(0, 0);
    }

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Vector2D add(Vector2D v) {
        return new Vector2D(this.x + v.x, this.y + v.y);
    }

    public Vector2D subtract(Vector2D v) {
        return new Vector2D(this.x - v.x, this.y - v.y);
    }

    public Vector2D multiply(double scalar) {
        return new Vector2D(this.x * scalar, this.y * scalar);
    }

    public Vector2D normalize() {
        double len = Math.sqrt(x * x + y * y);
        if (len == 0) return new Vector2D();
        return new Vector2D(x / len, y / len);
    }

    public Vector2D limit(double max) {
        double len = Math.sqrt(x * x + y * y);
        if (len > max) return this.normalize().multiply(max);
        return this;
    }



}