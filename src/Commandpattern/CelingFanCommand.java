package Commandpattern;

public class CelingFanCommand implements Command{
	
	CeilingFan ceilingfan;
	int prevspeed;
	
	public CelingFanCommand(CeilingFan ceilingfan) {
		this.ceilingfan=ceilingfan;
	}
	
	public void execute() {
		prevspeed=ceilingfan.getspeed();
		ceilingfan.high();
	}

	
	public void undo() {
		if(prevspeed==ceilingfan.HIGH) {
			ceilingfan.high();
		}
		else if(prevspeed==ceilingfan.MED) {
			ceilingfan.med();
		}
		if(prevspeed==ceilingfan.LOW) {
			ceilingfan.low();
		}
		if(prevspeed==ceilingfan.OFF) {
			ceilingfan.off();
		}
		
	}
	

}
