package edu.ntnu.iir.bidata.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents an activity registered in the application.
 *
 * <p>An activity has a logger, title, description, registration time,
 * and information about the people and groups with whom it is shared.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 2.0
 */
public class Activity {

  private Person registeredBy;
  private String title;
  private String description;
  private LocalDateTime registrationTime;
  private final Set<Person> sharedWithPeople;
  private final Set<Group> sharedWithGroups;

  /**
   * Creates a new private activity registered by a Person object.
   *
   * @param registeredBy the person registering the activity
   * @param title the activity title
   * @param description the activity description
   * @param registrationTime the registration date and time
   * @throws IllegalArgumentException if an argument is invalid
   */
  public Activity(
      Person registeredBy,
      String title,
      String description,
      LocalDateTime registrationTime) {

    setRegisteredBy(registeredBy);
    setTitle(title);
    setDescription(description);
    setRegistrationTime(registrationTime);

    this.sharedWithPeople = new HashSet<>();
    this.sharedWithGroups = new HashSet<>();
  }

  /**
   * Creates an activity using the logger's name.
   *
   * <p>This constructor is retained temporarily for compatibility with
   * existing code. New code should use the constructor that accepts a
   * Person object.</p>
   *
   * @param registeredBy name of the person registering the activity
   * @param title the activity title
   * @param description the activity description
   * @param registrationTime the registration date and time
   * @throws IllegalArgumentException if an argument is invalid
   */
  public Activity(
      String registeredBy,
      String title,
      String description,
      LocalDateTime registrationTime) {

    this(
        new Person(registeredBy),
        title,
        description,
        registrationTime);
  }

  /**
   * Changes the person who registered the activity.
   *
   * @param registeredBy the new logger
   * @throws IllegalArgumentException if registeredBy is null
   */
  public void setRegisteredBy(Person registeredBy) {
    if (registeredBy == null) {
      throw new IllegalArgumentException(
          "Registered-by person cannot be null.");
    }

    this.registeredBy = registeredBy;
  }

  /**
   * Changes the logger using a person's name.
   *
   * @param registeredBy the new logger's name
   * @throws IllegalArgumentException if the name is invalid
   */
  public void setRegisteredBy(String registeredBy) {
    setRegisteredBy(new Person(registeredBy));
  }

  /**
   * Returns the Person object that registered the activity.
   *
   * @return the logger
   */
  public Person getRegisteredByPerson() {
    return registeredBy;
  }

  /**
   * Returns the name of the person who registered the activity.
   *
   * <p>This method is retained for compatibility with existing code.</p>
   *
   * @return the logger's name
   */
  public String getRegisteredBy() {
    return registeredBy.getName();
  }

  /**
   * Returns the activity title.
   *
   * @return the activity title
   */
  public String getTitle() {
    return title;
  }

  /**
   * Changes the activity title.
   *
   * @param title the new title
   * @throws IllegalArgumentException if title is null or blank
   */
  public void setTitle(String title) {
    if (title == null || title.isBlank()) {
      throw new IllegalArgumentException(
          "Title cannot be null or blank.");
    }

    this.title = title;
  }

  /**
   * Returns the activity description.
   *
   * @return the activity description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Changes the activity description.
   *
   * @param description the new description
   * @throws IllegalArgumentException if description is null or blank
   */
  public void setDescription(String description) {
    if (description == null || description.isBlank()) {
      throw new IllegalArgumentException(
          "Description cannot be null or blank.");
    }

    this.description = description;
  }

  /**
   * Returns the registration date and time.
   *
   * @return the registration date and time
   */
  public LocalDateTime getRegistrationTime() {
    return registrationTime;
  }

  /**
   * Changes the registration date and time.
   *
   * @param registrationTime the new registration date and time
   * @throws IllegalArgumentException if registrationTime is null
   */
  public void setRegistrationTime(LocalDateTime registrationTime) {
    if (registrationTime == null) {
      throw new IllegalArgumentException(
          "Registration time cannot be null.");
    }

    this.registrationTime = registrationTime;
  }

  /**
   * Shares the activity with a selected person.
   *
   * @param person the person with whom the activity is shared
   * @return true if the person was added, otherwise false
   * @throws IllegalArgumentException if person is null
   */
  public boolean shareWithPerson(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Shared person cannot be null.");
    }

    if (registeredBy.equals(person)) {
      return false;
    }

    return sharedWithPeople.add(person);
  }

  /**
   * Stops sharing the activity with a selected person.
   *
   * @param person the person to remove
   * @return true if the person was removed, otherwise false
   * @throws IllegalArgumentException if person is null
   */
  public boolean stopSharingWithPerson(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Shared person cannot be null.");
    }

    return sharedWithPeople.remove(person);
  }

  /**
   * Shares the activity with a group.
   *
   * @param group the group with which the activity is shared
   * @return true if the group was added, otherwise false
   * @throws IllegalArgumentException if group is null
   */
  public boolean shareWithGroup(Group group) {
    if (group == null) {
      throw new IllegalArgumentException(
          "Shared group cannot be null.");
    }

    return sharedWithGroups.add(group);
  }

  /**
   * Stops sharing the activity with a group.
   *
   * @param group the group to remove
   * @return true if the group was removed, otherwise false
   * @throws IllegalArgumentException if group is null
   */
  public boolean stopSharingWithGroup(Group group) {
    if (group == null) {
      throw new IllegalArgumentException(
          "Shared group cannot be null.");
    }

    return sharedWithGroups.remove(group);
  }

  /**
   * Checks whether the activity is private.
   *
   * @return true if the activity has not been shared
   */
  public boolean isPrivate() {
    return sharedWithPeople.isEmpty()
        && sharedWithGroups.isEmpty();
  }

  /**
   * Checks whether the activity is shared.
   *
   * @return true if the activity has been shared
   */
  public boolean isShared() {
    return !isPrivate();
  }

  /**
   * Checks whether a person can view the activity.
   *
   * <p>The logger always has access. Another person has access if the
   * activity is shared directly with that person or with one of their
   * groups.</p>
   *
   * @param person the person whose access is checked
   * @return true if the person can view the activity
   * @throws IllegalArgumentException if person is null
   */
  public boolean canBeViewedBy(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Person cannot be null.");
    }

    if (registeredBy.equals(person)
        || sharedWithPeople.contains(person)) {
      return true;
    }

    for (Group group : sharedWithGroups) {
      if (group.hasMember(person)) {
        return true;
      }
    }

    return false;
  }

  /**
   * Returns the people with whom the activity is shared.
   *
   * @return a sorted copy of the shared people
   */
  public List<Person> getSharedPeopleSortedByName() {
    List<Person> people = new ArrayList<>(sharedWithPeople);

    people.sort(
        Comparator.comparing(Person::getName));

    return people;
  }

  /**
   * Returns the groups with which the activity is shared.
   *
   * @return a sorted copy of the shared groups
   */
  public List<Group> getSharedGroupsSortedByName() {
    List<Group> groups = new ArrayList<>(sharedWithGroups);

    groups.sort(
        Comparator.comparing(Group::getName));

    return groups;
  }

  /**
   * Returns a description of the sharing status.
   *
   * @return Private if the activity is private, otherwise Shared
   */
  public String getSharingStatus() {
    if (isPrivate()) {
      return "Private";
    }

    return "Shared";
  }
}