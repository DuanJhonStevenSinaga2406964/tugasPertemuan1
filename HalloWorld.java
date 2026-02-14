/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.latihanpendahuluankelaskom4a;

import java.util.Scanner;
/**
 *
 * @author Dell
 */
public class HalloWorld {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        
        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();
        
        System.out.println("Hallo World " + nama + " dengan NIM " + nim + " Saya Senang Belajar Java");
    }
}
