
package e.commerceapplication;


public class product {
    private String name;
    private String color;
    private String category;
    private int stock;
    private double weight; 
    private String description;

    public product(String name, String color, String category, int stock, double weight, String description) {
        this.name = name;
        this.color = color;
        this.category = category;
        this.stock = stock;
        this.weight = weight;
        this.description = description;
    }

    public void decreaseStock(int quantity){
        if(quantity <= this.stock){
         this.stock -= quantity;
        }
        else{
         System.out.println("there isn'nt enough stock");
        }
        System.out.println("there is "+ this.stock+ " left");
    }
    
    

   
    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public String getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }

    
    public void setName(String name) {
        this.name = name;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
