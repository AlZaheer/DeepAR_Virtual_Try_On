package ai.deepar.deepar_example;

public class Product {
    String name;
    String description;
    int imageResourceId; // ID of the image in drawable folder

    public Product(String name, String description, int imageResourceId) {
        this.name = name;
        this.description = description;
        this.imageResourceId = imageResourceId;
    }
}