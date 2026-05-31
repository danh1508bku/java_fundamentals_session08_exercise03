//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CurrencyConverter.setRate(26000);

        int vnd = 1000000;

        double usd = CurrencyConverter.toUSD(vnd);

        System.out.println("Tỉ giá: " + CurrencyConverter.getRate());
        System.out.println("VND: " + vnd);
        System.out.println("USD: " + CurrencyConverter.formatUSD(usd));
        }
    }
