package Factorypattern;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ShapeFactory s=new ShapeFactory();
		Shape shape=s.getShape("rectangle");
		shape.draw();
	}

}
