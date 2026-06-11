package org.projects.Util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class hibernateUtil {

    private static SessionFactory factory = null;

    static {
        Configuration configuration = new Configuration();

        configuration.configure("hibernate.cfg.xml");
        factory = configuration.buildSessionFactory();
    }


    public static Session getSession() {
        if(factory != null) return factory.openSession();
        return null;
    }
}
