package tugas2;

class BangunDatar {
    protected double alas;
    protected double tinggi;

    BangunDatar(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class Segitiga extends BangunDatar {

    Segitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}


public class Main {
    public static void main(String[] args) {

        Segitiga segitiga = new Segitiga(10, 5);
        
        System.out.println("Luas Segitiga = " + segitiga.hitungLuas());
    }
}
