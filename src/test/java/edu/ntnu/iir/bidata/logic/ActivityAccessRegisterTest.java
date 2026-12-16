package edu.ntnu.iir.bidata.logic;

import edu.ntnu.iir.bidata.entity.Group;
import edu.ntnu.iir.bidata.entity.Person;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.List;

import edu.ntnu.iir.bidata.entity.Activity;
import edu.ntnu.iir.bidata.logic.ActivityRegister;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests retrieval of activities accessible to a specified person.
 *
 * <p>Positive tests cover owned activities, direct sharing, group
 * sharing, chronological sorting, and defensive copying. Negative
 * tests cover inaccessible private activities and null arguments.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
class ActivityAccessRegisterTest {

  private ActivityRegister register;
  private Person anna;
  private Person peter;
  private Person zhenya;

  /**
   * Creates fresh objects before each test.
   */
  @BeforeEach
  void setUp() {
    register = new ActivityRegister();
    anna = new Person("Anna Hansen");
    peter = new Person("Peter Olsen");
    zhenya = new Person("Zhenya Zhelyazkova");
  }

  /**
   * Verifies that a person can retrieve their own activity.
   */
  @Test
  void accessibleActivitiesIncludeOwnedActivity() {
    Activity activity = createActivity(
        anna, "Anna's hike", 10);

    register.addActivity(activity);

    List<Activity> accessible =
        register.findActivitiesAccessibleTo(anna);

    assertEquals(1, accessible.size());
    assertSame(activity, accessible.get(0));
  }

  /**
   * Verifies that directly shared activities are returned.
   */
  @Test
  void accessibleActivitiesIncludeDirectSharing() {
    Activity activity = createActivity(
        peter, "Peter's hike", 11);

    activity.shareWithPerson(anna);
    register.addActivity(activity);

    assertTrue(
        register.findActivitiesAccessibleTo(anna)
            .contains(activity));
  }

  /**
   * Verifies that activities shared through a group are returned.
   */
  @Test
  void accessibleActivitiesIncludeGroupSharing() {
    Group group = new Group("Hiking friends");
    group.addMember(anna);

    Activity activity = createActivity(
        peter, "Group hike", 12);

    activity.shareWithGroup(group);
    register.addActivity(activity);

    assertTrue(
        register.findActivitiesAccessibleTo(anna)
            .contains(activity));
  }

  /**
   * Verifies that another person's private activity is excluded.
   */
  @Test
  void inaccessiblePrivateActivityIsExcluded() {
    Activity activity = createActivity(
        peter, "Private hike", 13);

    register.addActivity(activity);

    assertFalse(
        register.findActivitiesAccessibleTo(anna)
            .contains(activity));
  }

  /**
   * Verifies that accessible activities are sorted by time.
   */
  @Test
  void accessibleActivitiesAreSortedChronologically() {
    Activity later = createActivity(
        peter, "Later activity", 18);

    Activity earlier = createActivity(
        zhenya, "Earlier activity", 8);

    later.shareWithPerson(anna);
    earlier.shareWithPerson(anna);

    register.addActivity(later);
    register.addActivity(earlier);

    List<Activity> accessible =
        register.findActivitiesAccessibleTo(anna);

    assertSame(earlier, accessible.get(0));
    assertSame(later, accessible.get(1));
  }

  /**
   * Verifies that a null person is rejected.
   */
  @Test
  void findActivitiesAccessibleToRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> register.findActivitiesAccessibleTo(null));
  }

  /**
   * Verifies that modifying the result does not change the register.
   */
  @Test
  void returnedListDoesNotExposeRegisterCollection() {
    Activity activity = createActivity(
        anna, "Anna's activity", 9);

    register.addActivity(activity);

    List<Activity> accessible =
        register.findActivitiesAccessibleTo(anna);

    accessible.clear();

    assertEquals(1, register.getNumberOfActivities());
    assertEquals(
        1,
        register.findActivitiesAccessibleTo(anna).size());
  }

  /**
   * Creates an activity at a specified hour.
   *
   * @param owner the activity owner
   * @param title the activity title
   * @param hour the registration hour
   * @return the new activity
   */
  private Activity createActivity(
      Person owner,
      String title,
      int hour) {

    return new Activity(
        owner,
        title,
        "Test description.",
        LocalDateTime.of(2026, 11, 15, hour, 0));
  }
}