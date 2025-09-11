package uz.app.dao;

import jakarta.persistence.EntityManager;
import uz.app.controller.MyConfig;
import uz.app.entity.Order;

import java.util.List;

public class OrderDAO {
    MyConfig myConfig=MyConfig.getMyConfig();
    public void saveOrder(Order order){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(order);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    public Order getOrderById(int id){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        Order order = entityManager.find(Order.class, id);
        entityManager.getTransaction().commit();
        entityManager.close();
        return order;

    }
    public List<Order> getOrdersByUserId(Integer userId){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        List<Order> userId1 = entityManager.createQuery("select o from Order o where o.user.id=:userId order by o.order_id desc", Order.class).setParameter("userId", userId).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return userId1;
    }
    public void deleteOrderById(Integer id){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.createQuery("delete from Order o where o.order_id=:orderId").setParameter("orderId", id).executeUpdate();
        entityManager.getTransaction().commit();
        entityManager.close();
    }
    public void updateOrder(Order order){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.merge(order);
        entityManager.getTransaction().commit();
        entityManager.close();
    }
}
