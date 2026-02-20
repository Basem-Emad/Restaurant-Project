package com.spring.boot.resturantbackend.services.impl;

import com.spring.boot.resturantbackend.controllers.vm.OrderVm;
import com.spring.boot.resturantbackend.controllers.vm.RequestOrderVm;
import com.spring.boot.resturantbackend.controllers.vm.ResponseOrderVm;
import com.spring.boot.resturantbackend.dto.ProductDto;
import com.spring.boot.resturantbackend.dto.security.AccountDto;
import com.spring.boot.resturantbackend.mappers.ProductMapper;
import com.spring.boot.resturantbackend.models.Order;
import com.spring.boot.resturantbackend.models.security.Account;
import com.spring.boot.resturantbackend.repositories.OrderRepo;
import com.spring.boot.resturantbackend.repositories.security.AccountRepo;
import com.spring.boot.resturantbackend.services.OrderService;
import com.spring.boot.resturantbackend.services.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepo orderRepo;
    private final AccountRepo accountRepo;
    private final ProductService productService;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ResponseOrderVm requestOrder(RequestOrderVm requestOrderVm) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        AccountDto accountDto = (AccountDto) authentication.getPrincipal();

        List<OrderVm> orderVms = requestOrderVm.getOrderVms();
        int totalNumber = orderVms.stream().mapToInt(OrderVm::getQuantity).sum();

        List<Long> productIds = orderVms.stream().map(OrderVm::getId).collect(Collectors.toList());
        List<ProductDto> productDtos = productService.getProductsByIds(productIds);

        if (CollectionUtils.isEmpty(productDtos)) {
            throw new EntityNotFoundException("products.not.found");
        }

        double totalPrice = calculateTotalPrice(orderVms, productDtos);

        Order order = new Order();
        order.setProducts(productMapper.toEntityList(productDtos));
        Account account = accountRepo.findById(accountDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("account.not.found"));
        order.setAccount(account);
        order.setTotalPrice(totalPrice);
        order.setTotalNumber(totalNumber);
        order = orderRepo.save(order);
        String code = getCode(order);
        order.setCode(code);
        order = orderRepo.save(order);

        return new ResponseOrderVm(code, totalPrice, (double) totalNumber, productDtos);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponseOrderVm> getAllOrdersByCustomer() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        AccountDto accountDto = (AccountDto) authentication.getPrincipal();

        List<Order> orders = orderRepo.findAllByAccountIdOrderByIdDesc(accountDto.getId());

        return orders.stream().map(order -> new ResponseOrderVm(
                order.getCode(),
                order.getTotalPrice(),
                order.getTotalNumber(),
                productMapper.toDtoList(order.getProducts())
        )).collect(Collectors.toList());
    }

    private String getCode(Order order) {
        if (order == null || order.getId() == null) {
            throw new IllegalArgumentException("order.id.null");
        }
        return "ORD-" + order.getId();
    }

    private double calculateTotalPrice(List<OrderVm> orderVms, List<ProductDto> productDtos) {
        Map<Long, Double> productsMap = productDtos.stream()
                .collect(Collectors.toMap(ProductDto::getId, ProductDto::getPrice));

        return orderVms.stream().mapToDouble(orderVm -> {
            Double price = productsMap.get(orderVm.getId());
            if (price == null) {
                throw new EntityNotFoundException("product.price.not.found.for.id:" + orderVm.getId());
            }
            return price * orderVm.getQuantity();
        }).sum();
    }
}