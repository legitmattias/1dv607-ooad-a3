package model;

import controller.CardDealtObserver;
import java.util.ArrayList;
import java.util.List;
import model.rules.EndGameStrategy;
import model.rules.HitStrategy;
import model.rules.NewGameStrategy;
import model.rules.RulesFactory;

/**
 * Represents a dealer player that handles the deck of cards and runs the game
 * using rules.
 */
public class Dealer extends Player implements DealsCards {

  private Deck deck;
  private NewGameStrategy newGameRule;
  private HitStrategy hitRule;
  private EndGameStrategy endGameRule;
  private List<CardDealtObserver> observers = new ArrayList<>();

  /**
   * Initializing constructor.
   *
   * @param rulesFactory A factory that creates the rules to use.
   */
  public Dealer(RulesFactory rulesFactory) {

    newGameRule = rulesFactory.getNewGameRule();
    hitRule = rulesFactory.getHitRule();
    endGameRule = rulesFactory.getEndGameRule();
  }

  public void addObserver(CardDealtObserver observer) {
    observers.add(observer);
  }

  public void removeObserver(CardDealtObserver observer) {
    observers.remove(observer);
  }

  private void notifyCardDealt() {
    for (CardDealtObserver observer : observers) {
      observer.onCardDealt();
    }
  }

  @Override
  public void dealToPlayer(boolean isShown, Player player) {
    dealCardTo(isShown, player);
  }

  @Override
  public void dealToDealer(boolean isShown) {
    dealCardTo(isShown, this);
  }

  private void dealCardTo(boolean isShown, Player player) {
    if (deck != null) {
      Card.Mutable card = deck.getCard();
      card.show(isShown);
      player.dealCard(card);
      notifyCardDealt();
    }
  }

  /**
   * Starts a new game if the game is not currently under way.
   *
   * @param player The player to play agains.
   * @return True if the game could be started.
   */
  public boolean newGame(Player player) {
    if (deck == null || isGameOver()) {
      deck = new Deck();
      clearHand();
      player.clearHand();
      return newGameRule.newGame(this, player);
    }
    return false;
  }

  /**
   * Gives the player one more card if possible. I.e. the player hits.
   *
   * @param player The player to give a card to.
   * @return true if the player could get a new card, false otherwise.
   */
  public boolean hit(Player player) {
    if (deck == null || player.calcScore() >= maxScore || isGameOver()) {
      return false;
    }

    dealCardTo(true, player);

    return true;
  }

  /**
   * Checks if the dealer is the winner compared to a player.
   *
   * @param player The player to check agains.
   * @return True if the dealer is the winner, false if the player is the winner.
   */
  public boolean isDealerWinner(Player player) {
    return endGameRule.isDealerWinner(this, player, maxScore);
  }

  /**
   * Checks if the game is over, i.e. the dealer can take no more cards.
   *
   * @return True if the game is over.
   */
  public boolean isGameOver() {
    if (deck != null && hitRule.doHit(this) != true) {
      return true;
    }
    return false;
  }

  /**
   * The player has choosen to take no more cards, it is the dealers turn.
   */
  public boolean stand() {
    if (deck == null) {
      return false;
    }

    showHand();
    notifyCardDealt();

    while (hitRule.doHit(this)) {
      // If hit fails, return false
      if (!hit(this)) {
        return false;
      }
    }

    return true;
  }
}