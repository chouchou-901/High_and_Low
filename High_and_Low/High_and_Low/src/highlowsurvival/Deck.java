
package highlowsurvival;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

    private List<Card> cards;
    private int currentIndex;

    public Deck() {
        reset();
    }

    // 52枚のカードを作成してシャッフル
    public void reset() {

        cards = new ArrayList<>();

        String[] suits = {
            "♥", "♠", "♦", "♣"
        };

        String[] ranks = {
            "2", "3", "4", "5", "6", "7",
            "8", "9", "10", "J", "Q", "K", "A"
        };

        for (String suit : suits) {

            for (int i = 0; i < ranks.length; i++) {

                cards.add(
                    new Card(suit, ranks[i], i + 2)
                );
            }
        }

        Collections.shuffle(cards);

        currentIndex = 0;
    }

    // 次のカードを引く
    public Card drawCard() {

        if (currentIndex >= cards.size()) {
            return null;
        }

        return cards.get(currentIndex++);
    }

    // 残りカード数
    public int getRemainingCount() {
        return cards.size() - currentIndex;
    }

    // すでに引いたか確認
    public boolean isDrawn(Card card) {

        int index = cards.indexOf(card);

        return index >= 0 && index < currentIndex;
    }

    // 残りカード一覧
    public List<Card> getRemainingCards() {

        return new ArrayList<>(
            cards.subList(currentIndex, cards.size())
        );
    }

    // すべてのカード一覧
    public List<Card> getAllCards() {
        return new ArrayList<>(cards);
    }
}
