package Expenses;

import java.time.LocalDate;

class Expense {
    int amount;
    Categories category;
    String description;
    LocalDate date;

    public Expense(int amount, Categories categories, String description, LocalDate date) {
        String s = con(amount, categories, description, date);
        System.out.println(s);
        if (s.equals("Expense is saved int the list")) {
            this.amount = amount;
            this.category = categories;
            this.description = description;
            this.date = date;
        }
    }

    public int getAmount() {
        return amount;
    }

    public Categories getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String con(int amount, Categories categories, String description, LocalDate date) {
        if (amount < 0) {
            return " amount should be greater than 0";
        } else if (date.isAfter(LocalDate.now())) {
            return "date should not be future";
        }
        return "Expense is saved int the list";
    }
}
