package uz.app.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import uz.app.controller.MyConfig;
import uz.app.entity.Category;

import java.util.List;

public class CategoryDAO {
    MyConfig myConfig=MyConfig.getMyConfig();
    public void  addCategory(Category category){
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        entityManager.persist(category);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    public Category getCategoryById(Integer id){
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        Category category = entityManager.find(Category.class, id);
        entityManager
                .getTransaction()
                .commit();
        entityManager.close();
        return category;

    }
    public List<Category> getAllCategories(){
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        List<Category> selectCFromCategoryC = entityManager
                .createQuery("SELECT c FROM Category c", Category.class)
                .getResultList();
        entityManager
                .close();
        return selectCFromCategoryC;
    }
    public void  updateCategory(Category category){
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        entityManager.merge(category);
        entityManager.getTransaction().commit();
        entityManager.close();

    }
    public void  deleteCategory(Integer id){
        EntityManager entityManager = myConfig
                .entityManager();
        entityManager
                .getTransaction()
                .begin();
        entityManager
                .createQuery("DELETE FROM Category c WHERE c.id = :id")
                .setParameter("id", id)
                .executeUpdate();
        entityManager
                .getTransaction()
                .commit();
        entityManager.close();
    }
}
