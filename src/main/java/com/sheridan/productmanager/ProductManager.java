/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.sheridan.productmanager;

/**
 *
 * @author dungl
 */
public class ProductManager {
    // This method calculates the discount amount based on a price and percentage.
    public double calculateDiscount(double price, double percentage) {
        return price * (percentage / 100.0);
    }
}
