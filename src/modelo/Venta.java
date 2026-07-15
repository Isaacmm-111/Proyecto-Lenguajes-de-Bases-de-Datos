package modelo;

import java.sql.Timestamp;

public class Venta {
    private int idVenta;
    private Timestamp fechaVenta;
    private int idUsuario;
    private int idMetodoPago;
    private double totalVenta;

    public Venta() { }

    public Venta(int idVenta, Timestamp fechaVenta, int idUsuario, int idMetodoPago, double totalVenta) {
        this.idVenta = idVenta;
        this.fechaVenta = fechaVenta;
        this.idUsuario = idUsuario;
        this.idMetodoPago = idMetodoPago;
        this.totalVenta = totalVenta;
    }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }

    public Timestamp getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(Timestamp fechaVenta) { this.fechaVenta = fechaVenta; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdMetodoPago() { return idMetodoPago; }
    public void setIdMetodoPago(int idMetodoPago) { this.idMetodoPago = idMetodoPago; }

    public double getTotalVenta() { return totalVenta; }
    public void setTotalVenta(double totalVenta) { this.totalVenta = totalVenta; }

    @Override
    public String toString() {
        return "Venta #" + idVenta + " | " + fechaVenta + " | total: " + totalVenta;
    }
}
