/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employee;

/**
 *
 * @author hp
 */
public abstract class Empioyee {
    String name ;
    int SSN ;
    String adress;

    public Empioyee() {
    }

    public Empioyee(String name, int SSN, String adress) {
        this.name = name;
        this.SSN = SSN;
        this.adress = adress;
        
    }

    public int getSSN() {
        return SSN;
    }

    public void setSSN(int SSN) {
        this.SSN = SSN;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Empioyee{" + "name=" + name + ", SSN=" + SSN + ", adress=" + adress + '}';
    }

    
    public abstract double Earning();
    
}
