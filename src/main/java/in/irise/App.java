package in.irise;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.irise.models.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Student std=new Student();
        std.setId(101);
        std.setName("Gaurav");
        std.setDepartment("CSE");
        
        Configuration con=new Configuration();
        con.configure("/in/irise/resource/hibernate.cfg.xml");
        SessionFactory factory=con.buildSessionFactory();
        Session session=factory.openSession();
        
        Transaction transaction=session.beginTransaction();
        session.save(std);
        transaction.commit();
        
        
        
    }
}
