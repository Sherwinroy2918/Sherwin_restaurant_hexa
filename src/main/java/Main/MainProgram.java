package Main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.time.LocalDateTime;

import Model.*;

public class MainProgram {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Customer.class);
        cfg.addAnnotatedClass(MenuItem.class);
        cfg.addAnnotatedClass(Order.class);
        cfg.addAnnotatedClass(OrderItem.class);
        cfg.addAnnotatedClass(Reservation.class);
        cfg.addAnnotatedClass(Tables.class);

        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction t = session.beginTransaction();

        Customer customer = new Customer("Sherwin", "9080762225", "roy@sherwin.com");
        session.save(customer);

        Tables table = new Tables(4);
        session.save(table);

        Reservation reservation = new Reservation(customer, table, LocalDateTime.now().plusDays(1));
        session.save(reservation);

        MenuItem pizza = new MenuItem("Pizza", 250.0, "Food");
        MenuItem coke = new MenuItem("Coke", 50.0, "Drink");
        session.save(pizza);
        session.save(coke);

        Order order = new Order(customer);
        session.save(order);

        OrderItem oi1 = new OrderItem(order, pizza, 2);
        OrderItem oi2 = new OrderItem(order, coke, 3);
        session.save(oi1);
        session.save(oi2);

        t.commit();
        session.close();
        sessionFactory.close();

        System.out.println("Reservation and Order created successfully!");
    }
}
