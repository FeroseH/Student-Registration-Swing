public class Student {
    String firstName;
    String middleName;
    String lastName;
    int age;
    int studentID;
    String bday;

    Student(String firstName, String middleName, String lastName, int age, int studentID, String bday) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.age = age;
        this.studentID = studentID;
        this.bday = bday;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }
    public String getMiddleName() {
        return middleName;
    }
    public String getLastName() {
        return lastName;
    }
    public int getAge() {
        return age;
    }
    public int getStudentID() {
        return studentID;
    }
    public String getBday() {
        return bday;
    }
}
