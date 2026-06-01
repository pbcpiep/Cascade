package project;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

import org.junit.jupiter.api.Test;

//IMPORT THIS WHEN READY import projectoneA.SEProj1;

/**
 * Tests to see if output matches the exact text of the sample run given for
 * project 1 on moodle.
 * 
 * Note that if you create new Scanner objects in different classes, this won't
 * work, since the first Scanner object you create will consume the entire input
 * String. You would need to pass around the same Scanner object to all classes
 * that need one (which would require a refactoring of its own).
 * 
 * You may want to simply supply the input sequence and then run a diff between
 * your existing console output and your new console output to ensure you didn't
 * alter behavior by refactoring.
 * 
 * This isn't a great way to test, but is better than nothing.
 * 
 * @author gosnat
 *
 */
class ZProject2Test {

	@Test
	void testSystemInSystemOut() throws UnsupportedEncodingException {

		// create a fake input stream from a String
		InputStream fakein = new ByteArrayInputStream(getInputString().getBytes("UTF-8"));
		// and set that as System.in
		System.setIn(fakein);
		// and set System.out to this OutputStream so we can collect the output
		ByteArrayOutputStream outContent = new ByteArrayOutputStream();
		System.setOut(new PrintStream(outContent));

		Driver.main(null);

		// And now lets compare the output to our known correct output
		String[] systemoutStrings = outContent.toString().split("\r\n|\n\r|\n|\r");

		String[] oracleoutStrings = getOutputString().split("\r\n|\n\r|\n|\r");
		assertEquals(oracleoutStrings.length, systemoutStrings.length,
				"System.out length doesn't match oracle" + outContent.toString());
		for (int i = 0; i < systemoutStrings.length; i++) {
			assertEquals(oracleoutStrings[i], systemoutStrings[i], "System.out print didn't match oracle at line " + i);
		}

	}

	/**
	 * The input sequence shown on Moodle for project 1
	 * 
	 * @return a space delimited input String
	 */
	private String getInputString() {
		return "10 " + "1 " + "cat " + "ball " + "tiger " + "hose " + "horse " + "quit " + "3 " + "4 " + "2 "
				+ "yellow " + "hat " + "trumpet " + "quit " + "3 " + "1 " + "rain " + "quit " + "3 " + "4 " + "5 "
				+ "3 " + "8 " + "4 " + "9 ";
	}

	/**
	 * The output shown on Moodle for the sample run of project 1
	 * 
	 * @return the output (including carriage returns) string
	 */
	private String getOutputString() {
		return "String List Menu\r\n" + "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n"
				+ "3: Print List 1\r\n" + "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n"
				+ "7: Clear List 1\r\n" + "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n"
				+ "Please select a valid option\n" + "\r\n" + "String List Menu\r\n" + "1: Enter words into List 1\r\n"
				+ "2: Enter words into List 2\r\n" + "3: Print List 1\r\n" + "4: Print List 2\r\n"
				+ "5: Sort List 1\r\n" + "6: Sort List 2\r\n" + "7: Clear List 1\r\n" + "8: Clear List 2\r\n"
				+ "9: Quit\r\n" + "Please pick an option:\r\n" + "\n" + "Enter words into List 1 one at a time\r\n"
				+ "Enter the word \"quit\" to stop\r\n" + "\n"
				+ "Enter word 1: Enter word 2: Enter word 3: Enter word 4: Enter word 5: Enter word 6: \r\n"
				+ "String List Menu\r\n" + "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n"
				+ "3: Print List 1\r\n" + "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n"
				+ "7: Clear List 1\r\n" + "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n"
				+ "List 1 is {cat, ball, tiger, hose, horse}\n\r" + "\n" + "String List Menu\r\n"
				+ "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n" + "3: Print List 1\r\n"
				+ "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n" + "7: Clear List 1\r\n"
				+ "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n" + "List 2 is {}\n\r" + "\n"
				+ "String List Menu\r\n" + "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n"
				+ "3: Print List 1\r\n" + "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n"
				+ "7: Clear List 1\r\n" + "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n" + "\n"
				+ "Enter words into List 2 one at a time\r\n" + "Enter the word \"quit\" to stop\r\n" + "\n"
				+ "Enter word 1: Enter word 2: Enter word 3: Enter word 4: \r\n" + "String List Menu\r\n"
				+ "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n" + "3: Print List 1\r\n"
				+ "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n" + "7: Clear List 1\r\n"
				+ "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n"
				+ "List 1 is {cat, ball, tiger, hose, horse}\n\r" + "\n" + "String List Menu\r\n"
				+ "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n" + "3: Print List 1\r\n"
				+ "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n" + "7: Clear List 1\r\n"
				+ "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n" + "\n"
				+ "Enter words into List 1 one at a time\r\n" + "Enter the word \"quit\" to stop\r\n" + "\n"
				+ "Enter word 6: Enter word 7: \r\n" + "String List Menu\r\n" + "1: Enter words into List 1\r\n"
				+ "2: Enter words into List 2\r\n" + "3: Print List 1\r\n" + "4: Print List 2\r\n"
				+ "5: Sort List 1\r\n" + "6: Sort List 2\r\n" + "7: Clear List 1\r\n" + "8: Clear List 2\r\n"
				+ "9: Quit\r\n" + "Please pick an option:\r\n" + "List 1 is {cat, ball, tiger, hose, horse, rain}\n\r"
				+ "\n" + "String List Menu\r\n" + "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n"
				+ "3: Print List 1\r\n" + "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n"
				+ "7: Clear List 1\r\n" + "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n"
				+ "List 2 is {yellow, hat, trumpet}\n\r" + "\n" + "String List Menu\r\n"
				+ "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n" + "3: Print List 1\r\n"
				+ "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n" + "7: Clear List 1\r\n"
				+ "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n" + "List 1 is now sorted.\n\r"
				+ "\n" + "String List Menu\r\n" + "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n"
				+ "3: Print List 1\r\n" + "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n"
				+ "7: Clear List 1\r\n" + "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n"
				+ "List 1 is {ball, cat, horse, hose, rain, tiger}\n\r" + "\n" + "String List Menu\r\n"
				+ "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n" + "3: Print List 1\r\n"
				+ "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n" + "7: Clear List 1\r\n"
				+ "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n" + "List 2 is now empty\n\r"
				+ "\n" + "String List Menu\r\n" + "1: Enter words into List 1\r\n" + "2: Enter words into List 2\r\n"
				+ "3: Print List 1\r\n" + "4: Print List 2\r\n" + "5: Sort List 1\r\n" + "6: Sort List 2\r\n"
				+ "7: Clear List 1\r\n" + "8: Clear List 2\r\n" + "9: Quit\r\n" + "Please pick an option:\r\n"
				+ "List 2 is {}\n\r" + "\n" + "String List Menu\r\n" + "1: Enter words into List 1\r\n"
				+ "2: Enter words into List 2\r\n" + "3: Print List 1\r\n" + "4: Print List 2\r\n"
				+ "5: Sort List 1\r\n" + "6: Sort List 2\r\n" + "7: Clear List 1\r\n" + "8: Clear List 2\r\n"
				+ "9: Quit\r\n" + "Please pick an option:\r\n";
	}

}
