package projekti_Merjemes;

/*import java.util.Scanner;

public class CurrencyConverterController {
	private CurrencyExchangeRateService exchangeRateService;
	private CurrencyConverterView view;

	public CurrencyConverterController(CurrencyExchangeRateService conversionRateService, CurrencyConverterView view) {
		this.exchangeRateService = conversionRateService;
		this.view = view;
	}

	public void run() {
		while (true) {
			view.displayMenu();
			String fromCurrency = view.getFromCurrency();
			String toCurrency = view.getToCurrency();
			double amount = 0;
			try {
				amount = view.getAmount();
			} catch (NumberFormatException e) {
				System.err.println("Invalid amount: " + e.getMessage());
				// continue; // restart the loop if input is invalid
			}
			try {
				double rate = exchangeRateService.getExchangeRate(fromCurrency, toCurrency);
				double result = amount * rate;
				view.displayResult(result, fromCurrency, toCurrency, amount);
			} catch (IllegalArgumentException e) {
				System.err.println("Invalid currency: " + e.getMessage());
			}
			System.out.println("Press enter to perform another conversion, or type 'q' to quit:");
			Scanner scanner = new Scanner(System.in);
			String input = scanner.nextLine().trim();
			if (input.equalsIgnoreCase("q")) {
				break;
			}
		}
	}

	public static void main(String[] args) {
		CurrencyExchangeRateService conversionRateService = new CurrencyExchangeRateService();
		CurrencyConverterView view = new CurrencyConverterView();
		CurrencyConverterController controller = new CurrencyConverterController(conversionRateService, view);
		CurrencyConverterGUI converter = new CurrencyConverterGUI(conversionRateService, view);
		//converter.setVisible(true);
		controller.run();
	}

}*/
