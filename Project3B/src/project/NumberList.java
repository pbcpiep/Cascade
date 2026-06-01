package project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Make the ArrayList into the type Number
 */
public class NumberList extends BaseList<Number> {
	/** Private arrayList that creates the list of words **/
	//private List<Number> items = new ArrayList<>();

	/**
	 * This takes the word user enters, checks if null or empty then adds its
	 * 
	 * @param String word the word the user enters
	 */
	public void addNumber(Number number) {
		if (number != null) {
			items.add(number);
		}

	}

	/**
	 * sorts the desired list
	 */
	public Number getLargestElement() {
		if (items.isEmpty()) {
			return null;
		}
		// Initialize first number to be the max
		Number max = items.get(0);
		for (int i = 1; i < items.size(); i++) {
			Number current = items.get(i);
			// checks if current's value if greater than the max
			// then current is now greater than max
			if (current.doubleValue() > max.doubleValue()) {
				max = current;
			}
		}
		return max;

	}
}
