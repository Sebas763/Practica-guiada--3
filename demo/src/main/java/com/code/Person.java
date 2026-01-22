package com.code;

public class Person {
    private final int id;
    private String name;
    private int age;
    private boolean isStudent;

    public Person(){
        this.id = 0;
    }

    public Person(int id, String name, int age, boolean isStudent){
        this.id = id;
        this.name = name;
        this.age = age;
        this.isStudent = isStudent;
    }

    public int getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public boolean isStudent(){
        return isStudent;
    }

    public void setIsStudent(boolean isStudent){
        this.isStudent = isStudent;
    }

    public String toString(){
        return "Nombre de la persona: " + name + ", Edad de la persona: " + age + ", Esta estudiando actualmente?: " + isStudent;
    }
    
}
