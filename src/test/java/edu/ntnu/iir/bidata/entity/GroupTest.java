package edu.ntnu.iir.bidata.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests the Group class using positive and negative test cases.
 *
 * <p>The positive tests verify creation, adding and removing members,
 * membership checks, alphabetical sorting, and the number of members.
 * The negative tests verify that invalid group names and null members
 * are rejected, duplicate members are not added, and removing an
 * unregistered member returns false.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
class GroupTest {

  private Group group;
  private Person anna;
  private Person peter;
  private Person zhenya;

  /**
   * Creates fresh test objects before each test.
   */
  @BeforeEach
  void setUp() {
    group = new Group("Hiking friends");
    anna = new Person("Anna Hansen");
    peter = new Person("Peter Olsen");
    zhenya = new Person("Zhenya Zhelyazkova");
  }

  /**
   * Verifies that a valid group is created with the correct name.
   */
  @Test
  void constructorCreatesGroupWithName() {
    assertEquals("Hiking friends", group.getName());
    assertEquals(0, group.getNumberOfMembers());
  }

  /**
   * Verifies that surrounding whitespace is removed from the group name.
   */
  @Test
  void constructorTrimsGroupName() {
    Group trimmedGroup = new Group("  Kayaking group  ");

    assertEquals("Kayaking group", trimmedGroup.getName());
  }

  /**
   * Verifies that a null group name is rejected.
   */
  @Test
  void constructorRejectsNullName() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Group(null));
  }

  /**
   * Verifies that a blank group name is rejected.
   */
  @Test
  void constructorRejectsBlankName() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Group("   "));
  }

  /**
   * Verifies that a person can be added to the group.
   */
  @Test
  void addMemberAddsPerson() {
    assertTrue(group.addMember(anna));
    assertTrue(group.hasMember(anna));
    assertEquals(1, group.getNumberOfMembers());
  }

  /**
   * Verifies that the same person cannot be added twice.
   */
  @Test
  void addMemberRejectsDuplicateMember() {
    assertTrue(group.addMember(anna));
    assertFalse(group.addMember(anna));

    assertEquals(1, group.getNumberOfMembers());
  }

  /**
   * Verifies that same-name people are distinct group members.
   */
  @Test
  void addMemberDistinguishesSameNamePeople() {
    Person secondAnna = new Person("Anna Hansen");

    assertTrue(group.addMember(anna));
    assertTrue(group.addMember(secondAnna));
    assertEquals(2, group.getNumberOfMembers());
  }

  /**
   * Verifies that adding a null member is rejected.
   */
  @Test
  void addMemberRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> group.addMember(null));
  }

  /**
   * Verifies that a registered member can be removed.
   */
  @Test
  void removeMemberRemovesRegisteredPerson() {
    group.addMember(anna);

    assertTrue(group.removeMember(anna));
    assertFalse(group.hasMember(anna));
    assertEquals(0, group.getNumberOfMembers());
  }

  /**
   * Verifies that removing an unregistered person returns false.
   */
  @Test
  void removeMemberReturnsFalseForUnknownPerson() {
    assertFalse(group.removeMember(anna));
  }

  /**
   * Verifies that removing a null member is rejected.
   */
  @Test
  void removeMemberRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> group.removeMember(null));
  }

  /**
   * Verifies that checking a null member is rejected.
   */
  @Test
  void hasMemberRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> group.hasMember(null));
  }

  /**
   * Verifies that members are returned in alphabetical order.
   */
  @Test
  void getMembersSortedByNameReturnsAlphabeticalOrder() {
    group.addMember(zhenya);
    group.addMember(peter);
    group.addMember(anna);

    List<Person> members = group.getMembersSortedByName();

    assertSame(anna, members.get(0));
    assertSame(peter, members.get(1));
    assertSame(zhenya, members.get(2));
  }

  /**
   * Verifies that changing the returned list does not change the group.
   */
  @Test
  void returnedListDoesNotExposeInternalCollection() {
    group.addMember(anna);
    group.addMember(peter);

    List<Person> members = group.getMembersSortedByName();
    members.clear();

    assertEquals(2, group.getNumberOfMembers());
    assertTrue(group.hasMember(anna));
    assertTrue(group.hasMember(peter));
  }

  /**
   * Verifies the textual representation of a group.
   */
  @Test
  void toStringContainsNameAndMemberCount() {
    group.addMember(anna);
    group.addMember(peter);

    assertEquals("Hiking friends (2 members)", group.toString());
  }
}