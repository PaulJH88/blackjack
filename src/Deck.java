import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class Deck {

	ArrayList<Card> deck;
	ArrayList<Suit> suits;
	ArrayList<String> cardValues;
	
	public Deck()
	{
		deck = new ArrayList<Card>();
		suits = new ArrayList<Suit>();
		cardValues = new ArrayList<String>();
		createDeck();
	}
	
	private void createDeck()
	{
		Suit spades = new Suit(Suit.Name.SPADES, Suit.SuitColor.BLACK);
		Suit diamonds = new Suit(Suit.Name.DIAMONDS, Suit.SuitColor.RED);
		Suit clubs = new Suit(Suit.Name.CLUBS, Suit.SuitColor.BLACK);
		Suit hearts = new Suit(Suit.Name.HEARTS, Suit.SuitColor.RED);
		suits.add(spades);
		suits.add(diamonds);
		suits.add(clubs);
		suits.add(hearts);

		cardValues.add("Two");
		cardValues.add("Three");
		cardValues.add("Four");
		cardValues.add("Five");
		cardValues.add("Six");
		cardValues.add("Seven");
		cardValues.add("Eight");
		cardValues.add("Nine");
		cardValues.add("Ten");
		cardValues.add("Jack");
		cardValues.add("Queen");
		cardValues.add("King");
		cardValues.add("Ace");
		
		for (Suit suit : suits)
		{
			for (String card : cardValues)
			{
				int cardValue = 0;
				switch (card.toString()) {
					case "Two": cardValue = 2;
					break;
					case "Three": cardValue = 3;
					break;
					case "Four": cardValue = 4;
					break;
					case "Five": cardValue = 5;
					break;
					case "Six": cardValue = 6;
					break;
					case "Seven": cardValue = 7;
					break;
					case "Eight": cardValue = 8;
					break;
					case "Nine": cardValue = 9;
					break;
					case "Ten": cardValue = 10;
					break;
					case "Jack": cardValue = 10;
					break;
					case "Queen": cardValue = 10;
					break;
					case "King": cardValue = 10;
					break;
					case "Ace": cardValue = 11;
					break;
				}
				Card newCard = new Card(suit, card, cardValue);
				deck.add(newCard);
			}
		}
		
		shuffleDeck();
	}
	
	private void shuffleDeck()
	{
		int shuffles = 0;
		Random rand = new Random();
		
		while(shuffles < 3)
		{
			for (int c = 0; c < deck.size(); c++)
			{
				int randNum = rand.nextInt(deck.size()-1);
				Card firstCard = deck.remove(c);
				Card secondCard = deck.remove(randNum);
				
				deck.add(randNum, firstCard);
				deck.add(c, secondCard);
			}
			shuffles++;
		}
	}
	
	public Card dealCard(int show)
	{
		Card retVal = deck.remove(0);
		if (deck.size() > 0)
		{
			if (show > 0)
			{
				retVal.showCard();
			}
			return retVal;
		}
		else
			return null;
	}
	
	public String toString()
	{
		String retVal = "";
		for (Card card : deck)
		{
			retVal += card;
		}
		
		return retVal;
	}

}
