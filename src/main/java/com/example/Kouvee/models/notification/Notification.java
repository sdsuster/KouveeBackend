package com.example.Kouvee.models.notification;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.product.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification extends BaseEntity<NotificationResponse> {

    @Column(name = NotificationConstant.TOTAL_ITEM)
    private long nItem;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = NotificationConstant.PRODUCT_ID, referencedColumnName = "id")
    private Product product;

    @Override
    public NotificationResponse toResponse() {
        return null;
    }
}
