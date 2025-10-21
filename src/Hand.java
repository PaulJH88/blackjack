import java.util.ArrayList;

public class Hand {
	ArrayList<Card> hand;
	int size;
	int value;
	
	public Hand()
	{
		hand = new ArrayList<Card>();
		size = 0;
		value = 0;
	}
	
	public void addCard(Card card)
	{
		hand.add(card);
		size++;
		value += card.getValue();
	}
	
	public String getCards(int playerType)
	{
		String retVal = "";
		if (playerType == 0)
		{
			for (Card card : hand)
			{
				retVal += card.toString();
				if (card.isHidden() == true)
				{
					retVal += "(Hidden)\n";
				}
				else
					retVal += "\n";
			}
		}
		else
		{
			for (Card card : hand)
			{
				if (card.isHidden() == true)
				{
					retVal += "(Hidden)\n";
				}
				else
					retVal += card.toString() + "\n";
			}
		}

		
		return retVal;
	}
	
	public int getSize()
	{
		return size;
	}
	
	public int getValue()
	{
		return value;
	}
}
