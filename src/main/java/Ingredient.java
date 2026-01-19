public class Ingredient {
    private Integer id;
    private String name;
    private Double price;
    private CategoryEnum category;

    private Double requiredQuantity;
    private String unit;

    public Ingredient() {}

    public Ingredient(Integer id, String name, Double price, CategoryEnum category,
                      Double requiredQuantity, String unit) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.requiredQuantity = requiredQuantity;
        this.unit = unit;
    }

    public Ingredient(String name, Double price, CategoryEnum category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public double calculateCost() {
        if (requiredQuantity == null) {
            throw new IllegalStateException("Quantité requise non définie pour l'ingrédient : " + name);
        }
        return price * requiredQuantity;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public Double getPrice() { return price; }
    public CategoryEnum getCategory() { return category; }
    public Double getRequiredQuantity() { return requiredQuantity; }
    public void setRequiredQuantity(Double qty) { this.requiredQuantity = qty; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    @Override
    public String toString() {
        String qty = (requiredQuantity != null && unit != null)
                ? String.format("x %.2f %s", requiredQuantity, unit)
                : "";
        return String.format("%s %s (%.0f Ar)", name, qty, price);
    }
}

