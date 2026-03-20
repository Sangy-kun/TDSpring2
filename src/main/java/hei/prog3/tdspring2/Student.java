package hei.prog3.tdspring2;

public class Student {
    private String reference;
    private String FirstName;
    private String LastName;
    private Integer Age;

    public Student(String reference, String firstName, String lastName, Integer age) {
        this.reference = reference;
        FirstName = firstName;
        LastName = lastName;
        Age = age;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public Integer getAge() {
        return Age;
    }

    public void setAge(Integer age) {
        Age = age;
    }
}
