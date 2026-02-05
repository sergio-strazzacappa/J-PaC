package main;

import analizadores.AnalizadorSintactico;
import error.Error;

public class Compilador {
    static void main(String[] args) {
        if (args.length == 1) {
            System.out.println("Nombre de archivo: " + args[0]);
            AnalizadorSintactico analizador = new AnalizadorSintactico(args[0]);
            analizador.analizar(args[0]);
	    } else {
            Error e = new Error(0);
            e.mensaje();
	    }
    }
}