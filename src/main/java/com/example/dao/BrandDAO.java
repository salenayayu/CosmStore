package com.example.dao;

import com.example.entity.Brand;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class BrandDAO {
    @PersistenceContext
    private EntityManager em;
// вывод всех брендов
    public List<Brand> getAllBrands() {
        return em.createQuery("SELECT b FROM Brand b", Brand.class).getResultList();
    }
// добавление и сохранение бренда
    public void save(Brand brand) {
        if (brand.getId() == null) {
            em.persist(brand);
        } else {
            em.merge(brand);
        }
    }
// удаление бренда
    public void delete(Integer id) {
        Brand brand = em.find(Brand.class, id);
        if (brand != null) {
            em.remove(brand);
        }
    }

    public Brand findById(Integer id) {

        return em.find(Brand.class, id);
    }
}