package jobsheet9.Latihan;

import java.util.Scanner;

public class SuratDemo23 {
    public static void main(String[] args) {
        StackSurat23 stack = new StackSurat23(5);
        Scanner scan = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Terima Surat Izin");
            System.out.println("2. Proses Surat Izin");
            System.out.println("3. Lihat Surat Terakhir");
            System.out.println("4. Cari Surat");
            System.out.print("Pilih: ");
            pilih = scan.nextInt();
            scan.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("ID Surat: ");
                    String id = scan.nextLine();
                    System.out.print("Nama Mahasiswa: ");
                    String nama = scan.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = scan.nextLine();
                    System.out.print("Jenis Izin (S/I): ");
                    char jenis = scan.next().charAt(0);
                    System.out.print("Durasi (hari): ");
                    int durasi = scan.nextInt();
                    scan.nextLine();

                    Surat23 s = new Surat23(id, nama, kelas, jenis, durasi);
                    stack.push(s);
                    break;

                case 2:
                    Surat23 proses = stack.pop();
                    if (proses != null) {
                        System.out.println("Memproses surat:");
                        System.out.println(proses.namaMahasiswa + " (" + proses.jenisIzin + ")");
                    }
                    break;

                case 3:
                    Surat23 lihat = stack.peek();
                    if (lihat != null) {
                        System.out.println("Surat terakhir:");
                        System.out.println(lihat.namaMahasiswa);
                    }
                    break;

                case 4:
                    System.out.print("Masukkan nama yang dicari: ");
                    String cari = scan.nextLine();
                    stack.cari(cari);
                    break;

                default:
                    System.out.println("Pilihan tidak valid");
            }

        } while (pilih >= 1 && pilih <= 4);
    }
}