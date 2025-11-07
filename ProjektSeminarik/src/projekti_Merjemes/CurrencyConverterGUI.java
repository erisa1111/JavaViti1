package projekti_Merjemes;
/*import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;


public class CurrencyConverterGUI {
	private CurrencyExchangeRateService exchangeRateService;
	private CurrencyConverterView view;
	private JLabel fromLabel;
	private JComboBox<String> fromComboBox;
	private JLabel toLabel;
	private JComboBox<String> toComboBox;
	private JLabel amountLabel;
	private JTextField amountTextField;
	private JLabel resultLabel;
	private JTextField resultField;
	private JButton convertButton;
	private JButton clearButton;

	private List<String> currencies = new ArrayList<>(
			Arrays.asList("USD", "EUR", "GBP", "AUD", "CAD", "CHF", "CNY", "JPY", "KRW", "MXN", "NZD", "RUB"));

	public CurrencyConverterGUI(CurrencyExchangeRateService exchangeRateService, CurrencyConverterView view) {
		this.exchangeRateService = exchangeRateService;
		this.view = view;

		setTitle("Currency Converter");
		setSize(500, 300);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new GridBagLayout());

		// Create the components
		fromLabel = new JLabel("From Currency:");
		fromComboBox = new JComboBox<>(currencies.toArray(new String[0]));
		toLabel = new JLabel("To Currency:");
		toComboBox = new JComboBox<>(currencies.toArray(new String[0]));
		amountLabel = new JLabel("Amount:");
		amountTextField = new JTextField(10);
		resultLabel = new JLabel("Result:");
		resultField = new JTextField(10);
		resultField.setEditable(false);
		convertButton = new JButton("Convert");
		clearButton = new JButton("Clear");

		// Set the layout
		GridBagConstraints gc = new GridBagConstraints();
		gc.gridx = 0;
		gc.gridy = 0;
		gc.insets = new Insets(5, 5, 5, 5);

		// Add the components to the layout
		add(fromLabel, gc);
		gc.gridx++;
		add(fromComboBox, gc);
		gc.gridx = 0;
		gc.gridy++;
		add(toLabel, gc);
		gc.gridx++;
		add(toComboBox, gc);
		gc.gridx = 0;
		gc.gridy++;
		add(amountLabel, gc);
		gc.gridx++;
		add(amountTextField, gc);
		gc.gridx = 0;
		gc.gridy++;
		add(resultLabel, gc);
		gc.gridx++;
		// add(resultField, gc);
		// gc.gridx = 0;
		gc.gridy++;
		gc.gridwidth = 2;
		// add(consoleCheckBox, gc);
		gc.gridx = 0;
		gc.gridy++;
		gc.gridwidth = 1;
		add(convertButton, gc);
		gc.gridx++;
		add(clearButton, gc);

		// Add action listeners to the buttons
		convertButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				convert();
			}
		});

		clearButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				clear();
			}
		});

		setVisible(true);
	}

	private void convert() {
		String fromCurrency = (String) fromComboBox.getSelectedItem();
		String toCurrency = (String) toComboBox.getSelectedItem();
		double amount = 0;
		try {
			amount = Double.parseDouble(amountTextField.getText());
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Invalid amount", "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		try {
			double rate = exchangeRateService.getExchangeRate(fromCurrency, toCurrency);
			double result = amount * rate;
			resultLabel.setText(String.format("%.2f %s = %.2f %s", amount, fromCurrency, result, toCurrency));
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Error retrieving exchange rate: " + e.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void clear() {
		fromComboBox.setSelectedIndex(0);
		toComboBox.setSelectedIndex(0);
		amountTextField.setText("");
		resultLabel.setText("");
	}

	
	 * public static void main(String[] args) { CurrencyExchangeRateService
	 * exchangeRateService = new CurrencyExchangeRateService(); CurrencyConverterGUI
	 * converter = new CurrencyConverterGUI(exchangeRateService, new
	 * CurrencyConverterView()); converter.setVisible(true); }
	 
	

}*/
