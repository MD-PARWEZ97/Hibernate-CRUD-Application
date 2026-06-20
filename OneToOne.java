package mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToOne {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        // Questions
        Qustion q  = new Qustion(200, "what is java");
        Qustion q1 = new Qustion(202, "role of java");
        Qustion q2 = new Qustion(203, "Type of collection framework");

        // Answers
        Answer a  = new Answer(110, "java is programming language");
        Answer a1 = new Answer(111, "collection framework helps CRUD operations");
        Answer a2 = new Answer(112, "there are two types");

        //  LINK CORRECTLY (VERY IMPORTANT)
        q.setAnswer(a);
        q1.setAnswer(a1);
        q2.setAnswer(a2);

        Session s = factory.openSession();
        Transaction tx = s.beginTransaction();

        //  Save ONLY Question (Answer saved via cascade)
        s.save(q);
        s.save(q1);
        s.save(q2);

        tx.commit();
        s.close();
        factory.close();
    }
}

