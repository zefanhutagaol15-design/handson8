public class MethodOverridingPractice {
    public static void main(String[] args) {

        System.out.println("=== BASIC METHOD OVERRIDING ===");

        // Latihan 1
        Mahasiswa m1 = new Mahasiswa("221342", "darren", "Informatika", 3.75);
        System.out.println(m1);

        // Latihan 2
        Mahasiswa m2 = new Mahasiswa("249092", "elpang", "Informatika", 3.75);
        System.out.println("m1.equals(m2): " + m1.equals(m2));
        System.out.println("m1 == m2: " + (m1 == m2));


        System.out.println("\n=== OVERRIDING WITH SUPER ===");

        // Latihan 3
        Dosen d1 = new Dosen("198901001", "Dr. limbong", "Informatika",
                "PBO", 10);
        d1.displayInfo();

        // Latihan 4: chain overriding
        DosenProfessor dp = new DosenProfessor("197601234", "Prof. france",
                "Informatika", "AI", 17, "Guru Besar");
        dp.displayInfo();


        System.out.println("\n=== COVARIANT RETURN TYPES ===");

        Dosen dClone = d1.clone(); // Return type lebih spesifik dari Pegawai->Dosen
        System.out.println("Clone berhasil: " + dClone);
        System.out.println("original != clone: " + (d1 != dClone));
        System.out.println("original.equals(clone): " + d1.equals(dClone));


        System.out.println("\n=== OVERRIDING RULES ===");

        System.out.println("Widening access modifier: ALLOWED");
        System.out.println("Narrowing access modifier: COMPILE ERROR");
        System.out.println("Same return type: VALID");
        System.out.println("Covariant return type: VALID");
        System.out.println("Unrelated return type: COMPILE ERROR");
        System.out.println("Cannot override final method: COMPILE ERROR");
    }
}


// ============================ CLASS PARENT ============================
class Pegawai {
    protected String id;
    protected String nama;
    protected String jurusan;

    public Pegawai(String id, String nama, String jurusan) {
        System.out.println("Pegawai constructor called");
        this.id = id;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    public void displayInfo() {
        System.out.println("=== Info Pegawai ===");
        System.out.println("ID: " + id);
        System.out.println("Nama: " + nama);
        System.out.println("Jurusan: " + jurusan);
    }

    public Pegawai clone() {
        return new Pegawai(this.id, this.nama, this.jurusan);
    }

    public final void methodFinal() {
        System.out.println("Final method cannot be overridden!");
    }
}


// ============================ SUBCLASS MOBILE: Mahasiswa ============================
class Mahasiswa extends Pegawai {
    private String nim;
    private double ipk;

    public Mahasiswa(String nim, String nama, String jurusan, double ipk) {
        super(nim, nama, jurusan);
        this.nim = nim;
        this.ipk = ipk;
    }

    @Override
    public String toString() {
        return "Mahasiswa{nim='" + nim + "', nama='" + nama +
                "', jurusan='" + jurusan + "', ipk=" + ipk + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Mahasiswa)) return false;
        Mahasiswa other = (Mahasiswa) obj;
        return this.nim.equals(other.nim);
    }
}


// =============================== SUBCLASS: DOSEN ===============================
class Dosen extends Pegawai {
    protected String mataKuliah;
    protected int pengalamanMengajar;

    public Dosen(String nip, String nama, String jurusan,
                 String mataKuliah, int pengalamanMengajar) {
        super(nip, nama, jurusan);
        System.out.println("Dosen constructor called");
        this.mataKuliah = mataKuliah;
        this.pengalamanMengajar = pengalamanMengajar;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mata Kuliah: " + mataKuliah);
        System.out.println("Pengalaman: " + pengalamanMengajar + " tahun");
    }

    @Override
    public Dosen clone() { //  Return type lebih spesifik → Covariant
        return new Dosen(this.id, this.nama, this.jurusan,
                this.mataKuliah, this.pengalamanMengajar);
    }
}


// ========================== MULTILEVEL SUBCLASS ==========================
class DosenProfessor extends Dosen {
    private String gelar;

    public DosenProfessor(String nip, String nama, String jurusan,
                          String mataKuliah, int pengalamanMengajar,
                          String gelar) {
        super(nip, nama, jurusan, mataKuliah, pengalamanMengajar);
        System.out.println("DosenProfessor constructor called");
        this.gelar = gelar;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Gelar: " + gelar);
    }
}
