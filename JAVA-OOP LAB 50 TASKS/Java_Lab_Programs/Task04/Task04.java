class Rectangle {
    double width;
    double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }

    boolean isSquare() {
        return width == height;
    }
}

public class Task04 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 3);
        Rectangle r2 = new Rectangle(4, 4);
        System.out.println("R1 area=" + r1.area() + " perimeter=" + r1.perimeter() + " square=" + r1.isSquare());
        System.out.println("R2 area=" + r2.area() + " perimeter=" + r2.perimeter() + " square=" + r2.isSquare());
        if (r1.area() > r2.area()) {
            System.out.println("Rectangle 1 has the larger area");
        } else if (r2.area() > r1.area()) {
            System.out.println("Rectangle 2 has the larger area");
        } else {
            System.out.println("Both areas are equal");
        }
    }
}
