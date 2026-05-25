/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.List;
import jdk.jfr.Timestamp;

/**
 *
 * @author USUARIO
 */
public class Pedidos {
    private int id_Pedido;
    private Persona persona;
    private double total;
    private Estad_pedido estadoPedido;
    private Timestamp fecha;
    private List<Carrito> detallePedido;

    public Pedidos() {
    }

    public Pedidos(int id_Pedido, Persona persona, double total, Estad_pedido estadoPedido, Timestamp fecha, List<Carrito> detallePedido) {
        this.id_Pedido = id_Pedido;
        this.persona = persona;
        this.total = total;
        this.estadoPedido = estadoPedido;
        this.fecha = fecha;
        this.detallePedido = detallePedido;
    }

    public int getId_Pedido() {
        return id_Pedido;
    }

    public void setId_Pedido(int id_Pedido) {
        this.id_Pedido = id_Pedido;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Estad_pedido getEstadoPedido() {
        return estadoPedido;
    }

    public void setEstadoPedido(Estad_pedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }

    public List<Carrito> getDetallePedido() {
        return detallePedido;
    }

    public void setDetallePedido(List<Carrito> detallePedido) {
        this.detallePedido = detallePedido;
    }
    
    
}
