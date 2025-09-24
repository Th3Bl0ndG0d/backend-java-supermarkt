/**
 * Klasse SuperMarket
 *
 * Deze klasse representeert een supermarkt die een vaste set aan producten bevat.
 * De supermarkt beschikt standaard over vier productsoorten: brood, fruit, kaas en toiletpapier.
 * Elk van deze producten wordt als attribuut in de klasse opgenomen.
 */
public class SuperMarket {
    // Attribuut voor het product brood
    private Product bread;

    // Attribuut voor het product fruit
    private Product fruit;

    // Attribuut voor het product kaas
    private Product cheese;

    // Attribuut voor het product toiletpapier
    private Product toiletPaper;

    /**
     * Constructor voor de klasse SuperMarket.
     * Hiermee wordt een supermarkt geïnitialiseerd met vier specifieke producten.
     *
     * @param bread        Het product brood
     * @param fruit        Het product fruit
     * @param cheese       Het product kaas
     * @param toiletPaper  Het product toiletpapier
     */
    public SuperMarket(Product bread, Product fruit, Product cheese, Product toiletPaper) {
        this.bread = bread;
        this.fruit = fruit;
        this.cheese = cheese;
        this.toiletPaper = toiletPaper;
    }

    public void buyItem(Product product, int amount) {
        if (amount <= product.getAmount()) {
            // Voorraad verminderen
            product.setAmount(product.getAmount() - amount);

            // Totale prijs berekenen
            double totalPrice = amount * product.getPrice();

            // Succesbericht weergeven
            System.out.println("You bought " + amount + " " + product.getName()
                    + " for " + totalPrice + " euro.");
        } else {
            // Foutmelding weergeven
            System.out.println("You cannot buy " + amount + " " + product.getName()
                    + ", we only have " + product.getAmount() + " in stock.");
        }
    }

    /**
     * Getter-methode voor brood.
     * @return Het product brood
     */
    public Product getBread() {
        return bread;
    }

    /**
     * Getter-methode voor fruit.
     * @return Het product fruit
     */
    public Product getFruit() {
        return fruit;
    }

    /**
     * Getter-methode voor kaas.
     * @return Het product kaas
     */
    public Product getCheese() {
        return cheese;
    }

    /**
     * Getter-methode voor toiletpapier.
     * @return Het product toiletpapier
     */
    public Product getToiletPaper() {
        return toiletPaper;
    }
}
