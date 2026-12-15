package Model;

public class Order {
    private int number ;
    private String FIO;
    private String date;
    private int userId;
    public Order(int number,String FIO,String date,int userId){
        this.number = number;
        this.FIO = FIO;
        this.date = date;
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    public int getNumber() {
        return number;
    }


    public String getDate() {
        return date;
    }

    public String getFIO() {
        return FIO;
    }
}
