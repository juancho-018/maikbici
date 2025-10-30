//juan camilo meneses galeano 3144615

package model;

public class Bicicleta {
    private int id;
    private String marca;
    private String modelo;
    private String tipo;
    private String color;
    private double precio;
    private int cantidad;
    private String estado;

    public Bicicleta(int id, String marca, String modelo, String tipo, String color, double precio, int cantidad,
            String estado) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.color = color;
        this.precio = precio;
        this.cantidad = cantidad;
        this.estado = estado;
    }

    public Bicicleta(String marca, String modelo, String tipo, String color, double precio, int cantidad,
            String estado) {
        this(0, marca, modelo, tipo, color, precio, cantidad, estado);
    }

    public int getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getColor() {
        return color;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %s %s | Tipo: %s | Color: %s | Precio: %.2f | Cantidad: %d | Estado: %s",
                id, marca, modelo, tipo, color, precio, cantidad, estado);
    }
}
