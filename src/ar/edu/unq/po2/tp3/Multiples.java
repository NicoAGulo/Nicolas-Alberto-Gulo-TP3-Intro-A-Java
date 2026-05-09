package ar.edu.unq.po2.tp3;

import java.util.ArrayList;
import java.util.List;

public class Multiples {

	//Minimo Comun Multiplo
	private Integer lowerBound = 0;
	private Integer upperBound = 1000;
	
	public Multiples() {
	}
	
	public Multiples(Integer _lowerBound, Integer _upperBound) {
		this.lowerBound= _lowerBound;
		this.upperBound= _upperBound;
	}
	
	public Integer greatestMultipleInRange(Integer firstInputValue, Integer secondInputValue) {
//		this.validateGretestMultipleInRange(firstInputValue, secondInputValue);
		Integer mcm = firstInputValue * secondInputValue;
		Integer maxProduct = (int)(upperBound / mcm);
		
		return maxProduct*mcm;
	}

//	private void validateGretestMultipleInRange(Integer firstInputValue, Integer secondInputValue) {
//		// TODO Auto-generated method stub
//		
//	}
		

}
