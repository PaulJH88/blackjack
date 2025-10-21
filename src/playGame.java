import java.util.Scanner;

public class playGame {

	final static int numRow = 7;
	final static int numCol = 7;
	final static int maxCards = 50;

	public static void main(String[] args) {

		Scanner console = new Scanner(System.in);
		boolean quit = false;
		int bank = 50000;
		
		while(!quit)
		{
			System.out.println("Current Bank: " + bank + " Place your wager!");
			boolean playerBlackjack = false;
			boolean dealerBlackjack = false;
			int wager = console.nextInt();
			int response;
			
			if (bank >= wager)
			{
				boolean handOver = false;
				int numPlayers = Integer.parseInt(args[0]);
				int dealer = numPlayers;
				Deck deck = new Deck();
				Hand[] gameBoard = initGame(deck, numPlayers);

				for (int player = 0; player < numPlayers; player++)
				{
					System.out.println("Players Cards: \n" + gameBoard[player].getCards(0));
				}
				
				System.out.println("Dealers Cards: \n" + gameBoard[numPlayers].getCards(1));

				int dealerValue = gameBoard[dealer].getValue();
				int playerValue = gameBoard[dealer-1].getValue();
				
				if (dealerValue == 21 && playerValue < 21)
				{
					System.out.println("Dealer blackjack");
					dealerBlackjack = true;
				}
				else if (playerValue == 21)
				{
					System.out.println("Player blackjack");
					playerBlackjack = true;
				}
				else
				{
					System.out.println("Hit(1) or stand(0)?");
					response = console.nextInt();
					while (response != 0 && !handOver)
					{
						gameBoard[dealer-1].addCard(deck.dealCard(1)); 
						playerValue = gameBoard[dealer-1].getValue();
						
						if (playerValue <= 21)
						{
							System.out.println("Players Cards: \n" + gameBoard[numPlayers-1].getCards(0));
							System.out.println("Hit(1) or stand(0)?");
							response = console.nextInt();
						}
						else
						{
							System.out.println("Players Cards: \n" + gameBoard[numPlayers-1].getCards(0));
							System.out.println("Busted: " + playerValue);
							handOver = true;
						}

					}
					
					while(dealerValue < 17)
					{
						gameBoard[dealer].addCard(deck.dealCard(1));
						dealerValue = gameBoard[dealer].getValue();
						
						if (dealerValue > 21)
						{
							System.out.println("Dealer Busts!");
						}
					}
					
					System.out.println("Dealers Cards: \n" + gameBoard[numPlayers].getCards(0));
				}
				
				
				System.out.println("Player value: " + playerValue);
				System.out.println("Dealer value: " + dealerValue);
				
				if (playerBlackjack && !dealerBlackjack)
				{
					bank += wager*1.5;
				}
				else if ((playerValue > dealerValue && playerValue <= 21) || dealerValue > 21)
				{
					System.out.println("Player wins");
					bank += wager;
				}
				else if (playerValue == dealerValue)
					System.out.println("Tie");
				else if (dealerValue <= 21)
				{
					System.out.println("Dealer wins");
					bank -= wager;
				}
					
				
				System.out.println("Press 1 to play again, or 0 to end");
				response = console.nextInt();
				if (response != 1)
				{
					quit = true;
				}
			}
		}
		
		
		console.close();

	}
	
	private static Hand[] initGame(Deck deck, int numPlayers)
	{
		Hand[] hands = new Hand[numPlayers+1];
		
		for (int h = 0; h < numPlayers+1; h++)
		{
			hands[h] = new Hand();
		}
		
		for (int cardsDealt = 0; cardsDealt < 2; cardsDealt++)
		{
			for (int currentPlayer = 0; currentPlayer < numPlayers+1; currentPlayer++)
			{
				Card currentCard = deck.dealCard(0);
				if (cardsDealt == 1)
				{
					currentCard.showCard();
				}
				hands[currentPlayer].addCard(currentCard);
			}
		}
		
		return hands;
	}
}
