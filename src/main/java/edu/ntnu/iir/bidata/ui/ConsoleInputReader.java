package edu.ntnu.iir.bidata.ui;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Reads and validates input entered through the console.
 *
 * <p>The class keeps asking for input until the user enters a valid
 * value. This prevents invalid input from terminating the
 * application.</p>
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
public class ConsoleInputReader {

  private final Scanner scanner;

  /**
   * Creates a console input reader.
   *
   * @param scanner scanner used to read input
   * @throws IllegalArgumentException if scanner is null
   */
  public ConsoleInputReader(Scanner scanner) {
    if (scanner == null) {
      throw new IllegalArgumentException(
          "Scanner cannot be null.");
    }

    this.scanner = scanner;
  }

  /**
   * Reads a non-blank text value.
   *
   * @param prompt message displayed to the user
   * @return the trimmed text entered by the user
   */
  public String readNonBlankText(String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();

      if (!input.isBlank()) {
        return input;
      }

      System.out.println(
          "The value cannot be empty. Please try again.");
    }
  }

  /**
   * Reads an integer within the specified range.
   *
   * @param prompt message displayed to the user
   * @param minimum smallest accepted value
   * @param maximum largest accepted value
   * @return a valid integer within the specified range
   * @throws IllegalArgumentException if minimum is greater than maximum
   */
  public int readIntegerInRange(
      String prompt,
      int minimum,
      int maximum) {

    if (minimum > maximum) {
      throw new IllegalArgumentException(
          "Minimum cannot be greater than maximum.");
    }

    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();

      try {
        int value = Integer.parseInt(input);

        if (value >= minimum && value <= maximum) {
          return value;
        }

        System.out.println(
            "Enter a number from "
                + minimum + " to " + maximum + ".");
      } catch (NumberFormatException exception) {
        System.out.println(
            "Enter a valid whole number.");
      }
    }
  }

  /**
   * Reads a date in ISO format.
   *
   * @param prompt message displayed to the user
   * @return the entered date
   */
  public LocalDate readDate(String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();

      try {
        return LocalDate.parse(input);
      } catch (DateTimeParseException exception) {
        System.out.println(
            "Use the date format YYYY-MM-DD, for example 2026-11-17.");
      }
    }
  }

  /**
   * Reads a time in 24-hour format.
   *
   * @param prompt message displayed to the user
   * @return the entered time
   */
  public LocalTime readTime(String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();

      try {
        return LocalTime.parse(input);
      } catch (DateTimeParseException exception) {
        System.out.println(
            "Use the time format HH:MM, for example 14:30.");
      }
    }
  }

  /**
   * Reads a date and time from the console.
   *
   * @return a date and time created from valid user input
   */
  public LocalDateTime readDateTime() {
    LocalDate date = readDate(
        "Enter date (YYYY-MM-DD): ");
    LocalTime time = readTime(
        "Enter time (HH:MM): ");

    return LocalDateTime.of(date, time);
  }
}