package com.back.boundedContext.market.domain;

import com.back.global.jpa.entity.BaseIdAndTime;
import com.back.shared.market.dto.OrderItemDto;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Table(name = "MARKET_ORDER_ITEM")
@NoArgsConstructor
@Getter
public class OrderItem extends BaseIdAndTime {
    @ManyToOne(fetch = LAZY)
    private Order order;

    @ManyToOne(fetch = LAZY)
    private Product product;

    private String productName;

    private int price;

    private int salePrice;

    private double payoutRate = MarketPolicy.PRODUCT_PAYOUT_RATE;

    public OrderItem(Order order, Product product, String productName, int price, int salePrice) {
        this.order = order;
        this.product = product;
        this.productName = productName;
        this.price = price;
        this.salePrice = salePrice;
    }

    public OrderItemDto toDto() {
        return new OrderItemDto(
                this.getId(),
                this.getCreateDate(),
                this.getModifyDate(),
                this.getOrder().getId(),
                this.getOrder().getBuyer().getId(),
                this.getOrder().getBuyer().getNickname(),
                this.getProduct().getSeller().getId(),
                this.getProduct().getSeller().getUsername(),
                this.getProduct().getId(),
                this.productName,
                this.price,
                this.salePrice
        );
    }
}