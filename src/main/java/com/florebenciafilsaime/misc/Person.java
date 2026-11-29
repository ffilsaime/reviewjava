package com.florebenciafilsaime.misc;

public class Person {

    private int age;
    private String firstName;
    private String lastName;
    private double height;

    public Person(int age, String name, double height){
        this.age = age;
        this.firstName = name;
        this.height = height;
    }

    public Person(int age, String firstName, String lastName){
        this.age = age;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return "Person{" + "firstName=" + firstName + ", lastName=" + lastName + ", age=" + age + '}';
    }
}
