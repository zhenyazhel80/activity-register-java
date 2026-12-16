package edu.ntnu.iir.bidata.logic;

import edu.ntnu.iir.bidata.entity.Person;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Stores and manages the people who can register activities.
 *
 * <p>People are stored in a HashMap using their unique ID as the key.
 * This allows different people to have the same name.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
public class PersonRegister {

  private final Map<Long, Person> people;

  /**
   * Creates an empty person register.
   */
  public PersonRegister() {
    people = new HashMap<>();
  }

  /**
   * Adds a person to the register.
   *
   * @param person the person to add
   * @return true if the person was added, otherwise false
   * @throws IllegalArgumentException if person is null
   */
  public boolean addPerson(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Person cannot be null.");
    }

    return people.putIfAbsent(person.getId(), person) == null;
  }

  /**
   * Finds the registered person with the lowest ID for a name.
   *
   * <p>The search is not case-sensitive. Use
   * {@link #findPeopleByName(String)} when all matching people are needed.</p>
   *
   * @param name the name to search for
   * @return an Optional containing the person, or an empty Optional
   *     if no matching person exists
   * @throws IllegalArgumentException if name is null or blank
   */
  public Optional<Person> findPersonByName(String name) {
    String key = normalizeName(name);

    return findPeopleByName(key).stream().findFirst();
  }

  /**
   * Finds all registered people with the specified name.
   *
   * <p>The search is case-insensitive and the returned list is
   * independent of the register.</p>
   *
   * @param name the name to search for
   * @return all matching people sorted by name and ID
   * @throws IllegalArgumentException if name is null or blank
   */
  public List<Person> findPeopleByName(String name) {
    String key = normalizeName(name);
    List<Person> matches = new ArrayList<>();

    for (Person person : people.values()) {
      if (normalizeName(person.getName()).equals(key)) {
        matches.add(person);
      }
    }

    sortPeople(matches);
    return matches;
  }

  /**
   * Removes a person from the register.
   *
   * @param person the person to remove
   * @return true if the person was removed, otherwise false
   * @throws IllegalArgumentException if person is null
   */
  public boolean removePerson(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Person cannot be null.");
    }

    return people.remove(person.getId(), person);
  }

  /**
   * Returns all registered people sorted alphabetically by name.
   *
   * <p>A new list is returned so that the internal map cannot be
   * modified directly by the caller.</p>
   *
   * @return an alphabetically sorted list of registered people
   */
  public List<Person> getPeopleSortedByName() {
    List<Person> sortedPeople =
        new ArrayList<>(people.values());

    sortPeople(sortedPeople);

    return sortedPeople;
  }

  /**
   * Returns the number of registered people.
   *
   * @return number of registered people
   */
  public int getNumberOfPeople() {
    return people.size();
  }

  /**
   * Normalizes and validates a person's name for searching.
   *
   * @param name name to normalize
   * @return the trimmed lowercase name
   * @throws IllegalArgumentException if name is null or blank
   */
  private String normalizeName(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException(
          "Person name cannot be null or blank.");
    }

    return name.trim().toLowerCase(Locale.ROOT);
  }

  /**
   * Sorts people by name and then by ID.
   *
   * @param peopleToSort people to sort
   */
  private void sortPeople(List<Person> peopleToSort) {
    peopleToSort.sort(
        Comparator.comparing(
                Person::getName,
                String.CASE_INSENSITIVE_ORDER)
            .thenComparingLong(Person::getId));
  }
}