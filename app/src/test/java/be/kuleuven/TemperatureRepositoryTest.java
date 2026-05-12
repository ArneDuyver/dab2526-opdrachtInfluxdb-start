package be.kuleuven;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.assertj.core.api.Assertions.*;
import static org.junit.Assert.assertNotNull;

public class TemperatureRepositoryTest {
  private TemperatureRepository temperatureRepository;

  @Before
  public void setup() {
    temperatureRepository = new TemperatureRepository();
    temperatureRepository.clearBucket();
    temperatureRepository.createBucketAndDemoPoints();
  }

  @After
  public void teardown() {
    temperatureRepository.clearBucket();
    temperatureRepository.closeConnection();
  }

  @Test
  public void given20250506T082500and20250506T083500_whenGetAllTempPoints_thenReturn23and24and22() {
    // Arrange
    LocalDateTime startDate = LocalDateTime.of(2026, 5, 12, 8, 25, 0);
    LocalDateTime endDate = LocalDateTime.of(2026, 5, 12, 8, 35, 0);

    // Act
    List<TempPoint> resultingPoints = temperatureRepository.getAllTempPoints(startDate, endDate);

    // Assert
    List<TempPoint> solutionPoints = List.of(
        new TempPoint(23.0, LocalDateTime.of(2026, 5, 12, 8, 27)),
        new TempPoint(24.0, LocalDateTime.of(2026, 5, 12, 8, 28)),
        new TempPoint(22.0, LocalDateTime.of(2026, 5, 12, 8, 29)));
    assertThat(resultingPoints.get(0)).isEqualTo(solutionPoints.get(0));
    assertThat(resultingPoints.get(1)).isEqualTo(solutionPoints.get(1));
    assertThat(resultingPoints.get(2)).isEqualTo(solutionPoints.get(2));
  }

  @Test
  public void given25point0and20250506T102500_whenAddPoint_thenReturn23and24and22() {
    // Arrange
    LocalDateTime pointDate = LocalDateTime.of(2026, 5, 12, 10, 25, 0);
    TempPoint solutionPoint = new TempPoint(25.0, pointDate);

    // Act
    temperatureRepository.addPoint(solutionPoint);

    // Assert
    List<TempPoint> resultingPoints = temperatureRepository.getAllTempPoints(LocalDateTime.of(2026, 5, 12, 10, 24, 0),
        LocalDateTime.of(2026, 5, 12, 10, 26, 0));
    TempPoint pointToCheck = resultingPoints.get(0);
    assertThat(pointToCheck).isEqualTo(solutionPoint);
  }

  @Test
  public void given20250506T082500and20250506T083500_whenGetAvgOfPoints_thenReturn23point0() {
    // Arrange
    LocalDateTime startDate = LocalDateTime.of(2026, 5, 12, 8, 25, 0);
    LocalDateTime endDate = LocalDateTime.of(2026, 5, 12, 8, 35, 0);

    // Act
    double result = temperatureRepository.getAvgOfPoints(startDate, endDate);

    // Assert
    double solution = 23.0;
    assertThat(result).isEqualTo(solution);
  }

}
