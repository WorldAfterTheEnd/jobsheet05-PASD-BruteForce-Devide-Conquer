package minggu5;
import java.util.Scanner;

public class faktorialMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int nilai = sc.nextInt();
        faktorial fk = new faktorial();
        System.out.println("Faktorial dari " + nilai + " dengan Brute Force: " + fk.faktorialBF(nilai));
        System.out.println("Faktorial dari " + nilai + " dengan Divide and Conquer: " + fk.faktorialDC(nilai));
    }    
}
