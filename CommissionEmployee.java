/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employee;

/**
 *
 * @author hp
 */
public class CommissionEmployee extends Empioyee implements Displayable{
    double Gross_Sales ;
    double Commission_Rate ;

    public CommissionEmployee() {
    }

    public CommissionEmployee(double Gross_Sales, double Commission_Rate, String name, int SSN, String adress ) {
        super(name, SSN, adress);
        this.Gross_Sales = Gross_Sales;
        this.Commission_Rate = Commission_Rate;
    }

    public void setGross_Sales(double Gross_Sales) {
        this.Gross_Sales = Gross_Sales;
    }

    public void setCommission_Rate(double Commission_Rate) {
        this.Commission_Rate = Commission_Rate;
    }

    @Override
    public String toString() {
        return "CommissionEmployee{" + "Gross_Sales=" + Gross_Sales + ", Commission_Rate=" + Commission_Rate + '}';
    }

    
    
    @Override
    public double Earning() {
        return Gross_Sales * Commission_Rate ;
    }

    @Override
    public void DisplayAllDetails() {
        System.out.print(super.toString());
        System.out.print(toString());
    }

    @Override
    public void DisplayEarning() {
        System.out.println(Earning());
    }
    
    
}
