public class Card {

	private Suit suit;
	private String name;
	private int value;
	private boolean hidden;
	
	public Card(Suit suit, String name, int value)
	{
		this.suit = suit;
		this.name = name;
		this.value = value;
		this.hidden = true;
	}
	
	public void showCard()
	{
		this.hidden = false;
	}
	
	public boolean isHidden()
	{
		return this.hidden;
	}
	
	public int getValue()
	{
		return value;
	}
	
	public Suit getSuit()
	{
		return suit;
	}
	
	public String toString()
	{
		return name + " of " + suit.toString();
	}

}
