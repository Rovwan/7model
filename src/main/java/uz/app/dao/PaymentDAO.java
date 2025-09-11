package uz.app.dao;

import jakarta.persistence.EntityManager;
import uz.app.controller.MyConfig;
import uz.app.entity.Payment;

import java.util.List;

public class PaymentDAO {
    MyConfig myConfig = MyConfig.getMyConfig();
    public void savePayment(Payment payment) {
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(payment);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    public Payment getPaymentById(Integer id){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        Payment payment = entityManager.find(Payment.class, id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return payment;

    }
    public List<Payment> getPaymentsByOrder(Integer orderId){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        List<Payment> orderId1 = entityManager.createQuery("select p from Payment p where p.order.id = :orderId", Payment.class).setParameter("orderId", orderId).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return orderId1;
    }
    public void updatePayment(Payment payment){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.merge(payment);
        entityManager.getTransaction().commit();
        entityManager.close();
    }
}
