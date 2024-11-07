package controller;

import model.Game;
// import model.rules.AmericanRulesFactory;
// import model.rules.InternationalRulesFactory;
import model.rules.CustomFavorPlayerRulesFactory;
import model.rules.RulesFactory;
import view.EnglishView;
// import view.SwedishView;
import view.View;

/**
 * Starts the application using the console.
 */
public class App {
  /**
   * Starts the game.
   *
   * @param args Not used.
   */
  public static void main(String[] args) {
    RulesFactory factory = new CustomFavorPlayerRulesFactory();
    Game g = new Game(factory);
    View v = new EnglishView();
    Player ctrl = new Player(g, v);

    while (ctrl.play()) {
    }
  }
}
