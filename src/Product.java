public class Product {
    // Attribuut voor de naam van het product (bijv. "bread", "fruit")
    private String name;

    // Attribuut voor de prijs van het product in euro’s
    private double price;

    // Attribuut voor de hoeveelheid van het product die op voorraad is
    private int amount;

    /**
     * Constructor voor Product.
     * Hiermee worden naam, prijs en voorraadhoeveelheid van een product vastgelegd.
     *
     * @param name   De naam van het product
     * @param price  De prijs van het product
     * @param amount De voorraadhoeveelheid van het product
     */
    public Product(String name, double price, int amount) {
        this.name = name;
        this.price = price;
        this.amount = amount;
    }

    /**
     * Getter-methode voor de naam van het product.
     * @return De productnaam
     */
    public String getName() {
        return name;
    }

    /**
     * Getter-methode voor de prijs van het product.
     * @return De productprijs in euro’s
     */
    public double getPrice() {
        return price;
    }

    /**
     * Getter-methode voor de voorraadhoeveelheid van het product.
     * @return Het aantal producten dat beschikbaar is
     */
    public int getAmount() {
        return amount;
    }

    /**
     * Setter-methode om de voorraadhoeveelheid van het product aan te passen.
     * @param amount De nieuwe voorraadhoeveelheid
     */
    public void setAmount(int amount) {
        this.amount = amount;
    }
}
