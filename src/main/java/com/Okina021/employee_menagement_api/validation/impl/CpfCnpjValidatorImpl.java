package com.Okina021.employee_menagement_api.validation.impl;

import com.Okina021.employee_menagement_api.validation.CpfCnpj;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CpfCnpjValidatorImpl implements ConstraintValidator<CpfCnpj, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        if (value == null || value.isBlank()) return false;

        String doc = value.replaceAll("\\D", "");

        if (doc.length() == 11) {
            return isValidCPF(doc);
        } else if (doc.length() == 14) {
            return isValidCNPJ(doc);
        }

        return false;
    }

    private boolean isValidCPF(String cpf) {
        if (cpf.matches("(\\d)\\1{10}")) return false;

        try {
            int[] pesoCPF = {11, 10, 9, 8, 7, 6, 5, 4, 3, 2};

            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * pesoCPF[i + 1];
            }
            int digito1 = 11 - (soma % 11);
            digito1 = digito1 > 9 ? 0 : digito1;

            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += (cpf.charAt(i) - '0') * pesoCPF[i];
            }
            int digito2 = 11 - (soma % 11);
            digito2 = digito2 > 9 ? 0 : digito2;

            return cpf.charAt(9) - '0' == digito1 &&
                    cpf.charAt(10) - '0' == digito2;

        } catch (Exception e) {
            return false;
        }
    }

    private boolean isValidCNPJ(String cnpj) {
        if (cnpj.matches("(\\d)\\1{13}")) return false;

        try {
            int[] peso1 = {5,4,3,2,9,8,7,6,5,4,3,2};
            int[] peso2 = {6,5,4,3,2,9,8,7,6,5,4,3,2};

            int soma = 0;
            for (int i = 0; i < 12; i++) {
                soma += (cnpj.charAt(i) - '0') * peso1[i];
            }
            int digito1 = soma % 11 < 2 ? 0 : 11 - (soma % 11);

            soma = 0;
            for (int i = 0; i < 13; i++) {
                soma += (cnpj.charAt(i) - '0') * peso2[i];
            }
            int digito2 = soma % 11 < 2 ? 0 : 11 - (soma % 11);

            return cnpj.charAt(12) - '0' == digito1 &&
                    cnpj.charAt(13) - '0' == digito2;

        } catch (Exception e) {
            return false;
        }
    }
}