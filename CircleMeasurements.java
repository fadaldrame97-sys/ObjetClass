class Circle{
  static private int radius;
    public static double getArea (){



        return radius * radius * Math.PI;
    }


public static void display(){
        System.out.println("Area is "+getArea());

}
    public static void main(String[] args) {
Circle c = new Circle();

c.display();
    }

}







