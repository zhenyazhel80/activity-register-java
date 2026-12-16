package edu.ntnu.iir.bidata.entity;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests the Activity class.
 *
 * <p>The tests verify construction with valid data, rejection of invalid
 * data, getters, and changes to the title and description.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
public class ActivityTest {

  /**
   * Tests that valid values are stored correctly.
   */
  @Test
  public void validActivityStoresAllValues() {
    // Arrange
    LocalDateTime registrationTime =
        LocalDateTime.of(2026, 11, 9, 8, 30);

    // Act
    Activity activity = new Activity(
        "Zhenya Zhelyazkova",
        "Hike to Sukkertoppen",
        "A morning hike to the summit.",
        registrationTime);

    // Assert
    assertEquals("Zhenya Zhelyazkova", activity.getRegisteredBy());
    assertEquals("Hike to Sukkertoppen", activity.getTitle());
    assertEquals(
        "A morning hike to the summit.",
        activity.getDescription());
    assertEquals(registrationTime, activity.getRegistrationTime());
  }

  /**
   * Tests that a blank title is rejected.
   */
  @Test
  public void blankTitleThrowsException() {
    // Arrange
    LocalDateTime registrationTime =
        LocalDateTime.of(2026, 11, 9, 8, 30);

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> new Activity(
            "Zhenya Zhelyazkova",
            "   ",
            "A morning hike.",
            registrationTime));
  }

  /**
   * Tests that a null registration time is rejected.
   */
  @Test
  public void nullRegistrationTimeThrowsException() {
    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> new Activity(
            "Zhenya Zhelyazkova",
            "Hike to Sukkertoppen",
            "A morning hike.",
            null));
  }

  /**
   * Tests that the title can be changed.
   */
  @Test
  public void setTitleChangesTitle() {
    // Arrange
    Activity activity = new Activity(
        "Zhenya Zhelyazkova",
        "Old title",
        "A morning hike.",
        LocalDateTime.of(2026, 11, 9, 8, 30));

    // Act
    activity.setTitle("New title");

    // Assert
    assertEquals("New title", activity.getTitle());
  }

  /**
   * Tests that the description can be changed.
   */
  @Test
  public void setDescriptionChangesDescription() {
    // Arrange
    Activity activity = new Activity(
        "Zhenya Zhelyazkova",
        "Hike to Sukkertoppen",
        "Old description",
        LocalDateTime.of(2026, 11, 9, 8, 30));

    // Act
    activity.setDescription("New description");

    // Assert
    assertEquals(
        "New description",
        activity.getDescription());
  }

  /**
   * Tests that a blank registered-by name is rejected.
   */
  @Test
  public void blankRegisteredByThrowsException() {
    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> new Activity(
            "   ",
            "Hike to Sukkertoppen",
            "A morning hike.",
            LocalDateTime.of(2026, 11, 9, 8, 30)));
  }

  /**
   * Tests that a blank description is rejected.
   */
  @Test
  public void blankDescriptionThrowsException() {
    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> new Activity(
            "Zhenya Zhelyazkova",
            "Hike to Sukkertoppen",
            "   ",
            LocalDateTime.of(2026, 11, 9, 8, 30)));
  }

  /**
   * Tests that the title setter rejects a blank title.
   */
  @Test
  public void setTitleRejectsBlankTitle() {
    // Arrange
    Activity activity = new Activity(
        "Zhenya Zhelyazkova",
        "Hike to Sukkertoppen",
        "A morning hike.",
        LocalDateTime.of(2026, 11, 9, 8, 30));

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> activity.setTitle("   "));
  }

  /**
   * Tests that the description setter rejects a blank description.
   */
  @Test
  public void setDescriptionRejectsBlankDescription() {
    // Arrange
    Activity activity = new Activity(
        "Zhenya Zhelyazkova",
        "Hike to Sukkertoppen",
        "A morning hike.",
        LocalDateTime.of(2026, 11, 9, 8, 30));

    // Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> activity.setDescription("   "));
  }
}
