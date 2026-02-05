package error;

/*
 * Superclase que representa a los errores genericos.
 *
 * Código de los errores:
 *
 * ERRORES GENERICOS
 * 0 = No se ingresó archivo
 * 1 = Archivo no encontrado
 */
 
public class Error {

    private int codigo;

    public Error(int codigo) {
	    this.codigo = codigo;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void mensaje() {
	    switch(this.codigo) {
            case 0: 
                System.err.println("Error: no se ingresó el archivo");
                System.exit(0);
                break;
            case 1:
                System.err.println("Error: archivo no encontrado");
                System.exit(0);
                break;
            default:
		        System.err.println("Código de error incorrecto");
                System.exit(1);
                break;
	    }
    }

    @Override
    public String toString() {
        String mensaje = "Codigo: " + this.codigo;
        return mensaje;
    }
}