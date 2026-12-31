package com.scotiabank.products_service.infrastructure.adapter.out.persistence;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("PRODUCTS")
public class ProductEntity {

    @Id
    private Integer id;

    private String code;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;

    @Column("reg_date")
    private LocalDateTime regDate;

    @Column("mod_date")
    private LocalDateTime modDate;

    private Boolean state;
}