/*
 * Copyright 2015-2025 the original author or authors.
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License v2.0 which
 * accompanies this distribution and is available at
 *
 * https://www.eclipse.org/legal/epl-v20.html
 */

package com.example.project;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculatorTests {

	@Test
	@DisplayName("1 + 1 = 2")
	void addsTwoNumbers() {
		Calculator calculator = new Calculator();
		assertEquals(2, calculator.add(1, 1), "1 + 1 should equal 2");
	}

	@ParameterizedTest(name = "{0} + {1} = {2}", quoteTextArguments = false)
	@CsvSource(textBlock = """
			0,    1,   1
			1,    2,   3
			49,  51, 100
			1,  100, 101
			""")
	void add(int first, int second, int expectedResult) {
		Calculator calculator = new Calculator();
		assertEquals(expectedResult, calculator.add(first, second),
				() -> first + " + " + second + " should equal " + expectedResult);
	}

	// autres tests...
	// test substract
	@Test
	@DisplayName("5 - 3 = 2")
	void subtractsTwoNumbers() {
		Calculator calculator = new Calculator();
		assertEquals(2, calculator.subtract(5, 3), "5 - 3 should equal 2");
	}
	 
	// test multiply
	@Test
	@DisplayName("4 * 2 = 8")
	void multipliesTwoNumbers() {
		Calculator calculator = new Calculator();
		assertEquals(8, calculator.multiply(4, 2), "4 * 2 should equal 8");
	}
	// test divide
	@Test
	@DisplayName("8 / 2 = 4")
	void dividesTwoNumbers() {
		Calculator calculator = new Calculator();
		assertEquals(4, calculator.divide(8, 2), "8 / 2 should equal 4");
	}
	// condition de division par zéro
	@Test
	@DisplayName("Division by zero should throw IllegalArgumentException")
	void divisionByZeroShouldThrowException() {
		Calculator calculator = new Calculator();
		try {
			calculator.divide(8, 0);
		} catch (IllegalArgumentException e) {
			assertEquals("Division by zero is not allowed.", e.getMessage());
		}
	}
	// autre condition de division par zéro
	@Test
	@DisplayName("Division by zero should throw IllegalArgumentException - alternative test")
	void divisionByZeroShouldThrowExceptionAlternative() {
		Calculator calculator = new Calculator();
		IllegalArgumentException exception = org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> {
			calculator.divide(10, 0);
		});
		assertEquals("Division by zero is not allowed.", exception.getMessage());
	}


	
}
