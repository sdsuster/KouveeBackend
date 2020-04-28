package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.CustomerService;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.exceptions.InvalidOrderItemException;
import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.cart.*;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransactionResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.repositories.DetailProcurementRepository;
import com.example.Kouvee.repositories.DetailProductCartRepository;
import com.example.Kouvee.repositories.ProductCartRepository;
import com.example.Kouvee.repositories.ProductTransactionRepository;
import com.example.Kouvee.services.Impl.AnimalServiceImpl;
import com.example.Kouvee.services.Impl.ProductServiceImpl;
import com.example.Kouvee.services.Impl.ProductTransactionServiceImpl;
import io.swagger.annotations.Api;
import javassist.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Api
@RestController
@RequestMapping(APIConstant.PRODUCT_CART)
public class ProductCartController {

    @Autowired
    ProductServiceImpl productService;
    @Autowired
    AnimalServiceImpl animalService;

    @Autowired
    DetailProductCartRepository detailProductCartRepository;
    @Autowired
    ProductCartRepository productCartRepository;

    @Autowired
    ProductTransactionServiceImpl productTransactionService;

    @Autowired
    ProductTransactionRepository productTransactionRepository;

    @GetMapping
    @Transactional
    public Response<ProductCartResponse> getCart(@Customer User user){
        ProductCart productCart = user.getProductCart();
        return ResponseHelper.ok(productCart.toResponse());
    }
    @PostMapping
    @Transactional(rollbackOn = InvalidOrderItemException.class)
    public Response<ProductCartResponse> addToCart(@RequestParam Long id, @RequestParam Long total, @Customer User user) throws InvalidOrderItemException{
        if(total <= 0){
            throw new InvalidOrderItemException("Jumlah tidak kurang dari 0");
        }
        ProductCart productCart = user.getProductCart();
        DetailProductCart dpc = null;

        for(DetailProductCart d : productCart.getProductCarts()){
            if (d.getProduct().getId().equals(id)){
                dpc = d;
            }
        }
        if(dpc == null){

            Product p = productService.find(id);
            if(total > p.getStock()){
                productCart.getProductCarts().add(
                        DetailProductCart.builder().totalItem(p.getStock()).product(p).productCart(productCart).build()
                );

            }
            else
                productCart.getProductCarts().add(
                    DetailProductCart.builder().totalItem(total).product(p).productCart(productCart).build()
                );

        }else{
            long totalItem = dpc.getTotalItem() + total;
            if(totalItem > dpc.getProduct().getStock())
                dpc.setTotalItem(dpc.getProduct().getStock());
            else
                dpc.setTotalItem(totalItem);
        }


        return ResponseHelper.ok(productCart.toResponse());
    }

    @PutMapping
    @Transactional(rollbackOn = InvalidOrderItemException.class)
    public Response<ProductCartResponse> editCart(@RequestParam Long id, @RequestParam Long total, @Customer User user)throws InvalidOrderItemException, NotFoundException {
        if(total <= 0){
            throw new InvalidOrderItemException("Jumlah tidak kurang dari 0");
        }
        ProductCart productCart = user.getProductCart();
        DetailProductCart dpc = null;

        for(DetailProductCart d : productCart.getProductCarts()){
            if (d.getProduct().getId().equals(id)){
                dpc = d;
            }
        }
        if(dpc == null){

            throw new NotFoundException("Produk tidak ada di keranjang");

        }else{
            if(total > dpc.getProduct().getStock())
                throw new InvalidOrderItemException("Produk yang dipesan tidak boleh lebih dari stock");
            dpc.setTotalItem(total);
        }


        return ResponseHelper.ok(productCart.toResponse());
    }
    @DeleteMapping
    @Transactional(rollbackOn = NotFoundException.class)
    public Response<ProductCartResponse> deleteCart(@RequestParam Long id, @Customer User user)throws  NotFoundException {

        ProductCart productCart = user.getProductCart();
        DetailProductCart dpc = null;
        int i = 0;

        for(DetailProductCart d : productCart.getProductCarts()){
            if (d.getProduct().getId().equals(id)){
                productCart.getProductCarts().remove(i);
                detailProductCartRepository.deleteById(d.getId());
                return ResponseHelper.ok(productCart.toResponse());

            }
            i++;
        }

        throw new NotFoundException("Produk tidak ada di keranjang");

    }
    @PatchMapping
    @Transactional(rollbackOn = NotFoundException.class)
    public Response<ProductCartResponse> deleteAll(@Customer User user) {
        ProductCart productCart = user.getProductCart();
        int i = 0;
        if(productCart.getProductCarts() == null){
            return ResponseHelper.ok(productCart.toResponse());
        }

        for(DetailProductCart d : new ArrayList<>(productCart.getProductCarts())){
            productCart.getProductCarts().remove(0);
            detailProductCartRepository.deleteById(d.getId());
            i++;
        }

        return ResponseHelper.ok(productCart.toResponse());
    }

    @PostMapping(APIConstant.CART_TO_TRANSACTION)
    @org.springframework.transaction.annotation.Transactional
    public Response<ProductTransactionResponse> toTransaction(@Customer User user) throws NotFoundException{
        ProductTransactionResponse response = productTransactionRepository.save(productTransactionService.store(user)).toResponse();
        deleteAll(user);
        return ResponseHelper.ok(response);
    }

    @PostMapping(APIConstant.CART_ANIMAL)
    @org.springframework.transaction.annotation.Transactional
    public Response<ProductCartResponse> setAnimal(@RequestParam Long id, @Customer User user){
        ProductCart productCart = user.getProductCart();
        Animal animal = productCart.getAnimal();
        if(animal != null && animal.getId().equals(id))
            return ResponseHelper.ok(productCart.toResponse());

        productCart.setAnimal(animalService.find(id));
        productCart.setAddress("");
        productCart.setBirthDate(null);
        productCart.setTelephone("");
        productCart.setName("");

        return ResponseHelper.ok(productCart.toResponse());
    }

    @PostMapping(APIConstant.CART_NON_MEMBER)
    @org.springframework.transaction.annotation.Transactional
    public Response<ProductCartResponse> setAnimal(@RequestBody UserRequest userRequest, @Customer User user){
        ProductCart productCart = user.getProductCart();
        productCart.setAddress(userRequest.getAddress());
        productCart.setBirthDate(userRequest.getBirthDate());
        productCart.setTelephone(userRequest.getTelephone());
        productCart.setName(userRequest.getName());

        return ResponseHelper.ok(productCart.toResponse());
    }

}
