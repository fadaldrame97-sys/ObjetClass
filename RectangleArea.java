

class Rectangl {

    private static double llength;
    private static int wwidth;
//Constricteur

    public Rectangl(double length, int width) {
        llength = length;
        wwidth = width;
    }
//    Methodes

    static public void display(double length, int width) {

        int reslut=(int)(length * width);

        System.out.println("the area is :" +reslut);
    }
    public static void main(String[] args) {


        Rectangl rectangl = new Rectangl(10,20);

        rectangl.display(10,20);
    }

}

