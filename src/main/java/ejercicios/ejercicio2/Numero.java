package ejercicios.ejercicio2;

import java.util.List;

public class Numero {
    private final String valor;
    private final SistemaNumerico sistemaNumerico;

    public Numero(String valor, SistemaNumerico sistemaNumerico) throws FormatoNumeroException{
        if (chequearFormato(valor, sistemaNumerico)) {
            this.valor = valor;
            this.sistemaNumerico = sistemaNumerico;
        } else
            throw new FormatoNumeroException("Formato incorrecto");
    }

    private boolean chequearFormato(String valor, SistemaNumerico sistemaNumerico) {
        switch (sistemaNumerico){
            case BINARIO -> {
                return valor.matches("[01]+");
            }
            case OCTAL -> {
                return valor.matches("[0-7]+");
            }
            case DECIMAL -> {
                return valor.matches("[0-9]+");
            }
            case HEXADECIMAL -> {
                return valor.matches("[0-9a-fA-F]+");
            }
            default -> {
                return false;
            }
        }
    }

    public String getValor() {
        return valor;
    }

    public SistemaNumerico getSistemaNumerico() {
        return sistemaNumerico;
    }
    public long calcularValorDecimal() {
        switch (sistemaNumerico) {
            case BINARIO -> {
                return Long.parseLong(valor, 2);
            }
            case OCTAL -> {
                return Long.parseLong(valor, 8);
            }
            case DECIMAL -> {
                return Long.parseLong(valor);
            }
            case HEXADECIMAL -> {
                return Long.parseLong(valor, 16);
            }
            default -> {
                return 0;
            }
        }
    }
    public static long calcularSumarListaNumeros(List<Numero> numeros){
        /*long suma = 0;
        for (Numero numero : numeros)
            suma += numero.calcularValorDecimal();
        return suma;*/
        return numeros.stream().
                mapToLong(Numero::calcularValorDecimal).
                sum();
    }







}
