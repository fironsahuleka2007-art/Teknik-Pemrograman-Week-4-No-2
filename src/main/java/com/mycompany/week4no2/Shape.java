/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4no2;

/**
 *
 * @author firon
 */
public abstract class Shape
{
    protected String namaBentuk;

    public Shape(String nama)
    {
        namaBentuk = nama;
    }

    public abstract double area();

    @Override
    public String toString()
    {
        return namaBentuk;
    }
}
