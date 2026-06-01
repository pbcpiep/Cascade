package project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is our receiver. Our class being commanded on. Does the work
 */
public class StringList extends BaseList<String>{
	/** Private arrayList that creates the list of words **/
	//DELETED this line which was the 
	//protected List<String> words = new ArrayList<>();

	/**
	 * This takes the word user enters, checks if null or empty then adds its
	 * 
	 * @param String word the word the user enters
	 */
	public void addWord(String word) {
		if (word != null & !word.isEmpty()) {
			items.add(word);

		}

	}

	/**
	 * sorts the desired list
	 */
	public void sort() {
		Collections.sort(items);
	}

}
