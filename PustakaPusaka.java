import java.util.Scanner;

public class PustakaPusaka {

    static Scanner input = new Scanner(System.in);

    static String usernameAdmin = "";
    static String passwordAdmin = "";
    static String usernameMember = "";
    static String passwordMember = "";

    static boolean statusAkunAdmin = false;
    static boolean statusAkunMember = false;

    static int[] idBuku = new int[100];
    static String[] judulBuku = new String[100];
    static String[] penulisBuku = new String[100];
    static int[] statusBuku = new int[100];

    static int jumlahBuku = 0;
    static int idBerikutnya = 1;

    static String[] bukuRiwayat = new String[200];
    static String[] aktivitas = new String[200];

    static int jumlahRiwayat = 0;

    static void isiBukuAwal() {

        idBuku[0] = 1;
        judulBuku[0] = "Laskar Pelangi";
        penulisBuku[0] = "Andrea Hirata";
        statusBuku[0] = 0;

        idBuku[1] = 2;
        judulBuku[1] = "Sang Pemimpi";
        penulisBuku[1] = "Andrea Hirata";
        statusBuku[1] = 0;

        idBuku[2] = 3;
        judulBuku[2] = "Bumi";
        penulisBuku[2] = "Tere Liye";
        statusBuku[2] = 0;

        idBuku[3] = 4;
        judulBuku[3] = "Hujan";
        penulisBuku[3] = "Tere Liye";
        statusBuku[3] = 0;

        idBuku[4] = 5;
        judulBuku[4] = "Negeri 5 Menara";
        penulisBuku[4] = "Ahmad Fuadi";
        statusBuku[4] = 0;

        idBuku[5] = 6;
        judulBuku[5] = "5 cm";
        penulisBuku[5] = "Donny Dhirgantoro";
        statusBuku[5] = 0;

        idBuku[6] = 7;
        judulBuku[6] = "Perahu Kertas";
        penulisBuku[6] = "Dee Lestari";
        statusBuku[6] = 0;

        idBuku[7] = 8;
        judulBuku[7] = "Dilan 1990";
        penulisBuku[7] = "Pidi Baiq";
        statusBuku[7] = 0;

        idBuku[8] = 9;
        judulBuku[8] = "Atomic Habits";
        penulisBuku[8] = "James Clear";
        statusBuku[8] = 0;

        idBuku[9] = 10;
        judulBuku[9] = "The Little Prince";
        penulisBuku[9] = "Antoine de Saint-Exupery";
        statusBuku[9] = 0;

        jumlahBuku = 10;
        idBerikutnya = 11;
    }

    static int cariBuku(int id) {

        for (int i = 0; i < jumlahBuku; i++) {

            if (idBuku[i] == id) {
                return i;
            }
        }

        return -1;
    }

    static void tampilkanBuku() {

        System.out.println("\n===== DAFTAR BUKU =====");

        if (jumlahBuku == 0) {

            System.out.println("Belum ada buku.");

        } else {

            for (int i = 0; i < jumlahBuku; i++) {

                System.out.println("-------------------------");
                System.out.println("ID      : " + idBuku[i]);
                System.out.println("Judul   : " + judulBuku[i]);
                System.out.println("Penulis : " + penulisBuku[i]);

                if (statusBuku[i] == 0) {
                    System.out.println("Status  : Tersedia");
                } else {
                    System.out.println("Status  : Dipinjam");
                }
            }
        }
    }

    static void tambahBuku() {

        if (jumlahBuku < 100) {

            System.out.println("\n===== TAMBAH BUKU =====");

            idBuku[jumlahBuku] = idBerikutnya;

            System.out.print("Judul buku   : ");
            judulBuku[jumlahBuku] = input.nextLine();

            System.out.print("Nama penulis : ");
            penulisBuku[jumlahBuku] = input.nextLine();

            statusBuku[jumlahBuku] = 0;

            jumlahBuku++;
            idBerikutnya++;

            System.out.println("Buku berhasil ditambahkan!");

        } else {

            System.out.println("Kapasitas buku sudah penuh!");
        }
    }

    static void ubahBuku() {

        tampilkanBuku();

        if (jumlahBuku > 0) {

            System.out.print("\nMasukkan ID buku: ");
            int id = input.nextInt();
            input.nextLine();

            int posisi = cariBuku(id);

            if (posisi != -1) {

                System.out.print("Judul baru   : ");
                judulBuku[posisi] = input.nextLine();

                System.out.print("Penulis baru : ");
                penulisBuku[posisi] = input.nextLine();

                System.out.println("Data buku berhasil diubah!");

            } else {

                System.out.println("Buku tidak ditemukan!");
            }
        }
    }

