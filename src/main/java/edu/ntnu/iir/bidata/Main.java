package edu.ntnu.iir.bidata;

import edu.ntnu.iir.bidata.ui.UserInterface;

/**
 * The main starting point of the application.
 *
 * @author Zhenya Ivanova Zhelyazkova
 * @version 1.0
 */
public class Main {

  /**
   * Starts the application.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    UserInterface userInterface = new UserInterface();

    userInterface.init();
    userInterface.start();
  }
}