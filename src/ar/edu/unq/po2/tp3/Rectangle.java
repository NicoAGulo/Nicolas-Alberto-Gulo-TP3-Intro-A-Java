package ar.edu.unq.po2.tp3;


public class Rectangle {
	Pointer vertexOrigin;
	Integer baseLength;
	Integer altitudeLength;
	
	//La construccion de este rectangulo es a partir de un punto cardinal (1er parametro)
	//En los siguientes 2 parametros se le pasa largo de la base y la altura del mismo
	
	public Rectangle (Pointer vertexOrigin, Integer _baseLength, Integer _altitudeLength) {
		this.vertexOrigin= vertexOrigin;
		this.baseLength= _baseLength;
		this.altitudeLength = _altitudeLength;
	}
	
	public Rectangle() {
		
	}

	public Integer getArea() {
		return baseLength*altitudeLength;
	}

	public Integer getPerimeter() {
		return (baseLength*2)+(altitudeLength*2);
	}
	
	public String getOrientation() {
		if (baseLength>altitudeLength) {
			return "horizontal";
		} else{
			return "vertical";
		}
	}
	
	
	
	
	
	

}
