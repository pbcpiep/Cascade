package project;

/**
 * This is our commandClass MenuItem which only implements the command and
 * 
 */
public class MenuItem implements Command {

	private final String text;

	private final Command action;

	public MenuItem(String menuText, Command action) {
		this.text = menuText;
		this.action = action;
	}

	@Override
	public void execute() {
		action.execute();
	}

	public String toString() {
		return text;
	}

}
