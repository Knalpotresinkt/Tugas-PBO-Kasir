/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kasirsederhana;

/**
 *
 * @author Randiak
 */

import java.util.Scanner;
import java.text.DecimalFormat;

public class KasirSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Format angka dengan pemisah ribuan (default koma)
        DecimalFormat df = new DecimalFormat("#,###");

        String namaBarang = "";
        long harga = 0L, jumlah = 0L, total = 0L, bayar = 0L;
        long totalSemua = 0L;
        double diskon = 0.0;
        double totalBayar = 0.0;

        System.out.println("=== Program Kasir Sederhana ===");

        char lanjut = 0;
        int nomorBarang;

        do {
            System.out.println("\n=== Menu Barang ===");
            System.out.println("1. Indomie Goreng    - Rp 3.500");
            System.out.println("2. Beat Karbu        - Rp 7.500.000");
            System.out.println("3. Rem RPD           - Rp 2.000.000");
            System.out.println("4. Beras 5Kg         - Rp 75.000");
            System.out.println("5. Iphone 17 Pro 2TB - Rp 43.999.000");
            System.out.print("Pilih nomor barang (1-5): ");
            nomorBarang = input.nextInt();

            switch (nomorBarang) {
                case 1:
                    namaBarang = "Indomie Goreng";
                    harga = 3500L;
                    break;
                case 2:
                    namaBarang = "Beat Karbu";
                    harga = 7500000L;
                    break;
                case 3:
                    namaBarang = "Rem RPD";
                    harga = 2000000;
                    break;
                case 4:
                    namaBarang = "Beras 5Kg";
                    harga = 75000L;
                    break;
                case 5:
                    namaBarang = "Iphone 17 Pro 2TB";
                    harga = 43999000L; // 47 juta
                    break;
                default:
                    System.out.println("Nomor barang tidak valid!");
                    continue;
            }

            System.out.print("Masukkan jumlah barang: ");
            jumlah = input.nextLong();

            total = harga * jumlah;
            totalSemua += total;

            // tampilkan total per item dengan format ribuan
            System.out.println(namaBarang + " x" + jumlah + " = Rp " + df.format(total));

            System.out.print("\nApakah ingin menambah barang lagi? (y/n): ");
            lanjut = input.next().charAt(0);
        } while (lanjut == 'y' || lanjut == 'Y');

        // Hitung diskon berdasarkan totalSemua
        if (totalSemua >= 200_000) {
            diskon = 0.15;
        } else if (totalSemua >= 100_000) {
            diskon = 0.10;
        } else if (totalSemua >= 50_000) {
            diskon = 0.05;
        } else {
            diskon = 0.0;
        }

        totalBayar = totalSemua - (totalSemua * diskon);

        System.out.println("\n=== Struk Pembayaran ===");
        System.out.println("Total Belanja  : Rp " + df.format(totalSemua));
        System.out.println("Diskon         : " + (diskon * 100) + "%");
        // totalBayar adalah double, tapi kita format sebagai long jika utuh (pembulatan)
        System.out.println("Total Bayar    : Rp " + df.format(Math.round(totalBayar)));
        System.out.println("===============================");

        System.out.print("Masukkan uang pembayaran: ");
        bayar = input.nextLong();

        long kembalian = bayar - Math.round(totalBayar);
        if (kembalian < 0) {
            System.out.println("Uang tidak cukup! Silakan bayar minimal Rp " + df.format(Math.round(totalBayar)));
        } else {
            System.out.println("Kembalian      : Rp " + df.format(kembalian));
            System.out.println("=== Terima Kasih Telah Berbelanja! ===");
        }

        input.close();
    }
}

