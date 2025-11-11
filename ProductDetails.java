class product{
    //Classs
    private static String Name;
    private static int Price;
    private static String Id;

    //Contracteur

    public product(String name, int price, String id){
        Name = name;
        Price = price;
        Id= id;
    }
  //Methodes

    static public void display(){
        System.out.println(Name+ Price+ Id);
    }
}

public class ProductDetails {
    public static void main(String[] args) {

        product p1=new product("le produit est: "+"Creme "+"le prix est: ",26 ," E03");

        p1.display();



    }
}



