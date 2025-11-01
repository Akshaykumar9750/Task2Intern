
public class Area {
    public static void main(String[] args) {
        Area A1=new Area();
        A1.CalculateArea(10);
        A1.CalculateArea(5.0);
        A1.CalculateArea(10,2);

    }

    void CalculateArea(double radious){
        System.out.println("Area of Circle is :"+(3.14*radious*radious));

    }
    void CalculateArea(int side){
        System.out.println("Area of Square is :"+side*side);

    }

    void CalculateArea(int length, int width){
        System.out.println("Area of Rectangle is :"+2*(length+width));

    }
}

