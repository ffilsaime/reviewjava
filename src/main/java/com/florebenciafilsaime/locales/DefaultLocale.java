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
    }
}
