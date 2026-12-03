/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package wellbeinghealthapp.mind;


/**
 *
 * @author stowe
 */

//I took inspiration throughout the project from the lecturer's notes and activities: https://moodle2026.ncirl.ie/course/view.php?id=372
//I took inspiration from my previous activities

import wellbeinghealthapp.WellbeingHealth;

public class Journal extends WellbeingHealth{
    private String entry;

    public Journal() {
        entry = "";
    }
    
    

    public Journal(String entry, String name, String date, int age) {
        super(name, date, age);
        this.entry = entry;
    }

    public String getEntry() {
        return entry;
    }

    public void setEntry(String entry) {
        this.entry = entry;
    }
    
    //Theo: Formats the journal entry with its date and name
    @Override
    public String toString() {
        return "Journal (" + date + "): \n" + entry + "\nSigned, " + name;
    }
}
