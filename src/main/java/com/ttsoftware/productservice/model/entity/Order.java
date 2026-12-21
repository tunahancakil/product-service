package com.ttsoftware.productservice.model.entity;

import com.ttsoftware.productservice.model.enums.OrderStatusEnum;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.jdbc.Expectation;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@SQLRestriction("is_deleted = 0")
@Table(name = "ORDERS", schema = "TOPTANCICEK")
@SQLDelete(sql = "UPDATE orders SET is_deleted = 1 WHERE id = ?", verify = Expectation.RowCount.class)
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false, unique = true)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID")
    private User user;

    @OneToMany(mappedBy = "orders", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "ORDER_ADDRESS_ID")
    private OrderAddress orderAddress;

    @Column(name = "STATUS")
    private OrderStatusEnum status;

    @Column(name = "TOTAL_PRICE")
    private BigDecimal totalPrice;

    @Column(name = "CREATED_DATE")
    private LocalDateTime createdDate;

    @Column(name = "UPDATED_DATE")
    private LocalDateTime updatedDate;

    @Column(name = "IS_DELETED")
    private boolean deleted;

    @Column(name = "ORDER_UUID", unique = true, nullable = false)
    private String orderUUID;

    @Column(name = "TAKE_AWAY", nullable = false)
    private boolean takeAway;

    @PrePersist
    protected void onCreate() {
        createdDate = LocalDateTime.now();
        updatedDate = createdDate;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedDate = LocalDateTime.now();
    }
}