package id.ac.polban.app;

import id.ac.polban.model.Karyawan;
import id.ac.polban.service.ManajemenKaryawan;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ManajemenKaryawan manajemen = new ManajemenKaryawan();
        int pilihan;

        do {
            System.out.println("\n=== Sistem Manajemen Karyawan ===");
            System.out.println("1. Tambah Karyawan");
            System.out.println("2. Tampilkan Semua Karyawan");
            System.out.println("3. Ubah Jabatan Karyawan");
            System.out.println("4. Tampilkan Karyawan Berdasarkan Jabatan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            while (!input.hasNextInt()) {
                System.out.print("⚠️ Masukkan angka yang valid: ");
                input.next();
            }
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    String nama;
                    do {
                        System.out.print("Nama: ");
                        nama = input.nextLine().trim();
                        if (nama.isEmpty()) {
                            System.out.println("Nama tidak boleh kosong.");
                        }
                    } while (nama.isEmpty());

                    int umur;
                    do {
                        System.out.print("Umur: ");
                        while (!input.hasNextInt()) {
                            System.out.print("Masukkan angka yang valid: ");
                            input.next();
                        }
                        umur = input.nextInt();
                        input.nextLine();
                        if (umur <= 0) {
                            System.out.println("Umur harus lebih dari 0.");
                        }
                    } while (umur <= 0);

                    String posisi;
                    do {
                        System.out.print("Posisi: ");
                        posisi = input.nextLine().trim();
                        if (posisi.isEmpty()) {
                            System.out.println("Posisi tidak boleh kosong.");
                        }
                    } while (posisi.isEmpty());

                    Karyawan karyawanBaru = new Karyawan(nama, umur, posisi);
                    manajemen.tambahKaryawan(karyawanBaru);
                    System.out.println("Karyawan berhasil ditambahkan.");
                    break;

                case 2:
                    manajemen.tampilkanSemuaKaryawan();
                    break;

                case 3:
                    System.out.print("Masukkan nama karyawan yang ingin diubah: ");
                    String namaUbah = input.nextLine().trim();
                    if (namaUbah.isEmpty()) {
                        System.out.println("Nama tidak boleh kosong.");
                        break;
                    }

                    System.out.print("Jabatan baru: ");
                    String jabatanBaru = input.nextLine().trim();
                    if (jabatanBaru.isEmpty()) {
                        System.out.println("Jabatan tidak boleh kosong.");
                        break;
                    }

                    manajemen.ubahJabatan(namaUbah, jabatanBaru);
                    break;

                case 4:
                    System.out.print("Masukkan jabatan yang ingin dicari: ");
                    String jabatanCari = input.nextLine().trim();
                    if (jabatanCari.isEmpty()) {
                        System.out.println("Jabatan tidak boleh kosong.");
                        break;
                    }
                    manajemen.tampilkanKaryawanByJabatan(jabatanCari);
                    break;

                case 0:
                    System.out.println("Keluar dari program. Sampai jumpa!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }
}