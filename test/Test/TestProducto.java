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
        //t.Buscar();
        //t.Actualizar();
        //t.ActualizarStock();
        //t.listar();
        //t.Eliminar();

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
      Producto p = new Producto();
        p.setNombre("Arroz Añejo");
        p.setDescripcion("mas agradable ");
        p.setPrecio(4);
        p.setStock(100);
        p.setImagen("/resouces/img/teclado.jpg");
        p.setId_producto(1);
        boolean result = dao.insert(p);
        if (result) {
            System.out.println("Producto Actualizado");
            
        }else{
            System.out.println("Error");
        }  
        
    } 
    public static void Buscar(){
        Producto pr = dao.SearchById(4);
        
        if (pr !=null) {
            System.out.println("producto encontrado");
            System.out.println("ID:"+pr.getId_producto());
            System.out.println("Nombre"+pr.getNombre());
            System.out.println("Descripcion"+pr.getDescripcion());
            System.out.println("Precio"+pr.getPrecio());
            System.out.println("Stock"+pr.getStock());
            System.out.println("Ruta Img"+pr.getImagen());
        }else{
            System.out.println("no hay registros");
    }
    }
    
    public static void Eliminar(){
        boolean result = dao.delet(3);
        
        if (result) {
            System.out.println("Eliminado");
        }else{
            System.out.println("no se elimino");
        }
    }
    
    public static void ActualizarStock(){
         boolean result = dao.updateStock(4,200);
        
        if (result) {
            System.out.println("Eliminado");
        }else{
            System.out.println("no se elimino");
        }
    }
}
