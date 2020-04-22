package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.CustomerService;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.exceptions.InvalidOrderItemException;
import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.cart.*;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_transaction.ServiceTransactionResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.repositories.DetailServiceCartRepository;
import com.example.Kouvee.repositories.ServiceTransactionRepository;
import com.example.Kouvee.services.Impl.AnimalServiceImpl;
import com.example.Kouvee.services.Impl.ServicePriceServiceImpl;
import com.example.Kouvee.services.Impl.ServiceTransactionServiceImpl;
import io.swagger.annotations.Api;
import javassist.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;
import java.util.ArrayList;

@Api
@RestController
@RequestMapping(APIConstant.SERVICE_CART)
public class ServiceCartController {

    @Autowired
    ServicePriceServiceImpl priceService;

    @Autowired
    DetailServiceCartRepository detailServiceCartRepository;

    @Autowired
    ServiceTransactionServiceImpl serviceTransactionService;

    @Autowired
    ServiceTransactionRepository serviceTransactionRepository;

    @Autowired
    AnimalServiceImpl animalService;

    @GetMapping
    @Transactional
    public Response<ServiceCartResponse> getCart(@Customer User user){
        ServiceCart serviceCart = user.getServiceCart();
        return ResponseHelper.ok(serviceCart.toResponse());
    }
    @PostMapping
    @Transactional(rollbackOn = InvalidOrderItemException.class)
    public Response<ServiceCartResponse> addToCart(@RequestParam Long id, @RequestParam Long total, @Customer User user) throws InvalidOrderItemException{
        if(total <= 0){
            throw new InvalidOrderItemException("Jumlah tidak kurang dari 0");
        }
        ServiceCart serviceCart = user.getServiceCart();
        DetailServiceCart dsc = null;

        for(DetailServiceCart d : serviceCart.getServiceCarts()){
            if (d.getServicePrice().getId().equals(id)){
                dsc = d;
            }
        }
        if(dsc == null){

            ServicePrice servicePrice = priceService.find(id);

            serviceCart.getServiceCarts().add(
                    DetailServiceCart.builder().totalItem(total).servicePrice(servicePrice).serviceCart(serviceCart).build()
            );

        }else{
            long totalItem = dsc.getTotalItem() + total;
            dsc.setTotalItem(totalItem);
        }


        return ResponseHelper.ok(serviceCart.toResponse());
    }

    @PutMapping
    @Transactional(rollbackOn = InvalidOrderItemException.class)
    public Response<ServiceCartResponse> editCart(@RequestParam Long id, @RequestParam Long total, @Customer User user)throws InvalidOrderItemException, NotFoundException {
        if(total <= 0){
            throw new InvalidOrderItemException("Jumlah tidak kurang dari 0");
        }
        ServiceCart serviceCart = user.getServiceCart();
        DetailServiceCart dpc = null;

        for(DetailServiceCart d : serviceCart.getServiceCarts()){
            if (d.getServicePrice().getId().equals(id)){
                dpc = d;
            }
        }
        if(dpc == null){

            throw new NotFoundException("Produk tidak ada di keranjang");

        }else{
            dpc.setTotalItem(total);
        }


        return ResponseHelper.ok(serviceCart.toResponse());
    }
    @DeleteMapping
    @Transactional(rollbackOn = NotFoundException.class)
    public Response<ServiceCartResponse> deleteCart(@RequestParam Long id, @Customer User user)throws  NotFoundException {

        ServiceCart serviceCart = user.getServiceCart();
        int i = 0;

        for(DetailServiceCart d : serviceCart.getServiceCarts()){
            if (d.getServicePrice().getId().equals(id)){
                serviceCart.getServiceCarts().remove(i);
                detailServiceCartRepository.deleteById(d.getId());
                return ResponseHelper.ok(serviceCart.toResponse());

            }
            i++;
        }

        throw new NotFoundException("Produk tidak ada di keranjang");

    }
    @PatchMapping
    @Transactional(rollbackOn = NotFoundException.class)
    public Response<ServiceCartResponse> deleteAll(@Customer User user) {
        ServiceCart serviceCart = user.getServiceCart();
        int i = 0;
        if(serviceCart.getServiceCarts() == null){
            return ResponseHelper.ok(serviceCart.toResponse());
        }

        for(DetailServiceCart d : new ArrayList<>(serviceCart.getServiceCarts())){
            serviceCart.getServiceCarts().remove(0);
            detailServiceCartRepository.deleteById(d.getId());
            i++;
        }

        return ResponseHelper.ok(serviceCart.toResponse());
    }

    @PostMapping(APIConstant.CART_TO_TRANSACTION)
    @org.springframework.transaction.annotation.Transactional
    public Response<ServiceTransactionResponse> toTransaction(@Customer User user) throws NotFoundException{
        ServiceTransactionResponse response = serviceTransactionRepository.save(serviceTransactionService.store(user)).toResponse();
        deleteAll(user);
        ServiceCart serviceCart = user.getServiceCart();

        serviceCart.setAddress("");
        serviceCart.setBirthDate(null);
        serviceCart.setTelephone("");
        serviceCart.setName("");
        serviceCart.setAnimal(null);

        return ResponseHelper.ok(response);
    }



    @PostMapping(APIConstant.CART_CUSTOMER)
    @org.springframework.transaction.annotation.Transactional
    public Response<ServiceCartResponse> toTransaction(@RequestBody User customer, @Customer User user) throws NotFoundException{
        ServiceCart serviceCart = user.getServiceCart();
        serviceCart.setName(customer.getName());
        serviceCart.setTelephone(customer.getTelephone());
        serviceCart.setBirthDate(customer.getBirthDate());
        serviceCart.setAddress(customer.getAddress());


        return  ResponseHelper.ok(serviceCart.toResponse());
    }


    @PostMapping(APIConstant.CART_ANIMAL)
    @org.springframework.transaction.annotation.Transactional
    public Response<ServiceCartResponse> setAnimal(@RequestParam Long id, @Customer User user){
        ServiceCart serviceCart = user.getServiceCart();
        Animal animal = serviceCart.getAnimal();
        if(animal != null && animal.getId().equals(id))
            return ResponseHelper.ok(serviceCart.toResponse());

        serviceCart.setAnimal(animalService.find(id));
        deleteAll(user);
        serviceCart.setAddress("");
        serviceCart.setBirthDate(null);
        serviceCart.setTelephone("");
        serviceCart.setName("");

        return ResponseHelper.ok(serviceCart.toResponse());
    }

    @PostMapping(APIConstant.CART_NON_MEMBER)
    @org.springframework.transaction.annotation.Transactional
    public Response<ServiceCartResponse> setAnimal(@RequestBody UserRequest userRequest, @Customer User user){
        ServiceCart serviceCart = user.getServiceCart();
        serviceCart.setAddress(userRequest.getAddress());
        serviceCart.setBirthDate(userRequest.getBirthDate());
        serviceCart.setTelephone(userRequest.getTelephone());
        serviceCart.setName(userRequest.getName());

        return ResponseHelper.ok(serviceCart.toResponse());
    }


}
