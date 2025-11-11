class Cardetails {

    private static String brand;
    private static String model;
    private static int year;

public Cardetails(){
    brand = "BMW";
    model ="222";
    year =2038;

}
public Cardetails(String brand, String model, int year) {
    brand = brand;
    model = model;
    year = year;

}
public static void display(){
    System.out.println("Brand: "+brand);
    System.out.println("Model: "+model);
    System.out.println("Year: "+year);
}

public static void main(String[] args) {

    Cardetails c = new Cardetails();
c.display();

}

}

