package controller;

import model.Game;
import view.PauseType;
import view.View;
import model.rules.RuleDisplayVisitor;

/**
 * The Player class represents a player in the game.
 * It handles the player's actions and interactions with the game.
 */
public class Player implements GameActionListener, CardDealtObserver {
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
    view.setGameActionListener(this);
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

    return view.getInputAndNotify();
  }

  @Override
  public void onNewGame() {
    RuleDisplayVisitor visitor = new RuleDisplayVisitor();

    // Accept the visitor and retrieve rule descriptions
    game.acceptRuleVisitor(visitor);

    // Display active rules before starting a new game
    view.displayActiveRules(visitor.getRuleNames());
    view.pause(PauseType.INFO);

    // Then, start the new game
    game.newGame();
    gameStarted = true;
  }

  @Override
  public void onHit() {
    game.hit();
  }

  @Override
  public void onStand() {
    game.stand();
  }

  private void updateView() {
    view.displayDealerHand(game.getDealerHand(), game.getDealerScore());
    view.displayPlayerHand(game.getPlayerHand(), game.getPlayerScore());
    if (game.isGameOver()) {
      view.displayGameOver(game.isDealerWinner());
    }
  }
}
