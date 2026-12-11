
package highlowsurvival;

import java.util.List;

public class HighLowManager {

    private Deck deck;
    private Card currentCard;

    public HighLowManager() {
        deck = new Deck();
        currentCard = deck.drawCard();
    }

    // 現在のカード
    public Card getCurrentCard() {
        return currentCard;
    }

    // 残りカード一覧
    public List<Card> getRemainingCards() {
        return deck.getRemainingCards();
    }

    // すべてのカード一覧
    public List<Card> getAllCards() {
        return deck.getAllCards();
    }
    
 // カードがすでに引かれているか確認
    public boolean isDrawn(Card card) {
        return deck.isDrawn(card);
    }
    
    // 山札を取得
    public Deck getDeck() {
        return deck;
    }

    // 残りカード数
    public int getRemainingCount() {
        return deck.getRemainingCount();
    }

    // HIGHの倍率
    public double getHighMultiplier() {

        int count = 0;
        int currentValue = currentCard.getValue();

        for (Card card : deck.getRemainingCards()) {

            if (card.getValue() <= currentValue) {
                count++;
            }
        }

        return 1.0 + count * 0.1;
    }

    // LOWの倍率
    public double getLowMultiplier() {

        int count = 0;
        int currentValue = currentCard.getValue();

        for (Card card : deck.getRemainingCards()) {

            if (card.getValue() >= currentValue) {
                count++;
            }
        }

        return 1.0 + count * 0.1;
    }

    // 予想結果
    // true = WIN
    // false = LOSE
    public boolean predict(boolean high) {

        Card nextCard = deck.drawCard();

        if (nextCard == null) {
            return false;
        }

        int currentValue = currentCard.getValue();
        int nextValue = nextCard.getValue();

        boolean win;

        if (high) {
            win = nextValue >= currentValue;
        } else {
            win = nextValue <= currentValue;
        }

        currentCard = nextCard;

        return win;
    }

    // カードを最初からやり直す
    public void reset() {
        deck.reset();
        currentCard = deck.drawCard();
    }

    // 山札の状態
    public boolean isDeckEmpty() {
        return deck.getRemainingCount() == 0;
    }
}
