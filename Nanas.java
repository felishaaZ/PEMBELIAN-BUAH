/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buah;

/**
 *
 * @author msi 14
 */
public class Nanas extends Buah{
    public double diskon;
    
    public void tampilData(){
        super.tampilData();
        System.out.println("Diskon = "+diskon);
        System.out.println("-------------------------");
    }
}
