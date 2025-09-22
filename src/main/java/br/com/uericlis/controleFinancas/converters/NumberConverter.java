package br.com.uericlis.controleFinancas.converters;


public class NumberConverter {

    public Double convertToDouble(String strNumber) {
        if(strNumber == null || strNumber.isEmpty()) throw new java.lang.IllegalArgumentException("Please, set a numeric value");

        String number = strNumber.replace(",", ".");

        return Double.parseDouble(number);
    }

    public boolean isNumeric(String strNumber) {

        if(strNumber == null || strNumber.isEmpty()) return false;

        String number = strNumber.replace(",", ".");

        return (number.matches("[-+]?[0-9]*\\.?[0-9]+"));

    }

}
