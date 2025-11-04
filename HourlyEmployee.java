/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employee;

/**
 *
 * @author hp
 */
public class HourlyEmployee extends Empioyee implements Displayable{
    
    private double Hour_Rate ;
    private double No_Of_Hour;

    public HourlyEmployee() {
    }

    public HourlyEmployee(double Hour_Rate, double No_Of_Hour, String name, int SSN, String adress) {
        super(name, SSN, adress);
        this.Hour_Rate = Hour_Rate;
        this.No_Of_Hour = No_Of_Hour;
    }

    public double getHour_Rate() {
        return Hour_Rate;
    }

    public void setHour_Rate(double Hour_Rate) {
        this.Hour_Rate = Hour_Rate;
    }

    public double getNo_Of_Hour() {
        return No_Of_Hour;
    }

    public void setNo_Of_Hour(double No_Of_Hour) {
        this.No_Of_Hour = No_Of_Hour;
    }

    @Override
    public String toString() {
        return "HourlyEmployee{" + "Hour_Rate=" + Hour_Rate + ", No_Of_Hour=" + No_Of_Hour + '}';
    }
    
    

    @Override
    public double Earning() {
        return No_Of_Hour * Hour_Rate ;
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
