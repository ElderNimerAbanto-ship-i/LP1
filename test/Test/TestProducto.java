/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Test;

import Dao.ProductoDaoImpl;
import Interface.IProducto;
import Model.Producto;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class TestProducto {

    public static IProducto dao = new ProductoDaoImpl();

    public static void main(String[] args) {

        TestProducto t = new TestProducto();
        t.insertar();
        t.listar();

    }

    public static void listar() {
        List<Producto> lista = dao.lista();

        if (lista != null && !lista.isEmpty()) {

            System.out.println("ID\tNombre\tDescripcion\tPrecio\tStock");
            for (Producto p : lista) {
                System.out.println(p.getId_producto()
                        + "\t" + p.getNombre() +"\t" + p.getDescripcion() + "\t$"
                        + p.getPrecio() + "\t" + p.getStock());
            }
        } else {
            System.out.println("no hay productos");
        }

    }
    public void insertar(){
        Producto p = new Producto();
        p.setNombre("teclado mecanico");
        p.setDescripcion("Retroiluminado ");
        p.setPrecio(56.99);
        p.setStock(20);
        p.setImagen("/resouces/img/teclado.jpg");
        boolean result = dao.insert(p);
        if (result) {
            System.out.println("Producto Insertado");
            
        }else{
            System.out.println("Error");
        }
        
    } public static void Actualizar(){
        
    }
}
