package project;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * INVOKER This is the class that does the actual commanding.(triggers
 * functionality)
 */
public class ConsoleMenu {
	/** private string that has the title **/
	private final String title;
	/** private list of all the items **/
	private final List<MenuItem> items = new ArrayList<>();
	/** scanner to input userChoice **/
	// private final Scanner scanner = new Scanner(System.in);

	private final Scanner scanner;

	/**
	 * 
	 * @param title
	 */
	public ConsoleMenu(String title, Scanner scanner) {
		this.title = title;
		this.scanner = scanner;
	}

	/**
	 * 
	 * @param item
	 */
	public void addMenuItem(MenuItem item) {
		items.add(item);
	}

	public void run() {
		while (true) {
			displayMenu();
			int choice = getUserChoice();
			// This checks if our QUIT choice was chosen if so, QUIT
			if (choice == items.size() + 1) {
				System.out.println("Quitting...");
				break;
			}
			if (choice >= 1 && choice <= items.size()) {
				MenuItem selectedItem = items.get(choice - 1);
				selectedItem.execute();// executes the command
			} else {
				System.out.println("Invalid option. Please try again.\n");
			}

		}
	}

	/**
	 * This method displays the menu
	 */
	private void displayMenu() {
		System.out.println("\n" + title);
		for (int i = 0; i < items.size(); i++) {
			System.out.println((i + 1) + ":" + items.get(i).toString());
		}
		System.out.println((items.size() + 1) + ": Quit");

	}

	/**
	 * this method gets the users choice, parses the int if spelled out and returns
	 * it
	 * 
	 * @return the parsed number if correct if not -1 for an invalid option. since
	 *         or choice is not greater than one command won't execute
	 */
	private int getUserChoice() {
		System.out.print("Please pick an option: ");
		String input = scanner.next();
		try {
			return Integer.parseInt(input);
		} catch (NumberFormatException e) {
			return -1; // Return an invalid option
		}
	}

}
