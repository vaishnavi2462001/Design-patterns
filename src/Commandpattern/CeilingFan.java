package Commandpattern;

public class CeilingFan {
	public static final int HIGH=3;
	public static final int MED=2;
	public static final int LOW=1;
	public static final int OFF=0;
	
	public String location;
	private int speed;
	
	public CeilingFan(String location) {
		this.location=location;
		speed=OFF; //by default
	}
	
	public void high() {
		speed=HIGH;
		System.out.println("speed set to HIGH at location "+location);
	}
	
	public void med() {
		speed=MED;
		System.out.println("speed set to MEDIUM at location "+location);
	}
	
	public void low() {
		speed=LOW;
		System.out.println("speed set to LOW at location "+location);
	}
	
	public void off() {
		speed=OFF;
		System.out.println("speed set to OFF at location "+location);
	}
	
	public int getspeed() {
		return speed;
	}
}
