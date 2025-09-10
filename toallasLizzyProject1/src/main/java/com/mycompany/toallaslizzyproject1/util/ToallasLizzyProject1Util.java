package com.mycompany.toallaslizzyproject1.util;

import com.mycompany.toallaslizzyproject1.model.Producto;
import com.mycompany.toallaslizzyproject1.model.Usuario;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class ToallasLizzyProject1Util {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        // A SessionFactory is set up once for an application
        final StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .configure("hibernate.cfg.xml")
                .build();
        try {
            return new MetadataSources(registry)
                    .addAnnotatedClass(Usuario.class)
                    .addAnnotatedClass(Producto.class)
                    .buildMetadata().buildSessionFactory();
        } catch (Exception ex) {
            StandardServiceRegistryBuilder.destroy(registry);
            System.err.println("Fallo la creación de SessionFactory: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Obtener la SessionFactory
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    // Cerrar la SessionFactory (opcional)
    public static void shutdown() {
        getSessionFactory().close();
    }
}