package br.cesul.expensetracker.model;

import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Expense {

    private ObjectId oid;
    private String description;
    private double amount;
    private LocalDate date;

    public Expense(){}

    public Expense(String description, double amount, LocalDate date){
        if(amount < 0){
            throw new RuntimeException("Preço inválido");
        } else if (description.isBlank() || description.isEmpty()) {
            System.out.println("Descrição vázia");
            return;
        }
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public ObjectId getOid() {
        return oid;
    }

    public void setOid(ObjectId oid) {
        this.oid = oid;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description.isBlank() || description.isEmpty()) {
            this.description = description;
        }
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if(amount > 0){
            this.amount = amount;
        }
        else{
            System.out.println("Preço inválido");
        }
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
