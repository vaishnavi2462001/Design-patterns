package Commandpattern;

public class Main {

	public static void main(String[] args) {
		RemoteControl remo=new RemoteControl();
		Light kitchenlight=new Light("Kitchen");
		TurnOnLightcommand kitchenlighton=new TurnOnLightcommand(kitchenlight);
		TurnOffLightcommand kitchenlightoff=new TurnOffLightcommand(kitchenlight);
		
		remo.setcommand(kitchenlighton);
		remo.buttonwaspressed();
		
		remo.setcommand(kitchenlightoff);
		remo.buttonwaspressed();
		

	}

}
