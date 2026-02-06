package analizadores;

import java.io.*;
import java.util.*;
import token.*;
import error.Error;
import error.ErrorLexico;

public class AnalizadorLexico{
    private int linea;
    private char siguienteCaracter;
    private HashMap<String, Palabra> palabrasReservadas;
    private FileReader programa;

    /*
     * Constructor del analizador léxico, inicialmente almacena
     * todas las palabras reservadas en la tabla de símbolos.
     * Recibe por parámetro el nombre del archivo fuente
     */
    public AnalizadorLexico(String archivo) {
    	this.palabrasReservadas = new HashMap<>();

        reservar(new Palabra("PROGRAM", "PROGRAM"));
	    reservar(new Palabra("FUNCTION", "FUNCTION"));
	    reservar(new Palabra("PROCEDURE", "PROCEDURE"));
	    reservar(new Palabra("BEGIN", "BEGIN"));
	    reservar(new Palabra("END", "END"));
        reservar(new Palabra("VAR", "VAR"));
	    reservar(new Palabra("WRITE", "WRITE"));
	    reservar(new Palabra("READ", "READ"));
	    reservar(new Palabra("IF", "IF"));
	    reservar(new Palabra("THEN", "THEN"));
	    reservar(new Palabra("ELSE", "ELSE"));
	    reservar(new Palabra("WHILE", "WHILE"));
	    reservar(new Palabra("DO", "DO"));
	    reservar(new Palabra("OR", "OR"));
	    reservar(new Palabra("AND", "AND"));
	    reservar(new Palabra("NOT", "NOT"));
	    reservar(new Palabra("BOOLEANO", "TRUE"));
	    reservar(new Palabra("BOOLEANO", "FALSE"));
	    reservar(new Palabra("TIPO", "INTEGER"));
	    reservar(new Palabra("TIPO", "BOOLEAN"));

	    this.linea = 1;
	    this.siguienteCaracter = ' ';

	    try {
            this.programa = new FileReader(archivo);
            this.siguienteCaracter = (char)programa.read();
	    } catch(IOException er) {
            Error e = new Error(1);
            e.mensaje();
	    }
    }

    private void reservar(Palabra palabra) {
        this.palabrasReservadas.put(palabra.getLexema(), palabra);
    }

    public Token obtenerSiguienteToken() throws IOException {
	    Token token = null;

        // avanza sobre los caracteres que no es necesario devolver al
        // analizador sintáctico
        char c = this.siguienteCaracter;
	    while (c == ' ' || c == '\t' || c == '\n' || c == '{' || c == '}' || c == '\r') {
            if (c == ' ' || c == '\t' || c == '\n') {
                this.espacios();
            } else if (c == '{') {
		        this.comentarios();
            } else if (c == '}') {
		        ErrorLexico e = new ErrorLexico(3, this.linea);
		        e.mensaje();
            } else if (c == '\r') {
		        this.siguienteCaracter = (char)this.programa.read();
            }
            c = this.siguienteCaracter;
        }

        boolean tokenEncontrado = false;

        while (!tokenEncontrado && c != 65535) {
            if (c >= '0' && c <= '9') {
                token = this.digitos();
                tokenEncontrado = true;
            } else if ((c >= 'A' && c <= 'Z') || c == '_' || (c >= 'a' && c <= 'z')) {
                token = this.palabras();
                tokenEncontrado = true;
            } else if (esCaracterEspecial(c)) {
                token = this.caracteresEspeciales();
                tokenEncontrado = true;
            } else {
                ErrorLexico e = new ErrorLexico(4, this.linea);
                e.mensaje();
            }
        }
        
        if (token == null){
            token = new Token("");
            System.out.println("Info: Hubo un error léxico y no se envía nada analizador sintáctico");
        }

        return token;
    }

    // Elimina los espacios en blanco y saltos de línea
    private void espacios() throws IOException {
        char c = this.siguienteCaracter;
	    while (c == ' ' || c == '\t' || c == '\n') {
            if (c == '\n') {
		        this.linea++;
            }
            this.siguienteCaracter = (char)this.programa.read();
            c = this.siguienteCaracter;
	    }
    }

    // Elimina los comentarios
    private void comentarios() throws IOException {
        char c = this.siguienteCaracter;
        while (c != '}') {
            this.siguienteCaracter = (char)this.programa.read();
            c = this.siguienteCaracter;

            if (c == '\n') {
                this.linea++;
            }

            if (c == 65535) {
                // Error EOF
		        ErrorLexico e = new ErrorLexico(2, this.linea);
		        e.mensaje();
            }
	    }
	    this.siguienteCaracter = (char)this.programa.read();
    }

    // Lee dígitos
    private Token digitos() throws IOException {
	    int valor = 0;
        char c = this.siguienteCaracter;

	    do {
            valor = (10 * valor) + (Character.getNumericValue(c));
            this.siguienteCaracter = (char)this.programa.read();
            c = this.siguienteCaracter;
	    }  while (c >= '0' && c <= '9');
        
	    return new Numero(valor);
    }

