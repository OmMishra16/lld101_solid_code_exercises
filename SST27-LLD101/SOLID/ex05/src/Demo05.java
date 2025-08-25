public class Demo05 {
    static int areaAfterResize(Rectangle rectangle) {
        rectangle.setWidth(5);
        rectangle.setHeight(4);
        return rectangle.area();
    }

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(3, 2);
        Square square = new Square(3);

        System.out.println(areaAfterResize(rectangle)); // 20
        System.out.println(square.area()); // 9
        
        square.setSide(4);
        System.out.println(square.area()); // 16
    }
}
