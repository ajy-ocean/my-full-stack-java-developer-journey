import java.io.*;

public class Day62 {

    public static void main(String[] args) {

        Department d = new Department(1, "Information Technology");

        SpotifyEmployee spotifyEmployee = new SpotifyEmployee(
                101,
                "Rahul",
                45000.00,
                "IT",
                "secret123",
                d
        );

        try (
                ObjectOutputStream oos =
                        new ObjectOutputStream(
                                new FileOutputStream("C:\\Users\\arj69\\Music\\employees.ser")
                        )
        ) {
            oos.writeObject(spotifyEmployee);
            System.out.println(
                    "Employee serialized successfully!"
            );
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        try (
                ObjectInputStream ois =
                        new ObjectInputStream(new FileInputStream("C:\\Users\\arj69\\Music\\employees.ser"))
        ) {
            SpotifyEmployee spotifyEmployee1 = (SpotifyEmployee) ois.readObject();
            System.out.println("\nDeserialized Employee Details:");
            spotifyEmployee1.display();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        SpotifyEmployee e1 = new SpotifyEmployee(
                101, "Rahul", 45000.50,
                "IT", "rahul123"
        );

        SpotifyEmployee e2 = new SpotifyEmployee(
                102, "Priya", 52000.75,
                "HR", "priya123"
        );

        SpotifyEmployee e3 = new SpotifyEmployee(
                103, "Amit", 38000.00,
                "Finance", "amit123"
        );


        try (
                ObjectOutputStream oos =
                        new ObjectOutputStream(
                                new FileOutputStream("C:\\Users\\arj69\\Music\\employees.ser")
                        )
        ) {
            oos.writeObject(e1);
            oos.writeObject(e2);
            oos.writeObject(e3);
            System.out.println(
                    "\nThree employees serialized successfully!"
            );
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        try (
                ObjectInputStream ois =
                        new ObjectInputStream(
                                new FileInputStream("C:\\Users\\arj69\\Music\\employees.ser")
                        )
        ) {

            System.out.println("\nAll Employee Details:");

            SpotifyEmployee emp1 = (SpotifyEmployee) ois.readObject();
            SpotifyEmployee emp2 = (SpotifyEmployee) ois.readObject();
            SpotifyEmployee emp3 = (SpotifyEmployee) ois.readObject();

            emp1.display();
            emp2.display();
            emp3.display();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }


    }
}

class SpotifyEmployee implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
    double salary;
    String department;
    transient String password;
    Department departmentDetails;

    SpotifyEmployee(int id, String name, double salary, String department, String password, Department departmentDetails) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.password = password;
        this.departmentDetails = departmentDetails;
    }

    SpotifyEmployee(int id, String name, double salary,
                    String department, String password) {
        this(id, name, salary, department, password, null);
    }

    void display() {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Salary: " + this.salary);
        System.out.println("Department: " + this.department);
        System.out.println("Password: " + this.password);
        if (departmentDetails != null) {
            departmentDetails.display();
        }
    }
}

class Department implements Serializable {

    private static final long serialVersionUID = 1L;

    int departmentId;
    String departmentName;

    Department(int departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    void display() {
        System.out.println("Department ID: " + departmentId);
        System.out.println("Department Name: " + departmentName);

    }
}

/*
1. What is the difference between serialization and deserialization?

Serialization converts a Java object into a byte stream.

Deserialization converts the byte stream back into a Java object.

2. Why must Employee implement Serializable?

Because Java requires an object to support serialization before it can be written using ObjectOutputStream's default serialization mechanism.

3. What is the purpose of serialVersionUID?

It identifies the serialization version of a class and helps Java check compatibility between the serialized object and the current class definition.

4. What happens to the password field after deserialization?

The password becomes null because it is a transient String reference field.

5. What exception occurs when a non-serializable object is serialized?

NotSerializableException.
 */