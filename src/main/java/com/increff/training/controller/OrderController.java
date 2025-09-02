
package com.increff.training.controller;

import com.increff.training.dto.InvoiceDto;
import com.increff.training.dto.OrderDto;
import com.increff.training.model.data.ErrorData;
import com.increff.training.model.data.OrderData;
import com.increff.training.model.data.OrderError;
import com.increff.training.model.form.OrderFilters;
import com.increff.training.model.form.OrderItemForm;
import com.increff.training.pojo.OrderPojo;
import com.increff.training.utils.ApiException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderDto orderDto;
    @Autowired
    private InvoiceDto invoiceDto;

    @ApiOperation("create bulk order")
    @RequestMapping(path = "/create", method = RequestMethod.PUT)
    public ErrorData<OrderError> create(@RequestBody List<OrderItemForm> orderItemFormList) throws ApiException {
        return orderDto.create(orderItemFormList);
    }

    @ApiOperation("getting an order details")
    @RequestMapping(path = "/{orderId}", method = RequestMethod.GET)
    public OrderData getOrderDetails(@PathVariable Integer orderId) throws ApiException{
        return orderDto.getOrderDetails(orderId);
    }

    @RequestMapping(path = "/invoiced/{id}", method = RequestMethod.PUT)
    public void makeOrderInvoiced(@PathVariable Integer id, OrderPojo orderPojo) throws ApiException{
        orderDto.makeOrderInvoiced(id);
    }

    @ApiOperation("getting all order's detail.")
    @RequestMapping(method = RequestMethod.GET)
    public List<OrderData> getAll(@ModelAttribute OrderFilters orderfilters) throws ApiException{
        return orderDto.getAll(orderfilters);
    }

    @ApiOperation("getting total no. of orders")
    @RequestMapping(path = "/get-total-count", method = RequestMethod.GET)
    public Long getTotalCount(@ModelAttribute OrderFilters orderFilters){
        return orderDto.getTotalCount(orderFilters);
    }

}
