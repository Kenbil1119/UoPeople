package constructors;
// Class definition
public class UserInfo {
    public String Fname;
    public String Sname;
    public int age;
    // Method definition (constructor).
    public UserInfo(String firstName, String surName, int age) {
        Fname = firstName;
        Sname = surName;
        this.age = age;
    }
}
