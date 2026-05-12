package be.kuleuven;

import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import com.influxdb.v3.client.InfluxDBClient;
import com.influxdb.v3.client.Point;

public class TemperatureRepository {
  public static final String HOST = "YOUR_SERVER"; // TODO
  public static final String TOKEN = "YOUR_TOKEN"; // TODO
  public static final String DATABASE = "test";

  private InfluxDBClient client;

  public static void main(String[] args) {
    TemperatureRepository tr = new TemperatureRepository();
    tr.clearBucket();
    tr.createBucketAndDemoPoints();

    List<TempPoint> points = tr.getAllTempPoints(
        LocalDateTime.of(2025, 5, 6, 8, 25, 0),
        LocalDateTime.of(2025, 5, 6, 8, 35, 0));
    for (TempPoint tempPoint : points) {
      System.out.println(tempPoint);
    }
    System.out.println(tr.getAvgOfPoints(LocalDateTime.of(2025, 5, 6, 8, 25, 0),
        LocalDateTime.of(2025, 5, 6, 8, 35, 0)));
    tr.clearBucket();
    tr.closeConnection();
  }

  public TemperatureRepository() {
    try {
      client = InfluxDBClient.getInstance(HOST, TOKEN.toCharArray(), DATABASE);
    } catch (Exception e) {
      throw new RuntimeException("Failed to connect to InfluxDB", e);
    }
  }

  public void createBucketAndDemoPoints() {
    LocalDateTime customDateTime1 = LocalDateTime.of(2026, 5, 12, 8, 30, 0);
    Instant time1 = customDateTime1.atZone(ZoneId.systemDefault()).toInstant();

    Point point1 = Point.measurement("temperature")
        .setField("value", 22.0)
        .setTimestamp(time1.minusSeconds(60));
    Point point2 = Point.measurement("temperature")
        .setField("value", 24.0)
        .setTimestamp(time1.minusSeconds(120));
    Point point3 = Point.measurement("temperature")
        .setField("value", 23.0)
        .setTimestamp(time1.minusSeconds(180));

    try {
      client.writePoint(point1);
      client.writePoint(point2);
      client.writePoint(point3);
    } catch (Exception e) {
      throw new RuntimeException("Failed to write points", e);
    }
  }

  public void clearBucket() {
    // InfluxDB v3 Cloud Serverless does not support data deletion via the client API.
    // Data is overwritten when writing to the same timestamp, so tests remain consistent.
  }

  public void closeConnection() {
    try {
      client.close();
    } catch (Exception e) {
      throw new RuntimeException("Failed to close connection", e);
    }
  }

  public List<TempPoint> getAllTempPoints(LocalDateTime startDate, LocalDateTime endDate) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public void addPoint(TempPoint tp) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

  public double getAvgOfPoints(LocalDateTime startDate, LocalDateTime endDate) {
    //TODO delete UnsupportedOperationException en implementeer correct zodat de testen slagen
    throw new UnsupportedOperationException();
  }

}
