package token;

/*
 * Representa a los tokens cadenas de caracteres, que pueden ser
 * identificadores o palabras reservadas del lenguaje. Extiende de Token por
 * lo que hereda la "etiqueta" y agrega el atributo "lexema". Ya que pascal es
 * case-sensitive se almacenan los lexemas en mayúscula.
 */

public class Palabra extends Token {
    private String lexema;

    public Palabra(String etiqueta, String lexema) {
	    super(etiqueta);
	    this.lexema = lexema;
    }

    @Override
    public String getLexema() {
	    return this.lexema;
    }

    public void setLexema(String lexema) {
        this.lexema = lexema;
    }

    @Override
    public String obtenerSimbolo() {
        return this.lexema;
    }

    @Override
    public String toString() {
        String mensaje = super.toString() + " Lexema: " + this.lexema;
        return mensaje;
    }
}