package controller;

import model.Game;
import view.View;


/**
 * Scenario controller for playing the game.
 */
public class Player implements GameActionListener {
  private Game game;
  private View view;

  Player(Game game, View view) {
    this.game = game;
    this.view = view;
  }

  /**
   * Runs the play use case.

   * @param game The game state.
   * @param view The view to use.
   * @return True as long as the game should continue.
   */
  public boolean play() {
    view.displayWelcomeMessage();

    boolean keepPlaying = true;

    while (keepPlaying) {
      view.displayWelcomeMessage();
      keepPlaying = view.getInputAndNotify();
    }



    // view.displayWelcomeMessage();

    // view.displayDealerHand(game.getDealerHand(), game.getDealerScore());
    // view.displayPlayerHand(game.getPlayerHand(), game.getPlayerScore());

    // if (game.isGameOver()) {
    //   view.displayGameOver(game.isDealerWinner());
    // }

    // int input = view.getInput();

    // if (input == 'p') {
    //   game.newGame();
    // } else if (input == 'h') {
    //   game.hit();
    // } else if (input == 's') {
    //   game.stand();
    // }

    // return input != 'q';
  }

  @Override
  public void onNewGame() {
    game.newGame();
    updateView();
  }

  @Override
  public void onHit() {
    game.hit();
    updateView();
  }

  @Override
  public void onStand() {
    game.stand();
    updateView();
  }

  private void updateView() {
    view.displayDealerHand(game.getDealerHand(), game.getDealerScore());
    view.displayPlayerHand(game.getPlayerHand(), game.getPlayerScore());

    if (game.isGameOver()) {
      view.displayGameOver(game.isDealerWinner());
    }
  }
}