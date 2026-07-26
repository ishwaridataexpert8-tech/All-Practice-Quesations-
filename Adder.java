package Armstrong_Number;


public int add(int a, int b) {
    return a + b;
}

public int add(int a, int b, int c) {
    return a + b + c;
}

public double add(double a, double b) {
    return a + b;
}

public static void main(String[] args) {
    Adder obj = new Adder();

    System.out.println("Sum of two integers (10, 20): " + obj.add(10, 20));
    System.out.println("Sum of three integers (10, 20, 30): " + obj.add(10, 20, 30));
    System.out.println("Sum of two doubles (10.5, 20.3): " + obj.add(10.5, 20.3));
}
}

