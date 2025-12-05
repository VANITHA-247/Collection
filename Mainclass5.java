package com.jspiders.collections;
import java.util.HashSet;

class Student extends Object{
    private String name;
    private long phone;
    private int rollno;
    private String email;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Student(int rollno, String name, String email, long phone){
        this.name = name;
        this.phone = phone;
        this.rollno = rollno;
        this.email = email;
    }
    @Override
    public int hashCode(){
        return this.rollno;
    }
    @Override
    public boolean equals(Object obj){
        Student student = (Student)obj;
        return this.rollno == student.rollno;
    }

}

public class Mainclass5 {
    public static void main(String[] args) {
        System.out.println("program start..");
        Student s1 = new Student(1,"Yash","yash@gmail.com",987654321);
        Student s2 = new Student(2,"Sam","samh@gmail.com",987994321);
        Student s3 = new Student(1,"Yashika","yashika@gmail.com",981654321);
        Student s4 = new Student(1,"Manju","manju@gmail.com",987659321);

        HashSet<Student> set = new HashSet<Student>();
        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);

        System.out.println("s1:"+s1.hashCode());
        System.out.println("s3:"+s3.hashCode());

        System.out.println(set.size());

        System.out.println("program ends..");
    }
}
