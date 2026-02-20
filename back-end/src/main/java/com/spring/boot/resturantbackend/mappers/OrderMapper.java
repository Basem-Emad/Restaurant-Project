package com.spring.boot.resturantbackend.mappers;

import com.spring.boot.resturantbackend.models.Order;
import com.spring.boot.resturantbackend.controllers.vm.RequestOrderVm;
import com.spring.boot.resturantbackend.controllers.vm.ResponseOrderVm;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    ResponseOrderVm toResponseOrderVm(Order order);

    Order toOrder(RequestOrderVm requestOrderVm);
}
