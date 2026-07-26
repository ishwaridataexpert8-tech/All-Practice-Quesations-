package Armstrong_Number;


// Circle
public double area(double radius) {
    return 3.14159 * radius * radius;
}

// Rectangle
public double area(int l, int b) {
    return l * b;
}

// Triangle
public double area(int base, int height) {
    return 0.5 * base * height;
}

public static void main(String[] args) {
    ShapeArea obj = new ShapeArea();

    System.out.println("Area of Circle (r=5.0): " + obj.area(5.0));
    System.out.println("Area of Rectangle (5x10): " + obj.area(5, 10));
    System.out.println("Area of Triangle (base=6, height=8): " + obj.area(6, 8));
}
}
