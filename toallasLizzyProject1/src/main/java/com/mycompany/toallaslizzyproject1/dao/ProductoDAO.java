package com.mycompany.toallaslizzyproject1.dao;

import com.mycompany.toallaslizzyproject1.model.Producto;
import com.mycompany.toallaslizzyproject1.util.ToallasLizzyProject1Util;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

/**
 * En esta clase me encargo de la comunicación con la base de datos
 * para todo lo relacionado con productos (CRUD).
 */
public class ProductoDAO {

    // 🔹 Registrar producto
    public void registrarProducto(Producto producto) {
        Transaction tx = null;
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(producto); // Guardo el producto
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // 🔹 Listar productos
    public List<Producto> listarProductos() {
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            return session.createQuery("from Producto", Producto.class).list();
        }
    }

    // 🔹 Obtener producto por ID
    public Producto obtenerProductoPorId(int id) {
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            return session.get(Producto.class, id);
        }
    }

    // 🔹 Actualizar producto
    public void actualizarProducto(Producto producto) {
        Transaction tx = null;
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(producto); // Actualizo datos
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // 🔹 Eliminar producto
    public void eliminarProducto(Producto producto) {
        Transaction tx = null;
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.delete(producto); // Elimino de la BD
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
