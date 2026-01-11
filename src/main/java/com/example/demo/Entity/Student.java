package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rollno")

    private int rollno;
    private String name;
    private int marks;

    @Column(name = "result")
    private String Result;

    public Student() {

    }

    public Student(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }

    public String getResult() {
        return Result;
    }

    public void setResult(String result) {
        Result = result;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
    @Embeddable
    public static class Address {
        private String city;
        private String state;

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }
    }

    @Embedded
    private Address address;

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL )
    @JsonManagedReference
    private List<Laptop> laptops;

    public List<Laptop> getLaptops()
    {
        return laptops;
    }
    public void setLaptops(List<Laptop> laptops)
    {
        this.laptops = laptops;
    }

    public void addLaptop(Laptop laptop)
    {
        laptops.add(laptop);
        laptop.setStudent(this);
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollno=" + rollno +
                ", name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}