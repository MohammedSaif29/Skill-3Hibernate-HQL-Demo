package com.klef.fsad;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        
        // Insert dummy data
        session.beginTransaction();
        Student s = new Student(); s.setName("Bob"); s.setCgpa(8.5); session.persist(s);
        session.getTransaction().commit();
        
        // HQL Select all
        Query<Student> query = session.createQuery("FROM Student", Student.class);
        List<Student> list = query.list();
        for(Student st : list) {
            System.out.println(st.getName() + " - " + st.getCgpa());
        }
        
        // HQL With named parameter
        Query<Student> q2 = session.createQuery("FROM Student WHERE cgpa > :limit", Student.class);
        q2.setParameter("limit", 8.0);
        System.out.println("High scorers: " + q2.list().size());
        
        session.close();
        factory.close();
    }
}
