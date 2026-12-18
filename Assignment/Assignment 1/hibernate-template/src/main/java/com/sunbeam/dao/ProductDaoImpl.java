
package com.sunbeam.dao;
import java.util.List;
import com.sunbeam.entities.ProductCategory;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.time.LocalDate;
import com.sunbeam.dto.ProductDTO;
import com.sunbeam.entities.Product;
import static com.sunbeam.utils.HibernateUtils.getFactory;

public class ProductDaoImpl implements ProductDao {

    @Override
    public String addProduct(Product newProduct) {
        String mesg = "Product Addition Failed!!!!";

        // 1. Get Session from SessionFactory
        Session session = getFactory().getCurrentSession();

        // 2. Begin Transaction
        Transaction tx = session.beginTransaction();

        try {
            session.persist(newProduct);
            tx.commit();

            mesg = "Product added with ID " + newProduct.getProductId();

        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            // Re-throw the same exception to the caller
            throw e;
        }

        return mesg;
    }

    @Override
    public Product findByPrimaryKey(Long productId) {
        Product product = null;

        Session session = getFactory().getCurrentSession();

        // Begin Transaction
        Transaction tx = session.beginTransaction();

        try {
            product = session.find(Product.class, productId);
            tx.commit();

        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            // Re-throw the same exception to the caller
            throw e;
        }

        return product;
    }
    @Override
    public List<Product> getProductsByPriceRangeAndCategory(
            Double minPrice, Double maxPrice, ProductCategory category) {

        List<Product> products = null;

        Session session = getFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();

        try {
            String jpql = "select p from Product p where p.price between :min and :max "
                    + "and p.category = :cat";

            products = session.createQuery(jpql, Product.class)
                    .setParameter("min", minPrice)
                    .setParameter("max", maxPrice)
                    .setParameter("cat", category)
                    .getResultList();

            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null)
                tx.rollback();
            throw e;
        }

        return products;
    }
    @Override
    public List<ProductDTO> getProductsBeforeDate(LocalDate date) {

        List<ProductDTO> products = null;

        Session session = getFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();

        try {
            String jpql = "select new com.sunbeam.dto.ProductDTO"
                    + "(p.name, p.price, p.availableQuantity) "
                    + "from Product p where p.manufactureDate < :dt";

            products = session.createQuery(jpql, ProductDTO.class)
                    .setParameter("dt", date)
                    .getResultList();

            tx.commit();

        } catch (RuntimeException e) {
            if (tx != null)
                tx.rollback();
            throw e;
        }

        return products;
    }
    @Override
    public String updateProductPrice(String productName, Double newPrice) {

        String mesg = "Product Price Updation Failed!!!!";

        Session session = getFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();

        try {
            String jpql = "update Product p set p.price = :newPrice "
                    + "where p.name = :nm";

            int count = session.createMutationQuery(jpql)
                    .setParameter("newPrice", newPrice)
                    .setParameter("nm", productName)
                    .executeUpdate();

            tx.commit();

            if (count == 1)
                mesg = "Product Price Updated Successfully!!!!";

        } catch (RuntimeException e) {
            if (tx != null)
                tx.rollback();
            throw e;
        }

        return mesg;
    }
   
    @Override
    public String deleteProductsByCategory(ProductCategory category) {

        String mesg = "Product Deletion Failed!!!!";

        Session session = getFactory().getCurrentSession();
        Transaction tx = session.beginTransaction();

        try {
            String jpql = "delete from Product p where p.category = :cat";

            int count = session.createMutationQuery(jpql)
                    .setParameter("cat", category)
                    .executeUpdate();

            tx.commit();

            if (count > 0)
                mesg = count + " Products Deleted Successfully!!!!";
            else
                mesg = "No Products Found in This Category";

        } catch (RuntimeException e) {
            if (tx != null)
                tx.rollback();
            throw e;
        }

        return mesg;
    }
}