    // Lee palabras
    private Token palabras() throws IOException{
        StringBuilder palabra = new StringBuilder();
        char c = this.siguienteCaracter;
	    do {
            palabra.append(c);
            this.siguienteCaracter = (char)this.programa.read();
            c = this.siguienteCaracter;
	    } while ((c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || c == '_' || (c >= 'a' && c <= 'z'));

	    // Busca la palabra en la tabla de símbolos
	    Palabra token = this.palabrasReservadas.get(palabra.toString().toUpperCase());

	    if (token == null) {
            // La palabra no está almacenada, entonces crea el token como "identificador"
            token = new Palabra("Identificador", palabra.toString());

            // Agrega el token a la tabla de símbolos
            this.palabrasReservadas.put(palabra.toString(), token);
	    }

	    return token;
    }

    private boolean esCaracterEspecial(char c) {
        char[] simbolos = {':', '<', '>', '=', '+', '-', '*', '/', ';', '.', ',', '(', ')'};

        for (char s : simbolos) {
            if (s == c)
                return true;
        }
        return false;
    }

    private Token caracteresEspeciales() throws IOException {
	    Token token = null;
        char c = this.siguienteCaracter;
        switch (c) {
            case ':':
                this.siguienteCaracter = (char)this.programa.read();
                c = this.siguienteCaracter;
                if (c == '=') {
                    // Asignación
                    token = new Token("ASIGNACION");
                    this.siguienteCaracter = (char)this.programa.read();
                } else {
                    // Dos puntos
                    token = new Token("DOS_PUNTOS");
                }
                break;
            case '<':
                this.siguienteCaracter = (char)this.programa.read();
                c = this.siguienteCaracter;
                if (c == '=') {
                    // Menor_igual
                    token = new Simbolo("OPERADOR_RELACIONAL", "MENOR_IGUAL");
                    this.siguienteCaracter = (char)this.programa.read();
                } else if (c == '>') {
                        // Distinto
                        token = new Simbolo("OPERADOR_RELACIONAL", "DISTINTO");
                        this.siguienteCaracter = (char)this.programa.read();
                    } else {
                        // Menor
                        token = new Simbolo("OPERADOR_RELACIONAL", "MENOR");
                    }
                break;
            case '>':
                this.siguienteCaracter = (char)this.programa.read();
                c = this.siguienteCaracter;
                if (c == '=') {
                    // Mayor_igual
                    token = new Simbolo("OPERADOR_RELACIONAL", "MAYOR_IGUAL");
                    this.siguienteCaracter = (char)this.programa.read();
                } else {
                    // Mayor
                    token = new Simbolo("OPERADOR_RELACIONAL", "MAYOR");
                }
                break;
            case '=':
                // Igual
                this.siguienteCaracter = (char)this.programa.read();
                token = new Simbolo("OPERADOR_RELACIONAL", "IGUAL");
                break;
            case '+':
                // Suma
                this.siguienteCaracter = (char)this.programa.read();
                token = new Simbolo("ALGEBRAICO_ADITIVO", "SUMA");
                break;
            case '-':
                // Resta
                this.siguienteCaracter = (char)this.programa.read();
                token = new Simbolo("ALGEBRAICO_ADITIVO", "RESTA");
                break;
            case '*':
                // Producto
                this.siguienteCaracter = (char)this.programa.read();
                token = new Simbolo("ALGEBRAICO_MULTIPLICATIVO", "PRODUCTO");
                break;
            case '/':
                // Cociente
                this.siguienteCaracter = (char)this.programa.read();
                token = new Simbolo("ALGEBRAICO_MULTIPLICATIVO", "COCIENTE");
                break;
            case ';':
                // Punto_y_coma
                this.siguienteCaracter = (char)this.programa.read();
                token = new Token("PUNTO_Y_COMA");
                break;
            case '.':
                // Punto
                this.siguienteCaracter = (char)this.programa.read();
                token = new Token("PUNTO");
                break;
            case ',':
                // Coma
                this.siguienteCaracter = (char)this.programa.read();
                token = new Token("COMA");
                break;
            case '(':
                // Paréntesis_izquierdo
                this.siguienteCaracter = (char)this.programa.read();
                token = new Token("PARENTESIS_IZQUIERDO");
                break;
            case ')':
                // Parentesis_derecho
                this.siguienteCaracter = (char)this.programa.read();
                token = new Token("PARENTESIS_DERECHO");
                break;
            default:
                System.err.println("Error: Símbolo no válido");
                break;
        }
	    return token;
    }

    public int getLinea() {
	    return this.linea;
    }

    public FileReader getPrograma() {
        return this.programa;
    }

    public char getSiguienteCaracter() {
        return this.siguienteCaracter;
    }
    
    public HashMap<String, Palabra> getPalabrasReservadas() {
        return this.palabrasReservadas;
    }

    public void setLinea(int linea) {
        this.linea = linea;
    }

    public void setPrograma(String programa) {
        try {
            this.programa = new FileReader(programa);
        } catch(IOException er) {
            Error e = new Error(1);
            e.mensaje();
        }
    }

    public void setSiguienteCaracter(char siguienteCaracter) {
        this.siguienteCaracter = siguienteCaracter;
    }

    public void setPalabrasReservadas(HashMap<String, Palabra> palabrasReservadas) {
        this.palabrasReservadas = palabrasReservadas;
    }
}