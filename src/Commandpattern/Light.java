package Commandpattern;

public class Light {
	private String location;
	public Light(String location) {
		this.location=location;
	}
	public void on() {
		System.out.println("lights turned ON at location "+location);
	}
	public void off() {
		System.out.println("lights turned OFF at location"+location);
	}
}
