package ir.ac.kntu;

public class Address {
    private String title;
    private String city;
    private String description;
    private String state;

    public void addAddress(String title, String city, String state, String des) {
        this.title = title;
        this.city = city;
        this.state = state;
        this.description = des;
        User.addAddress(this);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
