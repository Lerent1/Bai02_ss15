package org.example.bai02_ss15.repository;

/*
 * VÌ SAO UPDATE KHÔNG HOẠT ĐỘNG?
 *
 * - @Query mặc định trong Spring Data JPA được hiểu là SELECT query
 * - Nhưng ở đây lại viết câu lệnh UPDATE
 *
 * Thiếu annotation @Modifying
 * → Spring không biết đây là query thay đổi dữ liệu (INSERT/UPDATE/DELETE)
 * → Query KHÔNG được execute xuống database
 *
 * Ngoài ra:
 * - UPDATE cần chạy trong Transaction
 * - Nếu không có @Transactional → dữ liệu không được commit
 *
 * =========================
 * KẾT QUẢ
 * =========================
 * - API báo thành công (do method void, không lỗi)
 * - Nhưng DB KHÔNG thay đổi
 */

import jakarta.transaction.Transactional;
import org.example.bai02_ss15.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId")
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}
