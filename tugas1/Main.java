package tugas1;

class Hewan {
    String jenis;

    Hewan(String jenis) {
        this.jenis = jenis;
    }

    void tampilkan() {
        System.out.println("- " + jenis);
    }
}

class HewanBerkakiDua extends Hewan {
    HewanBerkakiDua(String jenis) {
        super(jenis);
    }
}

class HewanBerkakiTiga extends Hewan {
    HewanBerkakiTiga(String jenis) {
        super(jenis);
    }
}

class HewanBerkakiEmpat extends Hewan {
    HewanBerkakiEmpat(String jenis) {
        super(jenis);
    }
}

class HewanBerkakiEnam extends Hewan {
    HewanBerkakiEnam(String jenis) {
        super(jenis);
    }
}

class HewanBerkakiDelapan extends Hewan {
    HewanBerkakiDelapan(String jenis) {
        super(jenis);
    }
}


public class Main {
    public static void main(String[] args) {

        System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki enam");
        System.out.println("- hewan berkaki delapan\n");

        System.out.println("Contoh hewan:");

        HewanBerkakiDua h1 = new HewanBerkakiDua("kanguru");
        HewanBerkakiDua h2 = new HewanBerkakiDua("ayam");
        h1.tampilkan();
        h2.tampilkan();

        HewanBerkakiEmpat h4 = new HewanBerkakiEmpat("kucing");
        HewanBerkakiEmpat h5 = new HewanBerkakiEmpat("anjing");
        h4.tampilkan();
        h5.tampilkan();

        HewanBerkakiEnam h6 = new HewanBerkakiEnam("capung");
        HewanBerkakiEnam h7 = new HewanBerkakiEnam("lebah");
        h6.tampilkan();
        h7.tampilkan();

        HewanBerkakiDelapan h8 = new HewanBerkakiDelapan("laba-laba");
        h8.tampilkan();
    }
}
