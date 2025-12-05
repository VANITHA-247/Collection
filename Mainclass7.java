import java.util.TreeSet;

class Student implements Comparable<Student> {
    private String name;
    private long phone;
    private int rollno;
    private String email;

    public Student(int rollno, String name, String email, long phone) {
        this.name = name;
        this.phone = phone;
        this.rollno = rollno;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public long getPhone() {
        return phone;
    }

    public int getRollno() {
        return rollno;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public int compareTo(Student s1) {
        return Integer.compare(this.rollno, s1.rollno);
    }

    @Override
    public String toString() {
        return rollno + " - " + name;
    }
}

public class Mainclass7 {
    public static void main(String[] args) {
        System.out.println("Program start...");

        Student s1 = new Student(4, "Yash", "yash@gmail.com", 987654321);
        Student s2 = new Student(1, "Sam", "sam@gmail.com", 987994321);
        Student s3 = new Student(3, "Yashika", "yashika@gmail.com", 981654321);
        Student s4 = new Student(2, "Manju", "manju@gmail.com", 987659321);

        TreeSet<Student> ts = new TreeSet<>();
        ts.add(s1);
        ts.add(s2);
        ts.add(s3);
        ts.add(s4);

        for (Student s : ts) {
            System.out.println(s);
        }

        System.out.println("Program ends...");
    }
}
