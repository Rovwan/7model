package uz.app.dao;

import jakarta.persistence.EntityManager;
import uz.app.controller.MyConfig;
import uz.app.entity.Cart;

import java.util.List;

public class CartDAO {
    MyConfig myConfig=MyConfig.getMyConfig();
    public void addToCart(Cart cart){
        EntityManager entityManager = myConfig.entityManager();
        entityManager
                .getTransaction()
                .begin();
        entityManager.persist(cart);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    public List<Cart> getCartByUser(Integer userId){
        EntityManager entityManager = myConfig.entityManager();
        entityManager
                .getTransaction()
                .begin();
        List<Cart> userId1 = entityManager
                .createQuery("select c from Cart c where c.user.id = :userId", Cart.class)
                .setParameter("userId", userId)
                .getResultList();
        entityManager
                .getTransaction()
                .commit();
        entityManager.close();
        return  userId1;
    }
    public void  deleteCart(Cart cart){
        EntityManager entityManager = myConfig.entityManager();
        entityManager
                .getTransaction()
                .begin();
        entityManager.createQuery("delete from Cart c where c.cart_id = :cartId", Cart.class).setParameter("cartId",cart.getCart_id()).executeUpdate();
        entityManager
                .getTransaction()
                .commit();
        entityManager.close();

    }
}
