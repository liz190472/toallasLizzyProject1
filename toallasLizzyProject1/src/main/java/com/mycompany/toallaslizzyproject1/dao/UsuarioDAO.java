package com.mycompany.toallaslizzyproject1.dao;

import com.mycompany.toallaslizzyproject1.model.Usuario;
import com.mycompany.toallaslizzyproject1.util.ToallasLizzyProject1Util;
import org.hibernate.Session;
import org.hibernate.Transaction;

// Aquí manejo las operaciones de Usuario usando Hibernate
public class UsuarioDAO {

    // Método para registrar un usuario
    public void guardar(Usuario usuario) {
        Transaction tx = null;
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(usuario);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    // Método para autenticar por email y contraseña
    public Usuario obtenerPorEmailYPassword(String email, String password) {
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            return session.createQuery("FROM Usuario WHERE email = :email AND password = :password", Usuario.class)
                    .setParameter("email", email)
                    .setParameter("password", password)
                    .uniqueResult();
        }
    }

    // Método para listar todos los usuarios
    public java.util.List<Usuario> listarTodos() {
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            return session.createQuery("FROM Usuario", Usuario.class).list();
        }
    }

    // Método para actualizar un usuario
    public Usuario actualizar(Integer id, Usuario datos) {
        Transaction tx = null;
        try (Session session = ToallasLizzyProject1Util.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Usuario usuario = session.get(Usuario.class, id);
            if (usuario != null) {
                usuario.setNombre(datos.getNombre());
                usuario.setEmail(datos.getEmail());
                usuario.setPassword(datos.getPassword());
                usuario.setIdRol(datos.getIdRol());
                session.update(usuario);
                tx.commit();
                return usuario;
            }
            return null;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
