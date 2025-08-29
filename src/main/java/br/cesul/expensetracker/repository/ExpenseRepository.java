package br.cesul.expensetracker.repository;

import br.cesul.expensetracker.config.MongoConfig;
import br.cesul.expensetracker.model.Expense;
import com.mongodb.client.MongoCollection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Sorts.ascending;
import static com.mongodb.client.model.Sorts.descending;

public class ExpenseRepository {

    private final MongoCollection<Expense> col = MongoConfig.db.getCollection("expense-tracker", Expense.class);

    public void insert(Expense e){
        col.insertOne(e);
    }

    public void delete(Expense e){
        col.deleteOne(eq("_id",e.getOid()));
    }

    public ObservableList<Expense> findAll(){
        var list = FXCollections.<Expense>observableArrayList();
        col.find().sort(descending("date")).forEach(list::add);
        return list;
    }

}
