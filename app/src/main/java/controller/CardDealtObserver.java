package controller;

/**
 * The CardDealtObserver interface should be implemented by any class that
 * wants to be notified when a card is dealt in the game.
 */
public interface CardDealtObserver {

  /**
   * This method is called whenever a card is dealt.
   */
  public void onCardDealt();
}
