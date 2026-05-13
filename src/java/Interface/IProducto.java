/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interface;

import Model.Producto;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface IProducto {
    
    public List<Producto> lista();
    public boolean insert(Producto p);
    public boolean update(Producto p);
    public Producto SearchById(Producto p);
    public boolean delet(int id );
    public boolean updateStock(int id, int stock);
    
}
