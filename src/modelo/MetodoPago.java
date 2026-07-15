package modelo;

public class MetodoPago {
    private int idMetodoPago;
    private String nombreMetodo;

    public MetodoPago() { }

    public MetodoPago(int idMetodoPago, String nombreMetodo) {
        this.idMetodoPago = idMetodoPago;
        this.nombreMetodo = nombreMetodo;
    }

    public int getIdMetodoPago() { return idMetodoPago; }
    public void setIdMetodoPago(int idMetodoPago) { this.idMetodoPago = idMetodoPago; }

    public String getNombreMetodo() { return nombreMetodo; }
    public void setNombreMetodo(String nombreMetodo) { this.nombreMetodo = nombreMetodo; }

    @Override
    public String toString() {
        return idMetodoPago + " - " + nombreMetodo;
    }
}
