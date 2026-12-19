package com.florebenciafilsaime.locales;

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
    }
}
