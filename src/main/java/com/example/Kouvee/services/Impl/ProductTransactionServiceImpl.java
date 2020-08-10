package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.cart.ProductCart;
import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.example.Kouvee.models.notification.Notification;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransactionRequest;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.utils.Scheme;
import com.example.Kouvee.repositories.DetailProductTransactionRepository;
import com.example.Kouvee.repositories.ProductRepository;
import com.example.Kouvee.repositories.ProductTransactionRepository;
import com.example.Kouvee.services.ProductTransactionService;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class ProductTransactionServiceImpl implements ProductTransactionService {
    @Autowired
    ProductTransactionRepository productTransactionRepository;

    @Autowired
    DetailProductTransactionRepository detailProductTransactionRepository;
    @Autowired
    ProductRepository productRepository;

    @Autowired
    SchemeServiceImpl schemeService;

    @Autowired
    NotificationServiceImpl notificationService;

    @Override
    @SneakyThrows
    public ProductTransaction find(Long id) {

        return Optional.ofNullable(productTransactionRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("hewan tidak ditemukan!"));
    }

    public ProductTransaction updateDetail(Long id, Long to){
        DetailProductTransaction d = detailProductTransactionRepository.findById(id).get();

        Long delta = to -  d.getTotalItem() ;
        if(d == null){
            return  null;
        }else {
            d.setTotalItem(to);
            Product p =  d.getProduct();
            p.setStock(p.getStock() + delta);
            productRepository.save(p);
        }
        detailProductTransactionRepository.save(d);
        ProductTransaction p = productTransactionRepository.findById(d.getProductTransaction().getId()).get();
        p.setTotal(p.getTotal() + delta*d.getProduct().getPrice());
        return productTransactionRepository.save(p);
    }
    @Transactional
    public ProductTransaction deleteDetail(Long id){

        DetailProductTransaction d = detailProductTransactionRepository.findById(id).get();
        if(d.getProductTransaction().getDetailProductTransactionList().size() <= 1){
            return null;
        }
        detailProductTransactionRepository.deleteById_(d.getId());

        ProductTransaction p = productTransactionRepository.findById(d.getProductTransaction().getId()).get();
        for (int i = 0; i < p.getDetailProductTransactionList().size(); i++) {
            if(p.getDetailProductTransactionList().get(i).getId() == id){
                p.getDetailProductTransactionList().remove(i);
            }
        }
        p.setTotal(p.getTotal() - d.getTotalItem()*d.getProduct().getPrice());

        Product pr =  d.getProduct();
        pr.setStock(pr.getStock() + d.getTotalItem());
        productRepository.save(pr);

        return productTransactionRepository.save(p);

    }

    @Override
    @SneakyThrows
    public ProductTransaction delete(Long id) {
        ProductTransaction productTransaction = Optional.ofNullable(productTransactionRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(productTransaction == null){

            throw new NotFoundException("Ukuran hewan tidak ditemukan!");
        }else {
            productTransaction.getDetailProductTransactionList().stream().peek(detailProductTransaction ->
                    detailProductTransaction.getProduct().setStock(detailProductTransaction.getProduct().getStock() +
                            detailProductTransaction.getTotalItem()))
            .forEach(detailProductTransaction -> productRepository.save(detailProductTransaction.getProduct()));
            productTransaction.setDeletedAt(new Date());
        }
        return productTransactionRepository.save(productTransaction);
    }

    @Override
    public ProductTransaction store(ProductTransactionRequest obj) {
        return null;
    }

    @Transactional
    public ProductTransaction store(User user) throws NotFoundException{
        ProductCart productCart = user.getProductCart();
        ProductTransaction productTransaction = ProductTransaction.builder().build();
        if(productCart.getProductCarts() == null || productCart.getProductCarts().size() == 0){
            throw new NotFoundException("Tidak ada produk di keranjang");
        }
        List<Message> messages = new ArrayList<>();

        List<DetailProductTransaction> productTransactions = productCart.getProductCarts().stream().flatMap(detailProductCart -> Stream.of(
                DetailProductTransaction.builder()
                        .product(detailProductCart.getProduct())
                        .totalItem(detailProductCart.getTotalItem())
                        .productTransaction(productTransaction).build()
        )).peek(detailProductTransaction -> {detailProductTransaction.getProduct().setStock(
                detailProductTransaction.getProduct().getStock() - detailProductTransaction.getTotalItem()
            );
            if(detailProductTransaction.getProduct().getStock() < detailProductTransaction.getProduct().getMinimum()){
                Product p = detailProductTransaction.getProduct();
                String pp = p.getPhotoUrl();
                Notification notification = notificationService.store(new Notification(p.getStock(), p));

                Message message = Message.builder()
                        .putData("body", "Produk ("+p.getName()+") saat ini hanya tersisa "+ p.getStock()+" "+p.getUnit())
                        .putData("title", "Stock "+p.getName()+" Hampir Habis")
                        .putData("image", pp == null?"":pp)
                        .putData("id", String.valueOf(notification.getId()))
                        .setTopic("stock")
                        .build();

                try {

                    FirebaseMessaging.getInstance().send(message);
                }catch (FirebaseMessagingException e){
                    e.printStackTrace();
                }

            }
            productTransaction.setTotal(detailProductTransaction.getTotalItem()*detailProductTransaction.getProduct().getPrice() + productTransaction.getTotal());
        }).collect(Collectors.toList());



        if(productCart.getAnimal() != null){

            productTransaction.setMember(productCart.getAnimal().getUser());
        }
        productTransaction.setAnimal(productCart.getAnimal());
        productTransaction.setName(productCart.getName());
        productTransaction.setAddress(productCart.getAddress());
        productTransaction.setTelp(productCart.getTelephone());
        productTransaction.setBirthDate(productCart.getBirthDate());
        productTransaction.setDetailProductTransactionList(productTransactions);
        productTransaction.setCustomerService(user);
        productTransaction.setNo(generatePO());


        return productTransaction;
    }

    private String generatePO(){
        Scheme scheme = schemeService.get();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Asia/Jakarta"));
        String dateFormatted = simpleDateFormat.format(calendar.getTime());

        String po = String.format("%s-%s-%02d", "PR", dateFormatted, scheme.getPO_Transaction());
        scheme.setPO_Transaction(scheme.getPO_Transaction() + 1);

        return po;
    }
    @Override
    public ProductTransaction update(Long id, ProductTransactionRequest obj) {
        return null;
    }

    @Override
    public List<ProductTransaction> all() {

        List<ProductTransaction> transactions = new ArrayList<>();
        List<ProductTransaction> productTransactionList = productTransactionRepository.findByDeletedAtIsNull();
        productTransactionList.forEach(transaction -> transactions.add(transaction));
        return transactions;
    }

    @Override
    public List<ProductTransaction> searchByKeyword(String keyword) {

        ExampleMatcher nameMatcher = getMatcher();
        Example<ProductTransaction> example = getExample(keyword, nameMatcher);

        return productTransactionRepository.findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(keyword);
    }

    @Override
    public Page<ProductTransaction> pagination(Pageable pageable, String keyword) {


        if(keyword == null || keyword == "")
            return productTransactionRepository.findByDeletedAtIsNull(pageable);
        else {

            return productTransactionRepository.findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(keyword, pageable);
        }
    }


    private Example<ProductTransaction> getExample(String keyword, ExampleMatcher nameMatcher) {
        ProductTransaction productTransaction = ProductTransaction.builder().build();
        productTransaction.setNo(keyword);
        return Example.of(productTransaction, nameMatcher);
    }


    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matching()
                .withMatcher("no", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
    }
    @Override
    public ProductTransaction pay(long id, long total, long discount, User cashier) {
        ProductTransaction st= find(id);
        st.setTotal(st.getTotalUpdated());
        st.setTotalPayment(total);
        st.setTotalDiscount(discount);
        st.setCashier(cashier);
        return productTransactionRepository.save(st);
    }
}
