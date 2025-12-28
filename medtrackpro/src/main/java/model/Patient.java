package model;

public class Patient {

    private int id;
    private String name;
    private int heartRate;
    private double temperature;
    private int spo2;
    private String status;

    public Patient(int id, String name) {
        this.id = id;
        this.name = name;
        this.heartRate = 72;
        this.temperature = 36.8;
        this.spo2 = 98;
        this.status = "NORMAL";
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getName() { return name; }

    public int getHeartRate() { return heartRate; }
    public void setHeartRate(int heartRate) { this.heartRate = heartRate; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public int getSpo2() { return spo2; }
    public void setSpo2(int spo2) { this.spo2 = spo2; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
