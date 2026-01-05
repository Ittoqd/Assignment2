import java.util.*;
import java.util.stream.Collectors;

// Abstract class for data abstraction
abstract class Person {
    private int id;
    private String name;
    private int age;

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    // Abstract method
    public abstract void displayInfo();

    // Override equals and hashCode based on ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return id == person.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Override toString
    @Override
    public String toString() {
        return "ID=" + id + ", Name=" + name + ", Age=" + age;
    }
}

// Student class
class Student extends Person {
    private String major;

    public Student(int id, String name, int age, String major) {
        super(id, name, age);
        this.major = major;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    @Override
    public void displayInfo() {
        System.out.println("Student [" + super.toString() + ", Major=" + major + "]");
    }

    @Override
    public String toString() {
        return "Student [" + super.toString() + ", Major=" + major + "]";
    }
}

// Teacher class
class Teacher extends Person {
    private String subject;

    public Teacher(int id, String name, int age, String subject) {
        super(id, name, age);
        this.subject = subject;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    @Override
    public void displayInfo() {
        System.out.println("Teacher [" + super.toString() + ", Subject=" + subject + "]");
    }

    @Override
    public String toString() {
        return "Teacher [" + super.toString() + ", Subject=" + subject + "]";
    }
}

// Institution class
class Institution {
    private String name;
    private String address;
    private List<Person> people;

    public Institution(String name, String address) {
        this.name = name;
        this.address = address;
        this.people = new ArrayList<>();
    }

    public void addPerson(Person p) { people.add(p); }
    public void removePerson(Person p) { people.remove(p); }

    public List<Person> getPeople() { return people; }

    // Search by name
    public List<Person> searchByName(String name) {
        return people.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    // Filter students only
    public List<Student> getStudents() {
        return people.stream()
                .filter(p -> p instanceof Student)
                .map(p -> (Student) p)
                .collect(Collectors.toList());
    }

    // Filter teachers only
    public List<Teacher> getTeachers() {
        return people.stream()
                .filter(p -> p instanceof Teacher)
                .map(p -> (Teacher) p)
                .collect(Collectors.toList());
    }

    // Sort by name
    public void sortByName() {
        people.sort(Comparator.comparing(Person::getName));
    }

    public void displayAll() {
        System.out.println("Institution: " + name + ", Address: " + address);
        for (Person p : people) {
            p.displayInfo();
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Institution inst = new Institution("Tech University", "Main Street 10");

        Student s1 = new Student(1, "Alice", 20, "Computer Science");
        Student s2 = new Student(2, "Bob", 22, "Mathematics");
        Student s3 = new Student(3, "Charlie", 21, "Physics");

        Teacher t1 = new Teacher(101, "Dr. Smith", 45, "Computer Science");
        Teacher t2 = new Teacher(102, "Dr. Brown", 50, "Mathematics");

        inst.addPerson(s1);
        inst.addPerson(s2);
        inst.addPerson(s3);
        inst.addPerson(t1);
        inst.addPerson(t2);

        // Display all
        inst.displayAll();

        // Search by name
        System.out.println("\nSearch results for 'Alice':");
        inst.searchByName("Alice").forEach(System.out::println);

        // Filter students and teachers
        System.out.println("\nAll Students:");
        inst.getStudents().forEach(System.out::println);

        System.out.println("\nAll Teachers:");
        inst.getTeachers().forEach(System.out::println);

        // Sort by name
        System.out.println("\nPeople sorted by name:");
        inst.sortByName();
        inst.displayAll();

        // Compare objects
        System.out.println("\nComparing s1 and s3: " + s1.equals(s3));
        System.out.println("Comparing t1 and t2: " + t1.equals(t2));
    }
}
