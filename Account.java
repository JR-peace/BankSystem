package day08Bank;

public class Account {
    private String id;
    private String name;
    private String idNum;
    private String time;
    private double money;
    private String phone;
    private String address;

    public Account(){};

    public Account(String id, String name, String idNum, String time, double money) {
        this.name = name;
        this.id = id;
        this.idNum = idNum;
        this.time = time;
        this.phone="";
        this.address="";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdNum() {
        return idNum;
    }

    public void setIdNum(String idNum) {
        this.idNum = idNum;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
