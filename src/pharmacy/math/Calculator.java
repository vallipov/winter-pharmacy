package pharmacy.math;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Calculator {
	private Calculator() {}

	public static String result(String first, String operation, String second) {
		BigDecimal a = number(first);
		BigDecimal b = number(second);
		BigDecimal value = switch (operation) {
			case "+" -> a.add(b);
			case "−" -> a.subtract(b);
			case "×" -> a.multiply(b);
			case "÷" -> a.divide(b, 2, RoundingMode.HALF_UP);
			default -> throw new IllegalArgumentException("Неизвестная операция");
		};
		return value.setScale(2, RoundingMode.HALF_UP).toPlainString();
	}

	private static BigDecimal number(String input) {
		return new BigDecimal(input.trim().replace(',', '.'));
	}
}
