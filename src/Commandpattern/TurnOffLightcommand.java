package Commandpattern;

public class TurnOffLightcommand implements Command{
	
Light light;
	
	public TurnOffLightcommand(Light light) {
		this.light=light;
	}
	
	public void execute() {
		light.off();
	}
	
	public void undo() {
		light.on();
		
	}
	
}
