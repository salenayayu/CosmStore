package com.example.dao;

import com.example.entity.Category;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class CategoryDAO {
    @PersistenceContext
    private EntityManager em;
// вывод всех категорий
    public List<Category> getAllCategories() {
        return em.createQuery("SELECT c FROM Category c", Category.class).getResultList();
    }
// сохранение категории
    public void save(Category category) {
        if (category.getId() == null) {
            em.persist(category);
        } else {
            em.merge(category);
        }
    }
// удаление категории
    public void delete(Integer id) {
        Category category = em.find(Category.class, id);
        if (category != null) {
            em.remove(category);
        }
    }
// поиск категории
    public Category findById(Integer id) {

        return em.find(Category.class, id);
    }
}