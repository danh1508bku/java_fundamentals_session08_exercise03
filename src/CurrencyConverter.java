public class CurrencyConverter {
    private static double rate = 26000.0;

    public static void setRate(double r){
        if(rate <= 0){
            throw new IllegalArgumentException("Tỉ giá phải lớn hơn 0");
        }
        rate = r;
    }
    public static double getRate() {
        return rate;
    }
    public static double toUSD(int vnd) {
        if (vnd < 0) {
            throw new IllegalArgumentException("Số tiền không được âm");
        }
        return vnd / rate;
    }

    public static String formatUSD(double usd) {
        return String.format("$%,.2f", usd);
    }
}