    static void hapusBuku() {

        tampilkanBuku();

        if (jumlahBuku > 0) {

            System.out.print("\nMasukkan ID buku: ");
            int id = input.nextInt();
            input.nextLine();

            int posisi = cariBuku(id);

            if (posisi != -1) {

                if (statusBuku[posisi] == 0) {

                    for (int i = posisi; i < jumlahBuku - 1; i++) {

                        idBuku[i] = idBuku[i + 1];
                        judulBuku[i] = judulBuku[i + 1];
                        penulisBuku[i] = penulisBuku[i + 1];
                        statusBuku[i] = statusBuku[i + 1];
                    }

                    jumlahBuku--;

                    System.out.println("Buku berhasil dihapus!");

                } else {

                    System.out.println(
                        "Buku sedang dipinjam dan tidak bisa dihapus!"
                    );
                }

            } else {

                System.out.println("Buku tidak ditemukan!");
            }
        }
    }

    static void catatRiwayat(String judul, String kegiatan) {

        if (jumlahRiwayat < 200) {

            bukuRiwayat[jumlahRiwayat] = judul;
            aktivitas[jumlahRiwayat] = kegiatan;

            jumlahRiwayat++;

        } else {

            System.out.println("Kapasitas riwayat penuh!");
        }
    }

    static void tampilkanRiwayat() {

        System.out.println("\n===== RIWAYAT AKTIVITAS =====");

        if (jumlahRiwayat == 0) {

            System.out.println("Belum ada riwayat.");

        } else {

            for (int i = 0; i < jumlahRiwayat; i++) {

                System.out.println("-------------------------");
                System.out.println("Buku      : " + bukuRiwayat[i]);
                System.out.println("Aktivitas : " + aktivitas[i]);
            }
        }
    }

    static void pinjamBuku() {

        tampilkanBuku();

        if (jumlahBuku > 0) {

            System.out.print("\nMasukkan ID buku yang ingin dipinjam: ");
            int id = input.nextInt();
            input.nextLine();

            int posisi = cariBuku(id);

            if (posisi != -1) {

                if (statusBuku[posisi] == 0) {

                    statusBuku[posisi] = 1;

                    catatRiwayat(
                        judulBuku[posisi],
                        "Peminjaman"
                    );

                    System.out.println("Buku berhasil dipinjam!");

                } else {

                    System.out.println("Buku sedang dipinjam!");
                }

            } else {

                System.out.println("Buku tidak ditemukan!");
            }
        }
    }

    static void kembalikanBuku() {

        tampilkanBuku();

        if (jumlahBuku > 0) {

            System.out.print("\nMasukkan ID buku yang dikembalikan: ");
            int id = input.nextInt();
            input.nextLine();

            int posisi = cariBuku(id);

            if (posisi != -1) {

                if (statusBuku[posisi] == 1) {

                    statusBuku[posisi] = 0;

                    catatRiwayat(
                        judulBuku[posisi],
                        "Pengembalian"
                    );

                    System.out.println("Buku berhasil dikembalikan!");

                } else {

                    System.out.println("Buku belum dipinjam!");
                }

            } else {

                System.out.println("Buku tidak ditemukan!");
            }
        }
    }

    static void daftarAdmin() {

        if (statusAkunAdmin == false) {

            System.out.println("\n===== DAFTAR AKUN ADMIN =====");

            System.out.print("Username: ");
            usernameAdmin = input.nextLine();

            System.out.print("Password: ");
            passwordAdmin = input.nextLine();

            statusAkunAdmin = true;

            System.out.println("Pendaftaran Admin berhasil!");

        } else {

            System.out.println("Akun Admin sudah terdaftar!");
        }
    }

