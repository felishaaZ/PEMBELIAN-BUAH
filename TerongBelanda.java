/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buah;

/**
 *
 * @author msi 14
 */
public class TerongBelanda extends Buah{
    public double diskon;
    
    
    public void tampilData(){
        super.tampilData();
        System.out.println("Jumlah Diskon = "+diskon);
        System.out.println("-------------------------");
    }
}
