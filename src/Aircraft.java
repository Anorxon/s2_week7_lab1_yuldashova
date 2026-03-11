public class Aircraft {
    private String name;
    private String model;
    private int year;

    public Aircraft(String name, String model, int year) {
        this.name = name;
        this.model = model;
        this.year = year;
    }

    public Aircraft() {
        this("Default Aircraft", "Model", 2020);
    }

    public String getName() { return name; }
    public String getModel() { return model; }
    public int getYear() { return year; }
}
