package com.youtube.crudyoutube.model;

import androidx.annotation.NonNull;

public class DataModel {
    private String name;
    private int age;
    private int personId;

    public DataModel() {
    }

    public DataModel(int personId, String name, int age) {
        this.personId = personId;
        this.name = name;
        this.age = age;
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

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    @NonNull
    @Override
    public String toString() {
        return "DataModel{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", personId=" + personId +
                '}';
    }
}
