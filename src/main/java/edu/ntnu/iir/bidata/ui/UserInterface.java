package edu.ntnu.iir.bidata.ui;

import edu.ntnu.iir.bidata.entity.Activity;
import edu.ntnu.iir.bidata.entity.Group;
import edu.ntnu.iir.bidata.entity.Person;
import edu.ntnu.iir.bidata.logic.ActivityRegister;
import edu.ntnu.iir.bidata.logic.PersonRegister;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 * Provides the text-based user interface for the application.
 *
 * <p>The interface allows the user to list, register, search for,
 * and remove activities. It also displays the people registered
 * in the application.</p>
 *
 * <p>This implementation was developed with AI assistance.
 * The generated suggestions were reviewed, adapted, and tested
 * by the author.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 4.0
 */
public class UserInterface {

  private ActivityRegister activityRegister;
  private PersonRegister personRegister;
  private List<Group> groups;
  private ConsoleInputReader inputReader;
  private boolean running;

  /**
   * Creates a new user interface.
   */
  public UserInterface() {
    // The application components are initialized in init().
  }

  /**
   * Initializes the application registers and console input.
   */
  public void init() {
    activityRegister = new ActivityRegister();
    personRegister = new PersonRegister();
    groups = new ArrayList<>();
    inputReader = new ConsoleInputReader(
        new Scanner(System.in));
    running = false;

    createSampleData();
  }

  /**
   * Starts the interactive application menu.
   */

  public void start() {
    verifyInitialization();
    running = true;

    System.out.println();
    System.out.println("WELCOME TO THE ACTIVITY REGISTER");
    System.out.println("================================");

    while (running) {
      printMenu();
      int choice = inputReader.readIntegerInRange(
          "Choose an option: ", 1, 11);
      handleMenuChoice(choice);
    }

    System.out.println();
    System.out.println("Thank you for using the activity register.");
  }

  /**
   * Creates people, a group, and activities used as sample data.
   */
  private void createSampleData() {
    Person zhenya =
        new Person("Zhenya Zhelyazkova");
    Person anna =
        new Person("Anna Hansen");
    Person peter =
        new Person("Peter Olsen");
    Person maria =
        new Person("Maria Larsen");

    personRegister.addPerson(zhenya);
    personRegister.addPerson(anna);
    personRegister.addPerson(peter);
    personRegister.addPerson(maria);

    Group hikingGroup = new Group("Hiking friends");
    hikingGroup.addMember(zhenya);
    hikingGroup.addMember(anna);
    hikingGroup.addMember(peter);
    groups.add(hikingGroup);
    Activity sukkertoppenHike = new Activity(
        zhenya,
        "Hike to Sukkertoppen",
        "A morning hike to the summit.",
        LocalDateTime.of(2026, 11, 10, 8, 30));

    final Activity kayakingTrip = new Activity(
        anna,
        "Kayaking in Brosundet",
        "An afternoon kayaking trip.",
        LocalDateTime.of(2026, 11, 10, 13, 0));

    Activity akslaWalk = new Activity(
        peter,
        "Walk around Aksla",
        "An evening walk with friends.",
        LocalDateTime.of(2026, 11, 10, 18, 0));

    final Activity mountainTrip = new Activity(
        maria,
        "Mountain trip to Saksa",
        "A full-day mountain trip.",
        LocalDateTime.of(2026, 11, 12, 7, 45));

    sukkertoppenHike.shareWithPerson(anna);
    akslaWalk.shareWithGroup(hikingGroup);

    activityRegister.addActivity(akslaWalk);
    activityRegister.addActivity(mountainTrip);
    activityRegister.addActivity(sukkertoppenHike);
    activityRegister.addActivity(kayakingTrip);
  }

  /**
   * Prints the available menu options.
   */
  private void printMenu() {
    System.out.println();
    System.out.println("MAIN MENU");
    System.out.println("=========");
    System.out.println("1. List all activities");
    System.out.println("2. Register a new activity");
    System.out.println("3. Search for activities by date");
    System.out.println("4. Remove an activity");
    System.out.println("5. Register a new person");
    System.out.println("6. List registered people");
    System.out.println("7. Create a new group");
    System.out.println("8. List groups");
    System.out.println("9. Share an activity");
    System.out.println("10. List activities accessible to a person");
    System.out.println("11. Exit");
    System.out.println();
  }

  /**
   * Performs the operation selected from the main menu.
   *
   * @param choice selected menu option
   */
  private void handleMenuChoice(int choice) {
    switch (choice) {
      case 1:
        listAllActivities();
        break;
      case 2:
        registerActivity();
        break;
      case 3:
        searchActivitiesByDate();
        break;
      case 4:
        removeActivity();
        break;
      case 5:
        registerPerson();
        break;
      case 6:
        printPeople();
        break;
      case 7:
        createGroup();
        break;
      case 8:
        printGroups();
        break;
      case 9:
        shareActivity();
        break;
      case 10:
        listAccessibleActivities();
        break;
      case 11:
        running = false;
        break;
      default:
        throw new IllegalStateException(
            "Unexpected menu option: " + choice);
    }
  }

