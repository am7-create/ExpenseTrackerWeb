package com.expensetracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String title;
    private double amount;
    private String category;
    private String date;
    private String note;

    // No-arg constructor required by JPA/Hibernate for entity instantiation
    public Expense() {
        // Default constructor
    }

    public int getId()             { return id; }
    public String getTitle()       { return title; }
    public double getAmount()      { return amount; }
    public String getCategory()    { return category; }
    public String getDate()        { return date; }
    public String getNote()        { return note; }

    public void setId(int id)                { this.id = id; }
    public void setTitle(String title)       { this.title = title; }
    public void setAmount(double amount)     { this.amount = amount; }
    public void setCategory(String category) { this.category = category; }
    public void setDate(String date)         { this.date = date; }
    public void setNote(String note)         { this.note = note; }
}