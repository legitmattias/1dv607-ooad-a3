package controller;

import model.Game;
import model.rules.RuleDisplayVisitor;
import view.ActionEnum;
import view.PauseType;
import view.View;

/**
 * The Player class represents a player in the game.
 * It handles the player's actions and interactions with the game.
 */
public class Player implements CardDealtObserver {
  private Game game;
  private View view;
  private boolean welcomeDisplayed = false;
  private boolean gameStarted = false;

  /**
   * Called when a card is dealt to the player.
   * Updates the view and pauses the execution.
   */
  Player(Game game, View view) {
    this.game = game;
    this.view = view;
    game.initializeObservers(this);
  }

  @Override
  public void onCardDealt() {
    updateView();
    view.pause(PauseType.DEAL);
  }

  /**
   * Handles the player's turn to play.
   * Displays a welcome message if it hasn't been displayed yet, updates the view,
   * and gets input from the player.
   *
   * @return true if the player wants to continue playing, false otherwise.
   */
  public boolean play() {
    if (!welcomeDisplayed) {
      view.displayWelcomeMessage();
      view.pause(PauseType.WELCOME);
      welcomeDisplayed = true;
    }

    boolean canHit = game.getPlayerScore() < 21;
    view.displayInputPrompt(!gameStarted || game.isGameOver(), canHit);

    try {
      ActionEnum action = view.getPlayerAction();
      switch (action) {
        case PLAY:
          RuleDisplayVisitor visitor = new RuleDisplayVisitor();
          game.acceptRuleVisitor(visitor);
          view.displayActiveRules(visitor.getRuleNames());
          view.pause(PauseType.INFO);
          game.newGame();
          gameStarted = true;
          break;
        case HIT:
          game.hit();
          break;
        case STAND:
          game.stand();
          break;
        case QUIT:
          return false;
        default:
          break;
      }
    } catch (IllegalArgumentException e) {
      // Ignoring invalid input; user will be prompted again.
    }
    return true;
  }

  private void updateView() {
    view.displayDealerHand(game.getDealerHand(), game.getDealerScore());
    view.displayPlayerHand(game.getPlayerHand(), game.getPlayerScore());
    if (game.isGameOver()) {
      view.displayGameOver(game.isDealerWinner());
    }
  }
}
