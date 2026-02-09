package main;

import error.Error;
import analizador.AnalizadorLexico;

import token.Token;
import java.io.IOException;

/*
 * TODO: El analizador léxico usa un hashmap para las palabras reservadas.
 *  Usar la tabla de símbolos. Lo mismo los tokens guardan sus valores de
 *  léxema, guardar un apuntador a su entrada en la tabla de símbolos.
 *  Usar otra tabla alternativa para los números
 */

public class Compilador {
    static void main(String[] args) {
        if (args.length == 1) {
            System.out.println("Nombre de archivo: " + args[0]);
            //AnalizadorSintactico analizador = new AnalizadorSintactico(args[0]);
            //analizador.analizar(args[0]);

            // INICIO TEST ANALIZADOR LEXICO
            AnalizadorLexico analizadorLexico = new AnalizadorLexico(args[0]);

            int i = 0;
            while (i < 120) {
                try {
                    Token token = analizadorLexico.obtenerSiguienteToken();
                    System.out.println(token.toString());
                    i++;

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            // FIN TEST ANALIZADOR LEXICO
	    } else {
            Error e = new Error(0);
            e.mensaje();
	    }
    }
}