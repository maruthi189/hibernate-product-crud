package com.maruthi.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.maruthi.entity.Product;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure()   // ✅ IMPORTANT CHANGE
                    .addAnnotatedClass(Product.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
