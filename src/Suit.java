
public class Suit {

	Name name;
	SuitColor suitColor;
	
	public Suit(Name name, SuitColor suitColor)
	{
		this.name = name;
		this.suitColor = suitColor;
	}
	
	public enum Name
	{
		SPADES,
		DIAMONDS,
		CLUBS,
		HEARTS
	}
	
	public enum SuitColor
	{
		BLACK,
		RED	
	}
	
	public Name getSuitName()
	{
		return name;
	}
	
	public SuitColor getSuitColor()
	{
		return suitColor;
	}
	
	public String toString()
	{
		return name.toString();
	}
}
