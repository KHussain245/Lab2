package labprograms2_4;

public class MethodOverride2_4 {
    static class Shape {
        void draw() {
            System.out.println("Drawing Shape");
        }
    }

    static class Circle extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing Circle");
        }
    }

    public static void main(String[] args) {
        Shape shape = new Shape();
        Shape circle = new Circle();

        shape.draw();
        circle.draw();
    }
}

