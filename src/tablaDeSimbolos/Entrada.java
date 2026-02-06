package tablaDeSimbolos;

import java.util.*;

public class Entrada {

    private String lexema;
    private String tipoDato; // Tipo de dato para variables, tipo de retorno para funciones
    private String tipoLexema;
    private LinkedList<String> tipoArgumentos;
    private int linea;
    private int cantidadDeRetornos;
    private int nivelEntorno;
    private int desplazamiento;
    private int etiqueta;

    public Entrada(String lexema, String tipoDato, String tipoLexema,
                   int linea, int nivelEntorno, int desplazamiento,
                   int etiqueta) {
        this.lexema = lexema;
        this.tipoDato = tipoDato;
        this.tipoLexema = tipoLexema;
        this.tipoArgumentos = new LinkedList<>();
        this.linea = linea;
        this.cantidadDeRetornos = 0;
        this.nivelEntorno = nivelEntorno;
        this.desplazamiento = desplazamiento;
        this.etiqueta = etiqueta;
    }

    public String getLexema() {
        return this.lexema;
    }
    
    public String getTipoDato() {
        return this.tipoDato;
    }
    
    public String getTipoLexema() {
        return this.tipoLexema;
    }

    public LinkedList<String> getTipoArgumentos() {
        return this.tipoArgumentos;
    }

    public int getLinea() {
        return this.linea;
    }
    
    public int getCantidadDeRetornos() {
        return this.cantidadDeRetornos;
    }
    
    public int getNivelEntorno() {
        return this.nivelEntorno;
    }
    
    public int getDesplazamiento() {
        return this.desplazamiento;
    }
    
    public int getEtiqueta() {
        return this.etiqueta;
    }
    
    public void setLexema(String lexema) {
        this.lexema = lexema;
    }

    public void setTipoDato(String tipoDato) {
        this.tipoDato = tipoDato;
    }
    
    public void setTipoLexema(String tipoLexema) {
        this.tipoLexema = tipoLexema;
    }

    public void setTipoArgumentos(LinkedList<String> tipoArgumentos) {
        this.tipoArgumentos = tipoArgumentos;
    }

    public void setLinea(int linea) {
        this.linea = linea;
    }
    
    public void setCantidadDeRetornos(int cantidadDeRetornos) {
        this.cantidadDeRetornos = cantidadDeRetornos;
    }
    
    public void setNivelEntorno(int nivelEntorno) {
        this.nivelEntorno = nivelEntorno;
    }
    
    public void setDesplazamiento(int desplazamiento) {
        this.desplazamiento = desplazamiento;
    }
    
    public void setEtiqueta(int etiqueta) {
        this.etiqueta = etiqueta;
    }

    public void agregarArgumento(String tipo) {
        this.tipoArgumentos.add(tipo);
    }

    @Override
    public String toString() {
        String mensaje = "";

        mensaje += " (Lexema: " + this.lexema;
        mensaje += " Tipo de dato: " + this.tipoDato;
        mensaje += " Tipo de lexema " + this.tipoLexema;
        mensaje += " Tipo de los argumentos: " + this.tipoArgumentos.toString();
        mensaje += " Linea: " + this.linea;
        mensaje += " Cantidad de retornos: " + this.cantidadDeRetornos;
        mensaje += " Nivel de entorno: " + this.nivelEntorno;
        mensaje += " Desplazamiento: " + this.desplazamiento;
        mensaje += " Etiqueta: " + this.etiqueta + ")\n";

        return mensaje;
    }
}