package edu.ntnu.iir.bidata.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests the logger reference and sharing functionality of Activity.
 *
 * <p>Positive tests verify private activities, direct sharing, group
 * sharing, access control, removal of sharing, and sorted defensive
 * copies. Negative tests verify null arguments, duplicate sharing,
 * inaccessible activities, and attempts to share with the logger.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
class ActivitySharingTest {

  private Person owner;
  private Person anna;
  private Person peter;
  private Person zhenya;
  private Activity activity;

  /**
   * Creates fresh objects before every test.
   */
  @BeforeEach
  void setUp() {
    owner = new Person("Maria Larsen");
    anna = new Person("Anna Hansen");
    peter = new Person("Peter Olsen");
    zhenya = new Person("Zhenya Zhelyazkova");

    activity = new Activity(
        owner,
        "Mountain trip",
        "A full-day mountain trip.",
        LocalDateTime.of(2026, 11, 12, 7, 45));
  }

  /**
   * Verifies that Activity stores the supplied Person object.
   */
  @Test
  void constructorStoresPersonReference() {
    assertSame(owner, activity.getRegisteredByPerson());
    assertEquals("Maria Larsen", activity.getRegisteredBy());
  }

  /**
   * Verifies that a new activity is private.
   */
  @Test
  void newActivityIsPrivate() {
    assertTrue(activity.isPrivate());
    assertFalse(activity.isShared());
    assertEquals("Private", activity.getSharingStatus());
  }

  /**
   * Verifies that the logger can always view the activity.
   */
  @Test
  void ownerCanViewPrivateActivity() {
    assertTrue(activity.canBeViewedBy(owner));
  }

  /**
   * Verifies direct sharing with another person.
   */
  @Test
  void shareWithPersonGivesPersonAccess() {
    assertTrue(activity.shareWithPerson(anna));

    assertTrue(activity.canBeViewedBy(anna));
    assertTrue(activity.isShared());
    assertEquals("Shared", activity.getSharingStatus());
  }

  /**
   * Verifies that a person cannot be added twice.
   */
  @Test
  void shareWithPersonRejectsDuplicate() {
    assertTrue(activity.shareWithPerson(anna));
    assertFalse(activity.shareWithPerson(anna));

    assertEquals(
        1,
        activity.getSharedPeopleSortedByName().size());
  }

  /**
   * Verifies that same-name people can be shared separately.
   */
  @Test
  void shareWithPersonDistinguishesSameNamePeople() {
    Person secondAnna = new Person("Anna Hansen");

    assertTrue(activity.shareWithPerson(anna));
    assertTrue(activity.shareWithPerson(secondAnna));
    assertEquals(
        2,
        activity.getSharedPeopleSortedByName().size());
    assertTrue(activity.canBeViewedBy(anna));
    assertTrue(activity.canBeViewedBy(secondAnna));
  }

  /**
   * Verifies that the activity is not shared with its logger.
   */
  @Test
  void shareWithPersonRejectsOwner() {
    assertFalse(activity.shareWithPerson(owner));
    assertTrue(activity.isPrivate());
  }

  /**
   * Verifies that sharing with a null person is rejected.
   */
  @Test
  void shareWithPersonRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> activity.shareWithPerson(null));
  }

  /**
   * Verifies that direct sharing can be stopped.
   */
  @Test
  void stopSharingWithPersonRemovesAccess() {
    activity.shareWithPerson(anna);

    assertTrue(activity.stopSharingWithPerson(anna));
    assertFalse(activity.canBeViewedBy(anna));
    assertTrue(activity.isPrivate());
  }

  /**
   * Verifies that stopping sharing with null is rejected.
   */
  @Test
  void stopSharingWithPersonRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> activity.stopSharingWithPerson(null));
  }

  /**
   * Verifies that sharing with a group gives its members access.
   */
  @Test
  void shareWithGroupGivesMembersAccess() {
    Group group = new Group("Hiking friends");
    group.addMember(anna);
    group.addMember(peter);

    assertTrue(activity.shareWithGroup(group));
    assertTrue(activity.canBeViewedBy(anna));
    assertTrue(activity.canBeViewedBy(peter));
    assertTrue(activity.isShared());
  }

  /**
   * Verifies that a person outside a shared group has no access.
   */
  @Test
  void personOutsideSharedGroupCannotViewActivity() {
    Group group = new Group("Hiking friends");
    group.addMember(anna);
    activity.shareWithGroup(group);

    assertFalse(activity.canBeViewedBy(peter));
  }

  /**
   * Verifies that the same group cannot be added twice.
   */
  @Test
  void shareWithGroupRejectsDuplicate() {
    Group group = new Group("Hiking friends");

    assertTrue(activity.shareWithGroup(group));
    assertFalse(activity.shareWithGroup(group));

    assertEquals(
        1,
        activity.getSharedGroupsSortedByName().size());
  }

  /**
   * Verifies that sharing with a null group is rejected.
   */
  @Test
  void shareWithGroupRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> activity.shareWithGroup(null));
  }

  /**
   * Verifies that group sharing can be stopped.
   */
  @Test
  void stopSharingWithGroupRemovesAccess() {
    Group group = new Group("Hiking friends");
    group.addMember(anna);
    activity.shareWithGroup(group);

    assertTrue(activity.stopSharingWithGroup(group));
    assertFalse(activity.canBeViewedBy(anna));
    assertTrue(activity.isPrivate());
  }

  /**
   * Verifies that stopping sharing with a null group is rejected.
   */
  @Test
  void stopSharingWithGroupRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> activity.stopSharingWithGroup(null));
  }

  /**
   * Verifies that checking access for null is rejected.
   */
  @Test
  void canBeViewedByRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> activity.canBeViewedBy(null));
  }

  /**
   * Verifies alphabetical ordering and defensive copying.
   */
  @Test
  void sharedPeopleListIsSortedAndIndependent() {
    activity.shareWithPerson(zhenya);
    activity.shareWithPerson(peter);
    activity.shareWithPerson(anna);

    List<Person> people =
        activity.getSharedPeopleSortedByName();

    assertSame(anna, people.get(0));
    assertSame(peter, people.get(1));
    assertSame(zhenya, people.get(2));

    people.clear();

    assertEquals(
        3,
        activity.getSharedPeopleSortedByName().size());
  }
}