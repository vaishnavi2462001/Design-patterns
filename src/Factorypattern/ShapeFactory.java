package Factorypattern;

public class ShapeFactory {
public Shape getShape(String type) {
	return switch(type) {
	
	case "circle"->new Circle();
	case "rectangle"->new Rectangle();
	case "square"->new Square();
	default->throw new IllegalArgumentException("unknown shape");
	
	};
	
}
}
