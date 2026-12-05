
package studentmanagement;

// Student information class
public class Student {

    private String id;
    private String name;
    private int age;

    // Constructor
    public Student(String id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Get student ID
    public String getId() {
        return id;
    }

    // Get student name
    public String getName() {
        return name;
    }
 // Get student age
    public int getAge() {
        return age;
    }
    // Update student name
    public void setName(String name) {
        this.name = name;
    }

    // Update student age
    public void setAge(int age) {
        this.age = age;
    }

    // Display student information
    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Age: " + age;
    }
}