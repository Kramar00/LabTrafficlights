public class Task1 {
    public static void main(String[] args) {
        for (Shape shape : Shape.values()) {
            System.out.println("Constant: " + shape + ", initial value (corners): " + shape.getCorners() + ", ordinal: " + shape.ordinal());
        }
    }
}