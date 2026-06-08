package application;

import entities.ImportedProduct;
import entities.Product;
import entities.UsedProduct;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> products = new ArrayList<>();

        System.out.print("Enter the number of products: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++){
            System.out.println("Product #" + i + " data:");
            System.out.print("Common, used or imported (c/u/i)? ");
            char ch = sc.next().charAt(0);
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Price: ");
            double price = sc.nextDouble();
            switch (ch){
                case 'c':
                    products.add(new Product(name, price));
                    break;
                case 'u':
                    sc.nextLine();
                    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    System.out.print("Manufacture date (DD/MM/YYYY): ");
                    LocalDate manufactureDate = LocalDate.parse(sc.nextLine(), fmt);
                    products.add(new UsedProduct(name, price, manufactureDate));
                    break;
                case 'i':
                    sc.nextLine();
                    System.out.print("Custom fee: ");
                    double customFee = sc.nextDouble();
                    products.add(new ImportedProduct(name, price,customFee));
                    break;
                default:
                    System.out.println("Error try again");
                    break;
            }

        }

        System.out.println();
        System.out.println("PRICE TAGS: ");

        for (Product p : products){
            System.out.println(p.priceTag());
        }




        sc.close();
    }


}
