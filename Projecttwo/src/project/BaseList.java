package project;

import java.util.ArrayList;
import java.util.List;

/**
 * This is the generic class so that ArrayList and NumberList can both have
 * something to work off of (since they share methods)
 * 
 * @param <T>
 */
public abstract class BaseList<T> {
	// This line creates a list that the other classes can inherit from
	/* Protected so subclasses(StringList, NumberList) */
	protected List<T> items = new ArrayList<T>();

	/**
	 * clears desired list
	 */
	public void clear() {
		items.clear();
	}

	/**
	 * This method adds the Braces at the front and back * @return will return empty
	 * braces if no items are given and will return the list inside the braces if
	 * there are choices given
	 */
	public String toBraceList() {
		if (items.isEmpty()) {
			return "{}";
		} else {
			List<String> stringItems = new ArrayList<>();

			// loop through the items for whatever type it is
			for (T item : items) {
				stringItems.add(item.toString());
			}

			return "{" + String.join(", ", stringItems) + "}";
		}

	}

}
