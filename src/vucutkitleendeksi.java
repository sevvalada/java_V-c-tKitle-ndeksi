import java.util.Scanner;
public class vucutkitleendeksi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double boy,kilo,indeks;
        System.out.println("Lütfen Boyunuzu Metre Cinsinden Giriniz:");
        boy = input.nextDouble();
        System.out.println("Lütfen Kilonuzu Giriniz:" );
        kilo = input.nextDouble();
        indeks = kilo/(boy*boy);
        System.out.println("Kitle İndeksiniz:"+indeks);
    }
}
