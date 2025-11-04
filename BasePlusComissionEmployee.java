/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employee;

/**
 *
 * @author hp
 */
public class BasePlusComissionEmployee extends CommissionEmployee{
    
    
    private double base;

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }
    @Override
    public double Earning ()
    {
        return base + super.Earning();
    }

    @Override
    public String toString() {
        return "BasePlusComissionEmployee{" + "base=" + base + '}';
    }

    
    @Override
    public void DisplayEarning() {
       System.out.println(Earning());
    }

    @Override
    public void DisplayAllDetails() {
        super.DisplayAllDetails();
        System.out.println(toString());
    }
    
    

}
