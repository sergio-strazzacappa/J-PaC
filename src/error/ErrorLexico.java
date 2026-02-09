package error;

/*
 * Subclase de error que representa los errores léxicos.
 * 
 * Código de los errores:
 *
 * ERRORES LÉXICOS
 * 2 = Comentario no cerrado
 * 3 = Comentario no abierto
 * 4 = Token no reconocido
 */

public class ErrorLexico extends Error {
    private int linea;
    
    public ErrorLexico(int codigo, int linea) {
        super(codigo);
        this.linea = linea;
    }

    public int getLinea() {
        return this.linea;
    }

    public void setLinea(int linea) {
        this.linea = linea;
    }

    @Override
    public void mensaje(){
        switch(this.getCodigo()) {
            case 2: 
                System.err.print("Error léxico: comentario no cerrado");
                System.err.println(" en linea " + this.getLinea());
                //System.exit(0);
		        break;
            case 3:
		        System.err.print("Error léxico: comentario no abierto");
                System.err.println(" en linea " + this.getLinea());
		        //System.exit(0);
		        break;
            case 4:
		        System.err.print("Error léxico: token no reconocido");
                System.err.println(" en linea " + this.getLinea());
		        //System.exit(0);
		        break;
            default:
                System.err.println("Código de error incorrecto");
                System.exit(1);
                break;
        }
    }

    @Override
    public String toString() {
        String mensaje = super.toString() + " Linea: " + this.linea;
        return mensaje;
    }
}