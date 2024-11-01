package model;

public interface DealsCards {
    /**
     * Deals a card to the player with specified visibility.
     *
     * @param isShown Whether the card should be shown.
     * @param player The player to be dealt to.
     */
    void dealToPlayer(boolean isShown, Player player);

    /**
     * Deals a card to the dealer with specified visibility.
     *
     * @param isShown Whether the card should be shown.
     */
    void dealToDealer(boolean isShown);
}
