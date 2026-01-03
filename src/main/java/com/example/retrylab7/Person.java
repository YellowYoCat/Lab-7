package com.example.retrylab7;

public class Person {
    private String  name;
    private int age;
    Eye eye;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Eye getEye() {
        return eye;
    }

    Person(String name, int age, Eye eye){
        this.name = name;
        this.age = age;
        this.eye = eye;
    }

    public String  toString(){
        return getName() + "\n" + getAge() + "\n" + getEye();
    }

}
