package edu.ntnu.iir.bidata.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests the functionality and validation of the Person class.
 *
 * <p>The positive tests verify that a valid person stores and returns
 * their name, that each person has a unique identity, and that
 * the textual representation is correct. The negative tests verify
 * that null, empty, and blank names are rejected.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
class PersonTest {

  /**
   * Verifies that a valid person's name is stored.
   */
  @Test
  void constructorStoresValidName() {
    Person person = new Person("Zhenya Zhelyazkova");

    assertEquals("Zhenya Zhelyazkova", person.getName());
  }

  /**
   * Verifies that a null name is rejected.
   */
  @Test
  void constructorRejectsNullName() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Person(null));
  }

  /**
   * Verifies that an empty name is rejected.
   */
  @Test
  void constructorRejectsEmptyName() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Person(""));
  }

  /**
   * Verifies that a name containing only whitespace is rejected.
   */
  @Test
  void constructorRejectsBlankName() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new Person("   "));
  }

  /**
   * Verifies that people with the same name have different identities.
   */
  @Test
  void peopleWithSameNameAreNotEqual() {
    Person firstPerson = new Person("Anna Hansen");
    Person secondPerson = new Person("Anna Hansen");

    assertNotEquals(firstPerson, secondPerson);
    assertNotEquals(firstPerson.getId(), secondPerson.getId());
  }

  /**
   * Verifies that an identity is positive and stable.
   */
  @Test
  void idIsPositiveAndStable() {
    Person person = new Person("Anna Hansen");

    assertTrue(person.getId() > 0);
    assertEquals(person.getId(), person.getId());
  }

  /**
   * Verifies that people with different names are not equal.
   */
  @Test
  void peopleWithDifferentNamesAreNotEqual() {
    Person firstPerson = new Person("Anna Hansen");
    Person secondPerson = new Person("Peter Olsen");

    assertNotEquals(firstPerson, secondPerson);
  }

  /**
   * Verifies that toString returns the person's name.
   */
  @Test
  void toStringReturnsName() {
    Person person = new Person("Maria Larsen");

    assertEquals("Maria Larsen", person.toString());
  }
}