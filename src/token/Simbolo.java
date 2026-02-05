package token;

/*
 * Representa a los tokens para los caracteres especiales que tienen atributos.
 * Extiende de Token por lo que hereda la "etiqueta" y agrega el atributo
 * "lexema". Ya que pascal es case-sensitive se almacenan los lexemas en 
 * mayúscula.
 */

public class Simbolo extends Token {
    private String lexema;

    public Simbolo(String etiqueta, String lexema) {
	    super(etiqueta);
	    this.lexema = lexema.toUpperCase();
    }

    @Override
    public String getLexema() {
        return this.lexema;
    }

    @Override
    public String obtenerSimbolo() {
        String simbolo;

        switch(this.lexema) {
            case "MENOR_IGUAL":
                simbolo = "<=";
                break;
            case "DISTINTO":
                simbolo = "<>";
                break;
            case "MENOR":
                simbolo = "<";
                break;
            case "MAYOR_IGUAL":
                simbolo = ">=";
                break;
            case "MAYOR":
                simbolo = ">";
                break;
            case "IGUAL":
                simbolo = "=";
                break;
            case "SUMA":
                simbolo = "+";
                break;
            case "RESTA":
                simbolo = "-";
                break;
            case "PRODUCTO":
                simbolo = "*";
                break;
            case "COCIENTE":
                simbolo = "/";
                break;
            default: 
                simbolo = "";
                break;
        }
        return simbolo;
    }
    
    public void setLexema(String lexema) {
        this.lexema = lexema.toUpperCase();
    }
	
    @Override
    public String toString() {
        String mensaje = super.toString() + " Lexema: " + this.lexema;
        return mensaje;
    }
}