package TugasPraktikum10.LatihanArrayList;

/**
 *
 * @author Defry Ananta
 */

public class Mahasiswa {
    private String nim;
    private String nama;
    private String alamat;
    private String mataKuliah;
    private double nilaiAkhir;


    public Mahasiswa(String nim, String nama, String alamat, String mataKuliah, double nilaiAkhir) {
        this.nim = nim;
        this.nama = nama;
        this.alamat = alamat;
        this.mataKuliah = mataKuliah;
        this.nilaiAkhir = nilaiAkhir;
    }


    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public String getMataKuliah() { return mataKuliah; }
    public double getNilaiAkhir() { return nilaiAkhir; }


    public void setNim(String nim) { this.nim = nim; }
    public void setNama(String nama) { this.nama = nama; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public void setMataKuliah(String mataKuliah) { this.mataKuliah = mataKuliah; }
    public void setNilaiAkhir(double nilaiAkhir) { this.nilaiAkhir = nilaiAkhir; }
}