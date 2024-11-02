package controller;

import model.Game;
import view.View;


/**
 * Scenario controller for playing the game.
 */
public class Player implements GameActionListener, CardDealtObserver {
  private Game game;
  private View view;

  /**
   * Constructs a new player with the specified game and view.
   *
   * @param game The game state.
   * @param view The view to use.
   */
  Player(Game game, View view) {
    this.game = game;
    this.view = view;
    view.setGameActionListener(this);
    game.initializeObservers(this);
  }

  public void onCardDealt() {
    view.pause();
    updateView();
  }


  /**
   * Executes a single game action by updating the view and processing player input.
   * <p>
   * This method displays a welcome message, updates the view to reflect the current game state, 
   * and waits for the player's next action. It processes only one action at a time, and 
   * should be called repeatedly to continue the game flow. The returned boolean indicates 
   * whether the game should continue or end based on player input.
   * </p>
   *
   * @return {@code true} if the game should continue; {@code false} if the game should end.
   */
  public boolean play() {
    view.displayWelcomeMessage();
    updateView();
    return view.getInputAndNotify();
  }

  @Override
  public void onNewGame() {
    game.newGame();
  }

  @Override
  public void onHit() {
    game.hit();
  }

  @Override
  public void onStand() {
    game.stand();
  }

  /**
   * Updates the game view to reflect the current state of the game.
   * <p>
   * This method displays the dealer's and player's hands along with their scores.
   * If the game is over, it also displays the game over message and the winner.
   * </p>
   * 
   * <p>Intended to be called after every game action to ensure the view
   * accurately represents the current game state.</p>
   */
  private void updateView() {
    view.displayDealerHand(game.getDealerHand(), game.getDealerScore());
    view.displayPlayerHand(game.getPlayerHand(), game.getPlayerScore());

    if (game.isGameOver()) {
      view.displayGameOver(game.isDealerWinner());
    }
  }
}