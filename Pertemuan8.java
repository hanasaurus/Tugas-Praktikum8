
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pertemuan8;
import Models.Book;
import java.util.Scanner;

/**
 *
 * @author Hanna
 */
public class Pertemuan8 {
    public static void main(String[] args) {
        Book[] koleksi = new Book[5];
        koleksi[0] = new Book ("Harry Potter", "J.K. Rowling", 2001, false);
        koleksi[1] = new Book ("Bumi", "Tere Liye", 2006, false);
        koleksi[2] = new Book ("Hujan", "Tere Liye", 2007, false);
        koleksi[3] = new Book ("Twilight", "Orang Barat", 2001, false);
        koleksi[4] = new Book ("After", "Orang Barat", 2019, false);
                
        Scanner input = new Scanner (System.in);
        
        int pilihan;
        
        do {
            System.out.println("\n===== SISTEM PERPUSTAKAAN =====");
            System.out.println("1. Lihat semua Book");
            System.out.println("2. Cari Book berdasarkan judul");
            System.out.println("3. Pinjam Book");
            System.out.println("4. Kembalikan Book");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n--- Daftar Book ---");
                    // Lakukan perulangan untuk tampilkan info buku disini
                    for (Book b : koleksi) {
                        b.getDetailBook();
                    }
                    break;

                case 2:
                    System.out.print("Masukkan judul Book yang dicari: ");
                    String cari = input.nextLine();
                    boolean ditemukan = false;
                    // Lakukan logika untuk mencari buku disini
                    for (Book b : koleksi) {
                       if(b.judul.equalsIgnoreCase (cari)) {
                           System.out.println("Buku ditemukan");
                           b.getDetailBook();
                           ditemukan = true;
                           break;
                       };
                       
                   }
                   if (!ditemukan){
                           System.out.println("Buku tidak ditemukan");
                   }

		    break;

                case 3:
                    System.out.print("Masukkan judul Book yang ingin dipinjam: ");
                    String pinjam = input.nextLine();
                    boolean ada = false;
                    // Lakukan logika untuk meminjam buku disini
                    for (Book b : koleksi) {
                        if (b.judul.equalsIgnoreCase(pinjam)) {
                            ada = true;
                            if (!b.isBooked) {
                                b.isBooked = true;
                                System.out.println("Buku berhasil dipinjam.");
                            } else {
                                System.out.println("Maaf, buku sedang tidak tersedia.");
                            }
                            break;
                        }
                    }
                    if (!ada){
                           System.out.println("Buku tidak tersedia");
                    }        
                    break;
                    
                case 4:
                    System.out.print("Masukkan judul Book yang dikembalikan: ");
                    String kembali = input.nextLine();
                    boolean ditemukanKembali = false;
                    // Silakan masukan logika untuk mengembalikan buku disini
                    for (Book b : koleksi) {
                        if (b.judul.equalsIgnoreCase(kembali)) {
                            ditemukanKembali = true;
                            if (b.isBooked) {
                                b.isBooked = false;
                                System.out.println("Buku berhasil dikembalikan.");
                            } else {
                                System.out.println("Buku ini tidak sedang dipinjam.");
                            }
                            break;
                        }
                    }
                    if (!ditemukanKembali) {
                        System.out.println("Buku tidak ditemukan.");
                    }
                    break;

                case 0:
                    System.out.println("Keluar dari sistem...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);
    }
}

