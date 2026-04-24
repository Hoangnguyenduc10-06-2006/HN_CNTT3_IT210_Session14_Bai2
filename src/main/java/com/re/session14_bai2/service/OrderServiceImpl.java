package com.re.session14_bai2.service;

import com.re.session14_bai2.model.Order;
import com.re.session14_bai2.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void cancelOrder(Long orderId) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        try {
            Order order = session.find(Order.class, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại!");
            }

            order.setStatus("CANCELLED");
            session.merge(order);

            Product product = session.find(Product.class, order.getProductId());
            product.setStock(product.getStock() + order.getQuantity());
            session.merge(product);

            transaction.commit();
        } catch (Exception e) {

            System.out.println("Lỗi: " + e.getMessage());
            transaction.rollback();
        } finally {
            session.close();
        }
    }

}
