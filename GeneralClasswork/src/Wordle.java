import java.util.*;

public class Wordle {
	static String RESET = "\u001B[0m";
	static String GREEN_BG  = "\u001B[42m\u001B[30m";  // black text on green
	static String YELLOW_BG = "\u001B[43m\u001B[30m";  // black text on yellow
	static String GRAY_BG   = "\u001B[100m\u001B[97m"; // white text on gray
	static boolean ANSI_Compatible = true;
	//need to make printing function	
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		Random rndGen = new Random();

		String[] words = {
				"APPLE", "BRAVE", "CHAIR", "CLOUD", "CRANE",
				"DANCE", "DREAM", "EARTH", "FLAME", "FRUIT",
				"GHOST", "GLASS", "GRAPE", "GREEN", "HEART",
				"HOUSE", "JUICE", "KNIFE", "LEMON", "LIGHT",
				"MAGIC", "MONEY", "MUSIC", "NIGHT", "OCEAN",
				"PAINT", "PAPER", "PARTY", "PEACE", "PHONE",
				"PIANO", "PILOT", "PLANT", "PLATE", "POWER",
				"QUEEN", "RIVER", "ROBOT", "SHARE", "SHEEP",
				"SMILE", "SNAKE", "SOUND", "SPACE", "SPORT",
				"STONE", "STORM", "SUGAR", "TABLE", "TIGER",
				"TRAIN", "TRUST", "VOICE", "WATCH", "WATER",
				"WHALE", "WORLD", "WRITE", "YOUTH", "ZEBRA"
		};


		System.out.println("Welcome to wordL! The game where you guess words in 6 tries!");
		System.err.println("In order for this program to display correctly, please type yes or no (Y/N)\nif the next up text is colorful or gibrish: ");
		System.out.println(color("Green", 'n') + " " + color("Yellow", 'w') + " " + color("Gray", 'y'));
		System.out.print("Y/N: ");

		char gibrishOrNotInp = scn.next().charAt(0);

		if (Character.toUpperCase(gibrishOrNotInp) == 'N') {
			ANSI_Compatible = false;
			System.out.println("Ok, things will be presented as following:\nWrong: {},\nIn the word: (),\nCorrect: []\nNot happy? Update your version of Eclipse because you are VERY outdated.\nWe do suppose that given you are using such an old version you are alreay in pension and have enough time to update your IDE. Good-Luck!");		
		}
		//display is set

