package ar.edu.unq.po2.tp3;

import java.util.ArrayList;
import java.util.List;

public class Multioperator {
	List<Integer> numbers = new ArrayList<Integer>();
	
	public Multioperator() {	
	}
	
	public Multioperator(List<Integer> _numbers) {
		this.numbers= _numbers;
	}
	
	public void setNumbers(List<Integer> numbersTest) {
		numbers= numbersTest;
	}
	
	public Integer sumAll() {		
//		return numbers
//						.stream()
//						.mapToInt(Integer::intValue)
//						.sum();
		
		return numbers
						.stream()
						.reduce((acumulador, numero) -> acumulador + numero)
						.orElse(0);
				
	}
	
	public Integer diffAll() {
		return numbers
						.stream()
						.reduce((decrementador, numero) -> decrementador - numero)
						.orElse(0);
	}
	
	public Integer multiplyAll() {
		return numbers
						.stream()
						.reduce((acumulador, numero) -> acumulador * numero)
						.orElse(0);
	}
}
