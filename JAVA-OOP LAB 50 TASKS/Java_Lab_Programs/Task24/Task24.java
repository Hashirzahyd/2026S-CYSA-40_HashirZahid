import java.util.Scanner;

class Point {
    double x;
    double y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double distanceTo(Point p) {
        double dx = x - p.x;
        double dy = y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

public class Task24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x y for 3 points:");
        Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
        Point p2 = new Point(sc.nextDouble(), sc.nextDouble());
        Point p3 = new Point(sc.nextDouble(), sc.nextDouble());
        double a = p1.distanceTo(p2);
        double b = p2.distanceTo(p3);
        double c = p3.distanceTo(p1);
        double e = 0.0001;
        boolean right = false;
        if (a > 0 && b > 0 && c > 0) {
            if (Math.abs(a * a + b * b - c * c) < e) right = true;
            if (Math.abs(b * b + c * c - a * a) < e) right = true;
            if (Math.abs(c * c + a * a - b * b) < e) right = true;
        }
        System.out.println("Right-angled triangle: " + right);
    }
}
