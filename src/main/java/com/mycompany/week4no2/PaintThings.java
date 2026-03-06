/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4no2;

/**
 *
 * @author firon
 */
import java.text.DecimalFormat;
public class PaintThings
{
    public static void main(String[] args)
    {
        final double COVERAGE = 350;

        Paint paint = new Paint(COVERAGE);

        Shape deck = new Rectangle(20, 35);
        Shape bigBall = new Sphere(15);
        Shape tank = new Cylinder(10, 30);

        double deckAmt;
        double ballAmt;
        double tankAmt;

        deckAmt = paint.amount(deck);
        ballAmt = paint.amount(bigBall);
        tankAmt = paint.amount(tank);

        System.out.println("Paint needed for deck: " + deckAmt);
        System.out.println("Paint needed for bigBall: " + ballAmt);
        System.out.println("Paint needed for tank: " + tankAmt);
    }
}