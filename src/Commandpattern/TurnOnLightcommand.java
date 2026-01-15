package Commandpattern;

public class TurnOnLightcommand implements Command {

	Light light;
	
	public TurnOnLightcommand(Light light) {
		this.light=light;
	}
	
	public void execute() {
		light.on();
	}
	
	public void undo() {
		light.off();
		
	}
	 

}
