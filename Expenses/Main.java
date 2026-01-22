package Expenses;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    List<Expense> li=new ArrayList<>();
    public void addExpenses(Expense e){
        if(e.getDescription()!=null){
            li.add(e);
        }
    }

    public String deleteExpenses(Expense ee){
       Iterator<Expense> it = li.iterator();
    while(it.hasNext()){
        Expense e = it.next();
        if(e.getDescription().equals(ee.getDescription()) && e.getAmount() == ee.getAmount()){
            it.remove();
            return "Expense found and deleted";
        }
    }
    return "Expense not found";
    }

    public void expenseByDate(LocalDate date){
        int ans=0;
        for(Expense e:li){
            if(e.getDate().isEqual(date)){
                ans+=e.amount;
            }
        }
        System.out.println("Expense on this "+date+"  is :"+ans);
    }

    public void expenseByCategory(){
        int food=0,trans=0,shop=0,ent=0,util=0,others=0;
        for(Expense e:li){
            if(e.category==Categories.Entertainement){
                ent+=e.amount;
            }else if(e.category==Categories.Food){
                food+=e.amount;
            }else if(e.category==Categories.Shopping){
                shop+=e.amount;
            }else if(e.category==Categories.Transportation){
                trans+=e.amount;
            }else if(e.category==Categories.Utitlities){
                util+=e.amount;
            }else if(e.category==Categories.Others){
                others+=e.amount;
            }
        }
        System.out.println("Entertainement :"+ent);
        System.out.println("Food :"+food);
        System.out.println("Shopping :"+shop);
        System.out.println("Transportation :"+trans);
        System.out.println("Utitlities :"+util);
        System.out.println("Others :"+others);
    }

    public static void main(String[] args) {
        Main m=new Main();
        m.addExpenses(new Expense(-20, Categories.Entertainement, "Movies", LocalDate.of(2025, 10, 28)));
        m.addExpenses(new Expense(200, Categories.Food, "Food", LocalDate.of(2025, 11, 28)));
        m.addExpenses(new Expense(1000, Categories.Utitlities, "Utils", LocalDate.of(2025, 10, 28)));
        m.addExpenses(new Expense(2000, Categories.Others, "Others", LocalDate.of(2026, 10, 28)));
        System.out.println("--------------------------");
        m.expenseByCategory();
        System.out.println("--------------------------");
        String x=m.deleteExpenses(new Expense(200, Categories.Food, "Food", LocalDate.of(2025, 11, 28)));

        System.out.println(x);
        m.expenseByCategory();
        System.out.println("--------------------------");
        m.expenseByDate(LocalDate.of(2025, 11, 28));
        System.out.println("--------------------------");

    }
}
