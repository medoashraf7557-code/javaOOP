/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employee;

import java.util.ArrayList;

/**
 *
 * @author hp
 */
public class Department {
    
    private String dname;
    
    private int dno;
    
    ArrayList <Empioyee> emplist ;

    public Department() {
    }

    public Department(String dname, int dno) {
        this.dname = dname;
        this.dno = dno;
        emplist = new ArrayList<>();
    }
    
    

    public int getDno() {
        return dno;
    }

    public void setDno(int dno) {
        this.dno = dno;
    }


    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public void Add_Employee(Empioyee Employee){
        emplist.add(Employee);
    
    }
     public void Remove_Employee(int Index){
        emplist.remove(Index);
    
    }
     
     public int GetEmployeeCount(){
     return emplist.size();
     
     }
     
     public void PrintBasicData(){
     
         for (int i = 0; i < emplist.size(); i++) 
         {
             System.out.println(emplist.get(i).getSSN() + " " + emplist.get(i).getName()+" " + emplist.get(i).getAdress());
         }
     }
     
     
     public void PrintAllDetails(){
         for (int i = 0; i < emplist.size(); i++) 
         {
             if (emplist.get(i) instanceof SalariedEmployee salariedEmployee) 
             salariedEmployee.DisplayAllDetails();
             else if (emplist.get(i) instanceof HourlyEmployee hourlyEmployee) 
             hourlyEmployee.DisplayAllDetails();
             else if (emplist.get(i) instanceof CommissionEmployee) 
             ((CommissionEmployee) emplist.get(i)).DisplayAllDetails();
         }
     
     }
     
     
    
}
