import model.Product;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");


        Product p1 = new Product("Glaxy-S7" , BigDecimal.valueOf(3), BigDecimal.valueOf(5700) );
        System.out.println("Etat de stock :");
        System.out.println("-----------------------------------");
        System.out.println("Designation" + "\s\s\s" + "QTE" + "\s\s\s" +"prix" + "\s\s\s\s" + "totale");
        System.out.println("-----------------------------------");
        System.out.println(p1);
        System.out.println("entre une designation ");
        Scanner  scannerDes = new Scanner(System.in);
        String designation  = scannerDes.nextLine();

        System.out.println("entre la Qte");
        Scanner  scannerQte = new Scanner(System.in);
        BigDecimal qte  = scannerQte.nextBigDecimal();


        System.out.println("entre la prix");
        Scanner  scannerprix = new Scanner(System.in);
        BigDecimal prix  = scannerprix.nextBigDecimal();


        Product p2 = new Product(designation , qte,prix);

        System.out.println(p2);





    }
}