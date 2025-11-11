class banque{

    private static int accountNumber;
    private static double balance;

    public  banque (int accountNumber,int balance){}
    banque(String name,int price,int quantity){
        accountNumber= 2533636 ;
        balance= 100 ;
    }
static public void Doubleamount(int amount) {
        balance=balance + amount;

}
static public void display() {

    System.out.println(balance);
}

static public  void withdraw(int withdraw) {

        balance= balance - withdraw;

}

public static void main(String[]args){
banque b=new banque("Banque",100,20);
b.withdraw(10);
b.Doubleamount(200);
b.display();



}
}