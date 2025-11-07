import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class KasirSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // List untuk menyimpan data barang yang dibeli
        List<String> namaBarang = new ArrayList<>();
        List<Integer> hargaBarang = new ArrayList<>();
        List<Integer> jumlahBarang = new ArrayList<>();
        List<String> studioBarang = new ArrayList<>();

        double total = 0;
        boolean lanjut = true;

        System.out.println("=== SELAMAT DATANG DI BIOSKOP RIZKY XXI ===");

        // Metode pemesanan default: Di Rumah Makan
        String metode = "Bioskop";
        String namaPelanggan = "";

        while (lanjut) {
            // Menu pilihan barang
            System.out.println("\nPilih Film Yang Ingin Ditonton:");
            System.out.println("1. Venom: The Last Dance");
            System.out.println("2. Inside Out 2");
            System.out.println("3. DeadPool & Wolverine");
            System.out.println("4. Moana 2");
            System.out.print("Masukkan pilihan (1-4): ");
            int pilihan = input.nextInt();

            String nama = "";
            int harga = 0;
            String studio = "";

            // Switch-case untuk menentukan barang berdasarkan pilihan
            switch (pilihan) {
                case 1:
                    nama = "Venom: The Last Dance";
                    harga = 25000;
                    studio = "Studio 1";
                    break;
                case 2:
                    nama = "Inside Out 2";
                    harga = 25000;
                    studio = "Studio 2";
                    break;
                case 3:
                    nama = "DeadPool & Wolverine";
                    harga = 25000;
                    studio = "Studio 3";
                    break;
                case 4:
                    nama = "Moana 2";
                    harga = 25000;
                    studio = "Studio 4";
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
                    continue; // Kembali ke awal loop jika pilihan salah
            }

            System.out.print("Masukkan jumlah tiket: ");
            int jumlah = input.nextInt();

            // Tambahkan ke list
            namaBarang.add(nama);
            hargaBarang.add(harga);
            jumlahBarang.add(jumlah);
            studioBarang.add(studio);

            // Hitung subtotal dan tambahkan ke total keseluruhan
            double subtotal = harga * jumlah;
            total += subtotal;

            System.out.println("Tiket ditambahkan: " + nama + " (" + studio + ") x " + jumlah + " = Rp " + subtotal);

            // Opsi untuk belanja lagi
            System.out.print("Tambah Tiket lagi? (y/n): ");
            char lagi = input.next().charAt(0);
            if (lagi != 'y' && lagi != 'Y') {     
                lanjut = false;
            }
        }

        // Minta nama pelanggan setelah pemesanan selesai
        System.out.print("Masukkan nama pelanggan: ");
        input.nextLine(); // Consume newline left by nextInt() or next()
        namaPelanggan = input.nextLine();

        // Hitung diskon berdasarkan total keseluruhan
        double diskon = 0;
        if (total >= 100000) {
            diskon = 0.10; // 10%
        } else if (total >= 50000) {
            diskon = 0.05; // 5%
        }
        double totalBayar = total - (total * diskon);

        // Fitur pembayaran: cash, e-wallet, atau bank
        System.out.println("Pilih metode pembayaran:");
        System.out.println("1. Cash");
        System.out.println("2. E-Wallet");
        System.out.println("3. Bank");
        System.out.print("Masukkan pilihan (1-3): ");
        int pilihanMetode = input.nextInt();

        String metodeBayar = "";
        boolean pembayaranBerhasil = false;

        switch (pilihanMetode) {
            case 1:
                // Pembayaran cash
                metodeBayar = "Cash";
                System.out.print("Masukkan uang pembayaran: ");
                int bayar = input.nextInt();
                double kembalian = bayar - totalBayar;
                if (kembalian < 0) {
                    System.out.println("Uang tidak cukup. Pembayaran gagal.");
                } else {
                    // Tampilkan struk setelah pembayaran berhasil
                    tampilkanStruk(namaBarang, hargaBarang, jumlahBarang, studioBarang, total, diskon, totalBayar, metode, metodeBayar, kembalian, 0, "", namaPelanggan);
                    pembayaranBerhasil = true;
                }
                break;
            case 2:
                // Pembayaran E-Wallet
                metodeBayar = "E-Wallet";
                pembayaranBerhasil = prosesPembayaranEwallet(input, totalBayar, namaBarang, hargaBarang, jumlahBarang, studioBarang, total, diskon, metode, metodeBayar, namaPelanggan);
                break;
            case 3:
                // Pembayaran Bank
                metodeBayar = "Bank";
                pembayaranBerhasil = prosesPembayaranBank(input, totalBayar, namaBarang, hargaBarang, jumlahBarang, studioBarang, total, diskon, metode, metodeBayar, namaPelanggan);
                break;
            default:
                System.out.println("Pilihan metode pembayaran tidak valid. Pembayaran gagal.");
        }

        input.close();
    }

    // Metode untuk proses pembayaran E-Wallet
    public static boolean prosesPembayaranEwallet(Scanner input, double totalBayar, List<String> namaBarang, List<Integer> hargaBarang, List<Integer> jumlahBarang, List<String> studioBarang, double total, double diskon, String metode, String metodeBayar, String namaPelanggan) {
        boolean pembayaranBerhasil = false;
        while (!pembayaranBerhasil) {
            System.out.println("Pilih E-Wallet:");
            System.out.println("1. Dana");
            System.out.println("2. Gopay");
            System.out.println("3. Shopeepay");
            System.out.print("Masukkan pilihan (1-3): ");
            int pilihanEwallet = input.nextInt();

            String ewallet = "";
            String nomorValid = "";
            double saldo = 0;

            switch (pilihanEwallet) {
                case 1:
                    ewallet = "Dana";
                    nomorValid = "111"; // Hardcode nomor untuk simulasi
                    saldo = 50000; // Saldo awal simulasi
                    break;
                case 2:
                    ewallet = "Gopay";
                    nomorValid = "222";
                    saldo = 100000;
                    break;
                case 3:
                    ewallet = "Shopeepay";
                    nomorValid = "333";
                    saldo = 150000;
                    break;
                default:
                    System.out.println("Pilihan E-Wallet tidak valid. Coba lagi.");
                    continue;
            }

            // Lanjut ke pembayaran
            System.out.print("Masukkan nomor " + ewallet + " untuk pembayaran: ");
            String nomorInput = input.next();

            if (nomorInput.equals(nomorValid)) {
                if (saldo >= totalBayar) {
                    saldo -= totalBayar;
                    // Tampilkan struk setelah pembayaran berhasil
                    tampilkanStruk(namaBarang, hargaBarang, jumlahBarang, studioBarang, total, diskon, totalBayar, metode, metodeBayar + " (" + ewallet + ")", 0, saldo, ewallet, namaPelanggan);
                    pembayaranBerhasil = true;
                } else {
                    System.out.println("Saldo " + ewallet + " tidak cukup (Saldo: Rp " + saldo + ").");
                    System.out.print("Pilih opsi: 1. Gunakan cash, 2. Pilih E-Wallet lain: ");
                    int opsi = input.nextInt();
                    if (opsi == 1) {
                        // Beralih ke pembayaran cash
                        System.out.print("Masukkan uang pembayaran: ");
                        int bayar = input.nextInt();
                        double kembalian = bayar - totalBayar;
                        if (kembalian < 0) {
                            System.out.println("Uang tidak cukup. Pembayaran gagal.");
                        } else {
                            // Tampilkan struk setelah pembayaran berhasil
                            tampilkanStruk(namaBarang, hargaBarang, jumlahBarang, studioBarang, total, diskon, totalBayar, metode, "Cash", kembalian, 0, "", namaPelanggan);
                            pembayaranBerhasil = true;
                        }
                    } else if (opsi == 2) {
                        // Kembali ke pemilihan E-Wallet
                        continue;
                    } else {
                        System.out.println("Opsi tidak valid. Kembali ke pemilihan E-Wallet.");
                    }
                }
            } else {
                System.out.println("Nomor " + ewallet + " tidak valid. Coba lagi.");
            }
        }
        return pembayaranBerhasil;
    }

    // Metode untuk proses pembayaran Bank
    public static boolean prosesPembayaranBank(Scanner input, double totalBayar, List<String> namaBarang, List<Integer> hargaBarang, List<Integer> jumlahBarang, List<String> studioBarang, double total, double diskon, String metode, String metodeBayar, String namaPelanggan) {
        boolean pembayaranBerhasil = false;
        while (!pembayaranBerhasil) {
            System.out.println("Pilih Bank:");
            System.out.println("1. BCA");
            System.out.println("2. BNI");
            System.out.println("3. BRI");
            System.out.print("Masukkan pilihan (1-3): ");
            int pilihanBank = input.nextInt();

            String bank = "";
            String nomorValid = "";
            double saldo = 0;

            switch (pilihanBank) {
                case 1:
                    bank = "BCA";
                    nomorValid = "444"; // Hardcode nomor untuk simulasi
                    saldo = 200000; // Saldo awal simulasi
                    break;
                case 2:
                    bank = "BNI";
                    nomorValid = "555";
                    saldo = 250000;
                    break;
                case 3:
                    bank = "BRI";
                    nomorValid = "666";
                    saldo = 300000;
                    break;
                default:
                    System.out.println("Pilihan Bank tidak valid. Coba lagi.");
                    continue;
            }

            // Lanjut ke pembayaran
            System.out.print("Masukkan nomor rekening " + bank + " untuk pembayaran: ");
            String nomorInput = input.next();

            if (nomorInput.equals(nomorValid)) {
                if (saldo >= totalBayar) {
                    saldo -= totalBayar;
                    // Tampilkan struk setelah pembayaran berhasil
                    tampilkanStruk(namaBarang, hargaBarang, jumlahBarang, studioBarang, total, diskon, totalBayar, metode, metodeBayar + " (" + bank + ")", 0, saldo, bank, namaPelanggan);
                    pembayaranBerhasil = true;
                } else {
                    System.out.println("Saldo rekening " + bank + " tidak cukup (Saldo: Rp " + saldo + ").");
                    System.out.print("Pilih opsi: 1. Gunakan cash, 2. Pilih Bank lain: ");
                    int opsi = input.nextInt();
                    if (opsi == 1) {
                        // Beralih ke pembayaran cash
                        System.out.print("Masukkan uang pembayaran: ");
                        int bayar = input.nextInt();
                        double kembalian = bayar - totalBayar;
                        if (kembalian < 0) {
                            System.out.println("Uang tidak cukup. Pembayaran gagal.");
                        } else {
                            // Tampilkan struk setelah pembayaran berhasil
                            tampilkanStruk(namaBarang, hargaBarang, jumlahBarang, studioBarang, total, diskon, totalBayar, metode, "Cash", kembalian, 0, "", namaPelanggan);
                            pembayaranBerhasil = true;
                        }
                    } else if (opsi == 2) {
                        // Kembali ke pemilihan Bank
                        continue;
                    } else {
                        System.out.println("Opsi tidak valid. Kembali ke pemilihan Bank.");
                    }
                }
            } else {
                System.out.println("Nomor rekening " + bank + " tidak valid. Coba lagi.");
            }
        }
        return pembayaranBerhasil;
    }

    // Metode untuk menampilkan struk dengan format seperti kertas
    public static void tampilkanStruk(List<String> namaBarang, List<Integer> hargaBarang, List<Integer> jumlahBarang, List<String> studioBarang, double total, double diskon, double totalBayar, String metode, String metodeBayar, double kembalian, double saldoTersisa, String bank, String namaPelanggan) {
        // Generate nomor struk dan tanggal
        Random rand = new Random();
        int nomorStruk = rand.nextInt(100000) + 10000; // Nomor struk 5 digit
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String tanggal = now.format(formatter);

        System.out.println("=======================================");
        System.out.println("           BIOSKOP RIZKY               ");
        System.out.println("=======================================");
        System.out.println("No. Struk: " + nomorStruk);
        System.out.println("Tanggal  : " + tanggal);
        if (!namaPelanggan.isEmpty()) {
            System.out.println("Nama Pemesan    : " + namaPelanggan);
        }
        System.out.println("Metode Pemesanan: " + metode);
        System.out.println("---------------------------------------");
        for (int i = 0; i < namaBarang.size(); i++) {
            int subTotalItem = hargaBarang.get(i) * jumlahBarang.get(i);
            System.out.printf("%-15s (%s) Rp %5d x %d = Rp %6d%n", namaBarang.get(i), studioBarang.get(i), hargaBarang.get(i), jumlahBarang.get(i), subTotalItem);
        }
        System.out.println("---------------------------------------");
        System.out.printf("Total Belanja: Rp %10.0f%n", total);
        System.out.printf("Diskon       : %10.1f%%%n", diskon * 100);
        System.out.printf("Total Bayar  : Rp %10.0f%n", totalBayar);
        System.out.println("---------------------------------------");
        if (metodeBayar.startsWith("Cash")) {
            System.out.printf("Kembalian    : Rp %10.0f%n", kembalian);
        } else {
            System.out.println("Metode Bayar : " + metodeBayar);
            System.out.printf("Saldo Tersisa: Rp %10.0f%n", saldoTersisa);
        }
        System.out.println("=======================================");
        System.out.println("     Terima Kasih Selamat Menonton!    ");
        System.out.println("=======================================");
    }
}
