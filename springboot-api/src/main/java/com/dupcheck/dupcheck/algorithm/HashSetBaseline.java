package com.dupcheck.dupcheck.algorithm;
import java.util.HashSet;

public class HashSetBaseline {

    HashSet<String> applications;

    public HashSetBaseline() {
        applications = new HashSet<>();
    }

    public boolean addApplication(String email, String internshipId) {

        String key = email.toLowerCase() + "_" + internshipId.toUpperCase();

        if (applications.contains(key)) {
            return false;
        }

        applications.add(key);
        return true;
    }

    public boolean checkApplication(String email, String internshipId) {

        String key = email.toLowerCase() + "_" + internshipId.toUpperCase();

        return applications.contains(key);
    }

    public static void main(String[] args) {

        HashSetBaseline obj = new HashSetBaseline();

        System.out.println(obj.addApplication("divya@gmail.com", "AMAZON101"));
        System.out.println(obj.addApplication("abc@gmail.com", "AMAZON101"));
        System.out.println(obj.addApplication("divya@gmail.com", "GOOGLE101"));
        System.out.println(obj.addApplication("divya@gmail.com", "AMAZON101"));

        System.out.println("Check application:");

        System.out.println(obj.checkApplication("divya@gmail.com", "AMAZON101"));
        System.out.println(obj.checkApplication("xyz@gmail.com", "AMAZON101"));
    }
}
