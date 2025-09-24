/**
 * Klasse Customer
 *
 * Deze klasse representeert een klant die producten kan kopen in een supermarkt.
 * Een klant heeft een naam en kan zich verbinden met een specifieke supermarkt.
 */
public class Customer {
    // Attribuut voor de naam van de klant
    private String name;

    // Attribuut voor de supermarkt waarin de klant boodschappen doet
    private SuperMarket superMarket;

    /**
     * Constructor voor de klasse Customer.
     * De klant krijgt een naam toegewezen bij het aanmaken van het object.
     *
     * @param name De naam van de klant
     */
    public Customer(String name) {
        this.name = name;
    }

    /**
     * Methode goToSuperMarket
     *
     * Deze methode koppelt de klant aan een specifieke supermarkt.
     * Door deze methode aan te roepen, kan de klant voortaan boodschappen
     * doen in de opgegeven supermarkt.
     *
     * @param superMarket De supermarkt waar de klant boodschappen gaat doen
     */
    public void goToSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }

    /**
     * Getter-methode voor de naam van de klant.
     * @return De naam van de klant
     */
    public String getName() {
        return name;
    }
    /**
     * Methode buyItem
     *
     * Deze methode ontvangt een productnaam en een hoeveelheid.
     * Met behulp van een reeks if/else-if statements wordt bepaald
     * welk product in de supermarkt moet worden aangesproken.
     *
     * @param productName De naam van het product (bijv. "bread", "fruit")
     * @param amount      Het aantal dat gekocht moet worden
     */
    public void buyItem(String productName, int amount) {
        if (productName.equalsIgnoreCase("bread")) {
            superMarket.buyBread(amount);
        } else if (productName.equalsIgnoreCase("fruit")) {
            superMarket.buyFruit(amount);
        } else if (productName.equalsIgnoreCase("cheese")) {
            superMarket.buyCheese(amount);
        } else if (productName.equalsIgnoreCase("toiletPaper")) {
            superMarket.buyToiletPaper(amount);
        } else {
            System.out.println("Product '" + productName + "' is not available in this supermarket.");
        }
    }
    /**
     * Getter-methode voor de supermarkt.
     * @return De supermarkt waarin de klant boodschappen doet
     */
    public SuperMarket getSuperMarket() {
        return superMarket;
    }
}
