package edu.ntnu.iir.bidata.entity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a group of people who can share activities.
 *
 * <p>A group has a name and a collection of members.
 * A HashSet is used to prevent duplicate members.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
public class Group {

  private final String name;
  private final Set<Person> members;

  /**
   * Creates an empty group with the specified name.
   *
   * @param name the name of the group
   * @throws IllegalArgumentException if the name is null or blank
   */
  public Group(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException(
          "Group name cannot be null or blank.");
    }

    this.name = name.trim();
    this.members = new HashSet<>();
  }

  /**
   * Returns the name of the group.
   *
   * @return the group name
   */
  public String getName() {
    return name;
  }

  /**
   * Adds a person to the group.
   *
   * @param person the person to add
   * @return true if the person was added, otherwise false
   * @throws IllegalArgumentException if the person is null
   */
  public boolean addMember(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Person cannot be null.");
    }

    return members.add(person);
  }

  /**
   * Removes a person from the group.
   *
   * @param person the person to remove
   * @return true if the person was removed, otherwise false
   * @throws IllegalArgumentException if the person is null
   */
  public boolean removeMember(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Person cannot be null.");
    }

    return members.remove(person);
  }

  /**
   * Checks whether a person is a member of the group.
   *
   * @param person the person to check
   * @return true if the person is a member, otherwise false
   * @throws IllegalArgumentException if the person is null
   */
  public boolean hasMember(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Person cannot be null.");
    }

    return members.contains(person);
  }

  /**
   * Returns the group members sorted alphabetically by name.
   *
   * <p>A new list is returned so that callers cannot modify
   * the group's internal collection directly.</p>
   *
   * @return a sorted copy of the group members
   */
  public List<Person> getMembersSortedByName() {
    List<Person> sortedMembers = new ArrayList<>(members);

    sortedMembers.sort(
        Comparator.comparing(Person::getName));

    return sortedMembers;
  }

  /**
   * Returns the number of members in the group.
   *
   * @return the number of group members
   */
  public int getNumberOfMembers() {
    return members.size();
  }

  /**
   * Returns a textual representation of the group.
   *
   * @return the group name and number of members
   */
  @Override
  public String toString() {
    return name + " (" + members.size() + " members)";
  }
}