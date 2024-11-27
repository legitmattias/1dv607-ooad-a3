package model;

/**
 * The DealsCards interface defines the methods required for dealing cards
 * to players and the dealer in a game.
 */
public interface DealsCards {

  /**
   * Deals a card to the player with specified visibility.
   *
   * @param isShown Whether the card should be shown.
   * @param player  The player to be dealt to.
   */
  void dealToPlayer(boolean isShown, Player player);

  /**
   * Deals a card to the dealer with specified visibility.
   *
   * @param isShown Whether the card should be shown.
   */
  void dealToDealer(boolean isShown);
}
