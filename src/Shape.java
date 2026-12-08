public enum Shape {
    SQUARE(4),
    RECTANGLE(4),
    CIRCLE(0),
    TRAPEZOID(4),
    RHOMBUS(4),
    TRIANGLE(3),
    OVAL(0),
    HEXAGON(6);

    private int corners;

    Shape(int corners) {
        this.corners = corners;
    }

    public int getCorners() {
        return corners;
    }
}