  /**
   * Lists all activities in chronological order.
   */
  private void listAllActivities() {
    printSectionHeading("ALL ACTIVITIES");
    printActivities(
        activityRegister.getActivitiesSortedByTime());
  }

  /**
   * Registers an activity using values entered by the user.
   */
  private void registerActivity() {
    printSectionHeading("REGISTER A NEW ACTIVITY");

    Person registeredBy = selectPerson(
        "Select the person registering the activity:");
    String title = inputReader.readNonBlankText(
        "Enter activity title: ");
    String description = inputReader.readNonBlankText(
        "Enter activity description: ");
    LocalDateTime registrationTime =
        inputReader.readDateTime();

    try {
      Activity activity = new Activity(
          registeredBy,
          title,
          description,
          registrationTime);

      activityRegister.addActivity(activity);

      System.out.println(
          "The activity was registered successfully.");
    } catch (IllegalArgumentException exception) {
      System.out.println(
          "The activity could not be registered: "
              + exception.getMessage());
    }
  }

  /**
   * Lets the user select a registered person.
   *
   * @return the selected person
   */
  private Person selectPerson(String message) {
    List<Person> people =
        personRegister.getPeopleSortedByName();

    System.out.println(message);

    for (int index = 0; index < people.size(); index++) {
      System.out.println(
          (index + 1) + ". [ID: " + people.get(index).getId() + "] "
              + people.get(index).getName());
    }

    int choice = inputReader.readIntegerInRange(
        "Choose a person: ", 1, people.size());

    return people.get(choice - 1);
  }

  /**
   * Searches for activities registered on a selected date.
   */
  private void searchActivitiesByDate() {
    printSectionHeading("SEARCH ACTIVITIES BY DATE");

    LocalDate date = inputReader.readDate(
        "Enter date (YYYY-MM-DD): ");

    List<Activity> matchingActivities =
        activityRegister.findActivitiesByDate(date);

    System.out.println();
    System.out.println("Activities on " + date + ":");
    printActivities(matchingActivities);
  }

  /**
   * Removes an activity selected by the user.
   */
  private void removeActivity() {
    printSectionHeading("REMOVE AN ACTIVITY");

    List<Activity> activities =
        activityRegister.getActivitiesSortedByTime();

    if (activities.isEmpty()) {
      System.out.println("No activities are available to remove.");
      return;
    }

    for (int index = 0; index < activities.size(); index++) {
      Activity activity = activities.get(index);

      System.out.println(
          (index + 1) + ". "
              + activity.getTitle()
              + " - "
              + activity.getRegistrationTime());
    }

    int choice = inputReader.readIntegerInRange(
        "Choose an activity to remove: ",
        1,
        activities.size());

    Activity selectedActivity =
        activities.get(choice - 1);

    boolean removed =
        activityRegister.removeActivity(selectedActivity);

    if (removed) {
      System.out.println(
          "The activity was removed successfully.");
    } else {
      System.out.println(
          "The activity could not be removed.");
    }
  }

  /**
   * Verifies that init() has been called.
   *
   * @throws IllegalStateException if a component is not initialized
   */
  private void verifyInitialization() {
    if (activityRegister == null
        || personRegister == null
        || groups == null
        || inputReader == null) {
      throw new IllegalStateException(
          "The application must be initialized before it is started.");
    }
  }
  /**
   * Shares a selected activity with a person or group.
   */

  private void shareActivity() {
    printSectionHeading("SHARE AN ACTIVITY");

    Activity activity = selectActivity();

    System.out.println("1. Share with a person");
    System.out.println("2. Share with a group");

    int sharingType = inputReader.readIntegerInRange(
        "Choose sharing type: ", 1, 2);

    boolean shared;

    if (sharingType == 1) {
      Person person = selectPerson(
          "Select the person who receives access:");
      shared = activity.shareWithPerson(person);
    } else {
      Group group = selectGroup();
      shared = activity.shareWithGroup(group);
    }

    if (shared) {
      System.out.println(
          "The activity was shared successfully.");
    } else {
      System.out.println(
          "The activity is already shared with this selection.");
    }
  }

  /**
   * Lists activities accessible to a selected person.
   */
  private void listAccessibleActivities() {
    printSectionHeading("ACCESSIBLE ACTIVITIES");

    Person person = selectPerson(
        "Select the person whose activities will be listed:");

    List<Activity> accessibleActivities =
        activityRegister.findActivitiesAccessibleTo(person);

    printActivities(accessibleActivities);
  }

