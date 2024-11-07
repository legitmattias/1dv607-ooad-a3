package view;

/**
 * Enum to represent different types of pauses for the game view.
 */
public enum PauseType {
  WELCOME(2000), // Pause duration for the welcome message, provided in milliseconds.
  DEAL(800), // Pause duration after each card is dealt, provided in milliseconds.
  INFO(3000); // Pause duration for showing custom info.

  private final int duration;

  PauseType(int duration) {
    this.duration = duration;
  }

  public int getDuration() {
    return duration;
  }
}
