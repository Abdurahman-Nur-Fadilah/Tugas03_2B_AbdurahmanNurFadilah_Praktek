    package id.ac.polban.service;

    import id.ac.polban.model.Karyawan;
    import java.util.ArrayList;
    import java.util.List;

    public class ManajemenKaryawan {
        private List<Karyawan> daftarKaryawan;

        public ManajemenKaryawan() {
            daftarKaryawan = new ArrayList<>();
        }

        public void tambahKaryawan(Karyawan karyawan) {
            daftarKaryawan.add(karyawan);
        }

        public void tampilkanSemuaKaryawan() {
            if (daftarKaryawan.isEmpty()) {
                System.out.println("Belum ada karyawan yang terdaftar.");
                return;
            }

            System.out.println("Daftar Seluruh Karyawan:");
            for (Karyawan k : daftarKaryawan) {
                k.tampilkanInfo();
            }
        }

        public void ubahJabatan(String nama, String jabatanBaru) {
            boolean ditemukan = false;
            for (Karyawan k : daftarKaryawan) {
                if (k.getNama().equalsIgnoreCase(nama)) {
                    k.setPosisi(jabatanBaru);
                    System.out.println("Jabatan " + nama + " telah diubah menjadi " + jabatanBaru);
                    ditemukan = true;
                    break;
                }
            }
            if (!ditemukan) {
                System.out.println("Karyawan dengan nama '" + nama + "' tidak ditemukan.");
            }
        }

        public void tampilkanKaryawanByJabatan(String jabatan) {
            boolean ditemukan = false;
            System.out.println("Karyawan dengan jabatan: " + jabatan);
            for (Karyawan k : daftarKaryawan) {
                if (k.getPosisi().equalsIgnoreCase(jabatan)) {
                    k.tampilkanInfo();
                    ditemukan = true;
                }
            }
            if (!ditemukan) {
                System.out.println("Tidak ada karyawan dengan jabatan tersebut.");
            }
        }
    }