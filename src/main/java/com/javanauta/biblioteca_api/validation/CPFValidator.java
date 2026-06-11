package com.javanauta.biblioteca_api.validation;

public class CPFValidator {

    public static boolean isValid(String cpf) {

        if (cpf == null) return false;

        cpf = cpf.replaceAll("[^0-9]", "");

        return cpf.length() == 11;
    }
}
