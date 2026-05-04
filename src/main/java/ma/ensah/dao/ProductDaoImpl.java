package ma.ensah.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ma.ensah.model.Product;
import java.util.List;

@Repository
public class ProductDaoImpl implements IProduct {

    @PersistenceContext
    private EntityManager em; // Spring injects this automatically!

    @Override
    @Transactional
    public void add(Product product) {
        em.persist(product);
    }
    
    @Override
    public List<Product> findAll() {
        return em.createQuery("from Product", Product.class).getResultList();
    }
    
    @Override
    @Transactional
    public void delete(Long id) {
        Product p = em.find(Product.class, id);
        if (p != null) em.remove(p);
    }
    
    @Override
    @Transactional
    public void update(Product product) {
        em.merge(product);
    }
    
    @Override
    public Product findById(Long id) {
        return em.find(Product.class, id);
    }
}