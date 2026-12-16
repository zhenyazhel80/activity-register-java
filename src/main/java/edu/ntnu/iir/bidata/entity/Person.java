package edu.ntnu.iir.bidata.entity;

/**
 * Represents a person who can register and receive shared activities.
 *
 * <p>A person's name is set when the object is created and cannot
 * subsequently be changed. Each person also receives a unique identity.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
public class Person {

  private static long nextId = 1;
  private final long id;
  private final String name;

  /**
   * Creates a person with the specified name.
   *
   * @param name the person's name
   * @throws IllegalArgumentException if the name is null or blank
   */
  public Person(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException(
          "Person name cannot be null or blank.");
    }

    this.id = nextId++;
    this.name = name;
  }

  /**
   * Returns the person's unique identity.
   *
   * @return the person's ID
   */
  public long getId() {
    return id;
  }

  /**
   * Returns the person's name.
   *
   * @return the person's name
   */
  public String getName() {
    return name;
  }

  /**
   * Compares this person with another object.
   *
   * @param object object to compare
   * @return true when both objects represent the same person
   */
  @Override
  public boolean equals(Object object) {
    if (this == object) {
      return true;
    }

    if (!(object instanceof Person person)) {
      return false;
    }

    return id == person.id;
  }

  /**
   * Returns a hash code based on the person's identity.
   *
   * @return the person's hash code
   */
  @Override
  public int hashCode() {
    return Long.hashCode(id);
  }

  /**
   * Returns a textual representation of the person.
   *
   * @return the person's name
   */
  @Override
  public String toString() {
    return name;
  }
}