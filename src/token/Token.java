package token;

/*
 * Clase que representa a los tokens, cada token es un par
 * <etiqueta, atributos>, donde la etiqueta se define en esta
 * clase y los atributos la definen cada subclase. Si el token 
 * no tiene atributos se utiliza esta clase. Ya que pascal no es 
 * case-sensitive se almacenan las etiquetas en mayúscula.
 */

public class Token {
    private String etiqueta;

    public Token(String etiqueta) {
        this.etiqueta = etiqueta.toUpperCase();
    }

    public String getEtiqueta() {
        return this.etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        this.etiqueta = etiqueta.toUpperCase();
    }

    public String getLexema() {
        return this.obtenerSimbolo();
    }

    public String obtenerSimbolo() {
        String simbolo;

        switch (this.etiqueta) {
            case "ASIGNACION":
                simbolo = ":=";
                break;
            case "DOS_PUNTOS":
                simbolo = ":";
                break;
            case "PUNTO_Y_COMA":
                simbolo = ";";
                break;
            case "PUNTO":
                simbolo = ".";
                break;
            case "COMA":
                simbolo = ",";
                break;
            case "PARENTESIS_IZQUIERDO":
                simbolo = "(";
                break;
            case "PARENTESIS_DERECHO":
                simbolo = ")";
                break;
            default:
                simbolo = "";
                break;
        }
        return simbolo;
    }

    @Override
    public String toString() {
        String mensaje = "Etiqueta: " + this.etiqueta;
        return mensaje;
    }
}