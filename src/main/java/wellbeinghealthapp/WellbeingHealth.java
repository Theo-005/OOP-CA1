/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wellbeinghealthapp;

/**
 *
 * @author stowe
 */

//I, Theo Stowe, took inspiration throughout the project from the lecturer's notes and activities: https://moodle2026.ncirl.ie/course/view.php?id=372
//I, Theo Stowe, took inspiration from my previous activities

//Theo: Implements Serializable so subclass objects can be saved to and loaded from
import java.io.Serializable;

public class WellbeingHealth implements Serializable{
    protected String name, date;
    protected int age;
    protected int id;

    //Theo: Default constructor
    public WellbeingHealth() {
    }

    //Theo: Overloaded constructor to initialise common user details
    public WellbeingHealth(String name, String date, int age) {
        this.name = name;
        this.date = date;
        this.age = age;
    }

    //Theo: Getters and setters for user details and entry ID
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
}
