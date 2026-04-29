package com.epam.training.order.apimapper;

import com.epam.training.order.apimodel.OrderModel;
import com.epam.training.order.apimodel.PackageModel;
import com.epam.training.order.data.entity.Order;
import org.springframework.stereotype.Component;


@Component
public class OrderModelApiMapper {
    public OrderModel map(Order order) {
        OrderModel orderModel = new OrderModel();
        orderModel.id(order.getId());
        orderModel.setDescription(order.getDescription());
        orderModel.setPrice(order.getPrice().doubleValue());
        return orderModel;
    }


    public com.epam.training.order.apimodel.PackageModel map(
            com.epam.training.shipping.apimodel.PackageModel shippingPackage) {

        com.epam.training.order.apimodel.PackageModel packageModel =
                new com.epam.training.order.apimodel.PackageModel();
        packageModel.setId(shippingPackage.getId());
        packageModel.setStatus(shippingPackage.getStatus());
        packageModel.setExpectedShippingDate(
                shippingPackage.getExpectedShippingDate());
        return packageModel;
    }


}
