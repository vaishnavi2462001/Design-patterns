package Commandpattern;

public class RemoteControl {
	private Command slot;
	public void setcommand(Command command) {
		this.slot=command;
	}
	public void buttonwaspressed() {
		slot.execute();
	}

}
