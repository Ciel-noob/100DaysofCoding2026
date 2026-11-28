import java.util.Scanner;

public class Day87 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] angka = new int[10];
        angka[0] = 10;
        angka[1] = 20;
        angka[2] = 30;
        angka[3] = 40;
        angka[4] = 50;
        int jumlah = 5;
        int pilihan;

        do {
            System.out.println("1. Tampilkan Data");
            System.out.println("2. Tambah Data");
            System.out.println("3. Ubah Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = in.nextInt();

            switch (pilihan) {

                case 1:
                    if (jumlah == 0) {
                        System.out.println("Data Kosong");
                    } else {
                        for (int i = 0; i < jumlah; i++) {
                            System.out.println(
                                "Indeks " + i + " = " + angka[i]
                            );
                        }
                    }
                    break;

                case 2:
                    if (jumlah < angka.length) {
                        System.out.print("Masukkan Angka: ");
                        angka[jumlah] = in.nextInt();
                        jumlah++;

                        System.out.println("Data Berhasil Ditambahkan!");
                    } else {
                        System.out.println("Array sudah penuh");
                    }
                    break;

                case 3:
                    System.out.print("Masukkan Indeks yang Ingin Diubah: ");
                    int indeksUbah = in.nextInt();

                    if (indeksUbah >= 0 && indeksUbah < jumlah) {
                        System.out.print("Masukkan Nilai Baru: ");
                        angka[indeksUbah] = in.nextInt();

                        System.out.println("Data Berhasil Diubah");
                    } else {
                        System.out.println("Indeks Tidak Tersedia!");
                    }
                    break;

                case 4:
                    System.out.print("Masukkan Indeks yang Ingin Dihapus: ");
                    int indeksHapus = in.nextInt();

                    if (indeksHapus >= 0 && indeksHapus < jumlah) {

                        for (int i = indeksHapus; i < jumlah - 1; i++) {
                            angka[i] = angka[i + 1];
                        }

                        jumlah--;

                        System.out.println("Data Berhasil Dihapus");
                    } else {
                        System.out.println("Indeks Tidak Valid");
                    }
                    break;

                case 5:
                    System.out.println("Keluar...");
                    break;

                default:
                    System.out.println("Pilihan tidak Valid");
            }

        } while (pilihan != 5);
    }
}