package ContactList;

public class Person {
    String firstName, lastName;
    public Person(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public void setFirstName(String newName){
        this.firstName = newName;
    }
    public void setLastName(String newName){
        this.lastName = newName;
    }
    public String toString(){
        return lastName + ", " + firstName;
    }
}
