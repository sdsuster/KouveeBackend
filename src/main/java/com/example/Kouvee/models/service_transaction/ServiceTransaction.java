package com.example.Kouvee.models.service_transaction;

import com.example.Kouvee.models.detail_service_transaction.DetailServiceTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransactionResponse;
import com.example.Kouvee.models.transaction.Transaction;
import com.example.Kouvee.models.transaction.TransactionResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.CascadeType;
import javax.persistence.Column;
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
public class ServiceTransaction extends Transaction<TransactionResponse> {

    @OneToMany(mappedBy = ServiceTransactionConstant.SERVICE_TRANSACTION_MAP_DETAIL, cascade = CascadeType.ALL)
    private List<DetailServiceTransaction> detailServiceTransactionList;

    @Column()
    private Boolean done;

    public double getTotalUpdated(){
        return detailServiceTransactionList.stream().mapToDouble(detailProductTransaction -> detailProductTransaction.getServicePrice().getPrice() * detailProductTransaction.getTotalItem()).sum();
    }
    @Override
    public ServiceTransactionResponse toResponse() {
        ServiceTransactionResponse response = ServiceTransactionResponse.builder().build();
        BeanUtils.copyProperties(this, response, "detailServiceTransactionList", "animal");
        response.setCustomerService(getCustomerService().toResponse());
        response.setMember(getMember() == null? null:getMember().toResponse());
        response.setAnimal(getAnimal() == null ? null: getAnimal().toResponse());
        response.setCashier(getCashier() == null? null: getCashier().toResponse());
        response.setDone(getDone());

        response.setDetailServiceTransactionList(
                detailServiceTransactionList.stream()
                        .flatMap(detailProductTransaction ->
                                Stream.of(detailProductTransaction.toResponse()))
                        .collect(Collectors.toList())
        );

        return response;
    }
}
