package br.com.alura.zipcode.error;

public class ErrorZipCode extends RuntimeException {
    private String msg;
    public ErrorZipCode(String msg) {
        this.msg = msg;
    }

    @Override
    public String getMessage() {
        return this.msg;
    }
}
