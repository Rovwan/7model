package uz.app.dao;

import jakarta.persistence.EntityManager;
import uz.app.controller.MyConfig;
import uz.app.entity.OrderItem;

import java.util.List;

public class OrderItemDAO {
    MyConfig myConfig=MyConfig.getMyConfig();
    public void saveOrderItem(OrderItem orderItem){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(orderItem);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    public List<OrderItem> getItemsByOrderId(Integer orderId){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        List<OrderItem> orderId1 = entityManager.createQuery("select o from OrderItem o where o.order.id=:orderId", OrderItem.class).setParameter("orderId", orderId).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return orderId1;
    }
    public void deleteOrderItem(Integer Id){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.createQuery("delete from OrderItem o where o.order.id=:Id").setParameter("Id", Id).executeUpdate();
        entityManager.getTransaction().commit();
        entityManager.close();
    }
}
