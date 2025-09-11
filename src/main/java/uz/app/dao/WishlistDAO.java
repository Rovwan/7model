package uz.app.dao;

import jakarta.persistence.EntityManager;
import uz.app.controller.MyConfig;
import uz.app.entity.Wishlist;

import java.util.List;

public class WishlistDAO {
    MyConfig myConfig = MyConfig.getMyConfig();
    public void addWishlist(Wishlist wishlist) {
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.persist(wishlist);
        entityManager.getTransaction().commit();
        entityManager.close();
    }
    public List<Wishlist> getWishlistByUser(Integer userId){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        List<Wishlist> userId1 = entityManager.createQuery("select w from Wishlist w where w.user.id = :userId order by w.wishlist_id desc", Wishlist.class).setParameter("userId", userId).getResultList();
        entityManager.getTransaction().commit();
        entityManager.close();
        return userId1;
    }
    public void removeWishlist(Integer wishlistId){
        EntityManager entityManager = myConfig.entityManager();
        entityManager.getTransaction().begin();
        entityManager.createQuery("delete Wishlist w where w.wishlist_id=:wishlistId").setParameter("wishlistId", wishlistId).executeUpdate();
        entityManager.getTransaction().commit();
        entityManager.close();
    }
}
