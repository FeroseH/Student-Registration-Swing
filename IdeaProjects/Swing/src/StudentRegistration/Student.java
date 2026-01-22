package StudentRegistration;
import java.util.*;
public class Student {
    public static HashMap<Integer, Student> studentInfo = new HashMap<>();
    public static int id = 2025500;
    private int studentID;
    private String firstName;
    private String middleInitial;
    private String lastName;
    private int age;
    private String sex;
    private String address;

    Student (String firstName, String middleInitial, String lastName, int age, String sex, String address) {
        this.studentID = id++;
        this.firstName = firstName;
        this.middleInitial = middleInitial;
        this.lastName = lastName;
        this.age = age;
        this.sex = sex;
        this.address = address;

        studentInfo.put(this.studentID, this);
    }

    //Getters - to access

    public String getFullName() {
        return firstName + " " + middleInitial.charAt(0) + ". " + lastName;
    }
    public int getID() {
        return studentID;
    }
    public int getAge () {
        return age;
    }
    String getSex() {
        return sex;
    }
    String getAddress() {
        return address;
    }
    public static int getNextID() {
        return id;
    }

    public static void initializeStudent() {
        Student s1 = new Student("Caliah", "Nikolai", "Sebastian", 21, "F", "Manila City");
        Student s2 = new Student("Ezree", "Hikari", "Hayashi", 24, "F", "Quezon City");
        Student s3 = new Student("Damien", "Salvatore", "Silva", 25, "M", "Taguig City");
    }
}
