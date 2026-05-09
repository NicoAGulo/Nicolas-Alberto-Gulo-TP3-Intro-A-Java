package ar.edu.unq.po2.tp3;

import java.util.ArrayList;
import java.util.List;

public class Counter {
	private List<Integer> numbers = new ArrayList<Integer>();
	
	public Counter(List<Integer> numberList) {
		this.numbers=numberList;
	}
	
	public Counter() {
	}
	
	public Integer getEvenOcurrences() {
		return (int) numbers
						.stream()
						.filter(n -> n % 2 == 0)
						.count();
	}
	
	public Integer getOddOcurrences() {
		return (int) numbers
								.stream()
								.filter(n -> n % 2 == 1)
								.count();
	}
	
	public Integer countMultiplesOf(Integer _number) {
		return (int) numbers
							.stream()
							.filter(n -> n % _number == 0)
							.count();
							
	}

	public void addNumber(int i) {
		numbers.add(i);
	}
	
}
