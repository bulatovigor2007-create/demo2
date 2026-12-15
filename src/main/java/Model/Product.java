package Model;

public class Product {
    private int id;
    private String product_name;
    private String manufacturer;
    private String description;
    private String composition;
    private int price;
    private String podcategory;
    private String category;
    private String img;
    private int quantity;
    public Product(int id,String product_name,String manufacturer,String description,
                   String composition,int price, String podcategory,String category, String img,int quantity){
        this.id = id;
        this.product_name = product_name;
        this.manufacturer = manufacturer;
        this.description = description;
        this.composition = composition;
        this.price = price;
        this.podcategory = podcategory;
        this.category = category;
        this.img = img;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String getComposition() {
        return composition;
    }

    public String getImg() {
        return img;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getDescription() {
        return description;
    }

    public String getPodcategory() {
        return podcategory;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setComposition(String composition) {
        this.composition = composition;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setPodcategory(String podcategory) {
        this.podcategory = podcategory;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

}
