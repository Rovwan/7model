package uz.app.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import uz.app.controller.MyConfig;
import uz.app.entity.Product;

import java.util.List;

public class ProductDAO {
    MyConfig myConfig=MyConfig.getMyConfig();
    public void addProduct(Product product) {
        EntityManager entityManager = myConfig.entityManager();
        entityManager
                .getTransaction()
                .begin();
        entityManager.persist(product);
        entityManager.getTransaction().commit();
        entityManager.close();
    }
    public Product getProductById(int id) {
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        Product product = entityManager.find(Product.class, id);
        entityManager
                .getTransaction()
                .commit();
        entityManager
                .close();
        return product;
    }
    public List<Product> getAllProducts() {
        EntityManager entityManager = myConfig.entityManager();
        entityManager
                .getTransaction()
                .begin();
        List<Product> selectPFromProductP = entityManager
                .createQuery("select p from Product p", Product.class)
                .getResultList();
        entityManager
                .getTransaction()
                .commit();
        entityManager
                .close();
        return selectPFromProductP;
    }
    public List<Product> getProductsByName(String name) {
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        List<Product> resultList = entityManager
                .createQuery("select p from Product p where p.name like :name", Product.class)
                .getResultList();
        entityManager
                .getTransaction()
                .commit();
        entityManager
                .close();
        return resultList;
    }
    public List<Product> getProductsByCategory(Integer categoryId) {
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        List<Product> resultList = entityManager
                .createQuery("select p from Product p where p.category.id = :categoryId", Product.class)
                .getResultList();
        entityManager
                .getTransaction()
                .commit();
        entityManager
                .close();
        return resultList;
    }
    public void updateProduct(Product product) {
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        entityManager.merge(product);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    public void deleteProduct(Product product) {
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        entityManager
                .createQuery("delete from Product p where p.id = :id", Product.class)
                .setParameter("id",product.getProduct_id())
                .executeUpdate();
        entityManager
                .getTransaction()
                .commit();
        entityManager
                .close();
    }


}
