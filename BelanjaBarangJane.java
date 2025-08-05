import java.util.Scanner;

public class BelanjaBarangJane {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Nama Barang 1 : ");
        String nama1 = input.nextLine();

        System.out.println("Harga Barang 1 : ");
        Double harga1 = input.nextDouble();
        input.nextLine();

        System.out.println("Nama Barang 2 : ");
        String nama2 = input.nextLine();
        
        System.out.println("Harga Barang 2 : ");
        Double harga2 = input.nextDouble();

        System.out.println("_______________________");
        System.out.println("Barang yang dibeli : " + nama1 + " dan "+nama2);
        System.out.println("Harga : "+harga1+" dan "+harga2);
    }
}
