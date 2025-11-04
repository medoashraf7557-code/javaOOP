/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employee;

/**
 *
 * @author hp
 */
public class SalariedEmployee extends Empioyee implements Displayable{
    
    double Salary;
    double Bouns;
    double Deduction ;

    public SalariedEmployee() {
    }

    public SalariedEmployee(double Salary, double Bouns, double Deduction, String name, int SSN, String adress) {
        super(name, SSN, adress);
        this.Salary = Salary;
        this.Bouns = Bouns;
        this.Deduction = Deduction;
    }

        
    
    public double getSalary() {
        return Salary;
    }

    public void setSalary(double Salary) {
        this.Salary = Salary;
    }

    public double getBouns() {
        return Bouns;
    }

    public void setBouns(double Bouns) {
        this.Bouns = Bouns;
    }

    public double getDeduction() {
        return Deduction;
    }

    public void setDeduction(double Deduction) {
        this.Deduction = Deduction;
    }

    @Override
    public String toString() {
        return "SalariedEmployee{" + "Salary=" + Salary + ", Bouns=" + Bouns + ", Deduction=" + Deduction + '}';
    }
    
    

    @Override
    public double Earning() {
        return (Salary + Bouns) - Deduction;
    }

    @Override
    public void DisplayAllDetails() {
        System.out.println(super.toString());
        System.out.println(toString());
    }

    @Override
    public void DisplayEarning() {
       System.out.println(Earning());
    }
    
    
    
}    