  /**
   * Lets the user select an activity.
   *
   * @return selected activity
   */
  private Activity selectActivity() {
    List<Activity> activities =
        activityRegister.getActivitiesSortedByTime();

    System.out.println("Select an activity:");

    for (int index = 0; index < activities.size(); index++) {
      Activity activity = activities.get(index);

      System.out.println(
          (index + 1) + ". "
              + activity.getTitle()
              + " - "
              + activity.getRegistrationTime());
    }

    int choice = inputReader.readIntegerInRange(
        "Choose an activity: ", 1, activities.size());

    return activities.get(choice - 1);
  }

  /**
   * Lets the user select a group.
   *
   * @return selected group
   */
  private Group selectGroup() {
    List<Group> sortedGroups =
        getGroupsSortedByName();

    System.out.println("Select the group that receives access:");

    for (int index = 0; index < sortedGroups.size(); index++) {
      System.out.println(
          (index + 1) + ". "
              + sortedGroups.get(index).getName());
    }

    int choice = inputReader.readIntegerInRange(
        "Choose a group: ", 1, sortedGroups.size());

    return sortedGroups.get(choice - 1);
  }

  /**
   * Returns all groups sorted alphabetically by name.
   *
   * @return sorted list of groups
   */
  private List<Group> getGroupsSortedByName() {
    return groups.stream()
        .sorted(
            Comparator.comparing(
                Group::getName,
                String.CASE_INSENSITIVE_ORDER))
        .toList();
  }

  /**
   * Creates a group and adds its first member.
   */
  private void createGroup() {
    printSectionHeading("CREATE A NEW GROUP");

    String name = inputReader.readNonBlankText(
        "Enter the group name: ");

    boolean groupExists = groups.stream()
        .anyMatch(group ->
            group.getName().equalsIgnoreCase(name));

    if (groupExists) {
      System.out.println(
          "A group with this name is already registered.");
      return;
    }

    Group group = new Group(name);
    Person firstMember = selectPerson(
        "Select the first group member:");
    group.addMember(firstMember);
    groups.add(group);

    System.out.println(
        "The group was created successfully.");
  }

  /**
   * Prints the groups and their members alphabetically.
   */
  private void printGroups() {
    printSectionHeading("REGISTERED GROUPS");

    List<Group> sortedGroups =
        getGroupsSortedByName();

    for (Group group : sortedGroups) {
      System.out.println(group.getName() + ":");

      for (Person member :
          group.getMembersSortedByName()) {
        System.out.println("  - " + member.getName());
      }
    }

    System.out.println();
  }

  /**
   * Registers a new person using a name entered by the user.
   */
  private void registerPerson() {
    printSectionHeading("REGISTER A NEW PERSON");

    String name = inputReader.readNonBlankText(
        "Enter the person's name: ");

    try {
      Person person = new Person(name);
      boolean added = personRegister.addPerson(person);

      if (added) {
        System.out.println(
            "The person was registered successfully.");
      }
    } catch (IllegalArgumentException exception) {
      System.out.println(
          "The person could not be registered: "
              + exception.getMessage());
    }
  }

  /**
   * Prints all registered people alphabetically.
   */
  private void printPeople() {
    printSectionHeading("REGISTERED PEOPLE");

    for (Person person :
        personRegister.getPeopleSortedByName()) {
      System.out.println(
          "- [ID: " + person.getId() + "] " + person.getName());
    }

    System.out.println();
  }

  /**
   * Prints a section heading.
   *
   * @param heading heading to print
   */
  private void printSectionHeading(String heading) {
    System.out.println();
    System.out.println(heading);
    System.out.println("=".repeat(heading.length()));
  }

  /**
   * Prints all activities contained in a list.
   *
   * @param activities activities to print
   */
  private void printActivities(List<Activity> activities) {
    if (activities.isEmpty()) {
      System.out.println("No activities found.");
      System.out.println();
      return;
    }

    for (Activity activity : activities) {
      printActivity(activity);
    }
  }

  /**
   * Prints information about one activity.
   *
   * @param activity the activity to print
   */
  private void printActivity(Activity activity) {
    System.out.println();
    System.out.println(
        "Registered by: "
            + activity.getRegisteredByPerson().getName());
    System.out.println(
        "Title: " + activity.getTitle());
    System.out.println(
        "Description: " + activity.getDescription());
    System.out.println(
        "Registration time: "
            + activity.getRegistrationTime());
    System.out.println(
        "Sharing status: "
            + activity.getSharingStatus());

    printSharingDetails(activity);
  }

  /**
   * Prints the people and groups with whom an activity is shared.
   *
   * @param activity activity whose sharing details are printed
   */
  private void printSharingDetails(Activity activity) {
    List<Person> sharedPeople =
        activity.getSharedPeopleSortedByName();
    List<Group> sharedGroups =
        activity.getSharedGroupsSortedByName();

    if (!sharedPeople.isEmpty()) {
      System.out.println("Shared with people:");

      for (Person person : sharedPeople) {
        System.out.println("  - " + person.getName());
      }
    }

    if (!sharedGroups.isEmpty()) {
      System.out.println("Shared with groups:");

      for (Group group : sharedGroups) {
        System.out.println("  - " + group.getName());
      }
    }
  }
}