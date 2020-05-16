package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.cart.ProductCart;
import com.example.Kouvee.models.cart.ServiceCart;
import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.example.Kouvee.models.detail_service_transaction.DetailServiceTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransactionRequest;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransactionRequest;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.utils.Scheme;
import com.example.Kouvee.repositories.ServiceTransactionRepository;
import com.example.Kouvee.services.ServiceTransactionService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class ServiceTransactionServiceImpl implements ServiceTransactionService {
    @Autowired
    ServiceTransactionRepository serviceTransactionRepository;

    @Autowired
    SchemeServiceImpl schemeService;

    @Override
    @SneakyThrows
    public ServiceTransaction find(Long id) {

        return Optional.ofNullable(serviceTransactionRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("Ukuran hewan tidak ditemukan!"));
    }

    @Override
    @SneakyThrows
    public ServiceTransaction delete(Long id) {
        ServiceTransaction serviceTransaction = Optional.ofNullable(serviceTransactionRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(serviceTransaction == null){

            throw new NotFoundException("Ukuran hewan tidak ditemukan!");
        }else {
            serviceTransaction.setDeletedAt(new Date());
        }
        return serviceTransactionRepository.save(serviceTransaction);
    }

    @Override
    public ServiceTransaction store(ServiceTransactionRequest obj) {
        return null;
    }

    @Override
    public ServiceTransaction update(Long id, ServiceTransactionRequest obj) {
        return null;
    }

    @Transactional
    public ServiceTransaction store(User user) throws NotFoundException{
        ServiceCart serviceCart = user.getServiceCart();
        ServiceTransaction serviceTransaction = ServiceTransaction.builder().build();
        if(serviceCart.getServiceCarts() == null || serviceCart.getServiceCarts().size() == 0){
            throw new NotFoundException("Tidak ada produk di keranjang");
        }


        List<DetailServiceTransaction> productTransactions = serviceCart.getServiceCarts().stream()
                .flatMap(detailProductCart -> Stream.of(
                DetailServiceTransaction.builder()
                        .servicePrice(detailProductCart.getServicePrice())
                        .totalItem(detailProductCart.getTotalItem())
                        .serviceTransaction(serviceTransaction).build()
        )).peek(detailServiceTransaction ->
                serviceTransaction.setTotal(detailServiceTransaction.getTotalItem()*detailServiceTransaction.getServicePrice().getPrice() + serviceTransaction.getTotal()))
            .collect(Collectors.toList());

        serviceTransaction.setDetailServiceTransactionList(productTransactions);
        serviceTransaction.setAnimal(serviceCart.getAnimal());
        serviceTransaction.setName(serviceCart.getName());
        serviceTransaction.setAddress(serviceCart.getAddress());
        serviceTransaction.setTelp(serviceCart.getTelephone());
        serviceTransaction.setBirthDate(serviceCart.getBirthDate());
        serviceTransaction.setMember(serviceCart.getAnimal().getUser());
        serviceTransaction.setCustomerService(user);
        serviceTransaction.setNo(generatePO());

        return serviceTransaction;
    }

    private String generatePO(){
        Scheme scheme = schemeService.get();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Jakarta"));
        String dateFormatted = simpleDateFormat.format(calendar.getTime());

        String po = String.format("%s-%s-%02d", "LY", dateFormatted, scheme.getPO_Transaction());
        scheme.setPO_Transaction(scheme.getPO_Transaction() + 1);

        return po;
    }
    @Override
    public List<ServiceTransaction> all() {

        List<ServiceTransaction> transactions = new ArrayList<>();
        List<ServiceTransaction> serviceTransactionList = serviceTransactionRepository.findByDeletedAtIsNull();
        serviceTransactionList.forEach(transaction -> transactions.add(transaction));
        return transactions;
    }
    public List<ServiceTransaction> allByUserId(long userId) {

        List<ServiceTransaction> serviceTransactionList = serviceTransactionRepository.findAllByMemberIdAndDeletedAtIsNull(userId);
        return serviceTransactionList;
    }
    public List<ServiceTransaction> allByUserId(Date start, Date end, long userId) {

        List<ServiceTransaction> serviceTransactionList = serviceTransactionRepository.findAllByCreatedGreaterThanEqualAndCreatedLessThanEqualAndMemberIdAndDeletedAtIsNull(start,end, userId);
        return serviceTransactionList;
    }


    @Override
    public List<ServiceTransaction> searchByKeyword(String keyword) {

        return serviceTransactionRepository.findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(keyword);
    }

    @Override
    public Page<ServiceTransaction> pagination(Pageable pageable, String keyword) {


        if(keyword ==null || keyword == "")
            return serviceTransactionRepository.findByDeletedAtIsNull(pageable);
        else {

            return serviceTransactionRepository.findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(keyword, pageable);
        }
    }


    private Example<ServiceTransaction> getExample(String keyword, ExampleMatcher nameMatcher) {
        ServiceTransaction serviceTransaction = ServiceTransaction.builder().build();
        serviceTransaction.setNo(keyword);
        return Example.of(serviceTransaction, nameMatcher);
    }


    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matching()
                .withMatcher("no", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("deletedAt", ExampleMatcher.GenericPropertyMatchers.exact());
    }

    @Override
    public ServiceTransaction pay(long id, long total, long discount, User cashier) {
        ServiceTransaction st= find(id);
        st.setTotal(st.getTotalUpdated());
        st.setTotalPayment(total);
        st.setTotalDiscount(discount);
        st.setCashier(cashier);
        return serviceTransactionRepository.save(st);
    }
}