		boolean wantsToPlay = true;
		while (wantsToPlay) {
			String word = words[rndGen.nextInt(words.length)];
//			System.out.println("Word: " + word);
			boolean allCorrect = false;
			int guessesMade = 0;
			while (guessesMade <= 6 && !allCorrect) {
				//while he still needs and can guess
				allCorrect = true;
				
				System.out.println("Guess a five letter word.");
				
				boolean isWordValid = false;
				
				String userWord = "";//it equals something just to make the ide quit about init-ing it.
				while (!isWordValid) {
					System.out.print("> ");
					userWord = scn.next();
					if (userWord.length() != 5) {
						System.out.println("That wan't 5 letters!");
					} else {
						isWordValid = true;
					}
				}
				//we have a valid word

				String temp = word;
				String[][] printQueue = new String[userWord.length()][2];//you cAN'T just print out.
				for (int indexOfLetterInUsersWord = 0; indexOfLetterInUsersWord < printQueue.length; indexOfLetterInUsersWord++) {
					printQueue[indexOfLetterInUsersWord][0] = Character.toString(userWord.charAt(indexOfLetterInUsersWord));
				} //basically putting the word inside of the print queue - and then the color will be added accordingly
				/*Somehow instead of the next block of commented code:
				 * base rule - black out both copies - also in guess word and also in the real word
				 * first go over and get spot ons, and then go and check for "in the word"s - keeping rule No.1*/


				for (int userLetterIndx = 0; userLetterIndx < userWord.length(); userLetterIndx++) {
					//going over each letter in the user's word
					for (int wordLetterIndx = 0; wordLetterIndx < temp.length(); wordLetterIndx++) {
						//checking the letter in the real word
						if (Character.toUpperCase(userWord.charAt(userLetterIndx)) == temp.charAt(wordLetterIndx)) {
							if (userLetterIndx == wordLetterIndx) {
								printQueue[userLetterIndx][1] = "n";
								temp = temp.substring(0, wordLetterIndx) + "0" + temp.substring(wordLetterIndx + 1);//delete used letter from real word
								userWord = userWord.substring(0, userLetterIndx) + "1" + userWord.substring(userLetterIndx+1);//delete letter from user word 
							}
						}			
					}
				}
				//all perfects are out from both words - guess and real
				for (int userLetterIndx = 0; userLetterIndx < userWord.length(); userLetterIndx++) {
					//going over each letter in the user's word
					for (int wordLetterIndx = 0; wordLetterIndx < temp.length(); wordLetterIndx++) {
						//checking the letter in the real word
						if (Character.toUpperCase(userWord.charAt(userLetterIndx)) == temp.charAt(wordLetterIndx)) {
							printQueue[userLetterIndx][1] = "w";//no need for if(not green) because it's a 0 so it won't equal it! This is for sure a displaced match!
							temp = temp.substring(0, wordLetterIndx) + "0" + temp.substring(wordLetterIndx + 1);//delete used letter from real word in its place in the real word
							userWord = userWord.substring(0, userLetterIndx) + "1" + userWord.substring(userLetterIndx+1);//delete letter from user word in its place
							//							System.out.println("temp:" + temp);
							//							System.out.println("user word" + userWord);
						}			
					}
				}
				//all the rest are grays
				for (int letterIndx = 0; letterIndx < printQueue.length; letterIndx++) {
					if (printQueue[letterIndx][1] != "n" && printQueue[letterIndx][1] != "w") {
						printQueue[letterIndx][1] = "y";
					}
				}
				for (int wrd2PrintIndx = 0; wrd2PrintIndx < printQueue.length; wrd2PrintIndx++) {
					switch (printQueue[wrd2PrintIndx][1]) {
					case "n":
						print(printQueue[wrd2PrintIndx][0].toLowerCase(), 'n');
						break;
					case "w":
						print(printQueue[wrd2PrintIndx][0].toLowerCase(), 'w');
						allCorrect = false;
						break;
					case "y":
						print(printQueue[wrd2PrintIndx][0].toLowerCase(), 'y');
						allCorrect = false;
						break;
					default:
						System.err.println("You are using a invalid color for this word.");
					}
				}

				//print() doesn't go down a line so:
				System.out.println();

				guessesMade++;//the user has made another guess. END, RECORDED - goes to top of loop
			}

			if (allCorrect) {
				System.out.println("Very good!");
			} else {
				System.out.println("Wrong! Aaand your guesses are up. \"Not today, maybe tommorow!\"");
			}
			System.out.println("The word was: " + word);
			System.out.println("Do you want to play again?");
			System.out.print("Y/N: ");
			char toPlayOrToNotPlay_OnWhatTheUngiudedUserHasToSay = scn.next().charAt(0);
			if (Character.toUpperCase(toPlayOrToNotPlay_OnWhatTheUngiudedUserHasToSay) == 'N') {
				wantsToPlay = false;
				System.out.println("May god be with you🖖🖖. Nice Playing!");
			} else {
				System.out.println("Alright! I like this attitude!");
			}
		}
		scn.close();
	}
	private static void print(String text, char color) {
		String ANSI_ColorCode;
		if (ANSI_Compatible) {
			switch (color) {
			case 'n':
				ANSI_ColorCode = "\u001B[42m\u001B[30m";  // black text on green
				break;
			case 'y':
				ANSI_ColorCode = "\u001B[100m\u001B[97m"; // white text on gray;
				break;
			case 'w':
				ANSI_ColorCode = "\u001B[43m\u001B[30m";
				break;
			default:
				ANSI_ColorCode = "";
				System.err.println("Use of unexsitant color in printing!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			}
			System.out.print(ANSI_ColorCode + text + "\u001B[0m");//that random gibrish is the reset code.
		} else {
			String first;
			String last;
			switch (color) {
			case 'n':
				first = " [";
				last = "] ";
				break;
			case 'y':
				first = " (";
				last = ") ";
				break;
			case 'w':
				first = " {";
				last = "} ";
				break;
			default:
				first = "";
				last = "";
				System.err.println("Use of unexsitant color in printing!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			}
			System.out.print(first + text + last);
		}
	}


	private static String color(String text, char color) {
		String ANSI_ColorCode;
		if (ANSI_Compatible) {
			switch (color) {
			case 'n':
				ANSI_ColorCode = "\u001B[42m\u001B[30m";  // black text on green
				break;
			case 'y':
				ANSI_ColorCode = "\u001B[43m\u001B[30m";
				break;
			case 'w':
				ANSI_ColorCode ="\u001B[100m\u001B[97m"; // white text on gray
				break;
			default:
				ANSI_ColorCode = "";
				System.err.println("Use of unexsitant color in printing!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			}
			return ANSI_ColorCode + text + "\u001B[0m";//that random gibrish is the reset code.
		} else {
			String first;
			String last;
			switch (color) {
			case 'n':
				first = " [";
				last = "] ";
				break;
			case 'y':
				first = " (";
				last = ") ";
				break;
			case 'w':
				first = " {";
				last = "} ";
				break;
			default:
				first = "";
				last = "";
				System.err.println("Use of unexsitant color in printing!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			}
			return first + text + last;
		}
	}
}