    static boolean loginAdmin() {

        if (statusAkunAdmin == false) {

            System.out.println("Akun Admin belum terdaftar!");
            return false;
        }

        System.out.println("\n===== LOGIN ADMIN =====");

        System.out.print("Username: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        String password = input.nextLine();

        if (username.equals(usernameAdmin)
                && password.equals(passwordAdmin)) {

            System.out.println("Login berhasil!");
            return true;

        } else {

            System.out.println("Username atau password salah!");
            return false;
        }
    }

    static void daftarMember() {

        if (statusAkunMember == false) {

            System.out.println("\n===== DAFTAR AKUN MEMBER =====");

            System.out.print("Username: ");
            usernameMember = input.nextLine();

            System.out.print("Password: ");
            passwordMember = input.nextLine();

            statusAkunMember = true;

            System.out.println("Pendaftaran Member berhasil!");

        } else {

            System.out.println("Akun Member sudah terdaftar!");
        }
    }

    static boolean loginMember() {

        if (statusAkunMember == false) {

            System.out.println("Akun Member belum terdaftar!");
            return false;
        }

        System.out.println("\n===== LOGIN MEMBER =====");

        System.out.print("Username: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        String password = input.nextLine();

        if (username.equals(usernameMember)
                && password.equals(passwordMember)) {

            System.out.println("Login berhasil!");
            return true;

        } else {

            System.out.println("Username atau password salah!");
            return false;
        }
    }

    static void menuAdmin() {

        boolean adminJalan = true;

        while (adminJalan == true) {

            System.out.println("\n===== MENU ADMIN =====");
            System.out.println("1. Tampilkan Buku");
            System.out.println("2. Tambah Buku");
            System.out.println("3. Ubah Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Riwayat");
            System.out.println("6. Logout");

            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {

                tampilkanBuku();

            } else if (pilihan == 2) {

                tambahBuku();

            } else if (pilihan == 3) {

                ubahBuku();

            } else if (pilihan == 4) {

                hapusBuku();

            } else if (pilihan == 5) {

                tampilkanRiwayat();

            } else if (pilihan == 6) {

                adminJalan = false;
                System.out.println("Admin berhasil logout!");

            } else {

                System.out.println("Pilihan tidak valid!");
            }
        }
    }

    static void menuMember() {

        boolean memberJalan = true;

        while (memberJalan == true) {

            System.out.println("\n===== MENU MEMBER =====");
            System.out.println("1. Tampilkan Buku");
            System.out.println("2. Pinjam Buku");
            System.out.println("3. Kembalikan Buku");
            System.out.println("4. Riwayat");
            System.out.println("5. Logout");

            System.out.print("Pilih menu: ");
            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {

                tampilkanBuku();

            } else if (pilihan == 2) {

                pinjamBuku();

            } else if (pilihan == 3) {

                kembalikanBuku();

            } else if (pilihan == 4) {

                tampilkanRiwayat();

            } else if (pilihan == 5) {

                memberJalan = false;
                System.out.println("Member berhasil logout!");

            } else {

                System.out.println("Pilihan tidak valid!");
            }
        }
    }

    public static void main(String[] args) {

        // Memasukkan 10 buku saat program dimulai
        isiBukuAwal();

        boolean programJalan = true;

        while (programJalan == true) {

            System.out.println("\n===== PUSTAKA PUSAKA =====");
            System.out.println("1. Admin");
            System.out.println("2. Member");
            System.out.println("3. Keluar");

            System.out.print("Pilih peran: ");
            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                // MENU ADMIN
                case 1: {

                    boolean pilihanAdminJalan = true;

                    while (pilihanAdminJalan == true) {

                        System.out.println("\n===== PILIHAN ADMIN =====");
                        System.out.println("1. Daftar Akun");
                        System.out.println("2. Login");
                        System.out.println("3. Kembali");

                        System.out.print("Pilih: ");
                        int pilihAdmin = input.nextInt();
                        input.nextLine();

                        if (pilihAdmin == 1) {

                            daftarAdmin();

                        } else if (pilihAdmin == 2) {

                            if (loginAdmin() == true) {

                                menuAdmin();

                                pilihanAdminJalan = false;
                            }

                        } else if (pilihAdmin == 3) {

                            pilihanAdminJalan = false;

                        } else {

                            System.out.println("Pilihan tidak valid!");
                        }
                    }

                    break;
                }

                case 2: {

                    boolean pilihanMemberJalan = true;

                    while (pilihanMemberJalan == true) {

                        System.out.println("\n===== PILIHAN MEMBER =====");
                        System.out.println("1. Daftar Akun");
                        System.out.println("2. Login");
                        System.out.println("3. Kembali");

                        System.out.print("Pilih: ");
                        int pilihMember = input.nextInt();
                        input.nextLine();

                        if (pilihMember == 1) {

                            daftarMember();

                        } else if (pilihMember == 2) {

                            if (loginMember() == true) {

                                menuMember();

                                pilihanMemberJalan = false;
                            }

                        } else if (pilihMember == 3) {

                            pilihanMemberJalan = false;

                        } else {

                            System.out.println("Pilihan tidak valid!");
                        }
                    }

                    break;
                }

                case 3:

                    programJalan = false;

                    System.out.println(
                        "Terima kasih telah menggunakan PUSTAKA PUSAKA!"
                    );

                    break;

                default:

                    System.out.println("Pilihan tidak valid!");
            }
        }

        input.close();
    }
}