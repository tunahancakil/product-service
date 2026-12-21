package com.ttsoftware.productservice.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;
import org.hibernate.jdbc.Expectation;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDateTime;

@Data
@Entity
@NoArgsConstructor
@SQLRestriction("is_deleted = 0")
@Table(name = "CATEGORY", schema = "TOPTANCICEK")
@SQLDelete(sql = "UPDATE category SET is_deleted = 1 WHERE id = ?", verify = Expectation.RowCount.class)
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false, unique = true)
    private Long id;

    @Column(name = "NAME", length = 100)
    private String name;

    @Column(name = "IS_DELETED")
    private boolean deleted;

    @PrePersist
    @Generated
    private void prePersist() {
        this.deleted = false;
    }
}
