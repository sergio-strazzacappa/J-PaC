package token;

/*
 * Representa a los tokens numéricos. Extiende de Token por lo que hereda la
 * "etiqueta" y agrega el atributo "valor" correspondiente al valor numérico
 * del token. 
 */

public class Numero extends Token {
    private long valor;

    public Numero(long valor) {
        super("Numero");
	    this.valor = valor;
    }

    @Override
    public String getLexema() {
        return String.valueOf(this.valor);
    }

    public long getValor() {
	    return this.valor;
    }

    public void setValor(long valor) {
        this.valor = valor;
    }

    @Override
    public String obtenerSimbolo() {
        return this.getLexema();
    }

    @Override
    public String toString() {
        String mensaje = super.toString() + " Valor: " + this.valor;
	    return mensaje;
    }
}