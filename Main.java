/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buah;

/**
 *
 * @author msi 14
 */
public class Main {
    public static void main (String [] args){
        Buah b = new Buah();
        b = new Pear();
        b = new TerongBelanda();
        b = new Nanas();
        
        System.out.println("PEMBELIAN BUAH");
        System.out.println("=========================");
        
        Pear p = new Pear();
        p.namaBuah = "Pear";
        p.rasa = "Manis";
        p.hargaSatuan = 7000;
        p.jumlahBeli = 4;
        p.diskon = 0.02;
        b = p;
        p.tampilData();
        
        Nanas n = new Nanas();
        n.namaBuah = "Nanas";
        n.rasa = "Asam";
        n.hargaSatuan = 10000;
        n.jumlahBeli= 6;
        n.diskon = 0.03;
        b = n;
        n.tampilData();
        
        TerongBelanda tb = new TerongBelanda();
        tb.namaBuah = "Terong Belanda";
        tb.rasa = "Pahit";
        tb.hargaSatuan = 12000;
        tb.jumlahBeli = 3;
        tb.diskon = 0.04;
        b = tb;
        tb.tampilData();
        
        Buah [] arrB = new Buah[4];
        arrB [0] = b;
        arrB [1] = p;
        arrB [2] = n;
        arrB [3] = tb;
        
        hitungDiskon(p);
        hitungDiskon(n);
        hitungDiskon(tb);
    }
    
    public static void hitungDiskon(Buah b) {
        if(b instanceof Pear) {
            Pear perr = (Pear) b;
            double totharga= perr.hargaSatuan * perr.jumlahBeli;
            double totdiskon = totharga * perr.diskon;
            double totbayar = totharga - totdiskon;
            System.out.println("Total Bayar Pear = "+totbayar);
        } else if(b instanceof Nanas) {
            Nanas nan = (Nanas) b;
            double totharga= nan.hargaSatuan * nan.jumlahBeli;
            double totdiskon = totharga * nan.diskon;
            double totbayar = totharga - totdiskon;
            System.out.println("Total Bayar Nanas = "+totbayar);
        } else if(b instanceof TerongBelanda) {
            TerongBelanda prog = (TerongBelanda) b;
            double totharga= prog.hargaSatuan * prog.jumlahBeli;
            double totdiskon = totharga * prog.diskon;
            double totbayar = totharga - totdiskon;
            System.out.println("Total Bayar Terong Belanda = "+totbayar);
        }
    }
}
