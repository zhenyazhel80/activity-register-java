package edu.ntnu.iir.bidata.logic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import edu.ntnu.iir.bidata.entity.Activity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests the functionality and robustness of the ActivityRegister class.
 *
 * <p>The positive tests verify that activities can be added, removed,
 * searched by date, counted, and returned in chronological order.
 * The negative tests verify that null values are rejected, removing
 * an unregistered activity returns false, and a search without matches
 * returns an empty list.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
class ActivityRegisterTest {

  private ActivityRegister register;
  private Activity morningActivity;
  private Activity afternoonActivity;
  private Activity laterActivity;

  /**
   * Creates an empty register and three activities before every test.
   */
  @BeforeEach
  void setUp() {
    register = new ActivityRegister();

    morningActivity = new Activity(
        "Zhenya",
        "Morning hike",
        "A morning hike near Ålesund.",
        LocalDateTime.of(2026, 11, 15, 9, 0));

    afternoonActivity = new Activity(
        "Anna",
        "Afternoon walk",
        "A walk through the town centre.",
        LocalDateTime.of(2026, 11, 15, 15, 30));

    laterActivity = new Activity(
        "Peter",
        "Mountain hike",
        "A hike planned for the following day.",
        LocalDateTime.of(2026, 11, 16, 12, 0));
  }

  /**
   * Verifies that a valid activity can be added.
   */
  @Test
  void addActivityAddsActivity() {
    register.addActivity(morningActivity);

    assertEquals(1, register.getNumberOfActivities());
    assertSame(
        morningActivity,
        register.getActivitiesSortedByTime().get(0));
  }

  /**
   * Verifies that adding null is rejected.
   */
  @Test
  void addActivityRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> register.addActivity(null));
  }

  /**
   * Verifies that a registered activity can be removed.
   */
  @Test
  void removeActivityRemovesRegisteredActivity() {
    register.addActivity(morningActivity);

    boolean removed = register.removeActivity(morningActivity);

    assertTrue(removed);
    assertEquals(0, register.getNumberOfActivities());
  }

  /**
   * Verifies that removing an unregistered activity returns false.
   */
  @Test
  void removeActivityReturnsFalseForUnregisteredActivity() {
    boolean removed = register.removeActivity(morningActivity);

    assertFalse(removed);
  }

  /**
   * Verifies that removing null is rejected.
   */
  @Test
  void removeActivityRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> register.removeActivity(null));
  }

  /**
   * Verifies that all activities on the requested date are returned.
   */
  @Test
  void findActivitiesByDateReturnsAllMatches() {
    register.addActivity(morningActivity);
    register.addActivity(afternoonActivity);
    register.addActivity(laterActivity);

    List<Activity> matches = register.findActivitiesByDate(
        LocalDate.of(2026, 11, 15));

    assertEquals(2, matches.size());
    assertTrue(matches.contains(morningActivity));
    assertTrue(matches.contains(afternoonActivity));
    assertFalse(matches.contains(laterActivity));
    assertEquals(2, matches.size());
    assertSame(morningActivity, matches.get(0));
    assertSame(afternoonActivity, matches.get(1));
  }

  /**
   * Verifies that a search without matches returns an empty list.
   */
  @Test
  void findActivitiesByDateReturnsEmptyListWhenNoMatchExists() {
    register.addActivity(morningActivity);

    List<Activity> matches = register.findActivitiesByDate(
        LocalDate.of(2026, 12, 1));

    assertTrue(matches.isEmpty());
  }

  /**
   * Verifies that searching with a null date is rejected.
   */
  @Test
  void findActivitiesByDateRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> register.findActivitiesByDate(null));
  }

  /**
   * Verifies that activities are returned in chronological order.
   */
  @Test
  void getActivitiesSortedByTimeReturnsChronologicalOrder() {
    register.addActivity(laterActivity);
    register.addActivity(afternoonActivity);
    register.addActivity(morningActivity);

    List<Activity> sortedActivities =
        register.getActivitiesSortedByTime();

    assertSame(morningActivity, sortedActivities.get(0));
    assertSame(afternoonActivity, sortedActivities.get(1));
    assertSame(laterActivity, sortedActivities.get(2));
  }

  /**
   * Verifies that changing the returned list does not change the register.
   */
  @Test
  void returnedSortedListDoesNotExposeInternalCollection() {
    register.addActivity(morningActivity);
    register.addActivity(afternoonActivity);

    List<Activity> sortedActivities =
        register.getActivitiesSortedByTime();
    sortedActivities.clear();

    assertEquals(2, register.getNumberOfActivities());
  }

  /**
   * Verifies that a newly created register is empty.
   */
  @Test
  void newRegisterContainsNoActivities() {
    assertEquals(0, register.getNumberOfActivities());
    assertTrue(register.getActivitiesSortedByTime().isEmpty());
  }
}