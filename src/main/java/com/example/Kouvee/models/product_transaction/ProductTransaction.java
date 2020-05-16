package com.example.Kouvee.models.product_transaction;

import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.example.Kouvee.models.transaction.Transaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductTransaction extends Transaction<ProductTransactionResponse> {

    @OneToMany(mappedBy = ProductTransactionConstant.PRODUCT_TRANSACTION_MAP_DETAIL, cascade = CascadeType.ALL)
    private List<DetailProductTransaction> detailProductTransactionList;

    public double getTotalUpdated(){
        return detailProductTransactionList.stream().mapToDouble(detailProductTransaction -> detailProductTransaction.getProduct().getPrice() * detailProductTransaction.getTotalItem()).sum();
    }

    @Override
    public ProductTransactionResponse toResponse() {
        ProductTransactionResponse response = ProductTransactionResponse.builder().build();
        BeanUtils.copyProperties(this, response, "detailProductTransactionList");
        response.setCustomerService(getCustomerService().toResponse());
        response.setMember(getMember() == null? null:getMember().toResponse());
        response.setAnimal(getAnimal() == null? null:getAnimal().toResponse());
        response.setCashier(getCashier() == null? null: getCashier().toResponse());

        response.setDetailProductTransactionList(
                detailProductTransactionList.stream()
                        .flatMap(detailProductTransaction ->
                                Stream.of(detailProductTransaction.toResponse()))
                        .collect(Collectors.toList())
        );

        return response;
    }
}
