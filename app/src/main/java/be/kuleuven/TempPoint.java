package be.kuleuven;

import java.time.LocalDateTime;

public class TempPoint {
  private double temperature;
  private LocalDateTime time;

  // Empty constructor
  public TempPoint() {
  }

  // Constructor with all parameters
  public TempPoint(double temperature, LocalDateTime time) {
    this.temperature = temperature;
    this.time = time;
  }

  // Getters and setters
  public double getTemperature() {
    return temperature;
  }

  public void setTemperature(double temperature) {
    this.temperature = temperature;
  }

  public LocalDateTime getTime() {
    return time;
  }

  public void setTime(LocalDateTime time) {
    this.time = time;
  }

  // Equals method
  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    TempPoint tempPoint = (TempPoint) obj;
    return Double.compare(tempPoint.temperature, temperature) == 0 && time.equals(tempPoint.time);
  }

  // Hash method
  @Override
  public int hashCode() {
    int result = Double.hashCode(temperature);
    result = 31 * result + time.hashCode();
    return result;
  }

  // ToString method
  @Override
  public String toString() {
    return "TempPoint{" +
            "temperature=" + temperature +
            ", time=" + time +
            '}';
  }

  // Method to convert LocalDateTime to milliseconds
  public static long timeToMillis(LocalDateTime time) {
    return time.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
  }

  // Method to convert milliseconds to LocalDateTime
  public static LocalDateTime millisToTime(long millis) {
    return LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(millis), java.time.ZoneId.systemDefault());
  }
}
