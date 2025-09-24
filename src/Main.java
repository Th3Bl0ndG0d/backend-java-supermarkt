import java.util.Scanner;

/**
 * Klasse Main
 * Deze klasse bevat de main-methode waarin het programma wordt gestart.
 * Hier worden producten, de supermarkt en een klant aangemaakt.
 * Via de Scanner kan de gebruiker aangeven welk product gekocht moet worden
 * en in welke hoeveelheid.
 */
public class Main {
    public static void main(String[] args) {
        // Producten initialiseren
        Product bread = new Product("bread", 2.5, 10);
        Product fruit = new Product("fruit", 1.2, 20);
        Product cheese = new Product("cheese", 3.8, 5);
        Product toiletPaper = new Product("toiletPaper", 4.5, 8);

        // Supermarkt aanmaken met producten
        SuperMarket superMarket = new SuperMarket(bread, fruit, cheese, toiletPaper);
//        //BonusCheck
//        SuperMarket superMarket = new SuperMarket(null, null, null, null);

        // Klant aanmaken
        Customer customer = new Customer("Eva");

        // Klant gaat naar de supermarkt
        customer.goToSuperMarket(superMarket);

        // Scanner voor gebruikersinvoer
        Scanner scanner = new Scanner(System.in);

        // Gebruiker vragen om productnaam
        System.out.print("Which product do you want to buy? (bread, fruit, cheese, toiletPaper): ");
        String productName = scanner.nextLine();

        // Gebruiker vragen om hoeveelheid
        System.out.print("How many do you want to buy? ");
        int amount = scanner.nextInt();

        // Klant probeert het product te kopen
        customer.buyItem(productName, amount);

        // Scanner sluiten
        scanner.close();
    }
}
