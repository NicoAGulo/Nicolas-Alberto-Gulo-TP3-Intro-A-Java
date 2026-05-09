package ar.edu.unq.po2.tp3;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unq.po2.tp3.Counter;

//Punto 2
public class Disassembler {
//	private List<Integer> numbers = new ArrayList<Integer>();
	
	public Disassembler() {
		
	}
	
	public Integer mostEven(ArrayList<Integer> numbers) {
		
		return numbers
						.stream()
						.reduce((n1, n2) -> this.evenestBetween(n1, n2))
						.orElse(null);
	}
	
	public Integer evenOcurrencesIn(Integer number) {
		List<Integer> splittedNumbers = new ArrayList<Integer>();
		Integer temporal = number;
		
		while(temporal >0) {
			splittedNumbers.add(temporal % 10);
			temporal -= temporal % 10;
			temporal /= 10;
		}
				
		Counter counter = new Counter(splittedNumbers);
		
		return counter.getEvenOcurrences();
	}
	
	public Integer evenestBetween(Integer number1, Integer number2) {
		return (this.evenOcurrencesIn(number1) > this.evenOcurrencesIn(number2)) ? number1 : number2;
	}
}
