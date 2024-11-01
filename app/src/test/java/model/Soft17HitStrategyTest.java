package model;

import model.rules.Soft17HitStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class Soft17HitStrategyTest {

    private Soft17HitStrategy strategy;
    private Player dealer;

    @BeforeEach
    void setUp() {
        strategy = new Soft17HitStrategy();
        dealer = new Player();
    }

    @Test
    void testDoHitWhenScoreIsLessThan17() {
        // Dealer hand: 5, 7 (score = 12)
        dealer.dealCard(new Card.Mutable(Card.Color.Hearts, Card.Value.Five));
        dealer.dealCard(new Card.Mutable(Card.Color.Clubs, Card.Value.Seven));
        dealer.showHand();
        
        assertTrue(strategy.doHit(dealer), "Expected dealer to hit with score less than 17.");
    }

    @Test
    void testDoHitWhenScoreIsSoft17() {
        // Dealer hand: Ace, 6 (soft 17)
        dealer.dealCard(new Card.Mutable(Card.Color.Spades, Card.Value.Ace));
        dealer.dealCard(new Card.Mutable(Card.Color.Diamonds, Card.Value.Six));
        dealer.showHand();
        
        assertTrue(strategy.doHit(dealer), "Expected dealer to hit on soft 17.");
    }

    @Test
    void testDoNotHitWhenScoreIsHard17() {
        // Dealer hand: 10, 7 (hard 17)
        dealer.dealCard(new Card.Mutable(Card.Color.Hearts, Card.Value.Ten));
        dealer.dealCard(new Card.Mutable(Card.Color.Clubs, Card.Value.Seven));
        dealer.showHand();
        
        assertFalse(strategy.doHit(dealer), "Expected dealer not to hit on hard 17.");
    }

    @Test
    void testDoNotHitWhenScoreIsAbove17() {
        // Dealer hand: 10, 8 (score = 18)
        dealer.dealCard(new Card.Mutable(Card.Color.Hearts, Card.Value.Ten));
        dealer.dealCard(new Card.Mutable(Card.Color.Spades, Card.Value.Eight));
        dealer.showHand();
        
        assertFalse(strategy.doHit(dealer), "Expected dealer not to hit with score above 17.");
    }
}
