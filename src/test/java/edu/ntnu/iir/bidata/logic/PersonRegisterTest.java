package edu.ntnu.iir.bidata.logic;

import edu.ntnu.iir.bidata.entity.Person;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests the functionality and robustness of PersonRegister.
 *
 * <p>The positive tests verify adding, finding, removing, counting,
 * and sorting people. The negative tests verify that null and blank
 * values are rejected, duplicate names are supported, missing people are
 * handled correctly, and returned lists cannot modify the register.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
class PersonRegisterTest {

  private PersonRegister register;
  private Person zhenya;
  private Person anna;
  private Person peter;

  /**
   * Creates an empty register and sample people before each test.
   */
  @BeforeEach
  void setUp() {
    register = new PersonRegister();
    zhenya = new Person("Zhenya Zhelyazkova");
    anna = new Person("Anna Hansen");
    peter = new Person("Peter Olsen");
  }

  /**
   * Verifies that a valid person can be added.
   */
  @Test
  void addPersonAddsValidPerson() {
    boolean added = register.addPerson(zhenya);

    assertTrue(added);
    assertEquals(1, register.getNumberOfPeople());
  }

  /**
   * Verifies that duplicate names are accepted.
   */
  @Test
  void addPersonAllowsDuplicateNameIgnoringCase() {
    register.addPerson(anna);

    boolean added =
        register.addPerson(new Person("ANNA HANSEN"));

    assertTrue(added);
    assertEquals(2, register.getNumberOfPeople());
  }

  /**
   * Verifies that adding null is rejected.
   */
  @Test
  void addPersonRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> register.addPerson(null));
  }

  /**
   * Verifies that a person can be found without regard to case.
   */
  @Test
  void findPersonByNameFindsPersonIgnoringCase() {
    register.addPerson(zhenya);

    Optional<Person> result =
        register.findPersonByName("ZHENYA ZHELYAZKOVA");

    assertTrue(result.isPresent());
    assertSame(zhenya, result.get());
  }

  /**
   * Verifies that all case-insensitive name matches are returned by ID.
   */
  @Test
  void findPeopleByNameReturnsAllMatches() {
    register.addPerson(anna);
    Person secondAnna = new Person("ANNA HANSEN");
    register.addPerson(secondAnna);

    List<Person> matches =
        register.findPeopleByName("anna hansen");

    assertEquals(2, matches.size());
    assertSame(anna, matches.get(0));
    assertSame(secondAnna, matches.get(1));

    matches.clear();
    assertEquals(2, register.getNumberOfPeople());
  }

  /**
   * Verifies that searching for an unknown name returns empty.
   */
  @Test
  void findPersonByNameReturnsEmptyWhenPersonDoesNotExist() {
    Optional<Person> result =
        register.findPersonByName("Unknown Person");

    assertTrue(result.isEmpty());
  }

  /**
   * Verifies that searching with null is rejected.
   */
  @Test
  void findPersonByNameRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> register.findPersonByName(null));
  }

  /**
   * Verifies that searching with a blank name is rejected.
   */
  @Test
  void findPersonByNameRejectsBlankName() {
    assertThrows(
        IllegalArgumentException.class,
        () -> register.findPersonByName("   "));
  }

  /**
   * Verifies that a registered person can be removed.
   */
  @Test
  void removePersonRemovesRegisteredPerson() {
    register.addPerson(peter);

    boolean removed = register.removePerson(peter);

    assertTrue(removed);
    assertEquals(0, register.getNumberOfPeople());
  }

  /**
   * Verifies that removing one person leaves a same-name person registered.
   */
  @Test
  void removePersonRemovesOnlyMatchingIdentity() {
    register.addPerson(anna);
    Person secondAnna = new Person("Anna Hansen");
    register.addPerson(secondAnna);

    assertTrue(register.removePerson(anna));
    assertEquals(1, register.getNumberOfPeople());
    assertSame(secondAnna,
        register.findPeopleByName("Anna Hansen").get(0));
  }

  /**
   * Verifies that removing an unregistered person returns false.
   */
  @Test
  void removePersonReturnsFalseForUnregisteredPerson() {
    boolean removed = register.removePerson(peter);

    assertFalse(removed);
  }

  /**
   * Verifies that removing null is rejected.
   */
  @Test
  void removePersonRejectsNull() {
    assertThrows(
        IllegalArgumentException.class,
        () -> register.removePerson(null));
  }

  /**
   * Verifies that people are returned alphabetically.
   */
  @Test
  void getPeopleSortedByNameReturnsAlphabeticalOrder() {
    register.addPerson(zhenya);
    register.addPerson(peter);
    register.addPerson(anna);

    List<Person> people = register.getPeopleSortedByName();

    assertSame(anna, people.get(0));
    assertSame(peter, people.get(1));
    assertSame(zhenya, people.get(2));
  }

  /**
   * Verifies that modifying the returned list does not change the register.
   */
  @Test
  void returnedListDoesNotExposeInternalCollection() {
    register.addPerson(anna);
    register.addPerson(peter);

    List<Person> people = register.getPeopleSortedByName();
    people.clear();

    assertEquals(2, register.getNumberOfPeople());
  }
}