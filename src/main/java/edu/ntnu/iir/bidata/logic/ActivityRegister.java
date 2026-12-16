package edu.ntnu.iir.bidata.logic;

import edu.ntnu.iir.bidata.entity.Activity;
import edu.ntnu.iir.bidata.entity.Person;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Represents a register containing activities.
 *
 * <p>The class provides operations for adding, removing, searching,
 * and retrieving activities in chronological order.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
public class ActivityRegister {

  private final List<Activity> activities;

  /**
   * Creates an empty activity register.
   */
  public ActivityRegister() {
    this.activities = new ArrayList<>();
  }

  /**
   * Adds an activity to the register.
   *
   * @param activity the activity to add
   * @throws IllegalArgumentException if activity is null
   */
  public void addActivity(Activity activity) {
    if (activity == null) {
      throw new IllegalArgumentException(
          "Activity cannot be null.");
    }

    activities.add(activity);
  }

  /**
   * Removes an activity from the register.
   *
   * @param activity the activity to remove
   * @return true if the activity was removed, otherwise false
   * @throws IllegalArgumentException if activity is null
   */
  public boolean removeActivity(Activity activity) {
    if (activity == null) {
      throw new IllegalArgumentException(
          "Activity cannot be null.");
    }

    return activities.remove(activity);
  }

  /**
   * Returns all activities registered on a specified date.
   *
   * @param date the date to search for
   * @return a list containing activities registered on the given date
   * @throws IllegalArgumentException if date is null
   */
  public List<Activity> findActivitiesByDate(LocalDate date) {
    if (date == null) {
      throw new IllegalArgumentException(
          "Date cannot be null.");
    }

    List<Activity> matchingActivities = new ArrayList<>();

    for (Activity activity : activities) {
      if (activity.getRegistrationTime().toLocalDate().equals(date)) {
        matchingActivities.add(activity);
      }
    }
    matchingActivities.sort(
        Comparator.comparing(Activity::getRegistrationTime));
    return matchingActivities;
  }

  /**
   * Returns all activities ordered by registration date and time.
   *
   * <p>A new list is returned so that callers cannot modify the
   * register's internal collection directly.</p>
   *
   * @return a sorted copy of the registered activities
   */
  public List<Activity> getActivitiesSortedByTime() {
    List<Activity> sortedActivities = new ArrayList<>(activities);

    sortedActivities.sort(
        Comparator.comparing(Activity::getRegistrationTime));

    return sortedActivities;
  }

  /**
   * Returns the number of activities in the register.
   *
   * @return number of registered activities
   */
  public int getNumberOfActivities() {
    return activities.size();
  }

  /**
   * Returns all activities that a specified person can access.
   *
   * <p>The result includes activities registered by the person,
   * activities shared directly with the person, and activities shared
   * with a group containing the person. The returned list is sorted
   * chronologically and does not expose the internal collection.</p>
   *
   * @param person the person whose accessible activities are requested
   * @return a sorted list of activities accessible to the person
   * @throws IllegalArgumentException if person is null
   */
  public List<Activity> findActivitiesAccessibleTo(Person person) {
    if (person == null) {
      throw new IllegalArgumentException(
          "Person cannot be null.");
    }

    List<Activity> accessibleActivities = new ArrayList<>();

    for (Activity activity : activities) {
      if (activity.canBeViewedBy(person)) {
        accessibleActivities.add(activity);
      }
    }

    accessibleActivities.sort(
        Comparator.comparing(Activity::getRegistrationTime));

    return accessibleActivities;
  }
}