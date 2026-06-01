package project;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {

		// Creates a list that will keep track of all the lists created.
		List<BaseList<?>> allLists = new ArrayList<>();

		// This scanner is for enterWords specifically
		Scanner inputScanner = new Scanner(System.in);

		// Creates the INVOKER our UI
		ConsoleMenu menu = new ConsoleMenu("String and Number List Menu", inputScanner);

		// Now we create our command Objects

		menu.addMenuItem(new MenuItem("Add String List", () -> {

			// 1. Create the new list (Receiver)
			StringList newList = new StringList();
			// Adds it to our tracker and gets the number of where we're at so far.
			allLists.add(newList);
			int listNum = allLists.size();

			menu.addMenuItem(new MenuItem("Enter words into List " + listNum, () -> {
				System.out.println("\nEnter Words into List " + listNum + " one at a time");
				System.out.println("Enter the word \"quit\" to stop");
				System.out.println();
				int index = 1;
				while (true) {
					System.out.println("Enter word: " + (index++) + ": "); // Fixed Print issue
					String word = inputScanner.next();
					if (word.equalsIgnoreCase("quit"))
						break;
					newList.addWord(word);// calls the back-end
				}
				System.out.println();
			}));

			// Uses lambda functions for each menuItem to increase better functionality
			menu.addMenuItem(new MenuItem("Print List " + listNum,
					() -> System.out.println("List " + listNum + " is: " + newList.toBraceList() + "\n")));
			// Sorts List
			menu.addMenuItem(new MenuItem("Sort List " + listNum, () -> {
				newList.sort();
				System.out.println("List " + listNum + " is now sorted.\n");
			}));
			// Clears List
			menu.addMenuItem(new MenuItem("Clear List " + listNum, () -> {
				newList.clear();
				System.out.println("List " + listNum + " is now empty.\n");
			}));
		}));
		// THIS IS THE ENTER WORDS COMMAND
		// parses based on either being an int or a double
		menu.addMenuItem(new MenuItem("Add Number List", () -> {

			// 1. Create the new list (Receiver)
			NumberList newList = new NumberList();
			// Adds it to our tracker and gets the number of where we're at so far.
			allLists.add(newList);
			int listNum = allLists.size();
			menu.addMenuItem(new MenuItem("Enter Numbers into List " + listNum, () -> {
				System.out.println("\nEnter numbers into List " + listNum + " one at a time");
				System.out.println("Enter the word \"quit\" to stop");
				System.out.println();
				int index = 1;
				// :)
				while (true) {
					System.out.println("Enter number: " + index++ + ": ");
					String input = inputScanner.next();
					if (input.equalsIgnoreCase("quit"))
						break;
					// this try's to parse to an int
					try {
						Integer intVal = Integer.parseInt(input);
						newList.addNumber(intVal);// calls the back-end
					} catch (NumberFormatException e1) {
						// this try's to parse to an double

						try {
							Double doubVal = Double.parseDouble(input);
							newList.addNumber(doubVal);
							// if its not an INT or a DOUBLE then it's an invalid number
						} catch (NumberFormatException e2) {
							System.out.println("Invalid number");
							index--;
						}
					}
					System.out.println();
				}
			}));
			menu.addMenuItem(new MenuItem("Print List " + listNum,
					() -> System.out.println("List" + listNum + " is " + newList.toBraceList() + "\n")));

			menu.addMenuItem(new MenuItem("Clear List " + listNum, () -> {
				newList.clear();
				System.out.println("List " + listNum + " is now cleared.\n");
			}));
			// Return biggest number List Command
			menu.addMenuItem(new MenuItem("Return Biggest number in List " + listNum, () -> {
				Number largest = newList.getLargestElement();
				if (largest == null) {
					System.out.println("List " + listNum + "is now Empty\n");
				} else {
					System.out.println("Largest Number in " + listNum + "is " + largest);
				}
			}));

		}));
		menu.run();
	}
}
