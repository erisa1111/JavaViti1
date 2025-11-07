package projekti_Merjemes;

/*import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CurrencyConverterView {
	private Scanner scanner;

	public CurrencyConverterView() {
		scanner = new Scanner(System.in);
	}

	public void displayMenu() {
		System.out.println("Currency Converter");
		System.out.println("------------------");
		System.out.println("Available currencies: USD, EUR, GBP, AUD, CAD, CHF, CNY, JPY, KRW, MXN, NZD, RUB");
	}

	public String getFromCurrency() {
		while (true) {
			System.out.println("Enter the currency you are converting from:");
			String currency = scanner.nextLine().toUpperCase();
			if (isValidCurrency(currency)) {
				return currency;
			} else {
				System.err.println("Invalid currency: " + currency);
			}
		}
	}

	public String getToCurrency() {
		while (true) {
			System.out.println("Enter the currency you are converting to:");
			String currency = scanner.nextLine().toUpperCase();
			if (isValidCurrency(currency)) {
				return currency;
			} else {
				System.err.println("Invalid currency: " + currency);
			}
		}
	}

	public double getAmount() {
		while (true) {
			System.out.println("Enter the amount you want to convert:");
			String input = scanner.nextLine();
			try {
				return Double.parseDouble(input);
			} catch (NumberFormatException e) {
				System.err.println("Invalid amount: " + input);
			}
		}
	}

	public void displayResult(double result, String fromCurrency, String toCurrency, double amount) {
		System.out.printf("%.2f %s = %.2f %s%n", amount, fromCurrency, result, toCurrency);
	}

	
	 * private boolean isValidCurrency(String currency) { return
	 * currency.equals("USD") || currency.equals("EUR") || currency.equals("GBP")||
	 * currency.equals("AUD")|| currency.equals("CAD")|| currency.equals("CHF")||
	 * currency.equals("CNY")|| currency.equals("JPY")|| currency.equals("KRW")||
	 * currency.equals("MXN")|| currency.equals("NZD")|| currency.equals("RUB") ; }
	 
	private static final Set<String> VALID_CURRENCIES = new HashSet<>(
			Arrays.asList("USD", "EUR", "GBP", "AUD", "CAD", "CHF", "CNY", "JPY", "KRW", "MXN", "NZD", "RUB"));

	private boolean isValidCurrency(String currency) {
		return VALID_CURRENCIES.contains(currency);
	}


}*/
