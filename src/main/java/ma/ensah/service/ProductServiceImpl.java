package ma.ensah.service;

import ma.ensah.dao.IProduct;
import ma.ensah.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    
    // Spring injects the DAO implementation automatically here
    @Autowired
    private IProduct productDao;
    
    @Override
    public void addProduct(Product product) {
        productDao.add(product);
    }
    
    @Override
    public void deleteProduct(Long id) {
        productDao.delete(id);
    }
    
    @Override
    public Product getProduct(Long id) {
        return productDao.findById(id);
    }
    
    @Override
    public List<Product> getAllProducts() {
        return productDao.findAll();
    }
    
    @Override
    public void updateProduct(Product product) {
        productDao.update(product);
    }
}