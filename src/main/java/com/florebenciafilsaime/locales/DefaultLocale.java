package com.florebenciafilsaime.locales;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

/**
 * This class was made to better understand locales, numberformat, currency, property files and
 * resource bundles
 * */
public class DefaultLocale {

    public static void main(String[] args){
        Locale locale = Locale.getDefault();
        System.out.println("My default locale is " + locale);

        //You can make Locales in different ways
        //Remember the language code is all in lowercase, country code is all uppercase
        //Way 1: Via Constructors; this way is deprecated if using Java 21
        Locale americanEnglish = new Locale("en", "US");
        System.out.println("Displaying locale with constructors: " + americanEnglish.getDisplayLanguage());
        System.out.println("Displaying locale with constructors: " + americanEnglish.getDisplayCountry());

        //Way 2: Using Built-in constants
        System.out.printf("Checking out one of the Locale constants: %s\n", Locale.JAPANESE);
        Locale classicFrench = Locale.FRANCE;
        System.out.println("Displaying locale with constants: " + classicFrench.getDisplayLanguage());
        System.out.println("Displaying locale with constants: " + classicFrench.getDisplayCountry());

        ///Way 3: Locale.Builder() Pattern
        Locale localeHaiti = new Locale.Builder()
                .setLanguage("ht")
                .setRegion("HT")
                .build();
        System.out.println("Locale with Builder Pattern: " + localeHaiti);

        //time to format numbers
        double number = 1_567.37;
        //this should format the number so that it shows up how numbers are represented in the US
        System.out.println(NumberFormat.getInstance().format(number));
        System.out.printf("Number formatting for Italy: %s\n", formatNumbers(Locale.ITALY));
        System.out.printf("Number formatting for France: %s\n", formatNumbers(classicFrench));

        //this should format the currency so that it shows up how numbers are represented in the US
        System.out.println(NumberFormat.getCurrencyInstance().format(number));
        System.out.printf("Currency formatting for Italy: %s\n", formatCurrencies(Locale.ITALY));
        System.out.printf("Currency formatting for France: %s\n", formatCurrencies(classicFrench));
        System.out.printf("Currency formatting for UK: %s\n", formatCurrencies(Locale.UK));

        //how to parse numbers; you can parse currencies as well
        try {
            System.out.println(NumberFormat.getNumberInstance(Locale.US).parse("77,000.11"));  // 77000.11
            System.out.println(NumberFormat.getNumberInstance(Locale.ITALY).parse("77.000,11"));    // 77000.11
            System.out.println(NumberFormat.getNumberInstance(classicFrench).parse("77 000,11"));    // 77000.11
        } catch (ParseException ex) {
            System.out.println("There was an an issue formatting from a string.");
        }

    }

    public static String formatNumbers(Locale locale){
        double num = 123_376_946.54;
        return NumberFormat.getNumberInstance(locale).format(num);
    }

    public static String formatCurrencies(Locale locale){
        double num = 64.89;
        return NumberFormat.getCurrencyInstance(locale).format(num);
    }

    public static void customFormats(){
        // DecimalFormat specifies the custom format
        //      # means leave it out if we don't have a digit in this position
        //      0 means insert 0 if we don't have a digit in this position
        // format: number --> String
        double n = 23_345.90;

        System.out.println(new DecimalFormat("€#,###,###.#").format(n));
        System.out.println(new DecimalFormat("€0,000,000.0").format(n));
    }
}
