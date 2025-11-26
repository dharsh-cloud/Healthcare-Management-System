package hms;

/**
 * Abstract base class representing a person in the system.
 * Demonstrates inheritance and polymorphism.
 */
public abstract class Person {
    private final String id; // unique id
    private String name;
    private int age;
    private String gender;
    private String contactNumber;

    public Person(String id, String name, int age, String gender, String contactNumber) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    // polymorphism: subclass provides role-specific details
    public abstract String getRole();

    @Override
    public String toString() {
        return String.format("[%s] %s (Age: %d, Gender: %s, Contact: %s)",
                id, name, age, gender, contactNumber);
    }
}
