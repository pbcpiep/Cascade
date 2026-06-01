package project;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {

		// Creates both of the lists for the RECEIVERS(back end logic)
		StringList list1 = new StringList();
		StringList list2 = new StringList();
		NumberList list3 = new NumberList();
		NumberList list4 = new NumberList();

		// Creates the INVOKER our UI

		// This scanner is for enterWords specifically
		Scanner inputScanner = new Scanner(System.in);

		ConsoleMenu menu = new ConsoleMenu("String and Number List Menu", inputScanner);

		// Now we create our command Objects
		
		menu.addMenuItem(new MenuItem("Enter words into List 1,", () -> {
			System.out.println("\nEnter Words into List 1 one at a time");
			System.out.println("Enter the word \"quit\" to stop");
			System.out.println();
			int index = 1;
			while (true) {
				System.out.println("Enter word: " + index++ + ": ");
				String word = inputScanner.next();
				if (word.equalsIgnoreCase("quit"))
					break;
				list1.addWord(word);// calls the back-end
			}
			System.out.println();
		}));

		// Uses lambda functions for each menuItem to increase better functionality
		menu.addMenuItem(new MenuItem("Print List 1",
				() -> System.out.println("List 1 contains: " + list1.toBraceList() + "\n")));
		menu.addMenuItem(new MenuItem("Sort List 1", () -> {
			list1.sort();
			System.out.println("List 1 has been sorted.\n");
		}));
		menu.addMenuItem(new MenuItem("Clear List 1", () -> {
			list1.clear();
			System.out.println("List 1 has been cleared.\n");
		}));
		// Commands for List 2
		menu.addMenuItem(new MenuItem("Enter words into List 2", () -> {
			System.out.println("\nEnter Words into List 2 one at a time");
			System.out.println("Enter the word \"quit\" to stop");
			System.out.println();
			int index = 1;
			while (true) {
				System.out.println("Enter word: " + index++ + ": ");
				String word = inputScanner.next();
				if (word.equalsIgnoreCase("quit"))
					break;
				list2.addWord(word);// calls the back-end
			}
			System.out.println();
		}));
		menu.addMenuItem(new MenuItem("Print List 2",
				() -> System.out.println("List 2 contains: " + list2.toBraceList() + "\n")));

		menu.addMenuItem(new MenuItem("Sort List 2", () -> {
			list2.sort();
			System.out.println("List 2 has been sorted.\n");
		}));

		menu.addMenuItem(new MenuItem("Clear List 2", () -> {
			list2.clear();
			System.out.println("List 2 has been cleared.\n");
		}));
		// Commands for List 3
		// THIS IS THE ENTER WORDS COMMAND
		// parses based on either being an int or a double
		menu.addMenuItem(new MenuItem("Enter Numbers into List 3", () -> {
			System.out.println("\nEnter numbers into List 3 one at a time");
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
					list3.addNumber(intVal);// calls the back-end
				} catch (NumberFormatException e1) {
					// this try's to parse to an double

					try {
						Double doubVal = Double.parseDouble(input);
						list3.addNumber(doubVal);
						// if its not an INT or a DOUBLE then it's an invalid number
					} catch (NumberFormatException e2) {
						System.out.println("Invalid number");
						index--;
					}
				}
				System.out.println();
			}
		}));
		menu.addMenuItem(new MenuItem("Print List 3",
				() -> System.out.println("List 3 contains: " + list3.toBraceList() + "\n")));

		menu.addMenuItem(new MenuItem("Clear List 3", () -> {
			list3.clear();
			System.out.println("List 3 has been cleared.\n");
		}));
		// Return number List 3 Command
		menu.addMenuItem(new MenuItem("Return Biggest number in List 3", () -> {
			Number largest = list3.getLargestElement();
			if (largest == null) {
				System.out.println("List is Empty");
			} else {
				System.out.println("Largest Number is " + largest);
			}
		}));
		// Commands
		menu.addMenuItem(new MenuItem("Print List 4",
				() -> System.out.println("List 3 contains: " + list4.toBraceList() + "\n")));

		menu.addMenuItem(new MenuItem("Clear List 4", () -> {
			list4.clear();
			System.out.println("List 3 has been cleared.\n");
		}));

		menu.addMenuItem(new MenuItem("Enter Numbers into List 4", () -> {
			System.out.println("\nEnter numbers into List 4 one at a time");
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
					list4.addNumber(intVal);// calls the back-end
				} catch (NumberFormatException e1) {
					// this try's to parse to an double

					try {
						Double doubVal = Double.parseDouble(input);
						list4.addNumber(doubVal);
						// if its not an INT or a DOUBLE then it's an invalid number
					} catch (NumberFormatException e2) {
						System.out.println("Invalid number");
						index--;
					}
				}
				System.out.println();
			}
		}));
		// Return number List 4 command
		menu.addMenuItem(new MenuItem("Return Biggest number in List 4", () -> {
			Number largest = list4.getLargestElement();
			if (largest == null) {
				System.out.println("List is Empty");
			} else {
				System.out.println("Largest Number is " + largest);
			}
		}));
		menu.run();
	}

}
