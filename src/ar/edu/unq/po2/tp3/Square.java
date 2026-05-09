package ar.edu.unq.po2.tp3;

public class Square extends Rectangle {
////	INVESTIGAR PORQUE NECESITO ESTO EN MI SUBCLASE
//	public Square(Pointer vertexOrigin, Integer _baseLength, Integer _altitudeLength) {
//		super(vertexOrigin, _baseLength, _altitudeLength);
//		// TODO Auto-generated constructor stub
//	}

	Integer lengthSide;
	
	public Square(Pointer _vertexOrigin, Integer _lengthSide) {
		this.vertexOrigin = _vertexOrigin;
		this.baseLength = _lengthSide;
		this.altitudeLength = _lengthSide;
	}
	
	@Override
	public Integer getArea() {
		return baseLength*altitudeLength;
	}
	
	@Override
	public Integer getPerimeter() {
		return (baseLength*2)+(altitudeLength*2);
	}
	
	@Override
	public String getOrientation() {
		return "Square (Uniform)";
	}
	
	
		
}
