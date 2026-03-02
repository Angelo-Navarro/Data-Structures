package ContactList;

public class Person implements Comparable<Person> {
    String firstName, lastName;
    String address;
    String phoneNum;
    public Person(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public void setAddress(String address){
        this.address = address;
    }
    public void setPhoneNum(String phoneNum){
        this.phoneNum = phoneNum;
    }
    public String getAddress(){
        return address;
    }
    public String getPhoneNum(){
        return phoneNum;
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

    @Override
    public int compareTo(Person other) {
        int lastCompare = this.getLastName()
                .compareToIgnoreCase(other.getLastName());

        if (lastCompare != 0) {
            return lastCompare;
        }

        return this.getFirstName()
                .compareToIgnoreCase(other.getFirstName());
    }
}
