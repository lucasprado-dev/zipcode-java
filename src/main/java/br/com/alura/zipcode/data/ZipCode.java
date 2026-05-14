package br.com.alura.zipcode.data;

import br.com.alura.zipcode.error.ErrorZipCode;

public class ZipCode {
    private String zipCode;

    public ZipCode(String zipCode) {
        this.zipCode = zipCode;

        if (zipCode.length() != 8) {
            throw new ErrorZipCode("Por favor, digite um cep válido");
        }
    }

    public String getZipCode() {
        return zipCode;
    }
}
