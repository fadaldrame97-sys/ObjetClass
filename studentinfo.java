 class Student {

   static private String Name;
    static int Age;
    static String Grade;
            ;
    public Student(String name, int age, String grade) {
        Name = "fadal";
        Age = 26;
        Grade = "PHD";
    }

    public static void display() {
        System.out.println(Name+ Age+ Grade);
    }
}

public class studentinfo {
    public static void main(String[] args) {

        Student s1 = new Student("fadal", 26, "PHD");
        s1.display();
    }
}
