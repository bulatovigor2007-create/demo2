package Model;

public class Korzina {
    private int id;
    private String size;
    private int count;
    private String img;
    private String name;
    private int Itog;
    private String manufactur;
    private int price;
    public Korzina(int id,String size,int count,String img,String name,int Itog,String manufactur,int price){
        this.id = id;
        this.size = size;
        this.count = count;
        this.img = img;
        this.name = name;
        this.Itog = Itog;
        this.manufactur = manufactur;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public String getManufactur() {
        return manufactur;
    }

    public int getItog() {
        return Itog;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getImg() {
        return img;
    }

    public String getSize() {
        return size;
    }

    public int getCount() {
        return count;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSize(String size) {
        this.size = size;
    }
}
