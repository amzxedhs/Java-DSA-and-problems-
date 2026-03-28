public class AreaCircumference {
    static void circle(double radius){
        final double pi=3.14;
        double area =pi*radius*radius;
        double circ=2*pi*radius;
        System.out.println("Area of circle is: "+area + " Circumference is: "+circ);
    }

    public static void main(String[] args) {
        circle(5);
        circle(7);
    }
}
